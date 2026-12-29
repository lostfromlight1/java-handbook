# Module 24 — Concurrency and Multithreading

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M12, M16–M17; M19 VT preview; M29–M31 recommended first.  
**Planned chapters:** 12  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-concurrency-versus-parallelism.md` | Concurrency versus Parallelism | Technical | Levels 2–3 | Overlap vs simultaneous; why threads exist | — | Not started |
| 02 | `02-threads-and-runnables.md` | Threads and Runnables | Deep-dive | Levels 3–4 | `Thread`/`Runnable`; start/join | Virtual threads (ch 12) | Not started |
| 03 | `03-thread-lifecycle-and-interruption.md` | Thread Lifecycle and Interruption | Technical | Levels 2–3 | States; interrupt; don’t swallow | — | Not started |
| 04 | `04-race-conditions.md` | Race Conditions | Deep-dive | Levels 3–4 | Shared mutable state; check-then-act | Happens-before (M25) | Not started |
| 05 | `05-synchronized.md` | Synchronized | Deep-dive | Levels 3–4 | Intrinsic locks; monitor; reentrancy | JMM of monitors (M25) | Not started |
| 06 | `06-volatile-wait-notify.md` | Volatile Wait Notify | Deep-dive | Levels 3–4 | `volatile` visibility intro; `wait`/`notify` | Full JMM (M25) | Not started |
| 07 | `07-atomics.md` | Atomics | Deep-dive | Levels 3–4 | `AtomicInteger`; CAS idea | VarHandles (M50) | Not started |
| 08 | `08-locks-and-conditions.md` | Locks and Conditions | Technical | Levels 2–3 | `ReentrantLock`; `Condition` | — | Not started |
| 09 | `09-executors-and-thread-pools.md` | Executors and Thread Pools | Technical | Levels 2–3 | Pools; shutdown; rejection | Virtual-thread executor (ch 12) | Not started |
| 10 | `10-futures-and-completablefuture.md` | Futures and Completablefuture | Technical | Levels 2–3 | `Future`; `CompletableFuture` pipelines | — | Not started |
| 11 | `11-concurrent-collections.md` | Concurrent Collections | Technical | Levels 2–3 | `ConcurrentHashMap`; blocking queues; per-method atomicity | — | Not started |
| 12 | `12-virtual-threads.md` | Virtual Threads | Deep-dive | Levels 3–4 | Java 21 virtual threads; pinning caveats; structured concurrency as **preview on 21** | Later JDK structured concurrency (M19) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [24-concurrency-and-multithreading-assessment.md](../assessments/module-assessments/24-concurrency-and-multithreading-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [25-java-memory-model](../25-java-memory-model/README.md)
