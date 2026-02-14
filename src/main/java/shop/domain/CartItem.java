package shop.domain;

/**
 * Позиция в корзине — связывает товар с количеством.
 * Композиция: CartItem содержит Product.
 */
public class CartItem {

    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "CartItem{product='" + product.getName()
                + "', qty=" + quantity
                + ", subtotal=" + String.format("%.2f", getSubtotal()) + "}";
    }
}
