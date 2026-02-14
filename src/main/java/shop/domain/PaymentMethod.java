package shop.domain;

/**
 * Интерфейс способа оплаты.
 * Демонстрация OCP и ISP: новые способы оплаты добавляются
 * без изменения существующего кода.
 */
public interface PaymentMethod {

    String getMethodName();

    boolean pay(double amount);
}
