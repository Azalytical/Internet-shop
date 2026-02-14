package shop.domain;

/**
 * Оплата через PayPal.
 */
public class PayPalPayment implements PaymentMethod {

    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getMethodName() {
        return "PayPal";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("[PayPal] Оплата " + String.format("%.2f", amount)
                + " через аккаунт " + email);
        return true;
    }
}
