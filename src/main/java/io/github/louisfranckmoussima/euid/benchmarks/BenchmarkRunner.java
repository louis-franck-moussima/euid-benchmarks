package io.github.louisfranckmoussima.euid.benchmarks;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

public class BenchmarkRunner {
    public static void main(String[] args) throws Exception {
        Options options = new OptionsBuilder()
                .include(EuidBenchmark.class.getSimpleName())
                .include(EuidMultiThreadBenchmark.class.getSimpleName())
                .include(StringAndBase58Benchmark.class.getSimpleName())
                .detectJvmArgs()
                .build();

        new Runner(options).run();
    }
}
