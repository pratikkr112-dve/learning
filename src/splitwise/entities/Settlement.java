package splitwise.entities;

import java.time.LocalDateTime;

public class Settlement {
    private final String id;
    private final String groupId;
    private final String payerId;
    private final String payeeId;
    private final double amount;
    private final LocalDateTime timestamp;

    public Settlement(String id, String groupId, String payerId, String payeeId, double amount) {
        this.id = id;
        this.groupId = groupId;
        this.payerId = payerId;
        this.payeeId = payeeId;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public String getId() { return id; }
    // getters...
}