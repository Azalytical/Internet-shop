package shop.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Корзина покупателя — временное хранилище выбранных товаров.
 * Композиция: Cart содержит список CartItem.
 */
public class Cart {

    private int customerId;
    private final List<CartItem> items;

    public Cart(int customerId) {
        this.customerId = customerId;
        this.items = new ArrayList<>();
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addItem(CartItem item) {
        for (CartItem existing : items) {
            if (existing.getProduct().getId() == item.getProduct().getId()) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(item);
    }

    public void removeItem(int productId) {
        items.removeIf(item -> item.getProduct().getId() == productId);
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Cart{customerId=" + customerId + ", items=" + items
                + ", total=" + String.format("%.2f", getTotal()) + "}";
    }
}
