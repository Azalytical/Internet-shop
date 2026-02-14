package shop.service;

import shop.domain.Cart;
import shop.domain.CartItem;
import shop.domain.Product;
import shop.exception.EntityNotFoundException;
import shop.exception.InsufficientStockException;
import shop.repository.ProductRepository;

import java.util.HashMap;
import java.util.Map;

/**
 * Сервис управления корзинами покупателей.
 * SRP: отвечает только за логику работы с корзиной.
 * DIP: зависит от интерфейса ProductRepository.
 */
public class CartService {

    private final Map<Integer, Cart> carts = new HashMap<>();
    private final ProductRepository productRepository;

    public CartService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Cart getOrCreateCart(int customerId) {
        return carts.computeIfAbsent(customerId, Cart::new);
    }

    public void addToCart(int customerId, int productId, int quantity) {
        Product product = productRepository.findById(productId);
        if (product.getStockQuantity() < quantity) {
            throw new InsufficientStockException(
                    "Недостаточно товара '" + product.getName()
                            + "' на складе. Доступно: " + product.getStockQuantity()
                            + ", запрошено: " + quantity);
        }
        Cart cart = getOrCreateCart(customerId);
        cart.addItem(new CartItem(product, quantity));
    }

    public void removeFromCart(int customerId, int productId) {
        Cart cart = carts.get(customerId);
        if (cart == null) {
            throw new EntityNotFoundException("Корзина покупателя id=" + customerId + " не найдена");
        }
        cart.removeItem(productId);
    }

    public Cart getCart(int customerId) {
        Cart cart = carts.get(customerId);
        if (cart == null) {
            throw new EntityNotFoundException("Корзина покупателя id=" + customerId + " не найдена");
        }
        return cart;
    }

    public void clearCart(int customerId) {
        Cart cart = carts.get(customerId);
        if (cart != null) {
            cart.clear();
        }
    }
}
