package Practice3.delivery;

import Practice3.model.Order;

public class PickUpPointDelivery implements IDelivery {
    private final String pickUpPoint;

    public PickUpPointDelivery(String pickUpPoint) {
        this.pickUpPoint = pickUpPoint;
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("[Delivery: PickUpPoint] Point: " + pickUpPoint);
    }

    @Override
    public String name() {
        return "PickUp Point Delivery";
    }
}
