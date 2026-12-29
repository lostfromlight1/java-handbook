# Module 12 — Collections Framework

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M03, M06 ch 10, M11. Generics: usable `List<String>` now; full M13.  
**Planned chapters:** 14  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-why-collections.md` | Why collections | Technical | Levels 2–3 | Why not only arrays; interfaces vs implementations | — | Not started |
| 02 | `02-collection-hierarchy-and-contracts.md` | Collection Hierarchy and Contracts | Technical | Levels 2–3 | `Iterable`/`Collection`/`List`/`Set`/`Queue`/`Map` | Concurrent maps (M24) | Not started |
| 03 | `03-iterators-and-iterable.md` | Iterators and Iterable | Technical | Levels 2–3 | Iterator; fail-fast; remove during iteration | Streams (M17) | Not started |
| 04 | `04-arraylist-and-list-operations.md` | ArrayList and list operations | Technical | Levels 2–3 | `ArrayList` growth; indexed access | Internals depth in ch 14 | Not started |
| 05 | `05-linkedlist-and-list-choice.md` | LinkedList and list choice | Technical | Levels 2–3 | `LinkedList` costs; rarely the default | — | Not started |
| 06 | `06-hashset-and-set-contracts.md` | HashSet and set contracts | Technical | Levels 2–3 | Uniqueness; `equals`/`hashCode` | Hashing internals (ch 09) | Not started |
| 07 | `07-linkedhashset-treeset-and-ordering.md` | LinkedHashSet, TreeSet, and ordering | Technical | Levels 2–3 | Insertion vs sorted order; `Comparable` intro | Comparator generics (M13) | Not started |
| 08 | `08-queues-and-deques.md` | Queues and Deques | Technical | Levels 2–3 | `Queue`/`Deque`; `ArrayDeque` | Concurrent queues (M24) | Not started |
| 09 | `09-hashmap-and-hashing.md` | HashMap and hashing | Deep-dive | Levels 3–4 | Buckets, collisions, load factor; tree bins at high level | ConcurrentHashMap (M24) | Not started |
| 10 | `10-linkedhashmap-treemap-and-enummap.md` | LinkedHashMap, TreeMap, and EnumMap | Technical | Levels 2–3 | Ordered and enum maps | Enums full (M15) | Not started |
| 11 | `11-sequenced-collections.md` | Sequenced Collections | Technical | Levels 2–3 | Java 21 sequenced lists/sets/maps | — | Not started |
| 12 | `12-unmodifiable-and-immutable-collections.md` | Unmodifiable and Immutable Collections | Technical | Levels 2–3 | `List.of`; unmodifiable vs immutable | — | Not started |
| 13 | `13-collections-utilities-and-sorting.md` | Collections Utilities and Sorting | Technical | Levels 2–3 | `Collections`; `sort`; checked wrappers | Streams (M17) | Not started |
| 14 | `14-choosing-collections.md` | Choosing Collections | Technical | Levels 2–3 | Decision table; fail-fast; null policies | Concurrent choice (M24) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [12-collections-framework-assessment.md](../assessments/module-assessments/12-collections-framework-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [13-generics](../13-generics/README.md)
