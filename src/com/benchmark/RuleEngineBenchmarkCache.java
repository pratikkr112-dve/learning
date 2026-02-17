package com.benchmark;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.annotations.Benchmark;

import java.util.concurrent.TimeUnit;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.Throughput) // Ops/sec (Higher is better)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Fork(1)
public class RuleEngineBenchmarkCache {

    private int userScore = 50;

    // MICRO-RULE: Fits easily in L1 Cache. CPU runs at max speed.
    @org.openjdk.jmh.annotations.Benchmark
    public int simpleVelocityCheck() {
        int risk = 0;
        for (int i = 0; i < 100; i++) {
            risk += (userScore * 2); // Simple math
        }
        return risk;
    }

    // BLOATED "GOD" RULE: This simulates a poorly written rule engine
    // where too much logic is crammed into one method.
    // The compiled code is HUGE. It creates "Instruction Cache Misses".
    @Benchmark
    public int bloatedFraudRuleChain() {
        int risk = 0;
        for (int i = 0; i < 100; i++) {
            // Simulating complex logic via Math to fill up instruction space
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
            risk += (userScore * 2); risk ^= i; risk -= (userScore / 3);
        }
        return risk;
    }
}
