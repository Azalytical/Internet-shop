package shop.strategy;

/**
 * Стратегия без скидки.
 */
public class NoDiscountStrategy implements DiscountStrategy {

    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice;
    }

    @Override
    public String getDescription() {
        return "Без скидки";
    }
}
