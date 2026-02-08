package Practice3.discount;

import Practice3.model.Order;

import java.util.List;

public class DiscountCalculator {
    private final List<IDiscountRule> rules;

    public DiscountCalculator(List<IDiscountRule> rules) {
        this.rules = rules;
    }

    public double calculateDiscount(Order order, double subtotal) {
        double discount = 0;
        for (IDiscountRule r : rules) {
            discount += r.calculate(order, subtotal);
        }
        return Math.min(discount, subtotal);
    }
}
