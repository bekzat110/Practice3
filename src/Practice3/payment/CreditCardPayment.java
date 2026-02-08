package Practice3.payment;

public class CreditCardPayment implements IPayment {
    private final String cardMasked;

    public CreditCardPayment(String cardMasked) {
        this.cardMasked = cardMasked;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("[Payment: CreditCard] " + cardMasked + " paid: " + amount);
    }

    @Override
    public String name() {
        return "Credit Card";
    }
}
