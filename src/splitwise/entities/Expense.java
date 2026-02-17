package splitwise.entities;

public class Expense {
    private final String id;
    private final String groupId;
    private final String paidByUserId;
    private final double totalAmount;
    private final String description;

    public Expense(String id, String groupId, String paidByUserId, double totalAmount, String description) {
        this.id = id;
        this.groupId = groupId;
        this.paidByUserId = paidByUserId;
        this.totalAmount = totalAmount;
        this.description = description;
    }
    // Getters
    public String getId() { return id; }
    public String getGroupId() { return groupId; }
    public String getPaidByUserId() { return paidByUserId; }
    public double getTotalAmount() { return totalAmount; }
}
