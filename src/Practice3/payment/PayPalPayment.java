package Practice3.payment;

public class PayPalPayment implements IPayment {
    private final String accountId;

    public PayPalPayment(String accountId) {
        this.accountId = accountId;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("[Payment: PayPal] " + accountId + " paid: " + amount);
    }

    @Override
    public String name() {
        return "PayPal";
    }
}
