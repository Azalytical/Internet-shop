package shop.app;

import shop.domain.Cart;
import shop.domain.CreditCardPayment;
import shop.domain.Customer;
import shop.domain.Order;
import shop.domain.OrderStatus;
import shop.domain.PayPalPayment;
import shop.domain.PaymentMethod;
import shop.domain.Product;
import shop.exception.EmptyCartException;
import shop.exception.EntityNotFoundException;
import shop.exception.InsufficientStockException;
import shop.repository.CustomerRepository;
import shop.repository.OrderRepository;
import shop.repository.ProductRepository;
import shop.repository.impl.InMemoryCustomerRepository;
import shop.repository.impl.InMemoryOrderRepository;
import shop.repository.impl.InMemoryProductRepository;
import shop.service.CartService;
import shop.service.CustomerService;
import shop.service.OrderService;
import shop.service.ProductService;
import shop.strategy.DiscountStrategy;
import shop.strategy.FixedAmountDiscountStrategy;
import shop.strategy.NoDiscountStrategy;
import shop.strategy.PercentageDiscountStrategy;

import java.util.List;

/**
 * Точка входа приложения.
 * Демонстрирует CRUD-операции, работу паттернов и бизнес-логику
 * через сервисный слой (без прямого доступа к коллекциям).
 */
public class Main {

    public static void main(String[] args) {

        // === Инициализация репозиториев (DIP: зависимости через интерфейсы) ===
        ProductRepository productRepository = new InMemoryProductRepository();
        CustomerRepository customerRepository = new InMemoryCustomerRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        // === Инициализация стратегии скидок (паттерн Strategy) ===
        DiscountStrategy noDiscount = new NoDiscountStrategy();

        // === Инициализация сервисов ===
        ProductService productService = new ProductService(productRepository);
        CustomerService customerService = new CustomerService(customerRepository);
        CartService cartService = new CartService(productRepository);
        OrderService orderService = new OrderService(
                orderRepository, customerRepository, productRepository, cartService, noDiscount);

        System.out.println("========================================");
        System.out.println("  ИНТЕРНЕТ-МАГАЗИН — демонстрация CRUD  ");
        System.out.println("========================================");

        // ============================================================
        // 1. CRUD для товаров (Product)
        // ============================================================
        System.out.println("\n--- 1. CRUD: Товары ---");

        // CREATE
        System.out.println("\n[CREATE] Добавление товаров:");
        productService.addProduct(new Product(1, "Ноутбук", "Игровой ноутбук 16 ГБ RAM", 89990.0, 10));
        productService.addProduct(new Product(2, "Смартфон", "Флагман 2025 года", 54990.0, 25));
        productService.addProduct(new Product(3, "Наушники", "Беспроводные с шумоподавлением", 12990.0, 50));
        productService.addProduct(new Product(4, "Клавиатура", "Механическая RGB", 7990.0, 30));
        productService.addProduct(new Product(5, "Монитор", "27\" 4K IPS", 34990.0, 15));

        List<Product> allProducts = productService.getAllProducts();
        for (Product p : allProducts) {
            System.out.println("  + " + p);
        }

        // READ
        System.out.println("\n[READ] Поиск товара по id=2:");
        Product phone = productService.getProductById(2);
        System.out.println("  Найден: " + phone);

        System.out.println("\n[READ] Поиск товаров по названию 'Наушники':");
        List<Product> found = productService.searchByName("Наушники");
        for (Product p : found) {
            System.out.println("  Найден: " + p);
        }

        // UPDATE
        System.out.println("\n[UPDATE] Обновление цены смартфона:");
        phone.setPrice(49990.0);
        phone.setDescription("Флагман 2025 со скидкой");
        productService.updateProduct(phone);
        System.out.println("  Обновлён: " + productService.getProductById(2));

        // DELETE
        System.out.println("\n[DELETE] Удаление товара id=4 (Клавиатура):");
        productService.deleteProduct(4);
        System.out.println("  Оставшиеся товары:");
        for (Product p : productService.getAllProducts()) {
            System.out.println("  - " + p);
        }

        // ============================================================
        // 2. CRUD для покупателей (Customer)
        // ============================================================
        System.out.println("\n--- 2. CRUD: Покупатели ---");

        // CREATE
        System.out.println("\n[CREATE] Регистрация покупателей:");
        customerService.registerCustomer(new Customer(1, "Иван Петров", "ivan@mail.ru", "Москва, ул. Ленина, 10"));
        customerService.registerCustomer(new Customer(2, "Анна Сидорова", "anna@mail.ru", "СПб, Невский пр., 25"));
        customerService.registerCustomer(new Customer(3, "Олег Козлов", "oleg@mail.ru", "Казань, ул. Баумана, 5"));

        for (Customer c : customerService.getAllCustomers()) {
            System.out.println("  + " + c);
        }

        // READ
        System.out.println("\n[READ] Поиск покупателя по id=1:");
        Customer ivan = customerService.getCustomerById(1);
        System.out.println("  Найден: " + ivan);

        System.out.println("\n[READ] Поиск покупателя по email 'anna@mail.ru':");
        Customer anna = customerService.findByEmail("anna@mail.ru");
        System.out.println("  Найден: " + anna);

        // UPDATE
        System.out.println("\n[UPDATE] Обновление адреса Ивана:");
        ivan.setDeliveryAddress("Москва, ул. Пушкина, 15");
        customerService.updateCustomer(ivan);
        System.out.println("  Обновлён: " + customerService.getCustomerById(1));

        // DELETE
        System.out.println("\n[DELETE] Удаление покупателя id=3 (Олег):");
        customerService.deleteCustomer(3);
        System.out.println("  Оставшиеся покупатели:");
        for (Customer c : customerService.getAllCustomers()) {
            System.out.println("  - " + c);
        }

        // ============================================================
        // 3. Работа с корзиной (Cart)
        // ============================================================
        System.out.println("\n--- 3. Корзина покупателя ---");

        System.out.println("\n[ADD] Добавление товаров в корзину Ивана (id=1):");
        cartService.addToCart(1, 1, 1);  // 1 ноутбук
        cartService.addToCart(1, 3, 2);  // 2 наушников
        cartService.addToCart(1, 5, 1);  // 1 монитор

        Cart ivanCart = cartService.getCart(1);
        System.out.println("  " + ivanCart);

        System.out.println("\n[REMOVE] Удаление наушников из корзины:");
        cartService.removeFromCart(1, 3);
        System.out.println("  " + cartService.getCart(1));

        // Снова добавим наушники
        cartService.addToCart(1, 3, 1);

        // ============================================================
        // 4. Оформление заказа (Order) — паттерн Builder + Strategy
        // ============================================================
        System.out.println("\n--- 4. Оформление заказа ---");

        // Без скидки
        System.out.println("\n[ORDER] Заказ #1 — без скидки (Strategy: NoDiscount):");
        PaymentMethod card = new CreditCardPayment("4111222233334444");
        Order order1 = orderService.placeOrder(1, card);
        System.out.println("  Заказ оформлен: " + order1);

        // Добавим товары в корзину Анны и оформим со скидкой 10%
        System.out.println("\n[ORDER] Заказ #2 — со скидкой 10% (Strategy: PercentageDiscount):");
        cartService.addToCart(2, 2, 1);  // 1 смартфон
        cartService.addToCart(2, 3, 3);  // 3 наушников

        DiscountStrategy percentageDiscount = new PercentageDiscountStrategy(10);
        orderService.setDiscountStrategy(percentageDiscount);
        System.out.println("  Стратегия: " + percentageDiscount.getDescription());

        PaymentMethod paypal = new PayPalPayment("anna@paypal.com");
        Order order2 = orderService.placeOrder(2, paypal);
        System.out.println("  Заказ оформлен: " + order2);

        // Ещё один заказ с фиксированной скидкой
        System.out.println("\n[ORDER] Заказ #3 — фиксированная скидка 5000 руб. (Strategy: FixedAmountDiscount):");
        cartService.addToCart(1, 2, 1);  // 1 смартфон для Ивана

        DiscountStrategy fixedDiscount = new FixedAmountDiscountStrategy(5000);
        orderService.setDiscountStrategy(fixedDiscount);
        System.out.println("  Стратегия: " + fixedDiscount.getDescription());

        PaymentMethod card2 = new CreditCardPayment("5555666677778888");
        Order order3 = orderService.placeOrder(1, card2);
        System.out.println("  Заказ оформлен: " + order3);

        // ============================================================
        // 5. CRUD для заказов (Order)
        // ============================================================
        System.out.println("\n--- 5. CRUD: Заказы ---");

        // READ
        System.out.println("\n[READ] Все заказы:");
        for (Order o : orderService.getAllOrders()) {
            System.out.println("  - " + o);
        }

        System.out.println("\n[READ] Заказы покупателя Иван (id=1):");
        for (Order o : orderService.getOrdersByCustomerId(1)) {
            System.out.println("  - " + o);
        }

        // UPDATE (смена статуса)
        System.out.println("\n[UPDATE] Обновление статуса заказа #1 -> PROCESSING:");
        orderService.updateOrderStatus(1, OrderStatus.PROCESSING);
        System.out.println("  " + orderService.getOrderById(1));

        System.out.println("\n[UPDATE] Обновление статуса заказа #1 -> SHIPPED:");
        orderService.updateOrderStatus(1, OrderStatus.SHIPPED);
        System.out.println("  " + orderService.getOrderById(1));

        System.out.println("\n[UPDATE] Обновление статуса заказа #1 -> DELIVERED:");
        orderService.updateOrderStatus(1, OrderStatus.DELIVERED);
        System.out.println("  " + orderService.getOrderById(1));

        // DELETE (отмена заказа)
        System.out.println("\n[CANCEL] Отмена заказа #2:");
        orderService.cancelOrder(2);
        System.out.println("  " + orderService.getOrderById(2));

        // ============================================================
        // 6. Демонстрация обработки исключений
        // ============================================================
        System.out.println("\n--- 6. Обработка ошибок ---");

        System.out.println("\n[ERROR] Поиск несуществующего товара id=99:");
        try {
            productService.getProductById(99);
        } catch (EntityNotFoundException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\n[ERROR] Оформление заказа с пустой корзиной:");
        try {
            orderService.placeOrder(1, card);
        } catch (EmptyCartException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        System.out.println("\n[ERROR] Добавление товара с недостаточным количеством на складе:");
        try {
            cartService.addToCart(1, 1, 9999);
        } catch (InsufficientStockException e) {
            System.out.println("  Ошибка: " + e.getMessage());
        }

        // ============================================================
        // 7. Итоговое состояние
        // ============================================================
        System.out.println("\n--- 7. Итоговое состояние ---");

        System.out.println("\nТовары на складе:");
        for (Product p : productService.getAllProducts()) {
            System.out.println("  " + p);
        }

        System.out.println("\nПокупатели:");
        for (Customer c : customerService.getAllCustomers()) {
            System.out.println("  " + c);
        }

        System.out.println("\nВсе заказы:");
        for (Order o : orderService.getAllOrders()) {
            System.out.println("  " + o);
        }

        System.out.println("\n========================================");
        System.out.println("  Демонстрация завершена.               ");
        System.out.println("========================================");
    }
}
