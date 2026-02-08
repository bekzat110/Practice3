package Practice3.discount;

import Practice3.model.Order;
import Practice3.model.OrderItem;

public class BulkQuantityDiscountRule implements IDiscountRule {
    private final int threshold;
    private final double percent;

    public BulkQuantityDiscountRule(int threshold, double percent) {
        this.threshold = threshold;
        this.percent = percent;
    }

    @Override
    public double calculate(Order order, double subtotal) {
        int totalQty = 0;
        for (OrderItem i : order.getItems()) totalQty += i.getQuantity();
        if (totalQty >= threshold) return subtotal * percent;
        return 0;
    }

    @Override
    public String name() {
        return "BulkQuantityDiscount threshold=" + threshold;
    }
}
