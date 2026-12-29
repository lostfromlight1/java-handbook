# Module 25 — Java Memory Model

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M24; stack/heap preview from M04.  
**Planned chapters:** 7  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-stack-heap-and-references.md` | Stack Heap and References | Deep-dive | Levels 3–4 | Frames vs heap objects; reachability preview | GC (M27) | Not started |
| 02 | `02-data-races-and-the-jmm.md` | Data Races and the JMM | Deep-dive | Levels 3–4 | What the JMM promises | HotSpot-only folklore | Not started |
| 03 | `03-happens-before.md` | Happens Before | Deep-dive | Levels 3–4 | HB rules that programmers actually use | Formal spec reading | Not started |
| 04 | `04-visibility-and-reordering.md` | Visibility and Reordering | Deep-dive | Levels 3–4 | Why unsynchronized reads go stale | JIT reordering details (M28) | Not started |
| 05 | `05-volatile-and-synchronized-in-the-jmm.md` | Volatile and Synchronized in the JMM | Deep-dive | Levels 3–4 | How locks/volatile create HB | — | Not started |
| 06 | `06-safe-publication.md` | Safe Publication | Deep-dive | Levels 3–4 | Publishing objects; unsafe publication | — | Not started |
| 07 | `07-final-fields-and-initialization-safety.md` | Final Fields and Initialization Safety | Deep-dive | Levels 3–4 | Final field semantics | Class init (M26) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [25-java-memory-model-assessment.md](../assessments/module-assessments/25-java-memory-model-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [26-jvm-internals](../26-jvm-internals/README.md)
