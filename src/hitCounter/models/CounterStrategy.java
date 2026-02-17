package hitCounter.models;

public interface CounterStrategy {
    void recordHit(long timestamp);
    long getCount();
}
