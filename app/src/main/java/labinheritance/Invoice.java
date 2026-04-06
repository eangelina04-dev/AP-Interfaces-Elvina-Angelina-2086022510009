package labinheritance;

public class Invoice implements Payable {
    private String description;
    private int quantity;
    private double pricePerItem;

    public Invoice(String description, int qty, double price) {
        this.description = description;
        this.quantity = qty;
        this.pricePerItem = price;
    }

    @Override
    public double getPaymentAmount() {
        return quantity * pricePerItem;
    }
}