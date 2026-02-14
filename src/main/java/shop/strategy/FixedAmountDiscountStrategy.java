package shop.strategy;

/**
 * Стратегия фиксированной скидки.
 */
public class FixedAmountDiscountStrategy implements DiscountStrategy {

    private final double amount;

    public FixedAmountDiscountStrategy(double amount) {
        this.amount = amount;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        double result = originalPrice - amount;
        return Math.max(result, 0);
    }

    @Override
    public String getDescription() {
        return "Скидка " + String.format("%.2f", amount) + " руб.";
    }
}
