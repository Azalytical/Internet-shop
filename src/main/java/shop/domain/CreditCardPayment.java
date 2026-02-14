package shop.domain;

/**
 * Оплата банковской картой.
 */
public class CreditCardPayment implements PaymentMethod {

    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public String getMethodName() {
        return "Credit Card";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("[CreditCard] Оплата " + String.format("%.2f", amount)
                + " картой ****" + cardNumber.substring(cardNumber.length() - 4));
        return true;
    }
}
