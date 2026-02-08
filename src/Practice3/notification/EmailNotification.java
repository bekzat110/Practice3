package Practice3.notification;

import Practice3.model.Order;

public class EmailNotification implements INotification {
    @Override
    public void sendNotification(Order order, String message) {
        System.out.println("[Notify: Email] to " + order.getEmail() + " | " + message);
    }

    @Override
    public String channelName() {
        return "Email";
    }
}
