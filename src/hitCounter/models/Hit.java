package hitCounter.models;

public class Hit {
    private final long timestamp;
    public Hit() { this.timestamp = System.currentTimeMillis(); }
    public long getTimestamp() { return timestamp; }
}
