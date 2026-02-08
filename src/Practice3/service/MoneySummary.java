package Practice3.service;

public class MoneySummary {
    private final double subtotal;
    private final double discount;
    private final double total;

    public MoneySummary(double subtotal, double discount, double total) {
        this.subtotal = subtotal;
        this.discount = discount;
        this.total = total;
    }

    public double getSubtotal() { return subtotal; }
    public double getDiscount() { return discount; }
    public double getTotal() { return total; }
}
