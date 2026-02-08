package Practice3.delivery;

import Practice3.model.Order;

public class PostDelivery implements IDelivery {
    private final String postAddress;

    public PostDelivery(String postAddress) {
        this.postAddress = postAddress;
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("[Delivery: Post] To post address: " + postAddress);
    }

    @Override
    public String name() {
        return "Post Delivery";
    }
}
