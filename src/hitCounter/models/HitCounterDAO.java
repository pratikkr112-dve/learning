package hitCounter.models;

import hitCounter.models.CounterShard;
import java.util.concurrent.ThreadLocalRandom;

public class HitCounterDAO {
    private final int numShards;
    private final CounterShard[] shards;

    public HitCounterDAO(int numShards) {
        this.numShards = numShards;
        this.shards = new CounterShard[numShards];
        for (int i = 0; i < numShards; i++) {
            shards[i] = new CounterShard();
        }
    }

    public void recordHit() {
        // Randomly pick a shard to reduce contention
        int shardIndex = ThreadLocalRandom.current().nextInt(numShards);
        shards[shardIndex].increment();
    }

    public long getTotalHits() {
        long total = 0;
        for (CounterShard shard : shards) {
            total += shard.getCount();
        }
        return total;
    }
}
