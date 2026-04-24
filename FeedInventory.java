public class FeedInventory {
    private String feedId;
    private String feedType;
    private double quantity;
    private double unitPrice;
    private String expiryDate;

    public FeedInventory(String feedId, String feedType, double quantity, double unitPrice, String expiryDate) {
        this.feedId = feedId;
        this.feedType = feedType;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.expiryDate = expiryDate;
    }

    public void addStock(double amount) {
        quantity += amount;
        System.out.println("Added " + amount + " kg of " + feedType);
    }

    public void removeStock(double amount) {
        if (quantity >= amount) {
            quantity -= amount;
            System.out.println("Removed " + amount + " kg of " + feedType);
        } else {
            System.out.println("Not enough stock!");
        }
    }

    public double getTotalValue() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-18s | %-7.1f | %-5.1f | %-10s | %.1f",
                feedId, feedType, quantity, unitPrice, expiryDate, getTotalValue()
        );
    }
}