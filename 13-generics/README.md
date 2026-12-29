# Module 13 — Generics

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M08, M10, M12.  
**Planned chapters:** 10  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-why-generics.md` | Why generics | Technical | Levels 2–3 | Type safety; raw `List` pain | — | Not started |
| 02 | `02-generic-classes-and-type-parameters.md` | Generic Classes and Type Parameters | Technical | Levels 2–3 | `class Box<T>`; type arguments | — | Not started |
| 03 | `03-generic-methods.md` | Generic Methods | Technical | Levels 2–3 | `<T>` methods; inference | — | Not started |
| 04 | `04-raw-types-and-unchecked-warnings.md` | Raw Types and Unchecked Warnings | Technical | Levels 2–3 | Raw types; heap pollution preview | Erasure (ch 07) | Not started |
| 05 | `05-bounded-type-parameters.md` | Bounded Type Parameters | Technical | Levels 2–3 | `extends` bounds; multiple bounds | — | Not started |
| 06 | `06-wildcards-and-pecs.md` | Wildcards and Pecs | Deep-dive | Levels 3–4 | `? extends` / `? super`; PECS | — | Not started |
| 07 | `07-type-erasure.md` | Type Erasure | Deep-dive | Levels 3–4 | Erasure; what remains at runtime | Reflection (M20, M50) | Not started |
| 08 | `08-generic-restrictions-and-heap-pollution.md` | Generic Restrictions and Heap Pollution | Technical | Levels 2–3 | No `new T[]`; primitive type args; pollution | — | Not started |
| 09 | `09-bridges-and-overriding.md` | Bridges and Overriding | Deep-dive | Levels 3–4 | Bridge methods; overriding generic methods | Bytecode (M26) | Not started |
| 10 | `10-generic-api-design.md` | Generic Api Design | Technical | Levels 2–3 | Designing generic APIs; `Comparator` | Streams (M17) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [13-generics-assessment.md](../assessments/module-assessments/13-generics-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [14-exceptions-and-error-handling](../14-exceptions-and-error-handling/README.md)
