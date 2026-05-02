package io.github.louisfranckmoussima.euid.benchmarks;

import com.github.f4b6a3.uuid.UuidCreator;
import io.github.louisfranckmoussima.euid.core.EuidGenerator;
import io.github.louisfranckmoussima.euid.core.EuidGenerators;
import org.openjdk.jmh.annotations.*;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@Warmup(iterations = 3, time = 2)
@Fork(3)
@Threads(8)
public class EuidMultiThreadBenchmark {

    /**
     * Shared across all benchmark threads.
     * This is the intended use case for ConcurrentEuidGenerator.
     */
    @State(Scope.Benchmark)
    public static class SharedConcurrentState {
        EuidGenerator generator = EuidGenerators.concurrent(1, 1, 1);
    }

    /**
     * One generator per benchmark thread.
     * This is the intended use case for FastEuidGenerator.
     */
    @State(Scope.Thread)
    public static class FastPerThreadState {
        private static final java.util.concurrent.atomic.AtomicInteger NODE_COUNTER =
                new java.util.concurrent.atomic.AtomicInteger(0);

        EuidGenerator generator;

        @Setup(Level.Trial)
        public void setup() {
            int node = NODE_COUNTER.getAndIncrement() % 16384;
            generator = EuidGenerators.fast(1, 1, node);
        }
    }

    /**
     * One generator per benchmark thread for concurrent generator too,
     * useful as an additional comparison.
     */
    @State(Scope.Thread)
    public static class ConcurrentPerThreadState {
        private static final java.util.concurrent.atomic.AtomicInteger NODE_COUNTER =
                new java.util.concurrent.atomic.AtomicInteger(1000);

        EuidGenerator generator;

        @Setup(Level.Trial)
        public void setup() {
            int node = NODE_COUNTER.getAndIncrement() % 16384;
            generator = EuidGenerators.concurrent(1, 1, node);
        }
    }

    @Benchmark
    public UUID concurrent_shared_multi_thread(SharedConcurrentState state) {
        return state.generator.generate();
    }

    @Benchmark
    public UUID fast_per_thread_multi_thread(FastPerThreadState state) {
        return state.generator.generate();
    }

    @Benchmark
    public UUID concurrent_per_thread_multi_thread(ConcurrentPerThreadState state) {
        return state.generator.generate();
    }

    @Benchmark
    public UUID uuid_v7_multi_thread() {
        return UuidCreator.getTimeOrdered();
    }
}
