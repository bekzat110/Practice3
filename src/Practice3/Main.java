package Practice3;

import Practice3.delivery.CourierDelivery;
import Practice3.delivery.IDelivery;
import Practice3.discount.BulkQuantityDiscountRule;
import Practice3.discount.DiscountCalculator;
import Practice3.discount.IDiscountRule;
import Practice3.discount.PercentDiscountRule;
import Practice3.model.Order;
import Practice3.model.OrderItem;
import Practice3.notification.EmailNotification;
import Practice3.notification.INotification;
import Practice3.notification.SmsNotification;
import Practice3.payment.CreditCardPayment;
import Practice3.payment.IPayment;
import Practice3.service.MoneySummary;
import Practice3.service.OrderService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Discount rules (OCP)
        List<IDiscountRule> rules = List.of(
                new PercentDiscountRule(0.10),        // 10% discount
                new BulkQuantityDiscountRule(5, 0.05) // if total qty >= 5 -> +5%
        );
        DiscountCalculator discountCalculator = new DiscountCalculator(rules);

        // Notifications (DIP)
        List<INotification> notifications = List.of(
                new EmailNotification(),
                new SmsNotification()
        );

        // Service (DIP)
        OrderService orderService = new OrderService(discountCalculator, notifications);

        // Create order
        Order order = new Order("Aida", "aida@mail.com", "+77001234567");
        order.addItem(new OrderItem("Book", 2, 5000));
        order.addItem(new OrderItem("Pen", 3, 300));

        // Choose payment & delivery (OCP/LSP)
        IPayment payment = new CreditCardPayment("VISA **** 1234");
        IDelivery delivery = new CourierDelivery("Almaty, Abay 10");

        // Calculate
        MoneySummary summary = orderService.calculateTotal(order);
        System.out.println("Subtotal: " + summary.getSubtotal());
        System.out.println("Discount: " + summary.getDiscount());
        System.out.println("Total: " + summary.getTotal());

        // Checkout: pay + deliver + notifications
        orderService.checkout(order, payment, delivery);
    }
}
