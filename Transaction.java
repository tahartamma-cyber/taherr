public class Transaction {
    private String transactionId;
    private String transactionType;
    private String description;
    private double amount;
    private String date;

    public Transaction(String transactionId, String transactionType, String description, double amount, String date) {
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public void recordTransaction() {
        System.out.println("Transaction recorded: " + transactionType +
                " | Amount: " + amount +
                " | Date: " + date);
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-8s | %-18s | %-6.1f | %-10s",
                transactionId, transactionType, description, amount, date
        );
    }
}