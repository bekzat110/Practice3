package Hometask3;

public class SRP {

    // Order отвечает ТОЛЬКО за хранение данных
    static class Order {
        private final String productName;
        private final int quantity;
        private final double price;

        public Order(String productName, int quantity, double price) {
            this.productName = productName;
            this.quantity = quantity;
            this.price = price;
        }

        public String getProductName() { return productName; }
        public int getQuantity() { return quantity; }
        public double getPrice() { return price; }
    }

    // Отдельно: расчет стоимости
    static class OrderPriceCalculator {
        public double calculateTotal(Order order) {
            return order.getQuantity() * order.getPrice() * 0.9; // скидка 10%
        }
    }

    // Отдельно: обработка платежа
    static class PaymentProcessor {
        public void process(double amount, String paymentDetails) {
            System.out.println("Payment processed using: " + paymentDetails + ", amount: " + amount);
        }
    }

    // Отдельно: отправка уведомления
    static class EmailService {
        public void sendConfirmation(String email, String message) {
            System.out.println("Confirmation email sent to: " + email + " | " + message);
        }
    }

    public static void main(String[] args) {
        Order order = new Order("Book", 2, 5000);

        OrderPriceCalculator calculator = new OrderPriceCalculator();
        double total = calculator.calculateTotal(order);

        PaymentProcessor payment = new PaymentProcessor();
        payment.process(total, "VISA **** 1234");

        EmailService email = new EmailService();
        email.sendConfirmation("user@mail.com", "Your order total: " + total);
    }
}
