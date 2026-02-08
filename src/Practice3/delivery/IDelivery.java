package Practice3.delivery;

import Practice3.model.Order;

public interface IDelivery {
    void deliverOrder(Order order);
    String name();
}
