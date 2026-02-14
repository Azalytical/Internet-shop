package shop.strategy;

/**
 * Паттерн Strategy — интерфейс стратегии расчёта скидки.
 * OCP: новые стратегии добавляются без изменения существующего кода.
 */
public interface DiscountStrategy {

    double applyDiscount(double originalPrice);

    String getDescription();
}
