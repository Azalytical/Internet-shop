package shop.service;

import shop.domain.Cart;
import shop.domain.CartItem;
import shop.domain.Customer;
import shop.domain.Order;
import shop.domain.OrderStatus;
import shop.domain.PaymentMethod;
import shop.exception.EmptyCartException;
import shop.exception.InsufficientStockException;
import shop.repository.CustomerRepository;
import shop.repository.OrderRepository;
import shop.repository.ProductRepository;
import shop.strategy.DiscountStrategy;

import java.util.List;

/**
 * Сервис оформления и управления заказами.
 * SRP: отвечает только за бизнес-логику заказов.
 * DIP: зависит от интерфейсов репозиториев.
 * Использует паттерн Strategy (DiscountStrategy) для расчёта скидок.
 * Использует паттерн Builder (Order.Builder) для поэтапного создания заказа.
 */
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;
    private int nextOrderId = 1;

    private DiscountStrategy discountStrategy;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        ProductRepository productRepository,
                        CartService cartService,
                        DiscountStrategy discountStrategy) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.cartService = cartService;
        this.discountStrategy = discountStrategy;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    /**
     * Оформляет заказ из корзины покупателя.
     * Использует Builder для поэтапной сборки и Strategy для расчёта скидки.
     */
    public Order placeOrder(int customerId, PaymentMethod paymentMethod) {
        Customer customer = customerRepository.findById(customerId);
        Cart cart = cartService.getCart(customerId);

        if (cart.isEmpty()) {
            throw new EmptyCartException("Корзина покупателя '" + customer.getName() + "' пуста");
        }

        // Проверяем наличие товара и уменьшаем остатки
        for (CartItem item : cart.getItems()) {
            var product = productRepository.findById(item.getProduct().getId());
            if (product.getStockQuantity() < item.getQuantity()) {
                throw new InsufficientStockException(
                        "Недостаточно товара '" + product.getName() + "' на складе");
            }
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            productRepository.update(product);
        }

        // Применяем стратегию скидки
        double originalTotal = cart.getTotal();
        double discountedTotal = discountStrategy.applyDiscount(originalTotal);

        // Строим заказ через Builder
        Order order = new Order.Builder()
                .id(nextOrderId++)
                .customerId(customerId)
                .items(cart.getItems())
                .deliveryAddress(customer.getDeliveryAddress())
                .paymentMethod(paymentMethod)
                .totalAmount(discountedTotal)
                .build();

        // Проводим оплату
        paymentMethod.pay(discountedTotal);

        orderRepository.add(order);
        cartService.clearCart(customerId);

        return order;
    }

    public Order getOrderById(int id) {
        return orderRepository.findById(id);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomerId(int customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public void updateOrderStatus(int orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId);
        order.setStatus(status);
        orderRepository.update(order);
    }

    public void cancelOrder(int orderId) {
        Order order = orderRepository.findById(orderId);
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.update(order);
    }
}
