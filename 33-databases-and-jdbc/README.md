# Module 33 — Databases and JDBC

**Status:** Not started  
**Rebuild:** 2026-12-28 curriculum map. Planned chapters are not written yet.  
**Chapter files:** listed below as `NN-short-topic.md`. Do not create empty stubs; write one chapter at a time in phase 3.

**Prerequisites:** M12, M14, M29. SQL here is **enough to query**. Design SQL is M34.  
**Planned chapters:** 8  
**Profiles / depth:** Conceptual = Levels 1–2; Technical = Levels 2–3; Deep-dive = Levels 3–4.  

Old chapter files from the pre-rebuild curriculum may still exist in this folder. They are historical. They are not the new standard and are not listed as current chapters.

| # | Planned file | Title | Profile | Depth | Teach now | Defer | Status |
|---|--------------|-------|---------|-------|-----------|-------|--------|
| 01 | `01-relational-model-for-java.md` | Relational Model for Java | Technical | Levels 2–3 | Tables, rows, keys; why JDBC exists | Full SQL (M34) | Not started |
| 02 | `02-jdbc-architecture.md` | JDBC Architecture | Technical | Levels 2–3 | Driver, `Connection`, `DataSource` | — | Not started |
| 03 | `03-statements.md` | Statements | Technical | Levels 2–3 | `Statement`; why it is unsafe for input | — | Not started |
| 04 | `04-prepared-statements.md` | Prepared Statements | Technical | Levels 2–3 | Parameters; SQL injection defense | Security module (M43) | Not started |
| 05 | `05-resultset-mapping.md` | ResultSet mapping | Technical | Levels 2–3 | Read rows; null SQL values | JPA mapping (M35) | Not started |
| 06 | `06-jdbc-transactions.md` | JDBC Transactions | Technical | Levels 2–3 | Commit/rollback; auto-commit | Isolation depth (M34) | Not started |
| 07 | `07-connection-pooling.md` | Connection Pooling | Technical | Levels 2–3 | Why pools; lifecycle | Spring pool config (M37) | Not started |
| 08 | `08-jdbc-pitfalls.md` | JDBC Pitfalls | Technical | Levels 2–3 | Leaks, mapping bugs, injection | ORM N+1 (M35) | Not started |

**Assessment:** write after all planned chapters in this module are `Completed`: [33-databases-and-jdbc-assessment.md](../assessments/module-assessments/33-databases-and-jdbc-assessment.md)

The existing assessment file, if present, is pre-rebuild history until the module is rewritten.

**Next module in study order:** [34-sql-and-data-access](../34-sql-and-data-access/README.md)
