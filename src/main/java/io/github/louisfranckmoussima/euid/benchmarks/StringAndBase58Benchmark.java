package io.github.louisfranckmoussima.euid.benchmarks;

import com.github.f4b6a3.uuid.UuidCreator;
import io.github.louisfranckmoussima.euid.core.EuidBase58Codec;
import io.github.louisfranckmoussima.euid.core.EuidGenerator;
import io.github.louisfranckmoussima.euid.core.EuidGenerators;
import org.openjdk.jmh.annotations.*;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@Warmup(iterations = 3, time = 2)
@Measurement(iterations = 5, time = 2)
@Fork(2)
public class StringAndBase58Benchmark {

    @State(Scope.Thread)
    public static class FastState {
        EuidGenerator generator = EuidGenerators.fast(1, 1, 1);
    }

    @State(Scope.Thread)
    public static class ConcurrentState {
        EuidGenerator generator = EuidGenerators.concurrent(1, 1, 1);
    }

    @State(Scope.Thread)
    public static class Base58State {
        EuidGenerator generator = EuidGenerators.fast(1, 1, 1);
        UUID uuid;
        String base58;

        @Setup(Level.Iteration)
        public void setup() {
            uuid = generator.generate();
            base58 = EuidBase58Codec.encode(uuid);
        }
    }

    @Benchmark
    public String fast_generate_and_toString(FastState state) {
        return state.generator.generate().toString();
    }

    @Benchmark
    public String concurrent_generate_and_toString(ConcurrentState state) {
        return state.generator.generate().toString();
    }

    @Benchmark
    public String uuid_v7_generate_and_toString() {
        return UuidCreator.getTimeOrdered().toString();
    }

    @Benchmark
    public String base58_encode_fast(FastState state) {
        UUID id = state.generator.generate();
        return EuidBase58Codec.encode(id);
    }

    @Benchmark
    public String base58_encode_concurrent(ConcurrentState state) {
        UUID id = state.generator.generate();
        return EuidBase58Codec.encode(id);
    }

    @Benchmark
    public UUID base58_decode(Base58State state) {
        return EuidBase58Codec.decode(state.base58);
    }
}
