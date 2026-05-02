
## Benchmarks

Official JMH benchmark results for **EUID v0.2.0** are available in [BENCHMARKS.md](BENCHMARKS.md).

These benchmarks were executed from the **`euid-benchmarks`** project against **`euid-core:0.2.0`**.

Highlights:

- Raw generation:
  - `ConcurrentEuidGenerator`: ~262.8M ops/s
  - `FastEuidGenerator`: ~254.8M ops/s
  - tested UUID v7 library: ~68.4M ops/s

- Multi-thread:
  - `FastEuidGenerator` (per thread): ~850.7M ops/s
  - `ConcurrentEuidGenerator` (per thread): ~848.2M ops/s
  - `ConcurrentEuidGenerator` (shared): ~826.3M ops/s
  - tested UUID v7 library: ~39.6M ops/s

- Generate + `toString()`:
  - `FastEuidGenerator`: ~68.5M ops/s
  - `ConcurrentEuidGenerator`: ~59.8M ops/s
  - tested UUID v7 library: ~40.2M ops/s

- Base58:
  - encode: ~1.4M to ~1.5M ops/s
  - decode: ~2.07M ops/s


To reduce cross-benchmark interference, benchmark groups were run in focused JMH sessions.

Benchmark results depend on hardware, JVM, operating system, thread count, power/thermal conditions, and benchmark configuration.

Benchmarks can be executed from the packaged JMH jar, for example:


    java -jar target/benchmarks.jar StringAndBase58Benchmark


# Run all benchmarks:
    java -jar target/benchmarks.jar

# Run a focused benchmark group:
    java -jar target/benchmarks.jar StringAndBase58Benchmark
    java -jar target/benchmarks.jar EuidBenchmark
    java -jar target/benchmarks.jar EuidMultiThreadBenchmark

The euid-benchmarks project also includes dedicated runner classes for users who want to execute benchmark groups individually from an IDE.


Benchmark results depend on hardware, JVM, operating system, thread count, and benchmark configuration.