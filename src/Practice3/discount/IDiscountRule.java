package Practice3.discount;

import Practice3.model.Order;

public interface IDiscountRule {
    double calculate(Order order, double subtotal);
    String name();
}
