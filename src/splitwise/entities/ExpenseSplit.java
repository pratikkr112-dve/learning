package splitwise.entities;

public class ExpenseSplit {
    private final String expenseId;
    private final String userId;
    private final double amountOwed; // The exact amount this user is responsible for

    public ExpenseSplit(String expenseId, String userId, double amountOwed) {
        this.expenseId = expenseId;
        this.userId = userId;
        this.amountOwed = amountOwed;
    }
    public String getUserId() { return userId; }
    public double getAmountOwed() { return amountOwed; }
}
