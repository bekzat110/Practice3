package Practice3.discount;

import Practice3.model.Order;

public class PercentDiscountRule implements IDiscountRule {
    private final double percent; // 0.10 = 10%

    public PercentDiscountRule(double percent) {
        if (percent < 0 || percent > 1) throw new IllegalArgumentException("percent must be 0..1");
        this.percent = percent;
    }

    @Override
    public double calculate(Order order, double subtotal) {
        return subtotal * percent;
    }

    @Override
    public String name() {
        return "PercentDiscount " + (percent * 100) + "%";
    }
}
