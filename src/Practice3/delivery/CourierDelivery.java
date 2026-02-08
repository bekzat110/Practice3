package Practice3.delivery;

import Practice3.model.Order;

public class CourierDelivery implements IDelivery {
    private final String address;

    public CourierDelivery(String address) {
        this.address = address;
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("[Delivery: Courier] To address: " + address +
                " | items: " + order.getItems().size());
    }

    @Override
    public String name() {
        return "Courier Delivery";
    }
}
