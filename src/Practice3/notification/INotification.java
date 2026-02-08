package Practice3.notification;

import Practice3.model.Order;

public interface INotification {
    void sendNotification(Order order, String message);
    String channelName();
}
