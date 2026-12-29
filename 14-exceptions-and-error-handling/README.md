# Module 14 — Exceptions and Error Handling

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M04–M07, M10. M13 for generic `catch` limits.  
**Planned chapters:** 10  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-errors-exceptions-and-throwable.md` | Errors Exceptions and Throwable | Technical | Levels 2–3 | `Throwable` tree; `Error` vs `Exception` | JVM OOME (M27) | Not started |
| 02 | `02-checked-versus-unchecked.md` | Checked versus Unchecked | Technical | Levels 2–3 | Checked policy; when to use which | API design debates | Not started |
| 03 | `03-try-catch.md` | try / catch | Technical | Levels 2–3 | `try`/`catch`; multi-catch; catch order | — | Not started |
| 04 | `04-finally-and-cleanup.md` | finally and cleanup | Technical | Levels 2–3 | `finally`; return interactions | try-with-resources (ch 05) | Not started |
| 05 | `05-try-with-resources.md` | Try with Resources | Technical | Levels 2–3 | `AutoCloseable`; suppressed exceptions | I/O (M21) | Not started |
| 06 | `06-throw-and-throws.md` | throw and throws | Technical | Levels 2–3 | `throw` vs `throws`; rethrow | — | Not started |
| 07 | `07-custom-exceptions.md` | Custom Exceptions | Technical | Levels 2–3 | Domain exceptions; wrapping | — | Not started |
| 08 | `08-exception-translation-and-chaining.md` | Exception Translation and Chaining | Technical | Levels 2–3 | Cause chains; don’t swallow | JDBC/Spring (M33, M36) | Not started |
| 09 | `09-stack-traces-and-debugging-failures.md` | Stack Traces and Debugging Failures | Technical | Levels 2–3 | Read a stack trace | Debugger (M31) | Not started |
| 10 | `10-exception-design.md` | Exception Design | Technical | Levels 2–3 | Fail fast; don’t use exceptions for control flow | REST error models (M38) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [14-exceptions-and-error-handling-assessment.md](../assessments/module-assessments/14-exceptions-and-error-handling-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [15-enums-records-and-sealed-types](../15-enums-records-and-sealed-types/README.md)
