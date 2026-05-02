package io.github.louisfranckmoussima.euid.benchmarks;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

public class StringAndBase58BenchmarkRunner {

    public static void main(String[] args) throws Exception {
        Options options = new OptionsBuilder()
                .include(StringAndBase58Benchmark.class.getSimpleName())
                .detectJvmArgs()
                .build();

        new Runner(options).run();
    }
}
