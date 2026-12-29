# Learning Roadmap

**Primary Java version:** 21 LTS  
**Audiences:** Track A (complete beginner) and Track B (revision and mastery)  
**Rebuild status:** Phase 2 map accepted (2026-12-28). User skipped Module 00 for now. Phase 3 writing: Module 01 Completed; Module 02 in progress. Planned ≠ written.

See [PROGRESS.md](PROGRESS.md) for real completion status. Old chapter files are deleted as rewritten replacements land.

## How to use this roadmap

| Track | Start | Rule |
|-------|-------|------|
| **A — Beginner** | Module 00 | Do not skip prerequisites. Read linearly in **study order**, not folder-number order. |
| **B — Experienced** | [Diagnostic](assessments/diagnostic/README.md) | Jump to gap chapters after rewritten chapters exist; skim Track A-only foundations carefully if rusty. |

## Keep 00–53; expand chapters

This map keeps folders `00-programming-foundations` through `53-projects`. The old failure was 2–5 survey chapters per folder, not the number of folders. Each module now has a dense planned chapter list (`NN-short-topic.md`). **Do not create empty chapter stubs.**

**Planned chapters:** 455 across 54 modules.

## Study order

Folder numbers stay. **Study order is not numeric.** Build, test, and debug come before the concurrency/JVM track. Language comes before Spring.

Track A order:

00 → 01 → 02 → 03 → 04 → 05 → 06 → 07 → 08 → 09 → 10 → 11 → 12 → 13 → 14 → 15 → 16 → 17 → 18 → 19 → 20 → 21 → 22 → 23 → **29 → 30 → 31** → **24 → 25 → 26 → 27 → 28** → 32 → 33 → 34 → 35 → 36 → 37 → 38 → 39 → 40 → 41 → 42 → 43 → 44 → 45 → 46 → 47 → 48 → 49 → 50 → 51 → 52 → 53.

## Dependency overview

```mermaid
flowchart TD
  M00[M00 Foundations]
  M01[M01 Getting Started]
  M02[M02 Fundamentals]
  M03[M03 Control Flow]
  M04[M04 Methods]
  M05[M05 OOP]
  M06[M06 Classes]
  M07[M07 Inheritance]
  M08[M08 Interfaces]
  M09[M09 Encapsulation]
  M10[M10 Type System]
  M11[M11 Arrays Strings]
  M12[M12 Collections]
  M13[M13 Generics]
  M14[M14 Exceptions]
  M15[M15 Enums Records Sealed]
  M16[M16 Lambdas]
  M17[M17 Streams]
  M18[M18 Optional]
  M19[M19 Modern Java]
  M20[M20 Stdlib]
  M21[M21 I/O]
  M22[M22 Date Time]
  M23[M23 Regex]
  M29[M29 Build Tools]
  M30[M30 Testing]
  M31[M31 Debugging]
  M24[M24 Concurrency]
  M25[M25 JMM]
  M26[M26 JVM]
  M27[M27 GC]
  M28[M28 JIT]
  M32[M32 Networking]
  M33[M33 JDBC]
  M34[M34 SQL]
  M35[M35 JPA]
  M36[M36 Spring]
  M37[M37 Spring Boot]
  M38[M38 REST]
  M39[M39 Auth]
  M40[M40 Architecture]
  M53[M53 Projects]

  M00 --> M01 --> M02 --> M03 --> M04 --> M05
  M05 --> M06 --> M07 --> M08 --> M09
  M02 --> M10
  M06 --> M11 --> M12
  M10 --> M13
  M12 --> M13
  M04 --> M14
  M08 --> M15
  M08 --> M16 --> M17
  M14 --> M18
  M15 --> M19
  M16 --> M19
  M12 --> M20 --> M21
  M20 --> M22
  M11 --> M23
  M01 --> M29 --> M30 --> M31
  M12 --> M24
  M16 --> M24
  M31 --> M24
  M24 --> M25
  M01 --> M26
  M25 --> M26 --> M27 --> M28
  M21 --> M32
  M24 --> M32
  M12 --> M33
  M29 --> M33 --> M34 --> M35
  M08 --> M36
  M33 --> M36
  M30 --> M37
  M36 --> M37 --> M38 --> M39
  M09 --> M40
  M38 --> M40 --> M53
  M24 --> M53
```

## Progressive explanation (curriculum-wide)

Important ideas appear more than once. Future chapters must follow **explain it now, expand it later**:

| Concept | First introduction (minimum viable) | Dedicated deepening |
|---------|-------------------------------------|---------------------|
| JVM / bytecode / GC | M00–M01 (purpose, responsibilities, GC why) | M26–M28 |
| Class / `main` / `static` | M01 (enough to run programs) | M04–M06 |
| Types / references | M02 | M10–M11 |
| Methods / stack frames | M04 | M25 |
| Objects / `equals` | M05 preview; M06 full | M12 hashing |
| Interfaces / contracts | M05 preview; M08 full | Spring DI in M36 |
| Generics | Usable `List<String>` in M12 | M13 (erasure, PECS) |
| Pattern matching | M03 intro; M10 `instanceof` | M15 sealed/record patterns |
| Threads / concurrency | M19 virtual-thread preview | M24–M25 |
| Dependency injection | Idea of supplying dependencies before Spring annotations | M36–M37 |
| JDBC / ORM | SQL-enough + JDBC before Hibernate mapping | M33–M35 |

Authors: give a usable explanation at first appearance; later modules must **add depth**, not only repeat slogans. See `DOCUMENTATION-STANDARDS.md`.

## Teach-now versus defer (overlap control)

| Split | Rule |
|-------|------|
| M05 vs M06–M08 | M05 is the mental model. Language mechanics live in M06–M08. |
| M07 sealed intro vs M15 | M07 introduces sealing. M15 is the dedicated treatment. |
| M09 vs M42 | M09 is language-adjacent design. M42 is professional practice and SOLID. |
| M19 | Version map and gaps. Do not reteach records, patterns, or streams. |
| M20 vs M21–M23 | M20 maps working APIs. Dedicated modules own I/O, time, and regex. |
| M33 vs M34 | M33 is JDBC-first with enough SQL to query. M34 owns SQL design. |
| M36 vs M37–M38 | M36 teaches Spring mechanisms. Boot and REST design come after. |
| M41 vs M42 | Patterns stay in M41. SOLID lives in M42. |
| M48 vs M49 | Deploy and JVM packaging stay in M48. Kubernetes and native image stay in M49. |

## Prerequisite highlights

| Topic | Requires | Why | Later dependents | Beginners | Experienced |
|-------|----------|-----|------------------|-----------|-------------|
| Module 01 | Module 00 for Track A | Beginners need a computing model before Java syntax | All later modules | Required | Diagnostic skip allowed |
| Objects / classes | Variables, methods, basic data | OOP builds on state and behavior | Inheritance, collections, Spring | Required | Quick revise if rusty |
| Collections | Arrays, objects, equals/hashCode | APIs store objects; hashing needs equality | Streams, concurrency, Spring Data | Required | Deep-dive internals recommended |
| Generics | Types, classes, collections intro | Type parameters assume the type system | Collections APIs, streams | Required | Focus on erasure / PECS gaps |
| Build / test | Packages, exceptions, core language | Projects and production code need a build and tests | Spring Boot, CI | Required before M24–M28 in study order | Revise Maven/JPMS |
| Concurrency | Threads concept; study M29–M31 first | Otherwise locks and visibility are folklore | JMM, virtual threads, backends | Required before production concurrency | Often largest gap |
| JVM internals | Compilation, bytecode idea, JMM | Classloading/GC need execution model | GC, JIT, diagnostics | After core Java | High value revision |
| Spring DI | Interfaces, composition, annotations, JDBC, testing | DI is object graph wiring | Boot, REST, security | After core + testing | Revise mechanisms, not only annotations |
| Hibernate / JPA | SQL, JDBC, object relationships | ORM maps tables to objects | Spring Data | After JDBC | Focus on fetching / N+1 |
| Spring Boot | Core Java, HTTP, SQL/JDBC, build tools, testing, Spring mechanisms | Boot accelerates; it does not replace foundations | REST, security, projects | Only after prerequisites | Use as productivity layer |

## Track A — Beginner path (summary)

1. **M00–M01** — What programming and Java are; tooling  
2. **M02–M04** — Syntax, control flow, methods  
3. **M05–M09** — OOP and design  
4. **M10–M18** — Types, collections, generics, exceptions, functional style  
5. **M19–M23** — Modern Java map, stdlib, I/O, date/time, regex  
6. **M29–M31** — Build tools, testing, debugging  
7. **M24–M28** — Concurrency, JMM, JVM, GC, performance  
8. **M32–M39** — HTTP, SQL, JDBC, JPA, Spring, Boot, REST, auth  
9. **M40–M51** — Architecture, patterns, security, distributed systems, advanced/enterprise  
10. **M52–M53** — Interviews and projects

## Track B — Revision and mastery path (summary)

1. Complete [diagnostic assessments](assessments/diagnostic/README.md).  
2. For each weak area, open the mapped module and read **Revision and Mastery** first once rewritten chapters exist.  
3. Prioritize high-leverage gaps: equality/hashing, generics/erasure, collections internals, JMM/concurrency, JVM/GC, Spring mechanisms.  
4. Use projects and interview modules to stress-test understanding.

## Module index

Each module `README.md` lists planned chapters, profiles, teach-now vs defer, and status. New chapters are `Not started` until written.

| Module | Title | Chapters | Beginners | Experienced may |
|--------|-------|----------|-----------|-----------------|
| [00](00-programming-foundations/) | Programming Foundations | 10 | Required | Skim if solid |
| [01](01-java-getting-started/) | Introduction to Java | 9 | Required | Skim tooling |
| [02](02-java-fundamentals/) | Java Fundamentals | 14 | Required | Quick revise |
| [03](03-control-flow/) | Control Flow | 10 | Required | Skim |
| [04](04-methods-and-functions/) | Methods | 10 | Required | Revise pass-by-value |
| [05](05-object-oriented-programming/) | Object-Oriented Programming | 9 | Required | Revise |
| [06](06-classes-and-objects/) | Classes and Objects | 12 | Required | Deep-dive equals/hashCode |
| [07](07-inheritance-and-polymorphism/) | Inheritance and Polymorphism | 9 | Required | Revise LSP/sealed |
| [08](08-interfaces-and-abstraction/) | Interfaces and Abstraction | 9 | Required | Required before Spring |
| [09](09-encapsulation-and-design/) | Encapsulation and Design | 8 | Required | Revise |
| [10](10-java-type-system/) | Java Type System | 8 | Required | Deep-dive |
| [11](11-arrays-and-strings/) | Arrays and Strings | 12 | Required | Revise pool/encoding |
| [12](12-collections-framework/) | Collections Framework | 14 | Required | Internals required |
| [13](13-generics/) | Generics | 10 | Required | Erasure/PECS focus |
| [14](14-exceptions-and-error-handling/) | Exceptions and Error Handling | 10 | Required | Design focus |
| [15](15-enums-records-and-sealed-types/) | Enums, Records, and Sealed Types | 8 | Required | Revise |
| [16](16-lambdas-and-functional-programming/) | Lambdas and Functional Style | 8 | Required | Revise |
| [17](17-stream-api/) | Stream API | 8 | Required | Pitfalls focus |
| [18](18-optional-and-null-handling/) | Optional and Null Handling | 6 | Required | Misuse focus |
| [19](19-modern-java-features/) | Modern Java (Java 21 map) | 7 | Recommended | Required for currency |
| [20](20-java-standard-library/) | Java Standard Library | 8 | Required survey | Reference use |
| [21](21-file-io-and-serialization/) | File I/O and Serialization | 8 | Required | Security focus |
| [22](22-date-time-and-internationalization/) | Date, Time, and Internationalization | 7 | Required | Skim if fluent |
| [23](23-regular-expressions/) | Regular Expressions | 6 | Recommended | As needed |
| [24](24-concurrency-and-multithreading/) | Concurrency and Multithreading | 12 | After core; study 29–31 first | Major track |
| [25](25-java-memory-model/) | Java Memory Model | 7 | With concurrency | Major track |
| [26](26-jvm-internals/) | JVM Internals | 8 | After core | Major track |
| [27](27-garbage-collection/) | Garbage Collection | 7 | After JVM intro | Major track |
| [28](28-jit-and-performance/) | JIT and Performance | 7 | After JVM | Major track |
| [29](29-build-tools-and-dependency-management/) | Build Tools and Dependency Management | 8 | Before large projects and concurrency | Revise modules |
| [30](30-testing-and-quality/) | Testing and Quality | 8 | Before Spring Boot apps | Required |
| [31](31-debugging-and-troubleshooting/) | Debugging and Troubleshooting | 7 | Ongoing | Production focus |
| [32](32-networking-and-http/) | Networking and HTTP | 8 | Before REST | Revise |
| [33](33-databases-and-jdbc/) | Databases and JDBC | 8 | Before JPA/Spring Data | Revise |
| [34](34-sql-and-data-access/) | SQL and Data Access | 8 | With JDBC | Revise |
| [35](35-hibernate-and-jpa/) | Hibernate and JPA | 8 | After JDBC | N+1 focus |
| [36](36-spring-framework/) | Spring Framework | 10 | After interfaces + JDBC | Mechanisms |
| [37](37-spring-boot/) | Spring Boot | 8 | After Spring + testing | Practical track |
| [38](38-rest-api-development/) | REST API Development | 8 | After Boot/HTTP | Revise |
| [39](39-authentication-and-authorization/) | Authentication and Authorization | 8 | After REST | Security focus |
| [40](40-backend-architecture/) | Backend Architecture | 8 | After REST apps | Trade-offs |
| [41](41-design-patterns/) | Design Patterns | 8 | After OOP | As needed |
| [42](42-clean-code-and-solid/) | Clean Code and SOLID | 7 | With patterns | Revise |
| [43](43-security/) | Security | 8 | Before production | Required |
| [44](44-microservices-and-distributed-systems/) | Microservices and Distributed Systems | 8 | After architecture | When relevant |
| [45](45-messaging-and-event-driven-systems/) | Messaging and Event-Driven Systems | 7 | After distributed intro | When relevant |
| [46](46-caching-and-performance/) | Caching and Performance Engineering | 7 | After DB + HTTP | When relevant |
| [47](47-observability-and-monitoring/) | Observability and Monitoring | 7 | With production | Required for ops |
| [48](48-devops-and-deployment/) | DevOps and Deployment | 7 | Before cloud projects | Required |
| [49](49-cloud-and-containerization/) | Cloud and Containerization | 7 | After DevOps | When relevant |
| [50](50-advanced-java/) | Advanced Java | 8 | After JVM + core | Expert track |
| [51](51-enterprise-java/) | Enterprise Java | 7 | After backend | Expert track |
| [52](52-interview-preparation/) | Interview Preparation | 8 | Ongoing | Ongoing |
| [53](53-projects/) | Practical Projects | 8 | Parallel to level | Parallel to level |

## Planned chapter lists

Filenames are planned. Chapter markdown is not created until that chapter is being written.

### Module 00 — Programming Foundations

Folder: `00-programming-foundations/` · Prerequisites: None (Track A). Track B: skim or diagnostic skip.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-what-is-programming.md` | Conceptual | Programs, instructions, input/process/output, what a developer does | Java syntax, JDK |
| 02 | `02-how-computers-execute-programs.md` | Conceptual | CPU, memory, fetch/execute, compiled vs interpreted at orientation level | JVM internals (M26) |
| 03 | `03-source-compilation-and-runtime.md` | Conceptual | Source → compiler → runnable artifact → runtime; errors vs crashes | `javac`/`java` workflow (M01) |
| 04 | `04-command-line-and-files.md` | Conceptual | Terminal, paths, files vs folders, running a command | Build tools (M29) |
| 05 | `05-algorithms-and-problem-solving.md` | Conceptual | Steps, decomposition, correctness, worked examples without Java | Recursion (M04) |
| 06 | `06-data-values-and-structures.md` | Conceptual | Values, names, lists/maps as ideas, why structure matters | Java types (M02), arrays/collections (M11–M12) |
| 07 | `07-complexity-introduction.md` | Conceptual | “How work grows,” linear vs nested loops as cost, not Big-O proofs | Performance engineering (M28, M46) |
| 08 | `08-debugging-and-correctness.md` | Conceptual | Bugs, expected vs actual, reading a failure, testing as checking | JUnit (M30), dumps (M31) |
| 09 | `09-languages-and-why-java.md` | Conceptual | Why languages exist; Java’s role (portable, typed, ecosystem) | History depth (M01); long comparisons in appendix |
| 10 | `10-worked-problem-walkthrough.md` | Conceptual | One full problem: understand → plan → trace → check | First Java program (M01) |

### Module 01 — Introduction to Java

Folder: `01-java-getting-started/` · Prerequisites: Module 00 (Track A). Track B may start here after diagnostic.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-what-is-java.md` | Conceptual | Language vs platform; write-once story with caveats; Java 21 LTS | Feature tour (M19) |
| 02 | `02-history-and-design-philosophy.md` | Conceptual | Why Java exists; readability, safety, libraries, evolution | Post-21 releases (M19) |
| 03 | `03-java-versus-other-languages.md` | Conceptual | Short false-friend orientation (Go/C#/Python); Java on its own terms | Appendix long form |
| 04 | `04-jdk-jre-and-jvm.md` | Technical | JDK vs runtime vs JVM; bytecode idea; GC “reclaims unused objects” | Class loading, GC collectors (M26–M27) |
| 05 | `05-installing-jdk-21.md` | Conceptual | Install JDK 21, `JAVA_HOME`, `java -version` / `javac -version` | Multiple JDKs in production (M48) |
| 06 | `06-javac-java-and-jshell.md` | Technical | Compile and run; classpath as “where classes are found”; JShell | JARs/Maven (M29) |
| 07 | `07-first-program-and-main.md` | Technical | `class`, `main`, `System.out.println`, comments; why this shape | Methods in depth (M04); `static` in depth (M06) |
| 08 | `08-packages-classpath-and-project-layout.md` | Technical | `package`, folders matching packages, one public type per file | JPMS (M29); access design (M09) |
| 09 | `09-compiler-errors-and-reading-programs.md` | Technical | Read a compiler error; braces, semicolons, names; how to read a small program | IDE debugger (M31) |

### Module 02 — Java Fundamentals

Folder: `02-java-fundamentals/` · Prerequisites: M00–M01.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-identifiers-keywords-and-comments.md` | Conceptual | Names, keywords, comments, style that the compiler cares about | Clean-code essays (M42) |
| 02 | `02-primitive-types.md` | Technical | Eight primitives; what a type is; assignment | Wrappers/boxing (ch 13, M10) |
| 03 | `03-literals-and-variables.md` | Technical | Declaration, initialization, literals, default field values vs locals | Fields (M06) |
| 04 | `04-numeric-types-and-overflow.md` | Technical | `int`/`long`/`double`; overflow; integer division; `BigDecimal` why | `java.math` APIs (M20) |
| 05 | `05-booleans-chars-and-unicode.md` | Technical | `boolean`, `char`, code units vs “characters” | Full Unicode/charsets (M11) |
| 06 | `06-strings-introduction.md` | Technical | `String` as text; `+`; `equals` vs `==` at usable level | Pool, builders, encoding (M11) |
| 07 | `07-type-conversion-and-casting.md` | Technical | Widening, narrowing, casts, loss | Casts in type system (M10) |
| 08 | `08-operators-and-expressions.md` | Technical | Arithmetic, comparison, logical, assignment, precedence | Bit tricks; shift in interviews (M52) |
| 09 | `09-var-and-type-inference.md` | Technical | `var` for locals; when it helps; not for fields | Generic inference (M13) |
| 10 | `10-final-and-constants.md` | Technical | `final` locals/fields; constants naming | Immutability design (M06, M09) |
| 11 | `11-scope-shadowing-and-blocks.md` | Technical | Block scope, shadowing, definite assignment | Method/class scope (M04, M06) |
| 12 | `12-console-input-and-output.md` | Technical | `print`/`printf`; `Scanner` or args; “this can fail” | Full exceptions (M14); I/O streams (M21) |
| 13 | `13-wrapper-types-and-boxing.md` | Technical | `Integer` etc.; boxing for APIs that need objects | Autobox NPE/equality traps (M10) |
| 14 | `14-statements-expressions-and-blocks.md` | Technical | Statement vs expression; empty statements; unreachable code intro | Control-flow constructs (M03) |

### Module 03 — Control Flow

Folder: `03-control-flow/` · Prerequisites: M02.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-boolean-conditions.md` | Technical | Conditions, short-circuit `&&`/`||`, common mistakes | Optional/null (M18) |
| 02 | `02-if-else.md` | Technical | `if`/`else`; dangling else | — |
| 03 | `03-nested-and-else-if.md` | Technical | Chains, guard clauses, readability | Clean code (M42) |
| 04 | `04-switch-statements.md` | Technical | Classic `switch`, fall-through, `break` | Patterns (ch 10, M10, M15) |
| 05 | `05-switch-expressions.md` | Technical | Arrow cases, `yield`, exhaustiveness idea | Record/sealed patterns (M15) |
| 06 | `06-while-and-do-while.md` | Technical | Loop condition, off-by-one, infinite loops | — |
| 07 | `07-for-loops.md` | Technical | Classic `for`; loop variable scope | — |
| 08 | `08-enhanced-for.md` | Technical | `for-each` over arrays; later collections | Iterators (M12) |
| 09 | `09-break-continue-and-labels.md` | Technical | `break`/`continue`; labeled forms as last resort | — |
| 10 | `10-pattern-matching-in-switch-intro.md` | Technical | Java 21 `switch` with type patterns at intro level; null case | Full `instanceof` patterns (M10); sealed (M15) |

### Module 04 — Methods

Folder: `04-methods-and-functions/` · Prerequisites: M01–M03.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-method-declarations.md` | Technical | Signature, body, `void`, calling a method | Instance methods (M06) |
| 02 | `02-parameters-and-return-values.md` | Technical | Arguments vs parameters; return; early return | — |
| 03 | `03-overloading.md` | Technical | Same name, different params; compile-time choice | Overriding (M07) |
| 04 | `04-varargs.md` | Technical | `...`; array view; overload pitfalls | — |
| 05 | `05-recursion.md` | Technical | Base case, stack growth, when a loop is better | Tail-call myths; JVM stacks (M26) |
| 06 | `06-pass-by-value.md` | Technical | Java is pass-by-value; primitives vs references | Aliasing in collections (M12) |
| 07 | `07-stack-frames-and-call-stack.md` | Technical | Call stack, frames, `StackOverflowError` | JMM/runtime areas (M25–M26) |
| 08 | `08-static-and-instance-methods.md` | Technical | `static` vs instance; calling rules; `main` is static | Object model (M05–M06) |
| 09 | `09-method-contracts-and-javadoc.md` | Technical | Preconditions, Javadoc as contract | Exception design (M14) |
| 10 | `10-method-design.md` | Technical | Small methods, naming, command vs query | Clean code (M42) |

### Module 05 — Object-Oriented Programming

Folder: `05-object-oriented-programming/` · Prerequisites: M02–M04.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-object-oriented-programming.md` | Technical | Why objects; vs only functions; Java’s OOP bias | Design patterns (M41) |
| 02 | `02-objects-state-and-behavior.md` | Technical | State + behavior; identity vs values | `equals` (M06) |
| 03 | `03-classes-as-blueprints.md` | Technical | Class vs object; creating instances | Constructors (M06) |
| 04 | `04-messages-and-method-calls-on-objects.md` | Technical | Calling behavior on a receiver; `this` preview | Dispatch (M07) |
| 05 | `05-encapsulation-introduction.md` | Technical | Hide internals; public surface | Access modifiers (M09) |
| 06 | `06-abstraction-introduction.md` | Technical | What vs how; contracts | Interfaces (M08) |
| 07 | `07-inheritance-introduction.md` | Technical | “Is-a” idea and why it is easy to misuse | `extends` mechanics (M07) |
| 08 | `08-polymorphism-introduction.md` | Technical | Same call, different runtime type | Dynamic dispatch (M07) |
| 09 | `09-composition-and-relationships-introduction.md` | Technical | Has-a; prefer composing objects | Composition vs inheritance (M09) |

### Module 06 — Classes and Objects

Folder: `06-classes-and-objects/` · Prerequisites: M05.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-class-declarations-and-members.md` | Technical | Class body, members, access preview | Access rules (M09) |
| 02 | `02-fields-and-object-state.md` | Technical | Fields, defaults, invariants preview | Encapsulation design (M09) |
| 03 | `03-instance-methods-and-this.md` | Technical | Instance methods, `this`, shadowing fields | — |
| 04 | `04-constructors.md` | Technical | Constructors, overloading, `this()` | `super()` (M07) |
| 05 | `05-initialization-order.md` | Technical | Field init, constructor, static init order | Class loading (M26) |
| 06 | `06-static-members.md` | Technical | Static fields/methods; shared state risk | Concurrency (M24) |
| 07 | `07-nested-and-inner-classes.md` | Technical | Static nested vs inner; enclosing instance | Lambdas (M16) |
| 08 | `08-local-and-anonymous-classes.md` | Technical | Local/anonymous; effectively final capture preview | Lambdas (M16) |
| 09 | `09-immutability.md` | Technical | Immutable objects; builders intro | Records (M15) |
| 10 | `10-object-identity-equals-and-hashcode.md` | Technical | `==` vs `equals`; `hashCode` contract | Hash maps (M12) |
| 11 | `11-tostring-and-object-methods.md` | Technical | `toString`; `Object` methods preview | Full `Object` (M07) |
| 12 | `12-copying-and-defensive-copies.md` | Technical | Shallow vs deep; leaking mutable internals | Collections copies (M12) |

### Module 07 — Inheritance and Polymorphism

Folder: `07-inheritance-and-polymorphism/` · Prerequisites: M05–M06.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-extends-and-subclassing.md` | Technical | `extends`; inherited members; single class inheritance | Interfaces (M08) |
| 02 | `02-super-and-constructor-chaining.md` | Technical | `super(...)`, `super.method`; construction order | — |
| 03 | `03-overriding-versus-overloading.md` | Technical | Override rules; `@Override`; hiding vs overriding | Bridges (M13) |
| 04 | `04-final-classes-and-methods.md` | Technical | `final` types/methods; when to close extension | Sealed (ch 09, M15) |
| 05 | `05-abstract-classes.md` | Technical | Abstract types/methods; partial implementation | vs interfaces (M08) |
| 06 | `06-the-object-class.md` | Technical | Root type; `equals`/`hashCode`/`toString` on hierarchies | — |
| 07 | `07-dynamic-dispatch.md` | Technical | Runtime selection of overrides; mechanism | invokedynamic (M50) |
| 08 | `08-liskov-substitution.md` | Technical | Subtypes must honor contracts | SOLID (M42) |
| 09 | `09-sealed-classes-introduction.md` | Technical | Why sealing exists; `sealed`/`permits` intro | Full sealed + patterns (M15) |

### Module 08 — Interfaces and Abstraction

Folder: `08-interfaces-and-abstraction/` · Prerequisites: M07.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-interfaces.md` | Technical | Contracts; multiple implementation | Spring DI (M36) |
| 02 | `02-declaring-and-implementing-interfaces.md` | Technical | `interface`, `implements`, public methods | — |
| 03 | `03-multiple-interfaces.md` | Technical | Many interfaces; conflicting defaults preview | Default methods (ch 04) |
| 04 | `04-default-methods.md` | Technical | `default`; evolution of APIs; conflict resolution | — |
| 05 | `05-static-and-private-interface-methods.md` | Technical | Static helpers; private interface methods | — |
| 06 | `06-functional-interfaces-introduction.md` | Technical | SAM idea; `@FunctionalInterface` | Lambdas (M16) |
| 07 | `07-marker-interfaces.md` | Technical | Empty markers; vs annotations | Annotations (M20) |
| 08 | `08-interfaces-versus-abstract-classes.md` | Technical | When to choose which | — |
| 09 | `09-api-design-with-interfaces.md` | Technical | Small interfaces; return types; testing seams | Spring (M36) |

### Module 09 — Encapsulation and Design

Folder: `09-encapsulation-and-design/` · Prerequisites: M05–M08.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-access-modifiers.md` | Technical | `private`/`package`/`protected`/`public` | JPMS (M29) |
| 02 | `02-packages-and-visibility.md` | Technical | Package as boundary; package-private design | Modules (M29) |
| 03 | `03-invariants-and-encapsulation.md` | Technical | Protect invariants in constructors/methods | Exceptions (M14) |
| 04 | `04-immutability-and-api-boundaries.md` | Technical | Don’t leak mutable state | Records (M15) |
| 05 | `05-coupling-and-cohesion.md` | Technical | Coupling/cohesion with Java examples | Architecture (M40) |
| 06 | `06-composition-versus-inheritance.md` | Technical | Prefer composition; when inheritance is honest | Patterns (M41) |
| 07 | `07-information-hiding-and-law-of-demeter.md` | Technical | Don’t train-wreck; hide collaborators | — |
| 08 | `08-package-design.md` | Technical | Package by feature; cyclic deps | Modular monolith (M40) |

### Module 10 — Java Type System

Folder: `10-java-type-system/` · Prerequisites: M02–M09. Patterns in M03 help.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-static-and-strong-typing.md` | Technical | Compile-time types; no implicit nonsense | Generics (M13) |
| 02 | `02-primitive-versus-reference-types.md` | Technical | Values vs references; `null` lives on references | Optional (M18) |
| 03 | `03-casts-and-conversion-in-the-type-system.md` | Technical | Upcast/downcast; `ClassCastException` | — |
| 04 | `04-autoboxing-and-unboxing.md` | Technical | Boxing caches; NPE on unbox; `==` traps | — |
| 05 | `05-instanceof-and-type-tests.md` | Technical | `instanceof`; why not stringly types | — |
| 06 | `06-pattern-matching-for-instanceof.md` | Technical | Pattern variables; flow scoping | Record patterns (M15) |
| 07 | `07-type-hierarchies-and-substitutability.md` | Technical | Subtyping; arrays covariance hazard | Wildcards (M13) |
| 08 | `08-null-in-the-type-system.md` | Technical | Null as missing reference; defensive checks | Optional API (M18) |

### Module 11 — Arrays and Strings

Folder: `11-arrays-and-strings/` · Prerequisites: M02–M03; M06 `equals`; M10 helpful.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-array-declaration-and-indexing.md` | Technical | Arrays, length, bounds, `ArrayIndexOutOfBoundsException` | Collections (M12) |
| 02 | `02-array-initialization-and-defaults.md` | Technical | Initializers; default elements; reference arrays | — |
| 03 | `03-multidimensional-arrays.md` | Technical | Arrays of arrays; ragged arrays | — |
| 04 | `04-arrays-utility-class.md` | Technical | `Arrays` sort/copy/equals | `Collections` (M12) |
| 05 | `05-arrays-versus-collections-preview.md` | Technical | Fixed size vs growable; why lists exist | Full collections (M12) |
| 06 | `06-string-immutability.md` | Technical | Why strings don’t change; sharing | — |
| 07 | `07-string-pool-and-equality.md` | Technical | Intern pool; `equals` vs `==` | JVM string details (M26) |
| 08 | `08-common-string-operations.md` | Technical | `substring`, `split`, search, `strip` | Regex (M23) |
| 09 | `09-concatenation-and-performance.md` | Technical | `+` in loops; when cost matters | JIT (M28) |
| 10 | `10-stringbuilder-and-stringbuffer.md` | Technical | Mutable builders; `StringBuffer` thread-safety note | Concurrency (M24) |
| 11 | `11-text-blocks.md` | Technical | Java 15+ text blocks; incidental whitespace | — |
| 12 | `12-charsets-unicode-and-encoding.md` | Technical | UTF-8; `Charset`; bytes vs chars | NIO decode (M21) |

### Module 12 — Collections Framework

Folder: `12-collections-framework/` · Prerequisites: M03, M06 ch 10, M11. Generics: usable `List<String>` now; full M13.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-collections.md` | Technical | Why not only arrays; interfaces vs implementations | — |
| 02 | `02-collection-hierarchy-and-contracts.md` | Technical | `Iterable`/`Collection`/`List`/`Set`/`Queue`/`Map` | Concurrent maps (M24) |
| 03 | `03-iterators-and-iterable.md` | Technical | Iterator; fail-fast; remove during iteration | Streams (M17) |
| 04 | `04-arraylist-and-list-operations.md` | Technical | `ArrayList` growth; indexed access | Internals depth in ch 14 |
| 05 | `05-linkedlist-and-list-choice.md` | Technical | `LinkedList` costs; rarely the default | — |
| 06 | `06-hashset-and-set-contracts.md` | Technical | Uniqueness; `equals`/`hashCode` | Hashing internals (ch 09) |
| 07 | `07-linkedhashset-treeset-and-ordering.md` | Technical | Insertion vs sorted order; `Comparable` intro | Comparator generics (M13) |
| 08 | `08-queues-and-deques.md` | Technical | `Queue`/`Deque`; `ArrayDeque` | Concurrent queues (M24) |
| 09 | `09-hashmap-and-hashing.md` | Deep-dive | Buckets, collisions, load factor; tree bins at high level | ConcurrentHashMap (M24) |
| 10 | `10-linkedhashmap-treemap-and-enummap.md` | Technical | Ordered and enum maps | Enums full (M15) |
| 11 | `11-sequenced-collections.md` | Technical | Java 21 sequenced lists/sets/maps | — |
| 12 | `12-unmodifiable-and-immutable-collections.md` | Technical | `List.of`; unmodifiable vs immutable | — |
| 13 | `13-collections-utilities-and-sorting.md` | Technical | `Collections`; `sort`; checked wrappers | Streams (M17) |
| 14 | `14-choosing-collections.md` | Technical | Decision table; fail-fast; null policies | Concurrent choice (M24) |

### Module 13 — Generics

Folder: `13-generics/` · Prerequisites: M08, M10, M12.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-generics.md` | Technical | Type safety; raw `List` pain | — |
| 02 | `02-generic-classes-and-type-parameters.md` | Technical | `class Box<T>`; type arguments | — |
| 03 | `03-generic-methods.md` | Technical | `<T>` methods; inference | — |
| 04 | `04-raw-types-and-unchecked-warnings.md` | Technical | Raw types; heap pollution preview | Erasure (ch 07) |
| 05 | `05-bounded-type-parameters.md` | Technical | `extends` bounds; multiple bounds | — |
| 06 | `06-wildcards-and-pecs.md` | Deep-dive | `? extends` / `? super`; PECS | — |
| 07 | `07-type-erasure.md` | Deep-dive | Erasure; what remains at runtime | Reflection (M20, M50) |
| 08 | `08-generic-restrictions-and-heap-pollution.md` | Technical | No `new T[]`; primitive type args; pollution | — |
| 09 | `09-bridges-and-overriding.md` | Deep-dive | Bridge methods; overriding generic methods | Bytecode (M26) |
| 10 | `10-generic-api-design.md` | Technical | Designing generic APIs; `Comparator` | Streams (M17) |

### Module 14 — Exceptions and Error Handling

Folder: `14-exceptions-and-error-handling/` · Prerequisites: M04–M07, M10. M13 for generic `catch` limits.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-errors-exceptions-and-throwable.md` | Technical | `Throwable` tree; `Error` vs `Exception` | JVM OOME (M27) |
| 02 | `02-checked-versus-unchecked.md` | Technical | Checked policy; when to use which | API design debates |
| 03 | `03-try-catch.md` | Technical | `try`/`catch`; multi-catch; catch order | — |
| 04 | `04-finally-and-cleanup.md` | Technical | `finally`; return interactions | try-with-resources (ch 05) |
| 05 | `05-try-with-resources.md` | Technical | `AutoCloseable`; suppressed exceptions | I/O (M21) |
| 06 | `06-throw-and-throws.md` | Technical | `throw` vs `throws`; rethrow | — |
| 07 | `07-custom-exceptions.md` | Technical | Domain exceptions; wrapping | — |
| 08 | `08-exception-translation-and-chaining.md` | Technical | Cause chains; don’t swallow | JDBC/Spring (M33, M36) |
| 09 | `09-stack-traces-and-debugging-failures.md` | Technical | Read a stack trace | Debugger (M31) |
| 10 | `10-exception-design.md` | Technical | Fail fast; don’t use exceptions for control flow | REST error models (M38) |

### Module 15 — Enums, Records, and Sealed Types

Folder: `15-enums-records-and-sealed-types/` · Prerequisites: M03, M06–M07, M10, M14.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-enum-basics.md` | Technical | Enum constants; `switch`; `values` | — |
| 02 | `02-enum-fields-methods-and-design.md` | Technical | Fields, methods, constant-specific bodies | — |
| 03 | `03-records.md` | Technical | Record components; accessors; equality | — |
| 04 | `04-record-constructors-and-design.md` | Technical | Compact constructors; when not to use records | JPA entities (M35) |
| 05 | `05-sealed-classes.md` | Technical | Deepen M07 intro; permitted subclasses | — |
| 06 | `06-sealed-interfaces.md` | Technical | Sealed interfaces + records | — |
| 07 | `07-pattern-matching-for-switch.md` | Technical | Record/type patterns; guards; exhaustiveness | Future pattern features (M19) |
| 08 | `08-algebraic-data-modeling.md` | Technical | Enums/records/sealed as domain model | DDD (M40) |

### Module 16 — Lambdas and Functional Style

Folder: `16-lambdas-and-functional-programming/` · Prerequisites: M04, M08 ch 06, M12.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-functional-style-in-java.md` | Technical | Behavior as values; Java is not a pure FP language | Streams (M17) |
| 02 | `02-functional-interfaces.md` | Technical | SAM; `java.util.function` overview | Full catalog in ch 08 |
| 03 | `03-lambda-syntax.md` | Technical | Expression vs block; parameter forms | — |
| 04 | `04-target-typing.md` | Technical | Target type; overload ambiguity | — |
| 05 | `05-effectively-final-and-capture.md` | Technical | Capture rules; no mutating locals | Closures vs fields |
| 06 | `06-method-references.md` | Technical | Static, instance, constructor refs | Method handles (M50) |
| 07 | `07-composition-and-predicates.md` | Technical | `and`/`or`/`negate`; `andThen` | Streams (M17) |
| 08 | `08-standard-functional-interfaces.md` | Technical | `Function`/`Predicate`/`Consumer`/`Supplier` and primitives | Parallel (M17, M24) |

### Module 17 — Stream API

Folder: `17-stream-api/` · Prerequisites: M12, M16.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-stream-model.md` | Technical | Pipeline; lazy; not a collection | Parallel (ch 08) |
| 02 | `02-creating-streams.md` | Technical | From collections, arrays, `of`, generate | I/O streams (M21) |
| 03 | `03-intermediate-operations.md` | Technical | `map`/`filter`/`sorted`/`distinct`/`limit` | — |
| 04 | `04-terminal-operations.md` | Technical | `collect`/`reduce`/`forEach`/`find`/`match` | — |
| 05 | `05-collectors.md` | Technical | `toList`/`toMap`; collector contract intro | — |
| 06 | `06-grouping-and-partitioning.md` | Technical | `groupingBy`/`partitioningBy`/`mapping` | SQL GROUP BY (M34) |
| 07 | `07-primitive-streams.md` | Technical | `IntStream` etc.; boxing cost | JMH (M28) |
| 08 | `08-parallel-streams-and-pitfalls.md` | Deep-dive | When parallel hurts; shared mutation; ordering | Full concurrency (M24) |

### Module 18 — Optional and Null Handling

Folder: `18-optional-and-null-handling/` · Prerequisites: M14, M16.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-null-as-a-design-problem.md` | Technical | Deepen M10; API null policies | — |
| 02 | `02-nullpointerexception.md` | Technical | Helpful NPEs (Java 14+); common sources | — |
| 03 | `03-optional-creation.md` | Technical | `of`/`ofNullable`/`empty` | — |
| 04 | `04-optional-operations.md` | Technical | `map`/`flatMap`/`orElse`/`orElseGet`/`orElseThrow` | — |
| 05 | `05-optional-in-apis.md` | Technical | Return type, not fields/params typically | — |
| 06 | `06-optional-misuse.md` | Technical | `get` without check; `Optional` of collections | — |

### Module 19 — Modern Java (Java 21 map)

Folder: `19-modern-java-features/` · Prerequisites: M03, M15, M16. Virtual threads preview only; full M24.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-lts-and-java-versions.md` | Conceptual | LTS vs feature; handbook targets 21; 25 awareness | Appendix version history |
| 02 | `02-java-21-feature-map.md` | Technical | What 21 includes and which module owns each feature | Full reteach |
| 03 | `03-sequenced-collections-recap.md` | Technical | Pointer to M12; any leftover API notes | M12 as source of truth |
| 04 | `04-virtual-threads-preview.md` | Technical | What virtual threads are for | M24 full treatment |
| 05 | `05-features-after-java-21.md` | Technical | Labeled awareness of later releases; not the course target | Adopting 25 in production |
| 06 | `06-preview-and-incubator.md` | Technical | `--enable-preview`; structured concurrency status on 21 | M24 if teaching preview labs |
| 07 | `07-reading-jeps-and-release-notes.md` | Conceptual | How to read a JEP safely | — |

### Module 20 — Java Standard Library

Folder: `20-java-standard-library/` · Prerequisites: M11–M14.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-java-lang-overview.md` | Technical | `Object`, `System`, `Math`, `String` already known | — |
| 02 | `02-math-and-random.md` | Technical | `Math`, `Random`, `RandomGenerator` | Crypto RNG (M43) |
| 03 | `03-objects-and-utility-classes.md` | Technical | `Objects`, `Arrays` recap | — |
| 04 | `04-java-util-beyond-collections.md` | Technical | `Scanner` recap, `UUID`, `Objects` helpers | Date/time (M22) |
| 05 | `05-process-api.md` | Technical | `ProcessBuilder` | DevOps (M48) |
| 06 | `06-serviceloader.md` | Technical | Service loading idea | JPMS (M29) |
| 07 | `07-annotations-introduction.md` | Technical | Declaration vs use; retention preview | Processors (M50) |
| 08 | `08-reflection-introduction.md` | Technical | `Class`; inspect methods; costs/risks | Full reflection (M50) |

### Module 21 — File I/O and Serialization

Folder: `21-file-io-and-serialization/` · Prerequisites: M14, M20.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-io-streams-model.md` | Technical | Byte vs character streams; decorator idea | — |
| 02 | `02-byte-and-character-streams.md` | Technical | `InputStream`/`Reader`; encoding | Charsets (M11) |
| 03 | `03-path-and-files.md` | Technical | `Path`/`Files` read/write | — |
| 04 | `04-directories-and-walking.md` | Technical | List, walk, copy, delete | — |
| 05 | `05-buffering-and-resource-closing.md` | Technical | Buffered I/O; try-with-resources | — |
| 06 | `06-nio-channels-and-buffers.md` | Technical | Channels/buffers overview | Networking (M32) |
| 07 | `07-java-serialization.md` | Deep-dive | `Serializable`; why it is dangerous | Security (M43) |
| 08 | `08-data-formats-and-io-security.md` | Technical | CSV/JSON as formats; path traversal | REST JSON (M38) |

### Module 22 — Date, Time, and Internationalization

Folder: `22-date-time-and-internationalization/` · Prerequisites: M20. Use `java.time` only in new examples.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-java-time.md` | Technical | Why `Date`/`Calendar` failed | Legacy APIs as history only |
| 02 | `02-instant-duration-and-period.md` | Technical | Machine time vs amounts | — |
| 03 | `03-local-date-time.md` | Technical | `LocalDate`/`LocalTime`/`LocalDateTime` | — |
| 04 | `04-zones-and-dst.md` | Technical | `ZonedDateTime`/`ZoneId`; DST gaps/overlaps | — |
| 05 | `05-formatting-and-parsing.md` | Technical | `DateTimeFormatter` | — |
| 06 | `06-locale.md` | Technical | `Locale`; locale-sensitive formatting | — |
| 07 | `07-resourcebundle-and-i18n.md` | Technical | Message bundles; fallback | Spring i18n (M37) |

### Module 23 — Regular Expressions

Folder: `23-regular-expressions/` · Prerequisites: M11. Genuinely smaller topic; 6 chapters still needed for mechanism + API + safety.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-regex-and-when-not.md` | Technical | When regex helps; when a parser is better | — |
| 02 | `02-literals-and-character-classes.md` | Technical | Literals, classes, escapes | — |
| 03 | `03-quantifiers-and-groups.md` | Technical | Greedy/reluctant; capturing groups | — |
| 04 | `04-pattern-and-matcher.md` | Technical | Compile once; `find` vs `matches` | — |
| 05 | `05-replace-split-and-flags.md` | Technical | Replace, split, flags | — |
| 06 | `06-performance-and-catastrophic-backtracking.md` | Technical | Backtracking risk; timeouts as design | Security ReDoS (M43) |

### Module 24 — Concurrency and Multithreading

Folder: `24-concurrency-and-multithreading/` · Prerequisites: M12, M16–M17; M19 VT preview; M29–M31 recommended first.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-concurrency-versus-parallelism.md` | Technical | Overlap vs simultaneous; why threads exist | — |
| 02 | `02-threads-and-runnables.md` | Deep-dive | `Thread`/`Runnable`; start/join | Virtual threads (ch 12) |
| 03 | `03-thread-lifecycle-and-interruption.md` | Technical | States; interrupt; don’t swallow | — |
| 04 | `04-race-conditions.md` | Deep-dive | Shared mutable state; check-then-act | Happens-before (M25) |
| 05 | `05-synchronized.md` | Deep-dive | Intrinsic locks; monitor; reentrancy | JMM of monitors (M25) |
| 06 | `06-volatile-wait-notify.md` | Deep-dive | `volatile` visibility intro; `wait`/`notify` | Full JMM (M25) |
| 07 | `07-atomics.md` | Deep-dive | `AtomicInteger`; CAS idea | VarHandles (M50) |
| 08 | `08-locks-and-conditions.md` | Technical | `ReentrantLock`; `Condition` | — |
| 09 | `09-executors-and-thread-pools.md` | Technical | Pools; shutdown; rejection | Virtual-thread executor (ch 12) |
| 10 | `10-futures-and-completablefuture.md` | Technical | `Future`; `CompletableFuture` pipelines | — |
| 11 | `11-concurrent-collections.md` | Technical | `ConcurrentHashMap`; blocking queues; per-method atomicity | — |
| 12 | `12-virtual-threads.md` | Deep-dive | Java 21 virtual threads; pinning caveats; structured concurrency as **preview on 21** | Later JDK structured concurrency (M19) |

### Module 25 — Java Memory Model

Folder: `25-java-memory-model/` · Prerequisites: M24; stack/heap preview from M04.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-stack-heap-and-references.md` | Deep-dive | Frames vs heap objects; reachability preview | GC (M27) |
| 02 | `02-data-races-and-the-jmm.md` | Deep-dive | What the JMM promises | HotSpot-only folklore |
| 03 | `03-happens-before.md` | Deep-dive | HB rules that programmers actually use | Formal spec reading |
| 04 | `04-visibility-and-reordering.md` | Deep-dive | Why unsynchronized reads go stale | JIT reordering details (M28) |
| 05 | `05-volatile-and-synchronized-in-the-jmm.md` | Deep-dive | How locks/volatile create HB | — |
| 06 | `06-safe-publication.md` | Deep-dive | Publishing objects; unsafe publication | — |
| 07 | `07-final-fields-and-initialization-safety.md` | Deep-dive | Final field semantics | Class init (M26) |

### Module 26 — JVM Internals

Folder: `26-jvm-internals/` · Prerequisites: M01, M25. Label JVMS vs HotSpot.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-jvm-architecture.md` | Deep-dive | Spec machine vs HotSpot | — |
| 02 | `02-compilation-to-bytecode.md` | Deep-dive | `javac` → class file | JIT (M28) |
| 03 | `03-class-loading.md` | Deep-dive | Loaders; parent delegation | JPMS loaders (M29) |
| 04 | `04-linking-and-initialization.md` | Deep-dive | Verify, prepare, resolve, `<clinit>` | — |
| 05 | `05-bytecode-and-execution.md` | Deep-dive | Stack machine; common opcodes | Agents (M50) |
| 06 | `06-runtime-data-areas.md` | Deep-dive | Heap, stacks, metaspace, PC | GC (M27) |
| 07 | `07-native-methods-and-jni-overview.md` | Deep-dive | Native boundary; why FFM exists | FFM (M50) |
| 08 | `08-jvm-diagnostics-introduction.md` | Deep-dive | `jcmd`, thread dumps intro | Full debugging (M31) |

### Module 27 — Garbage Collection

Folder: `27-garbage-collection/` · Prerequisites: M25–M26. HotSpot collectors labeled.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-allocation-and-object-lifetime.md` | Deep-dive | Allocation; why GC exists | — |
| 02 | `02-reachability-and-gc-roots.md` | Deep-dive | Roots; live vs garbage | — |
| 03 | `03-generational-hypothesis.md` | Deep-dive | Young/old; promotion | — |
| 04 | `04-g1.md` | Deep-dive | G1 regions, pauses, typical default | Invented timings |
| 05 | `05-low-pause-collectors.md` | Deep-dive | ZGC / Shenandoah orientation | Vendor-specific tuning |
| 06 | `06-gc-logs-and-tuning.md` | Deep-dive | Read logs; heap sizing mindset | Container limits (M48) |
| 07 | `07-memory-leaks-and-cleaners.md` | Deep-dive | Leak patterns; `Cleaner` vs finalizers | Caching leaks (M46) |

### Module 28 — JIT and Performance

Folder: `28-jit-and-performance/` · Prerequisites: M26–M27.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-interpreter-and-jit.md` | Deep-dive | Why both exist | — |
| 02 | `02-tiered-compilation.md` | Deep-dive | Tiers; warmup | — |
| 03 | `03-deoptimization.md` | Deep-dive | Uncommon traps; why microbenchmarks lie | — |
| 04 | `04-inlining-and-escape-analysis.md` | Deep-dive | Inlining; scalar replacement as concepts | — |
| 05 | `05-jmh.md` | Deep-dive | JMH structure; blackholes; forks | — |
| 06 | `06-profiling.md` | Deep-dive | Sampling vs tracing; JFR intro | Prod observability (M47) |
| 07 | `07-performance-method.md` | Technical | Measure first; don’t micro-optimize | Caching/load (M46) |

### Module 29 — Build Tools and Dependency Management

Folder: `29-build-tools-and-dependency-management/` · Prerequisites: M01, M09, M20. Study **before** M24–M28 and before Spring.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-packages-compile-and-classpath.md` | Technical | Multi-file compile; classpath | — |
| 02 | `02-jars.md` | Technical | JAR layout; manifest; runnable JAR | Boot fat JAR (M37) |
| 03 | `03-maven-introduction.md` | Technical | POM, coordinates, `mvn` lifecycle | — |
| 04 | `04-maven-dependencies-and-plugins.md` | Technical | Scopes; BOMs intro; plugins | Spring Boot plugin (M37) |
| 05 | `05-gradle.md` | Technical | Gradle model vs Maven; Java plugin | — |
| 06 | `06-java-platform-module-system.md` | Technical | `module-info`; exports/requires | Native image modules (M49) |
| 07 | `07-versioning-and-publishing.md` | Technical | SemVer; snapshots; repositories | Enterprise release (M51) |
| 08 | `08-reproducible-builds.md` | Technical | Locking versions; wrapper | CI (M30, M48) |

### Module 30 — Testing and Quality

Folder: `30-testing-and-quality/` · Prerequisites: M14, M29.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-tests.md` | Technical | Arrange/act/assert; what to test | — |
| 02 | `02-junit-5.md` | Technical | Tests, lifecycle, assertions | Spring tests (M37) |
| 03 | `03-assertions-and-lifecycle.md` | Technical | Assertions; setup/teardown | — |
| 04 | `04-parameterized-tests.md` | Technical | Tables of cases | — |
| 05 | `05-test-design.md` | Technical | Boundaries; naming; isolation | — |
| 06 | `06-mockito.md` | Technical | Mocks vs stubs; don’t mock types you own carelessly | — |
| 07 | `07-integration-tests.md` | Technical | Wider tests; Testcontainers idea | JDBC/Spring (M33, M37) |
| 08 | `08-static-analysis-and-ci.md` | Technical | Checkstyle/SpotBugs idea; CI runs tests | Full CI/CD (M48) |

### Module 31 — Debugging and Troubleshooting

Folder: `31-debugging-and-troubleshooting/` · Prerequisites: M01, M14, M30. Dumps deepen after M26 if studied later; usable intro now.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-compiler-errors.md` | Technical | Deepen M01 error reading | — |
| 02 | `02-stack-traces.md` | Technical | Deepen M14 traces; cause chains | — |
| 03 | `03-ide-debugging.md` | Technical | Breakpoints, step, watches | — |
| 04 | `04-jdb.md` | Technical | Command-line debugger | — |
| 05 | `05-logging-for-diagnosis.md` | Technical | `java.util.logging` / SLF4J idea | Observability (M47) |
| 06 | `06-dumps-and-flight-recorder.md` | Deep-dive | Heap/thread dumps; JFR | GC tuning (M27) |
| 07 | `07-production-incidents.md` | Technical | Reproduce, timeline, rollback mindset | SLO incidents (M47) |

### Module 32 — Networking and HTTP

Folder: `32-networking-and-http/` · Prerequisites: M14, M21, M24 recommended.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-network-model.md` | Technical | IP, ports, TCP vs UDP orientation | — |
| 02 | `02-tcp-sockets.md` | Technical | `Socket`/`ServerSocket`; streams | Virtual-thread servers (M24) |
| 03 | `03-udp.md` | Technical | Datagrams; when UDP is used | — |
| 04 | `04-http-model.md` | Technical | Methods, status, headers, bodies | REST design (M38) |
| 05 | `05-httpclient.md` | Technical | Java 11+ `HttpClient` | Spring clients (M37) |
| 06 | `06-jdk-http-server.md` | Technical | `HttpServer` for teaching | Spring MVC (M36–M37) |
| 07 | `07-tls.md` | Technical | HTTPS; certificates at usage level | Crypto internals (M43) |
| 08 | `08-timeouts-and-resilience.md` | Technical | Timeouts, retries caution | Circuit breakers (M44) |

### Module 33 — Databases and JDBC

Folder: `33-databases-and-jdbc/` · Prerequisites: M12, M14, M29. SQL here is **enough to query**. Design SQL is M34.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-relational-model-for-java.md` | Technical | Tables, rows, keys; why JDBC exists | Full SQL (M34) |
| 02 | `02-jdbc-architecture.md` | Technical | Driver, `Connection`, `DataSource` | — |
| 03 | `03-statements.md` | Technical | `Statement`; why it is unsafe for input | — |
| 04 | `04-prepared-statements.md` | Technical | Parameters; SQL injection defense | Security module (M43) |
| 05 | `05-resultset-mapping.md` | Technical | Read rows; null SQL values | JPA mapping (M35) |
| 06 | `06-jdbc-transactions.md` | Technical | Commit/rollback; auto-commit | Isolation depth (M34) |
| 07 | `07-connection-pooling.md` | Technical | Why pools; lifecycle | Spring pool config (M37) |
| 08 | `08-jdbc-pitfalls.md` | Technical | Leaks, mapping bugs, injection | ORM N+1 (M35) |

### Module 34 — SQL and Data Access

Folder: `34-sql-and-data-access/` · Prerequisites: M33. Do not reteach JDBC APIs.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-select-where-order.md` | Technical | Query shape; filtering | — |
| 02 | `02-joins.md` | Technical | Inner/outer joins | JPA relationships (M35) |
| 03 | `03-aggregation.md` | Technical | `GROUP BY`/`HAVING` | Streams grouping (M17) as contrast only |
| 04 | `04-indexes-and-explain.md` | Technical | Indexes; read a plan at intro level | DB-vendor internals |
| 05 | `05-query-design.md` | Technical | Set-based vs row-by-row from Java | — |
| 06 | `06-transactions-and-isolation.md` | Technical | Isolation levels; anomalies | Distributed sagas (M44) |
| 07 | `07-schema-migrations.md` | Technical | Versioned schema change | Flyway/Liquibase in Boot (M37) |
| 08 | `08-sql-versus-orm.md` | Technical | When SQL is clearer than ORM | M35 |

### Module 35 — Hibernate and JPA

Folder: `35-hibernate-and-jpa/` · Prerequisites: M33–M34, M06, M15 records caution.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-orm.md` | Technical | Impedance mismatch; costs | — |
| 02 | `02-entities-and-identity.md` | Technical | `@Entity`, ids, lifecycle states | — |
| 03 | `03-relationships.md` | Technical | One-to-many etc.; owning side | — |
| 04 | `04-fetching-and-n-plus-one.md` | Deep-dive | Lazy/eager; N+1 | — |
| 05 | `05-persistence-context.md` | Deep-dive | Persistence context; flush; dirty checking | — |
| 06 | `06-jpa-transactions.md` | Technical | Transaction boundaries with JPA | Spring `@Transactional` (M36) |
| 07 | `07-caching.md` | Technical | First-level vs second-level cache | Redis (M46) |
| 08 | `08-jpa-performance-pitfalls.md` | Deep-dive | Open session, cartesian products, DTO queries | — |

### Module 36 — Spring Framework

Folder: `36-spring-framework/` · Prerequisites: M08–M09, M29–M30, M32–M35.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-inversion-of-control.md` | Deep-dive | IoC idea before annotations | Boot magic (M37) |
| 02 | `02-dependency-injection-styles.md` | Deep-dive | Constructor vs setter vs field; prefer constructor | — |
| 03 | `03-application-context.md` | Deep-dive | Container, bean definitions, refresh | — |
| 04 | `04-bean-lifecycle.md` | Deep-dive | Init/destroy; aware callbacks | — |
| 05 | `05-bean-scopes.md` | Technical | Singleton vs prototype; request scope preview | Web (M37) |
| 06 | `06-aop-and-proxies.md` | Deep-dive | JDK/CGLIB proxies; pointcuts | Agents (M50) |
| 07 | `07-transactional-proxies.md` | Deep-dive | `@Transactional` via proxies; self-invocation trap | JPA context (M35) |
| 08 | `08-spring-mvc-overview.md` | Technical | DispatcherServlet idea; not Boot-first | Full REST (M38) |
| 09 | `09-spring-data-overview.md` | Technical | Repository idea; what it generates | Query methods depth in Boot apps |
| 10 | `10-testing-spring-without-boot.md` | Technical | Context tests; slice idea | Boot test slices (M37) |

### Module 37 — Spring Boot

Folder: `37-spring-boot/` · Prerequisites: M36, M30.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-boot-versus-spring.md` | Technical | Boot accelerates; does not replace Spring | — |
| 02 | `02-starters-and-autoconfiguration.md` | Deep-dive | Starters; conditionals; failure analysis | — |
| 03 | `03-boot-project-structure.md` | Technical | Main class, packages, fat JAR | — |
| 04 | `04-configuration-properties.md` | Technical | `application.yml`; `@ConfigurationProperties` | — |
| 05 | `05-profiles.md` | Technical | Profiles; env-specific config | Cloud config (M49) |
| 06 | `06-web-layer-and-validation.md` | Technical | Controllers; Bean Validation | REST design (M38) |
| 07 | `07-actuator.md` | Technical | Health/metrics endpoints | Full observability (M47) |
| 08 | `08-boot-testing-and-packaging.md` | Technical | `@SpringBootTest`; slices; packaging | Deploy (M48) |

### Module 38 — REST API Development

Folder: `38-rest-api-development/` · Prerequisites: M32, M37.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-resources-and-representations.md` | Technical | Resources, URIs, representations | — |
| 02 | `02-http-semantics.md` | Technical | Safe/idempotent methods; status codes | — |
| 03 | `03-dtos-and-mapping.md` | Technical | Don’t leak entities | JPA entities (M35) |
| 04 | `04-validation.md` | Technical | Request validation; 400s | — |
| 05 | `05-error-model.md` | Technical | Problem details; consistent errors | — |
| 06 | `06-versioning-and-pagination.md` | Technical | Versioning; page/cursor | — |
| 07 | `07-openapi.md` | Technical | Contract-first docs | — |
| 08 | `08-api-testing.md` | Technical | HTTP tests; contract tests intro | Security tests (M39, M43) |

### Module 39 — Authentication and Authorization

Folder: `39-authentication-and-authorization/` · Prerequisites: M32, M36–M38, M43 recommended before production.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-authentication-versus-authorization.md` | Technical | Who vs what | — |
| 02 | `02-password-hashing.md` | Technical | Never store plaintext; adaptive hashes | Crypto internals (M43) |
| 03 | `03-sessions.md` | Technical | Server sessions; cookies | — |
| 04 | `04-jwt.md` | Technical | Signed tokens; pitfalls | — |
| 05 | `05-oauth2-and-oidc.md` | Technical | Delegated auth orientation | Full IdP products |
| 06 | `06-spring-security-filter-chain.md` | Deep-dive | Filter chain; security context | — |
| 07 | `07-method-security.md` | Technical | Method annotations; why they can be skipped | AOP (M36) |
| 08 | `08-csrf-and-cors.md` | Technical | Browser threats at API boundary | OWASP depth (M43) |

### Module 40 — Backend Architecture

Folder: `40-backend-architecture/` · Prerequisites: M09, M36–M38.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-layered-architecture.md` | Technical | Layers; dependency direction | — |
| 02 | `02-hexagonal-architecture.md` | Technical | Ports/adapters | — |
| 03 | `03-ddd-basics.md` | Technical | Ubiquitous language; entities vs values | — |
| 04 | `04-bounded-contexts.md` | Technical | Context maps intro | Microservices (M44) |
| 05 | `05-modular-monolith.md` | Technical | Modules inside one deployable | JPMS optional |
| 06 | `06-microservices-tradeoffs.md` | Technical | When not to split | M44 depth |
| 07 | `07-application-services.md` | Technical | Use cases; transactions | — |
| 08 | `08-evolutionary-design.md` | Technical | Change without big-bang rewrite | M51 migrations |

### Module 41 — Design Patterns

Folder: `41-design-patterns/` · Prerequisites: M05–M09. **SOLID lives in M42**, not here.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-patterns.md` | Technical | Patterns as named trade-offs | — |
| 02 | `02-factory-and-singleton.md` | Technical | Creation; singleton hazards | DI (M36) |
| 03 | `03-builder-and-prototype.md` | Technical | Builders; copy | Records (M15) |
| 04 | `04-adapter-and-decorator.md` | Technical | Wrapping APIs | I/O decorators (M21) |
| 05 | `05-facade-and-composite.md` | Technical | Simplify; tree structures | — |
| 06 | `06-strategy-and-template-method.md` | Technical | Vary algorithm | Lambdas as strategy (M16) |
| 07 | `07-observer-and-command.md` | Technical | Events; commands | Messaging (M45) |
| 08 | `08-pattern-misuse.md` | Technical | Pattern fever; need before name | Anti-patterns (M42) |

### Module 42 — Clean Code and SOLID

Folder: `42-clean-code-and-solid/` · Prerequisites: M09, M14, M30. Complements M41.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-naming-and-readability.md` | Technical | Names, layout, intent | — |
| 02 | `02-functions-and-comments.md` | Technical | Small functions; comments that earn their place | M04 |
| 03 | `03-refactoring.md` | Technical | Behavior-preserving change; tests first | — |
| 04 | `04-solid-deep-dive.md` | Technical | SOLID with Java examples; deepen M07 LSP | — |
| 05 | `05-code-smells.md` | Technical | Common smells | — |
| 06 | `06-anti-patterns.md` | Technical | God object, anemic model, etc. | — |
| 07 | `07-code-review.md` | Technical | Review for design, not taste | — |

### Module 43 — Security

Folder: `43-security/` · Prerequisites: M21, M32–M34, M38–M39.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-threat-modeling.md` | Technical | Assets, attackers, trust boundaries | — |
| 02 | `02-owasp-for-java.md` | Technical | OWASP Top 10 mapped to Java apps | — |
| 03 | `03-injection.md` | Technical | SQL/command injection; parameterization | JDBC (M33) |
| 04 | `04-xss-csrf-ssrf.md` | Technical | Browser and server request forgery | Auth (M39) |
| 05 | `05-cryptography-basics.md` | Technical | Hash vs encrypt; don’t invent crypto | — |
| 06 | `06-tls-and-secrets.md` | Technical | TLS usage; secret storage | K8s secrets (M49) |
| 07 | `07-deserialization-and-supply-chain.md` | Deep-dive | Serialization risk; dependency CVEs | M21, M29 |
| 08 | `08-security-testing.md` | Technical | Tests, scans, dependency checks | — |

### Module 44 — Microservices and Distributed Systems

Folder: `44-microservices-and-distributed-systems/` · Prerequisites: M24, M32, M38, M40.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-distributed-fallacies.md` | Technical | Network is not reliable/local | — |
| 02 | `02-service-boundaries.md` | Technical | Split by capability | DDD (M40) |
| 03 | `03-sync-versus-async-communication.md` | Technical | HTTP vs messages | M45 |
| 04 | `04-timeouts-retries-and-backoff.md` | Technical | Retry storms | — |
| 05 | `05-circuit-breakers.md` | Technical | Fail fast; half-open | — |
| 06 | `06-consistency-models.md` | Technical | Strong vs eventual | — |
| 07 | `07-sagas.md` | Technical | Compensating actions | Messaging (M45) |
| 08 | `08-distributed-tracing-introduction.md` | Technical | Trace ids across services | Full OTel (M47) |

### Module 45 — Messaging and Event-Driven Systems

Folder: `45-messaging-and-event-driven-systems/` · Prerequisites: M24, M44.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-messaging.md` | Technical | Decouple time and availability | — |
| 02 | `02-queues-versus-logs.md` | Technical | Work queues vs event logs | — |
| 03 | `03-kafka.md` | Technical | Topics, partitions, consumer groups | Cluster ops |
| 04 | `04-rabbitmq.md` | Technical | Exchanges/queues orientation | — |
| 05 | `05-delivery-guarantees.md` | Technical | At-most/least/exactly; duplicates | — |
| 06 | `06-outbox-pattern.md` | Technical | DB + outbox | — |
| 07 | `07-idempotent-consumers.md` | Technical | Dedup keys | — |

### Module 46 — Caching and Performance Engineering

Folder: `46-caching-and-performance/` · Prerequisites: M33–M35, M28, M32.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-why-cache.md` | Technical | Hit/miss; stale data | — |
| 02 | `02-local-caches.md` | Technical | In-process caches; size/TTL | Concurrent maps (M24) |
| 03 | `03-redis.md` | Technical | Redis as remote cache | Cluster ops |
| 04 | `04-invalidation.md` | Technical | TTL vs explicit invalidation | — |
| 05 | `05-cache-stampede.md` | Technical | Thundering herd | — |
| 06 | `06-http-caching.md` | Technical | Cache-Control, ETag | REST (M38) |
| 07 | `07-load-testing-and-capacity.md` | Technical | Load vs stress; no fake numbers | SLOs (M47) |

### Module 47 — Observability and Monitoring

Folder: `47-observability-and-monitoring/` · Prerequisites: M31, M37, M44.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-logging.md` | Technical | Structured logs; levels; PII | — |
| 02 | `02-metrics.md` | Technical | Counters/gauges/histograms | — |
| 03 | `03-tracing.md` | Technical | Spans; context propagation | M44 intro |
| 04 | `04-correlation.md` | Technical | Request ids across logs/metrics/traces | — |
| 05 | `05-opentelemetry.md` | Technical | OTel model for Java | Vendor APM products |
| 06 | `06-prometheus.md` | Technical | Pull metrics; Boot/Micrometer | — |
| 07 | `07-slos-and-incidents.md` | Technical | SLI/SLO; error budgets | Incident command depth |

### Module 48 — DevOps and Deployment

Folder: `48-devops-and-deployment/` · Prerequisites: M26–M30, M37–M38.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-packaging-the-jvm.md` | Technical | JRE images; flags | Native (M49) |
| 02 | `02-containers-and-the-jvm.md` | Technical | cgroups; heap vs container memory | K8s (M49) |
| 03 | `03-continuous-integration.md` | Technical | Build/test gates | M30 CI intro |
| 04 | `04-continuous-delivery.md` | Technical | Artifacts; environments | — |
| 05 | `05-deployment-strategies.md` | Technical | Rolling, blue/green, canary | — |
| 06 | `06-config-and-secrets-in-deploy.md` | Technical | 12-factor config | M43, M49 |
| 07 | `07-rollback.md` | Technical | Forward fix vs rollback | — |

### Module 49 — Cloud and Containerization

Folder: `49-cloud-and-containerization/` · Prerequisites: M37–M40, M48.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-cloud-native-java.md` | Technical | What “cloud native” means for JVM apps | — |
| 02 | `02-twelve-factor.md` | Technical | Config, logs, disposability | — |
| 03 | `03-kubernetes-objects.md` | Technical | Pod, Deployment, Service | Cluster admin |
| 04 | `04-probes-and-resources.md` | Technical | Liveness/readiness; CPU/memory | GC in containers (M27, M48) |
| 05 | `05-service-networking.md` | Technical | Ingress; service DNS | Mesh products |
| 06 | `06-graalvm-native-image.md` | Deep-dive | Closed-world; reflection config | M50 reflection |
| 07 | `07-cost-and-operations.md` | Technical | Rightsizing; JVM in cloud | — |

### Module 50 — Advanced Java

Folder: `50-advanced-java/` · Prerequisites: M13, M16, M20, M25–M26, M29, M36.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-reflection.md` | Deep-dive | `Class`/`Method`; access; costs | M20 intro |
| 02 | `02-annotations-and-processing.md` | Deep-dive | Retention; processors overview | — |
| 03 | `03-dynamic-proxies.md` | Deep-dive | `Proxy`; invocation handlers | Spring AOP (M36) |
| 04 | `04-method-handles.md` | Deep-dive | `MethodHandle`; lookup | — |
| 05 | `05-varhandles.md` | Deep-dive | VarHandle vs atomics | M24 |
| 06 | `06-foreign-function-and-memory.md` | Deep-dive | FFM on 21; arenas | JNI (M26) |
| 07 | `07-bytecode-and-agents.md` | Deep-dive | Instrumentation; `premain` | M26 bytecode |
| 08 | `08-invokedynamic.md` | Deep-dive | `invokedynamic`; lambdas/string concat | — |

### Module 51 — Enterprise Java

Folder: `51-enterprise-java/` · Prerequisites: M29–M30, M38–M40, M43, M46–M49.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-large-codebases.md` | Technical | Ownership; build graph; boundaries | — |
| 02 | `02-module-boundaries.md` | Technical | API vs internals | JPMS (M29) |
| 03 | `03-compatibility.md` | Technical | Binary vs source compatibility | — |
| 04 | `04-migrations.md` | Technical | JDK/Spring upgrades; expand-contract | — |
| 05 | `05-release-engineering.md` | Technical | Versioning; changelogs; support windows | — |
| 06 | `06-production-readiness.md` | Technical | Checklists: SLOs, backups, runbooks | M47 |
| 07 | `07-governance.md` | Technical | Dependencies; security review cadence | — |

### Module 52 — Interview Preparation

Folder: `52-interview-preparation/` · Prerequisites: Mapped chapters; not a substitute for teaching modules.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-how-to-interview.md` | Conceptual | How to explain, not recite | — |
| 02 | `02-core-java-interviews.md` | Technical | Types, strings, exceptions | M02, M11, M14 |
| 03 | `03-oop-and-collections-interviews.md` | Technical | equals/hashCode, collections, generics | M06, M12, M13 |
| 04 | `04-concurrency-interviews.md` | Technical | Races, locks, executors | M24–M25 |
| 05 | `05-jvm-and-gc-interviews.md` | Technical | Class loading, GC, JIT | M26–M28 |
| 06 | `06-spring-and-backend-interviews.md` | Technical | DI, transactions, REST | M36–M38 |
| 07 | `07-system-design-interviews.md` | Technical | Scope, APIs, data, scale | M40, M44 |
| 08 | `08-behavioral-and-tradeoffs.md` | Technical | Trade-off stories from real constraints | — |

### Module 53 — Practical Projects

Folder: `53-projects/` · Prerequisites: Per spec. Specs only; no fake full implementations.

| # | File | Profile | Teach now | Defer |
|---|------|---------|-----------|-------|
| 01 | `01-cli-expense-tracker.md` | Technical | Files, collections, exceptions, CLI | JDBC |
| 02 | `02-student-gradebook-cli.md` | Technical | OOP, validation, persistence to disk | DB |
| 03 | `03-library-catalog-jdbc.md` | Technical | SQL + JDBC + transactions | JPA |
| 04 | `04-bookmark-api-jdk-http.md` | Technical | HTTP without Spring | Boot |
| 05 | `05-concurrent-download-scheduler.md` | Technical | Executors/virtual threads, timeouts | Distributed |
| 06 | `06-layered-inventory-service.md` | Technical | Layers, tests, JDBC or JPA | Microservices |
| 07 | `07-modular-order-platform.md` | Technical | Modules/boundaries, messaging optional | K8s required? no |
| 08 | `08-production-readiness-capstone.md` | Technical | Security, observability, deploy checklist | — |

## First chapter after this map is accepted

The map is accepted. The user skipped Module 00. Phase 3 starts at `01-java-getting-started/01-what-is-java.md`. Module 00 remains the Track A prerequisite in this roadmap and stays `Not started` until rewritten.

## Appendix

See [appendix/README.md](appendix/README.md). Comparisons (Java vs Go/C#/Python) supplement Java learning; they are not prerequisites.
