package Practice3.service;

import Practice3.delivery.IDelivery;
import Practice3.discount.DiscountCalculator;
import Practice3.model.Order;
import Practice3.model.OrderStatus;
import Practice3.notification.INotification;
import Practice3.payment.IPayment;

import java.util.List;

public class OrderService {
    private final DiscountCalculator discountCalculator;
    private final List<INotification> notifications;

    public OrderService(DiscountCalculator discountCalculator, List<INotification> notifications) {
        this.discountCalculator = discountCalculator;
        this.notifications = notifications;
    }

    public MoneySummary calculateTotal(Order order) {
        double subtotal = order.subtotal();
        double discount = discountCalculator.calculateDiscount(order, subtotal);
        double total = Math.max(0, subtotal - discount);
        return new MoneySummary(subtotal, discount, total);
    }

    public void checkout(Order order, IPayment payment, IDelivery delivery) {
        MoneySummary summary = calculateTotal(order);

        payment.processPayment(summary.getTotal());
        changeStatus(order, OrderStatus.PAID, "Оплата прошла успешно. Сумма: " + summary.getTotal());

        delivery.deliverOrder(order);
        changeStatus(order, OrderStatus.IN_DELIVERY, "Заказ передан в доставку: " + delivery.name());

        changeStatus(order, OrderStatus.DELIVERED, "Заказ доставлен. Спасибо за покупку! 🙂");
    }

    private void changeStatus(Order order, OrderStatus newStatus, String message) {
        order.setStatus(newStatus);
        for (INotification n : notifications) {
            n.sendNotification(order, message);
        }
    }
}
