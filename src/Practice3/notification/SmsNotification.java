package Practice3.notification;

import Practice3.model.Order;

public class SmsNotification implements INotification {
    @Override
    public void sendNotification(Order order, String message) {
        System.out.println("[Notify: SMS] to " + order.getPhone() + " | " + message);
    }

    @Override
    public String channelName() {
        return "SMS";
    }
}
