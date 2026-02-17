package com.benchmark;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.annotations.Benchmark;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.stream.LongStream;
import java.util.ArrayList;
import java.util.List;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS) // Precise timing
@Fork(1)
public class UpiFilterBenchmark {

    private long[] upiAmountsPrimitive;
    private List<Long> upiAmountsBoxed;
    private static final int BATCH_SIZE = 5_000;

    @Setup
    public void setup() {
        upiAmountsPrimitive = new long[BATCH_SIZE];
        upiAmountsBoxed = new ArrayList<>(BATCH_SIZE);
        Random r = new Random();
        for(int i=0; i<BATCH_SIZE; i++) {
            long val = r.nextLong(100_000); // Amounts up to 1 lakh
            upiAmountsPrimitive[i] = val;
            upiAmountsBoxed.add(val);
        }
    }

    // FASTEST: JIT can turn this into SIMD (Vector) instructions.
    @org.openjdk.jmh.annotations.Benchmark
    public long standardLoopFilter() {
        long count = 0;
        for (int i = 0; i < BATCH_SIZE; i++) {
            if (upiAmountsPrimitive[i] > 50_000) {
                count++;
            }
        }
        return count;
    }

    // SLOW: Overhead of Pipeline creation + Spliterator
    @org.openjdk.jmh.annotations.Benchmark
    public long streamPrimitiveFilter() {
        return LongStream.of(upiAmountsPrimitive)
                .filter(amount -> amount > 50_000)
                .count();
    }

    // DISASTER: "Boxed" Integers (Objects) + Stream Overhead.
    // This destroys CPU Cache Locality.
    @Benchmark
    public long streamBoxedFilter() {
        return upiAmountsBoxed.stream()
                .filter(amount -> amount > 50_000)
                .count();
    }
}
