package shop.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Заказ — оформленный заказ покупателя.
 * Композиция: Order содержит список CartItem, ссылку на Customer и PaymentMethod.
 */
public class Order {

    private int id;
    private int customerId;
    private List<CartItem> items;
    private String deliveryAddress;
    private PaymentMethod paymentMethod;
    private OrderStatus status;
    private double totalAmount;

    private Order() {
        this.items = new ArrayList<>();
        this.status = OrderStatus.NEW;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", customerId=" + customerId
                + ", items=" + items.size()
                + ", total=" + String.format("%.2f", totalAmount)
                + ", status=" + status
                + ", payment=" + (paymentMethod != null ? paymentMethod.getMethodName() : "N/A")
                + ", address='" + deliveryAddress + "'}";
    }

    // ===== Builder (паттерн Строитель) =====

    /**
     * Паттерн Builder — позволяет поэтапно формировать сложный объект Order.
     */
    public static class Builder {

        private final Order order;

        public Builder() {
            this.order = new Order();
        }

        public Builder id(int id) {
            order.id = id;
            return this;
        }

        public Builder customerId(int customerId) {
            order.customerId = customerId;
            return this;
        }

        public Builder items(List<CartItem> items) {
            order.items = new ArrayList<>(items);
            return this;
        }

        public Builder deliveryAddress(String address) {
            order.deliveryAddress = address;
            return this;
        }

        public Builder paymentMethod(PaymentMethod paymentMethod) {
            order.paymentMethod = paymentMethod;
            return this;
        }

        public Builder totalAmount(double totalAmount) {
            order.totalAmount = totalAmount;
            return this;
        }

        public Order build() {
            return order;
        }
    }
}
