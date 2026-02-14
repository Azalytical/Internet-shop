package shop.domain;

/**
 * Покупатель — зарегистрированный пользователь платформы.
 * Наследует AbstractUser (демонстрация наследования, LSP).
 */
public class Customer extends AbstractUser {

    private String deliveryAddress;

    public Customer(int id, String name, String email, String deliveryAddress) {
        super(id, name, email);
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public String toString() {
        return "Customer{id=" + getId() + ", name='" + getName()
                + "', email='" + getEmail()
                + "', address='" + deliveryAddress + "'}";
    }
}
