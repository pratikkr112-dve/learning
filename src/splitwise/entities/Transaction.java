package splitwise.entities;


public class Transaction {
    private final String fromUserId;
    private final String toUserId;
    private final double amount;

    public Transaction(String fromUserId, String toUserId, double amount) {
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "User " + fromUserId + " pays User " + toUserId + " $" + String.format("%.2f", amount);
    }
}