package logger;

import java.util.HashMap;
import java.util.Map;

public class LogEvent {

    private final String log;
    private final LogLevel level;
    private final long timestamp;
    private final Map<String, String> metadata;

    private LogEvent(Builder builder) {
        this.log = builder.log;
        this.level = builder.level;
        this.timestamp = builder.timestamp;
        this.metadata = builder.metadata != null ? builder.metadata : new HashMap<>();
    }

    //If you forget the static keyword, you create a logical paradox called the Chicken and Egg Problem.
    //The Problem (Non-Static Inner Class)
    //In Java, if you declare a class inside another class without the static keyword, it is called an Inner Class.
    //he Java Compiler silently adds a hidden field to the Inner Class called this$0. This field points back to the Outer Class instance that created it.
    //In Java, a non-static inner class is physically attached to an instance of the outer class. You cannot create the inner class without first creating the outer class.
    public static Builder builder() {
        return new Builder();
    }

    public String getLog() { return log; }
    public LogLevel getLevel() { return level; }
    public long getTimestamp() { return timestamp; }
    public Map<String, String> getMetadata() { return metadata; }

    @Override
    public String toString() {
        return String.format("[%s] %s (Time: %d) Meta: %s", level, log, timestamp, metadata);
    }

    public static class Builder {
        private String log;
        private LogLevel level;
        private long timestamp;
        private Map<String, String> metadata = new HashMap<>(); // Default empty map

        public Builder() {
            this.timestamp = System.currentTimeMillis();
        }


        public Builder log(String log) {
            this.log = log;
            return this;
        }

        public Builder level(LogLevel level) {
            this.level = level;
            return this;
        }

        public Builder timestamp(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder metadata(Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        public Builder addMeta(String key, String value) {
            this.metadata.put(key, value);
            return this;
        }

        public LogEvent build() {
            if (this.log == null) {
                throw new IllegalStateException("Log message cannot be null");
            }
            if (this.level == null) {
                this.level = LogLevel.INFO; // Default to INFO
            }
            return new LogEvent(this);
        }
    }
}