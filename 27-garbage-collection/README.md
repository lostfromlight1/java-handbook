# Module 27 — Garbage Collection

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M25–M26. HotSpot collectors labeled.  
**Planned chapters:** 7  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-allocation-and-object-lifetime.md` | Allocation and Object Lifetime | Deep-dive | Levels 3–4 | Allocation; why GC exists | — | Not started |
| 02 | `02-reachability-and-gc-roots.md` | Reachability and GC Roots | Deep-dive | Levels 3–4 | Roots; live vs garbage | — | Not started |
| 03 | `03-generational-hypothesis.md` | Generational Hypothesis | Deep-dive | Levels 3–4 | Young/old; promotion | — | Not started |
| 04 | `04-g1.md` | G1 | Deep-dive | Levels 3–4 | G1 regions, pauses, typical default | Invented timings | Not started |
| 05 | `05-low-pause-collectors.md` | Low Pause Collectors | Deep-dive | Levels 3–4 | ZGC / Shenandoah orientation | Vendor-specific tuning | Not started |
| 06 | `06-gc-logs-and-tuning.md` | GC Logs and Tuning | Deep-dive | Levels 3–4 | Read logs; heap sizing mindset | Container limits (M48) | Not started |
| 07 | `07-memory-leaks-and-cleaners.md` | Memory Leaks and Cleaners | Deep-dive | Levels 3–4 | Leak patterns; `Cleaner` vs finalizers | Caching leaks (M46) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [27-garbage-collection-assessment.md](../assessments/module-assessments/27-garbage-collection-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [28-jit-and-performance](../28-jit-and-performance/README.md)
