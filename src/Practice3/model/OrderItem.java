package Practice3.model;

public class OrderItem {
    private final String name;
    private final int quantity;
    private final double price;

    public OrderItem(String name, int quantity, double price) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        if (price < 0) throw new IllegalArgumentException("Price must be >= 0");
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public double totalPrice() {
        return quantity * price;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
}
