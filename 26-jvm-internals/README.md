# Module 26 — JVM Internals

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M01, M25. Label JVMS vs HotSpot.  
**Planned chapters:** 8  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-jvm-architecture.md` | JVM architecture | Deep-dive | Levels 3–4 | Spec machine vs HotSpot | — | Not started |
| 02 | `02-compilation-to-bytecode.md` | Compilation to Bytecode | Deep-dive | Levels 3–4 | `javac` → class file | JIT (M28) | Not started |
| 03 | `03-class-loading.md` | Class Loading | Deep-dive | Levels 3–4 | Loaders; parent delegation | JPMS loaders (M29) | Not started |
| 04 | `04-linking-and-initialization.md` | Linking and Initialization | Deep-dive | Levels 3–4 | Verify, prepare, resolve, `<clinit>` | — | Not started |
| 05 | `05-bytecode-and-execution.md` | Bytecode and Execution | Deep-dive | Levels 3–4 | Stack machine; common opcodes | Agents (M50) | Not started |
| 06 | `06-runtime-data-areas.md` | Runtime Data Areas | Deep-dive | Levels 3–4 | Heap, stacks, metaspace, PC | GC (M27) | Not started |
| 07 | `07-native-methods-and-jni-overview.md` | Native methods and JNI overview | Deep-dive | Levels 3–4 | Native boundary; why FFM exists | FFM (M50) | Not started |
| 08 | `08-jvm-diagnostics-introduction.md` | JVM diagnostics introduction | Deep-dive | Levels 3–4 | `jcmd`, thread dumps intro | Full debugging (M31) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [26-jvm-internals-assessment.md](../assessments/module-assessments/26-jvm-internals-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [27-garbage-collection](../27-garbage-collection/README.md)
