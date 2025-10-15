public class Transaction {
    private final String username;
    private final String type; // Deposit or Withdraw
    private final double amount;
    private final String timestamp;

    public Transaction(String username, String type, double amount) {
        this.username = username;
        this.type = type;
        this.amount = amount;
        this.timestamp = java.time.LocalDateTime.now().toString();
    }

    public String getUsername() {
        return username;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return timestamp + " | " + type + " | $" + amount;
    }
}
