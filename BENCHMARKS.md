# Benchmarks

This document contains the official benchmark results for **EUID v0.2.0**.

## Scope

These benchmarks were run against:

- **Library:** `io.github.louis-franck-moussima:euid-core:0.2.0`
- **Benchmark project:** `euid-benchmarks`
- **JMH version:** 1.37
- **JDK:** 17.0.10
- **JVM:** OpenJDK 64-Bit Server VM

## Benchmark environment

Benchmarks were executed on the following machine:

- **CPU:** 12th Gen Intel Core i9-12900H @ 2.50 GHz
- **RAM:** 32 GB DDR5 (4800 MT/s)
- **OS:** Windows 11 Home, version 25H2
- **OS build:** 26200.8246
- **Architecture:** x64-based processor
- **Machine:** ASUS ROG Strix G533ZW / G533ZW

## Notes

These results are intended to compare:

- raw UUID generation
- multi-thread generation strategies
- generation followed by standard UUID string conversion
- Base58 encoding and decoding

Benchmark results depend on:

- hardware
- JVM
- operating system
- thread count
- warmup and measurement configuration
- machine background load
- power and thermal conditions

These numbers should be interpreted as benchmark results for this environment and configuration, not universal guarantees.

To reduce cross-benchmark interference, benchmark groups were run in focused sessions.

---

## Benchmark configuration

### Raw generation benchmarks
- JMH throughput mode
- 15 measurement counts reported

### Multi-thread benchmarks
- JMH throughput mode
- 15 measurement counts reported

### String and Base58 benchmarks
- JMH throughput mode
- 10 measurement counts reported

---

## Summary

## Raw generation throughput

| Benchmark | Score (ops/s) | Error |
|---|---:|---:|
| `ConcurrentEuidGenerator` | 262,806,048 | ± 6,539,950 |
| `FastEuidGenerator` | 254,774,786 | ± 6,862,246 |
| `UUID v7` (tested library) | 68,374,067 | ± 1,193,788 |

### Interpretation

In these raw generation benchmarks, both EUID strategies significantly outperformed the tested UUID v7 library implementation.

---

## Multi-thread throughput

| Benchmark | Score (ops/s) | Error |
|---|---:|---:|
| `FastEuidGenerator` (per thread) | 850,699,033 | ± 7,494,418 |
| `ConcurrentEuidGenerator` (per thread) | 848,166,430 | ± 7,210,004 |
| `ConcurrentEuidGenerator` (shared) | 826,321,592 | ± 30,459,015 |
| `UUID v7` (tested library) | 39,583,032 | ± 1,237,092 |

### Interpretation

The results show very strong multi-thread throughput for both EUID strategies.

- `FastEuidGenerator` performs best when one generator is used per thread
- `ConcurrentEuidGenerator` performs strongly both per-thread and in shared mode
- the tested UUID v7 implementation is significantly slower in these measured scenarios

---

## Generate + `toString()`

| Benchmark | Score (ops/s) | Error |
|---|---:|---:|
| `FastEuidGenerator` | 68,475,784 | ± 3,252,990 |
| `ConcurrentEuidGenerator` | 59,815,547 | ± 2,393,515 |
| `UUID v7` (tested library) | 40,249,541 | ± 1,948,354 |

### Interpretation

When generation is followed by standard UUID string conversion, EUID still outperforms the tested UUID v7 implementation, but the gap is smaller than in raw generation.

This suggests that in string-heavy workloads, `toString()` becomes an important part of total cost.

---

## Base58 throughput

| Benchmark | Score (ops/s) | Error |
|---|---:|---:|
| Base58 decode | 2,070,203 | ± 289,204 |
| Base58 encode (`FastEuidGenerator`) | 1,499,466 | ± 96,920 |
| Base58 encode (`ConcurrentEuidGenerator`) | 1,415,233 | ± 175,422 |

### Interpretation

Base58 encoding and decoding are much slower than raw generation and standard UUID string conversion.

This is expected and should be viewed as the tradeoff for:

- shorter external representation
- reduced ambiguity
- more compact identifier format

Despite the extra cost, Base58 throughput remains practical for many external-ID use cases.

---

## Raw results

### String & Base58

```text
    Benchmark                                                   Mode  Cnt         Score         Error  Units
    StringAndBase58Benchmark.base58_decode                     thrpt   10   2070202.509 ±  289204.409  ops/s
    StringAndBase58Benchmark.base58_encode_concurrent          thrpt   10   1415232.738 ±  175422.259  ops/s
    StringAndBase58Benchmark.base58_encode_fast                thrpt   10   1499465.769 ±   96919.786  ops/s
    StringAndBase58Benchmark.concurrent_generate_and_toString  thrpt   10  59815546.689 ± 2393515.452  ops/s
    StringAndBase58Benchmark.fast_generate_and_toString        thrpt   10  68475784.094 ± 3252990.086  ops/s
    StringAndBase58Benchmark.uuid_v7_generate_and_toString     thrpt   10  40249540.891 ± 1948353.950  ops/s
````

### Raw generation

    Benchmark                          Mode  Cnt          Score         Error  Units
    EuidBenchmark.concurrent_shared   thrpt   15  262806048.057 ± 6539949.690  ops/s
    EuidBenchmark.fast_single_thread  thrpt   15  254774786.151 ± 6862246.179  ops/s
    EuidBenchmark.uuid_v7             thrpt   15   68374067.263 ± 1193788.098  ops/s

### Multi-thread
    Benchmark                                                     Mode  Cnt          Score          Error  Units
    EuidMultiThreadBenchmark.concurrent_per_thread_multi_thread  thrpt   15  848166430.203 ±  7210003.531  ops/s
    EuidMultiThreadBenchmark.concurrent_shared_multi_thread      thrpt   15  826321592.374 ± 30459014.931  ops/s
    EuidMultiThreadBenchmark.fast_per_thread_multi_thread        thrpt   15  850699032.971 ±  7494417.746  ops/s
    EuidMultiThreadBenchmark.uuid_v7_multi_thread                thrpt   15   39583032.444 ±  1237092.144  ops/s

-----------------------------------------
---------------------------

# Practical recommendations

Choose FastEuidGenerator when:
 - one thread owns one generator
 - maximum throughput is important
 - you can use one generator per worker or thread

Choose FastEuidGenerator when:
 - one thread owns one generator
 - maximum throughput is important
 - you can use one generator per worker or thread

Choose Base58 when:
 - compact external representation is useful
 - readability and copy/paste friendliness matter more than raw encoding speed


------------------------------------------------
-------------------------------------------------------
# Versioning note
These benchmark results are associated with EUID v0.2.0.
Future versions may improve or change benchmark behavior.

------------------------------------------------------------------
----------------------------------------------------------------------------

-----------------------------------------------------------------------------------------
--------------------------------------------------------------------------
