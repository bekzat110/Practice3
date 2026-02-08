package Hometask3;

import java.util.Arrays;
import java.util.List;

public class DIP {

    // Абстракция
    interface NotificationSender {
        void send(String message);
    }

    // Реализации
    static class EmailSender implements NotificationSender {
        public void send(String message) { System.out.println("Email sent: " + message); }
    }

    static class SmsSender implements NotificationSender {
        public void send(String message) { System.out.println("SMS sent: " + message); }
    }

    static class MessengerSender implements NotificationSender {
        public void send(String message) { System.out.println("Messenger sent: " + message); }
    }

    // Высокоуровневый модуль зависит от абстракции
    static class NotificationService {
        private final List<NotificationSender> senders;

        public NotificationService(List<NotificationSender> senders) {
            this.senders = senders;
        }

        public void sendNotification(String message) {
            for (NotificationSender sender : senders) {
                sender.send(message);
            }
        }
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService(
                Arrays.asList(new EmailSender(), new SmsSender(), new MessengerSender())
        );

        service.sendNotification("Hello!");
    }
}
