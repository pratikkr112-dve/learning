package hitCounter.models;

import java.util.concurrent.atomic.LongAdder;

public class CounterShard {

    private final LongAdder hitCount = new LongAdder();

    public void increment() { hitCount.increment(); }

    public long getCount() { return hitCount.sum(); }
}
