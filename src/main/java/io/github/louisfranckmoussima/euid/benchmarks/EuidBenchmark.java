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
@Measurement(iterations = 5, time = 2)
@Fork(3)
public class EuidBenchmark {

    @State(Scope.Thread)
    public static class FastState {
        EuidGenerator generator = EuidGenerators.fast(1, 1, 1);
    }

    @State(Scope.Benchmark)
    public static class ConcurrentState {
        EuidGenerator generator = EuidGenerators.concurrent(1, 1, 1);
    }

    @Benchmark
    public UUID fast_single_thread(FastState state) {
        return state.generator.generate();
    }

    @Benchmark
    public UUID concurrent_shared(ConcurrentState state) {
        return state.generator.generate();
    }

    @Benchmark
    public UUID uuid_v7() {
        return UuidCreator.getTimeOrdered();
    }
}