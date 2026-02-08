package Practice3.payment;

public class BankTransferPayment implements IPayment {
    private final String iban;

    public BankTransferPayment(String iban) {
        this.iban = iban;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("[Payment: BankTransfer] IBAN " + iban + " transfer: " + amount);
    }

    @Override
    public String name() {
        return "Bank Transfer";
    }
}
