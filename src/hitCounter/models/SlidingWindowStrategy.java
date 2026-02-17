package hitCounter.models;

// File: hitCounter/models/SlidingWindowStrategy.java
public class SlidingWindowStrategy implements CounterStrategy {
    private final int windowSizeSeconds;
    private final long[] buckets;
    private final long[] times;

    public SlidingWindowStrategy(int windowSizeSeconds) {
        this.windowSizeSeconds = windowSizeSeconds;
        this.buckets = new long[windowSizeSeconds];
        this.times = new long[windowSizeSeconds];
    }

    @Override
    public synchronized void recordHit(long timestamp) {
        long now = timestamp / 1000;
        int index = (int) (now % windowSizeSeconds);

        if (times[index] != now) {
            times[index] = now;
            buckets[index] = 1;
        } else {
            buckets[index]++;
        }
    }

    @Override
    public long getCount() {
        long now = System.currentTimeMillis() / 1000;
        long total = 0;
        for (int i = 0; i < windowSizeSeconds; i++) {
            if (now - times[i] < windowSizeSeconds) {
                total += buckets[i];
            }
        }
        return total;
    }
}
