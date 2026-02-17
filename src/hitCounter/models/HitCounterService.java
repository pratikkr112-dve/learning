package hitCounter.models;

import java.util.concurrent.*;
import hitCounter.models.CounterStrategy;
public class HitCounterService {

    private final CounterStrategy strategy;
    private final HitCounterDAO dao;

    public HitCounterService(hitCounter.models.HitCounterDAO dao, CounterStrategy strategy) {
        this.dao = dao;
        this.strategy = strategy;
    }

    public void logHit() {
        long now = System.currentTimeMillis();
        dao.recordHit();
        strategy.recordHit(now);
    }

    public long getHitsInWindow() {
        return strategy.getCount();
    }
}
