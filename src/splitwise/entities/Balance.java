package splitwise.entities;

public class Balance {
    private final String groupId;
    private final String user1Id;
    private final String user2Id;
    private double amount; // Positive means User1 owes User2? Or vice versa. Let's define: User1 owes User2.

    public Balance(String groupId, String user1Id, String user2Id) {
        this.groupId = groupId;
        // Ensure strictly user1 < user2 to avoid duplicates (A-B vs B-A)
        if (user1Id.compareTo(user2Id) < 0) {
            this.user1Id = user1Id;
            this.user2Id = user2Id;
        } else {
            this.user1Id = user2Id;
            this.user2Id = user1Id;
        }
        this.amount = 0.0;
    }

    public void addAmount(double value) {
        this.amount += value;
    }

    public double getAmount() { return amount; }
    public String getUser1Id() { return user1Id; }
    public String getUser2Id() { return user2Id; }
}
