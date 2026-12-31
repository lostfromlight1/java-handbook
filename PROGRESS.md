# Progress Tracker

**Target Java version:** 21 LTS  
**Validation JDK (rebuild):** Oracle JDK 21.0.9 (`javac 21.0.9`)  
**Last updated:** 2026-12-31 (Phase 3/4: Module 08 chapters 01–09 and assessment Completed on Oracle JDK 21.0.9. Next: Module 09 chapter 01.)

## Status values

`Not started` · `In progress` · `Drafted` · `Needs review` · `Needs revision` · `Completed`

Only mark `Completed` after the depth gate, Mandatory Depth Review, presentation quality, and checklist in `DOCUMENTATION-STANDARDS.md` pass.

---

## Infrastructure

| Item | Status | Notes |
|------|--------|-------|
| Repository structure | Completed | Modules 00–53 indexes; examples; assessments; projects |
| DOCUMENTATION-STANDARDS.md | Completed | Phase 1 rebuild 2026-12-28 |
| README / CONTRIBUTING / GLOSSARY / REFERENCES | In progress | README start-here updated for the new map; CONTRIBUTING still describes the pre-rebuild deepen workflow |
| LEARNING-ROADMAP.md | Completed | Phase 2 dense map accepted 2026-12-28; Module 00 skipped for now |
| Templates | Completed | Chapter template updated in phase 1 |
| Cursor rules | Completed | 2026-12-28 rebuild workflow |
| Cursor agents | Completed | curriculum-architect, java-instructor, java-internals-researcher, documentation-reviewer, backend-engineer |
| java-documentation skill | Completed | 2026-12-28 speed pipeline and rebuild plan |
| Rebuild plan | In progress | Phase 3/4: Modules 01–08 Completed; next Module 09 chapter 01 |
| Pre-rebuild chapters | Historical | Delete old chapter files as rewritten replacements land. Modules 01–08 old chapter files removed as each rewrite began. Later modules still have old files until rewritten |
| Diagnostic framework | Completed | README + scoring + area index (pre-rebuild; remap after rewritten chapters exist) |
| appendix/java-version-history.md | Completed | Pre-rebuild appendix; not rewritten in phase 2 |
| Git initialized | Completed | Local only; no remote required |

---

## Appendix

Appendix files are out of scope for the rebuild until a later pass. Status below is historical, not a claim that comparisons already match the new chapter map.

| Document | Status | Review | Outstanding |
|----------|--------|--------|-------------|
| java-version-history.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| java-quick-reference.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| jvm-reference.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| common-errors.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| interview-glossary.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| java-vs-go.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| java-vs-csharp.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |
| java-vs-python.md | Completed | Historical pre-rebuild 2026-11-11 | Remap links after new chapters exist |

---

## Pre-rebuild archive

Before 2026-12-28, `PROGRESS.md` listed Modules 00–53 as `Completed` under the old thin curriculum (typically 2–5 chapters per module). Those old `Completed` rows are **historical**. Old chapter files are deleted as each rewritten replacement lands. Modules 00 and 09–53 still keep old files until that module is rewritten.

Do not copy old Completed rows forward. Rewrite each module one chapter at a time after the map is accepted.

**New map:** 455 planned chapters across 54 modules. All rows below are `Not started`.

---

## Module 00 — Programming Foundations

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-what-is-programming.md` | Conceptual | Not started | — | Teach now: Programs, instructions, input/process/output, what a developer does |
| `02-how-computers-execute-programs.md` | Conceptual | Not started | — | Teach now: CPU, memory, fetch/execute, compiled vs interpreted at orientation level |
| `03-source-compilation-and-runtime.md` | Conceptual | Not started | — | Teach now: Source → compiler → runnable artifact → runtime; errors vs crashes |
| `04-command-line-and-files.md` | Conceptual | Not started | — | Teach now: Terminal, paths, files vs folders, running a command |
| `05-algorithms-and-problem-solving.md` | Conceptual | Not started | — | Teach now: Steps, decomposition, correctness, worked examples without Java |
| `06-data-values-and-structures.md` | Conceptual | Not started | — | Teach now: Values, names, lists/maps as ideas, why structure matters |
| `07-complexity-introduction.md` | Conceptual | Not started | — | Teach now: “How work grows,” linear vs nested loops as cost, not Big-O proofs |
| `08-debugging-and-correctness.md` | Conceptual | Not started | — | Teach now: Bugs, expected vs actual, reading a failure, testing as checking |
| `09-languages-and-why-java.md` | Conceptual | Not started | — | Teach now: Why languages exist; Java’s role (portable, typed, ecosystem) |
| `10-worked-problem-walkthrough.md` | Conceptual | Not started | — | Teach now: One full problem: understand → plan → trace → check |
| [Module assessment](assessments/module-assessments/00-programming-foundations-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 00 status:** Not started (10 planned chapters)  
**Next recommended:** wait for map acceptance, then Module 00 chapter 01.

---

## Module 01 — Introduction to Java

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-what-is-java.md](01-java-getting-started/01-what-is-java.md) | Conceptual | Completed | Reviewer pass 2026-12-28; blockers patched. Verified on Oracle JDK 21.0.9 | — |
| [02-history-and-design-philosophy.md](01-java-getting-started/02-history-and-design-philosophy.md) | Conceptual | Completed | Reviewer pass 2026-12-28; Java 1.0 date patched. Verified HistoryRuntime | — |
| [03-java-versus-other-languages.md](01-java-getting-started/03-java-versus-other-languages.md) | Conceptual | Completed | Reviewer pass 2026-12-28. Verified JavaOnItsOwnTerms; other-language snippets Illustrative | — |
| [04-jdk-jre-and-jvm.md](01-java-getting-started/04-jdk-jre-and-jvm.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified JdkRuntimeJvm + javap excerpt | — |
| [05-installing-jdk-21.md](01-java-getting-started/05-installing-jdk-21.md) | Conceptual | Completed | Reviewer pass 2026-12-28. Verified install checks on Oracle JDK 21.0.9 | — |
| [06-javac-java-and-jshell.md](01-java-getting-started/06-javac-java-and-jshell.md) | Technical | Completed | Reviewer pass 2026-12-28; JShell transcript patched. Verified compile/run + jshell | — |
| [07-first-program-and-main.md](01-java-getting-started/07-first-program-and-main.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified FirstProgram with and without args | — |
| [08-packages-classpath-and-project-layout.md](01-java-getting-started/08-packages-classpath-and-project-layout.md) | Technical | Completed | Reviewer pass 2026-12-28; sources taught, ternary removed. Verified packages-layout | — |
| [09-compiler-errors-and-reading-programs.md](01-java-getting-started/09-compiler-errors-and-reading-programs.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified ReadPrograms + javac error transcripts | — |
| [Module assessment](assessments/module-assessments/01-java-getting-started-assessment.md) | — | Completed | Rewritten for chapters 01–09; solutions separate | — |

**Module 01 status:** Completed (9 of 9 rewritten chapters + assessment)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 02 — Java Fundamentals

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-identifiers-keywords-and-comments.md](02-java-fundamentals/01-identifiers-keywords-and-comments.md) | Conceptual | Completed | Reviewer pass 2026-12-28; char-literal and yield explain-before-use patched. Verified IdentifiersKeywordsComments + javac traps | — |
| [02-primitive-types.md](02-java-fundamentals/02-primitive-types.md) | Technical | Completed | Reviewer pass 2026-12-28; cast/BYTES explain-before-use and type-table markdown patched. Verified PrimitiveTypes + javac errors | — |
| [03-literals-and-variables.md](02-java-fundamentals/03-literals-and-variables.md) | Technical | Completed | Reviewer pass 2026-12-28; initialization vs assignment definitions patched. Verified LiteralsAndVariables + javac errors | — |
| [04-numeric-types-and-overflow.md](02-java-fundamentals/04-numeric-types-and-overflow.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified NumericTypesOverflow + integer divide-by-zero runtime failure | — |
| [05-booleans-chars-and-unicode.md](02-java-fundamentals/05-booleans-chars-and-unicode.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified BooleansCharsUnicode + javac traps | — |
| [06-strings-introduction.md](02-java-fundamentals/06-strings-introduction.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified StringsIntroduction + null NPE + javac trap | — |
| [07-type-conversion-and-casting.md](02-java-fundamentals/07-type-conversion-and-casting.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified TypeConversionCasting + parseInt failure + javac traps | — |
| [08-operators-and-expressions.md](02-java-fundamentals/08-operators-and-expressions.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified OperatorsExpressions + javac traps | — |
| [09-var-and-type-inference.md](02-java-fundamentals/09-var-and-type-inference.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified VarTypeInference + javac traps + array/for probes | — |
| [10-final-and-constants.md](02-java-fundamentals/10-final-and-constants.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified FinalAndConstants + javac traps | — |
| [11-scope-shadowing-and-blocks.md](02-java-fundamentals/11-scope-shadowing-and-blocks.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified ScopeShadowingBlocks + javac traps | — |
| [12-console-input-and-output.md](02-java-fundamentals/12-console-input-and-output.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified ConsoleIo + probes + runtime/javac failures | — |
| [13-wrapper-types-and-boxing.md](02-java-fundamentals/13-wrapper-types-and-boxing.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified WrapperBoxing + probes + unbox NPE + javac traps | — |
| [14-statements-expressions-and-blocks.md](02-java-fundamentals/14-statements-expressions-and-blocks.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified StatementsExpressionsBlocks + if(false) + javac traps | — |
| [Module assessment](assessments/module-assessments/02-java-fundamentals-assessment.md) | — | Completed | Rewritten for chapters 01–14; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 02 status:** Completed (14 of 14 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 03 — Control Flow

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-boolean-conditions.md](03-control-flow/01-boolean-conditions.md) | Technical | Completed | Reviewer pass 2026-12-28; precedence and NaN cite patched. Verified BooleanConditions + javac traps + unbox NPE | — |
| [02-if-else.md](03-control-flow/02-if-else.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified IfElse + javac traps | — |
| [03-nested-and-else-if.md](03-control-flow/03-nested-and-else-if.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified NestedElseIf + javac traps | — |
| [04-switch-statements.md](03-control-flow/04-switch-statements.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified SwitchStatements + javac traps + null selector NPE | — |
| [05-switch-expressions.md](03-control-flow/05-switch-expressions.md) | Technical | Completed | Reviewer Needs revision, then re-review pass 2026-12-28; MatchException residual scoped to switch expressions and enhanced statements. Verified SwitchExpressions + javac traps + null selector NPE | — |
| [06-while-and-do-while.md](03-control-flow/06-while-and-do-while.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified WhileDoWhile + javac traps | — |
| [07-for-loops.md](03-control-flow/07-for-loops.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified ForLoops + javac traps | — |
| [08-enhanced-for.md](03-control-flow/08-enhanced-for.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified EnhancedFor + javac traps + null array NPE | — |
| [09-break-continue-and-labels.md](03-control-flow/09-break-continue-and-labels.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified BreakContinueLabels + javac traps | — |
| [10-pattern-matching-in-switch-intro.md](03-control-flow/10-pattern-matching-in-switch-intro.md) | Technical | Completed | Reviewer pass 2026-12-28; `case null, default` ordering confirmed against JLS §14.11.1 and javac. Verified PatternMatchingSwitch + javac traps + null selector NPE | — |
| [Module assessment](assessments/module-assessments/03-control-flow-assessment.md) | — | Completed | Rewritten for chapters 01–10; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 03 status:** Completed (10 of 10 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 04 — Methods

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-method-declarations.md](04-methods-and-functions/01-method-declarations.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified MethodDeclarations + javac traps | — |
| [02-parameters-and-return-values.md](04-methods-and-functions/02-parameters-and-return-values.md) | Technical | Completed | Reviewer pass 2026-12-28. Verified ParametersAndReturns + javac traps | — |
| [03-overloading.md](04-methods-and-functions/03-overloading.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Overloading + javac traps | — |
| [04-varargs.md](04-methods-and-functions/04-varargs.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Varargs + javac traps + NullVarargs | — |
| [05-recursion.md](04-methods-and-functions/05-recursion.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Recursion + overflow demos | — |
| [06-pass-by-value.md](04-methods-and-functions/06-pass-by-value.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified PassByValue | — |
| [07-stack-frames-and-call-stack.md](04-methods-and-functions/07-stack-frames-and-call-stack.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified CallStack + Overflow | — |
| [08-static-and-instance-methods.md](04-methods-and-functions/08-static-and-instance-methods.md) | Technical | Completed | Reviewer pass 2026-12-29; JLS citation and NPE demo explanation patched; re-review passed. Verified StaticAndInstance + javac traps | — |
| [09-method-contracts-and-javadoc.md](04-methods-and-functions/09-method-contracts-and-javadoc.md) | Technical | Completed | Reviewer pass 2026-12-29; unchecked-throw cost and public javadoc helpers patched; re-review passed. Verified Contracts + javadoc | — |
| [10-method-design.md](04-methods-and-functions/10-method-design.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified MethodDesign | — |
| [Module assessment](assessments/module-assessments/04-methods-and-functions-assessment.md) | — | Completed | Rewritten for chapters 01–10; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 04 status:** Completed (10 of 10 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 05 — Object-Oriented Programming

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-why-object-oriented-programming.md](05-object-oriented-programming/01-why-object-oriented-programming.md) | Technical | Completed | Reviewer pass 2026-12-29; in-chapter Account snippet patched; re-review passed. Verified WhyObjects | — |
| [02-objects-state-and-behavior.md](05-object-oriented-programming/02-objects-state-and-behavior.md) | Technical | Completed | Reviewer Needs revision; in-chapter Counter snippet patched; re-review passed. Verified ObjectState | — |
| [03-classes-as-blueprints.md](05-object-oriented-programming/03-classes-as-blueprints.md) | Technical | Completed | Reviewer Needs revision; Account snippets and local-variable semantics patched; re-review passed. Verified ClassBlueprints | — |
| [04-messages-and-method-calls-on-objects.md](05-object-oriented-programming/04-messages-and-method-calls-on-objects.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Messages | — |
| [05-encapsulation-introduction.md](05-object-oriented-programming/05-encapsulation-introduction.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Encapsulation + BrokenPrivateField javac | — |
| [06-abstraction-introduction.md](05-object-oriented-programming/06-abstraction-introduction.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Abstraction | — |
| [07-inheritance-introduction.md](05-object-oriented-programming/07-inheritance-introduction.md) | Technical | Completed | Reviewer Needs revision; TransactionLog constructor patched; re-review passed. Verified Inheritance | — |
| [08-polymorphism-introduction.md](05-object-oriented-programming/08-polymorphism-introduction.md) | Technical | Completed | Reviewer Needs revision; teaching comments patched; re-review passed. Verified Polymorphism | — |
| [09-composition-and-relationships-introduction.md](05-object-oriented-programming/09-composition-and-relationships-introduction.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Composition | — |
| [Module assessment](assessments/module-assessments/05-object-oriented-programming-assessment.md) | — | Completed | Rewritten for chapters 01–09; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 05 status:** Completed (9 of 9 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 06 — Classes and Objects

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-class-declarations-and-members.md](06-classes-and-objects/01-class-declarations-and-members.md) | Technical | Completed | Reviewer Needs revision; JLS §8.2 style claim and example header patched; re-review passed. Verified ClassMembers + BrokenPublicFileName javac | — |
| [02-fields-and-object-state.md](06-classes-and-objects/02-fields-and-object-state.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified FieldState + BrokenBlankFinal javac | — |
| [03-instance-methods-and-this.md](06-classes-and-objects/03-instance-methods-and-this.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified ThisDemo + BrokenAssignThis javac | — |
| [04-constructors.md](06-classes-and-objects/04-constructors.md) | Technical | Completed | Reviewer Needs revision; compile-time overload selection wording patched; re-review passed. Verified Constructors + javac traps | — |
| [05-initialization-order.md](06-classes-and-objects/05-initialization-order.md) | Technical | Completed | Reviewer Needs revision; recursive class-initialization wording patched. Verified InitOrder + BrokenForwardReference javac | — |
| [06-static-members.md](06-classes-and-objects/06-static-members.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified StaticMembers + BrokenStaticAccess javac | — |
| [07-nested-and-inner-classes.md](06-classes-and-objects/07-nested-and-inner-classes.md) | Technical | Completed | Reviewer Needs revision; builder example and member-class rule patched; re-review passed. Verified NestedClasses + BrokenInnerFromStatic javac | — |
| [08-local-and-anonymous-classes.md](06-classes-and-objects/08-local-and-anonymous-classes.md) | Technical | Completed | Reviewer Needs revision; anonymous-class finality, capture trace, and example context patched; re-review passed. Verified LocalClasses + BrokenCapture javac | — |
| [09-immutability.md](06-classes-and-objects/09-immutability.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Immutability + BrokenFinalMutation javac | — |
| [10-object-identity-equals-and-hashcode.md](06-classes-and-objects/10-object-identity-equals-and-hashcode.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Equality + BrokenEqualsOverride javac | — |
| [11-tostring-and-object-methods.md](06-classes-and-objects/11-tostring-and-object-methods.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified ObjectMethods + BrokenToStringAccess javac | — |
| [12-copying-and-defensive-copies.md](06-classes-and-objects/12-copying-and-defensive-copies.md) | Technical | Completed | Reviewer pass 2026-12-29. Verified Copying + BrokenCloneCall javac | — |
| [Module assessment](assessments/module-assessments/06-classes-and-objects-assessment.md) | — | Completed | Rewritten for chapters 01–12; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 06 status:** Completed (12 of 12 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 07 — Inheritance and Polymorphism

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-extends-and-subclassing.md](07-inheritance-and-polymorphism/01-extends-and-subclassing.md) | Technical | Completed | Reviewer pass 2026-12-30. Verified Subclassing + javac traps | — |
| [02-super-and-constructor-chaining.md](07-inheritance-and-polymorphism/02-super-and-constructor-chaining.md) | Technical | Completed | Reviewer pass 2026-12-30; static-context `super.method` claim patched. Verified SuperChaining + javac traps | — |
| [03-overriding-versus-overloading.md](07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) | Technical | Completed | Reviewer pass 2026-12-31; §4.3 `label(String)` table row patched. Verified OverrideRules + javac traps | — |
| [04-final-classes-and-methods.md](07-inheritance-and-polymorphism/04-final-classes-and-methods.md) | Technical | Completed | Reviewer pass 2026-12-31. Verified FinalExtension + javac traps | — |
| [05-abstract-classes.md](07-inheritance-and-polymorphism/05-abstract-classes.md) | Technical | Completed | Reviewer pass 2026-12-31; PremiumAccount comment patched. Verified AbstractAccounts + javac traps | — |
| [06-the-object-class.md](07-inheritance-and-polymorphism/06-the-object-class.md) | Technical | Completed | Reviewer pass 2026-12-31; contract restatement and transitivity wording patched. Verified ObjectHierarchy + javac trap | — |
| [07-dynamic-dispatch.md](07-inheritance-and-polymorphism/07-dynamic-dispatch.md) | Technical | Completed | Reviewer pass 2026-12-31. Verified DispatchDemo + javap listing | — |
| [08-liskov-substitution.md](07-inheritance-and-polymorphism/08-liskov-substitution.md) | Technical | Completed | Reviewer pass 2026-12-31. Verified SubstitutionDemo | — |
| [09-sealed-classes-introduction.md](07-inheritance-and-polymorphism/09-sealed-classes-introduction.md) | Technical | Completed | Reviewer pass 2026-12-31. Verified SealedAccounts + javac traps | — |
| [Module assessment](assessments/module-assessments/07-inheritance-and-polymorphism-assessment.md) | — | Completed | Rewritten for chapters 01–09; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 07 status:** Completed (9 of 9 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 08 — Interfaces and Abstraction

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| [01-why-interfaces.md](08-interfaces-and-abstraction/01-why-interfaces.md) | Technical | Completed | Reviewer pass 2026-12-31; CashPayment constructor mismatch patched. Verified WhyInterfaces + javac traps | — |
| [02-declaring-and-implementing-interfaces.md](08-interfaces-and-abstraction/02-declaring-and-implementing-interfaces.md) | Technical | Completed | Reviewer pass 2026-12-31; sealed-interface modifier rules patched. Verified DeclareImplement + javac traps | — |
| [03-multiple-interfaces.md](08-interfaces-and-abstraction/03-multiple-interfaces.md) | Technical | Completed | Reviewer pass 2026-12-31; signature wording and AuditedCardPayment snippet patched. Verified MultipleInterfaces + javac traps | — |
| [04-default-methods.md](08-interfaces-and-abstraction/04-default-methods.md) | Technical | Completed | Reviewer pass 2026-12-31; runtime lookup mechanism patched. Verified DefaultMethods + javac traps | — |
| [05-static-and-private-interface-methods.md](08-interfaces-and-abstraction/05-static-and-private-interface-methods.md) | Technical | Completed | Reviewer pass 2026-12-31; static-call and same-signature claims patched. Verified StaticPrivateMethods + javac traps | — |
| [06-functional-interfaces-introduction.md](08-interfaces-and-abstraction/06-functional-interfaces-introduction.md) | Technical | Completed | Reviewer pass 2026-12-31; MinimumAmount snippet patched. Verified FunctionalInterfaces + javac traps | — |
| [07-marker-interfaces.md](08-interfaces-and-abstraction/07-marker-interfaces.md) | Technical | Completed | Reviewer pass 2026-12-31; annotation, Cloneable, and Chapter 06 citation patched. Verified MarkerInterfaces + javac traps | — |
| [08-interfaces-versus-abstract-classes.md](08-interfaces-and-abstraction/08-interfaces-versus-abstract-classes.md) | Technical | Completed | Reviewer pass 2026-12-31. Verified InterfacesVsAbstract + javac traps | — |
| [09-api-design-with-interfaces.md](08-interfaces-and-abstraction/09-api-design-with-interfaces.md) | Technical | Completed | Reviewer Needs revision; JLS §9.4 citation and Object-method visibility patched; re-review passed. Verified ApiDesign + javac traps | — |
| [Module assessment](assessments/module-assessments/08-interfaces-and-abstraction-assessment.md) | — | Completed | Rewritten for chapters 01–09; solutions separate; coding solutions verified on Oracle JDK 21.0.9 | — |

**Module 08 status:** Completed (9 of 9 rewritten chapters Completed; assessment written)  
**Next recommended:** `09-encapsulation-and-design/01-access-modifiers.md`

---

## Module 09 — Encapsulation and Design

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-access-modifiers.md` | Technical | Not started | — | Teach now: `private`/`package`/`protected`/`public` |
| `02-packages-and-visibility.md` | Technical | Not started | — | Teach now: Package as boundary; package-private design |
| `03-invariants-and-encapsulation.md` | Technical | Not started | — | Teach now: Protect invariants in constructors/methods |
| `04-immutability-and-api-boundaries.md` | Technical | Not started | — | Teach now: Don’t leak mutable state |
| `05-coupling-and-cohesion.md` | Technical | Not started | — | Teach now: Coupling/cohesion with Java examples |
| `06-composition-versus-inheritance.md` | Technical | Not started | — | Teach now: Prefer composition; when inheritance is honest |
| `07-information-hiding-and-law-of-demeter.md` | Technical | Not started | — | Teach now: Don’t train-wreck; hide collaborators |
| `08-package-design.md` | Technical | Not started | — | Teach now: Package by feature; cyclic deps |
| [Module assessment](assessments/module-assessments/09-encapsulation-and-design-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 09 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 10 — Java Type System

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-static-and-strong-typing.md` | Technical | Not started | — | Teach now: Compile-time types; no implicit nonsense |
| `02-primitive-versus-reference-types.md` | Technical | Not started | — | Teach now: Values vs references; `null` lives on references |
| `03-casts-and-conversion-in-the-type-system.md` | Technical | Not started | — | Teach now: Upcast/downcast; `ClassCastException` |
| `04-autoboxing-and-unboxing.md` | Technical | Not started | — | Teach now: Boxing caches; NPE on unbox; `==` traps |
| `05-instanceof-and-type-tests.md` | Technical | Not started | — | Teach now: `instanceof`; why not stringly types |
| `06-pattern-matching-for-instanceof.md` | Technical | Not started | — | Teach now: Pattern variables; flow scoping |
| `07-type-hierarchies-and-substitutability.md` | Technical | Not started | — | Teach now: Subtyping; arrays covariance hazard |
| `08-null-in-the-type-system.md` | Technical | Not started | — | Teach now: Null as missing reference; defensive checks |
| [Module assessment](assessments/module-assessments/10-java-type-system-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 10 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 11 — Arrays and Strings

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-array-declaration-and-indexing.md` | Technical | Not started | — | Teach now: Arrays, length, bounds, `ArrayIndexOutOfBoundsException` |
| `02-array-initialization-and-defaults.md` | Technical | Not started | — | Teach now: Initializers; default elements; reference arrays |
| `03-multidimensional-arrays.md` | Technical | Not started | — | Teach now: Arrays of arrays; ragged arrays |
| `04-arrays-utility-class.md` | Technical | Not started | — | Teach now: `Arrays` sort/copy/equals |
| `05-arrays-versus-collections-preview.md` | Technical | Not started | — | Teach now: Fixed size vs growable; why lists exist |
| `06-string-immutability.md` | Technical | Not started | — | Teach now: Why strings don’t change; sharing |
| `07-string-pool-and-equality.md` | Technical | Not started | — | Teach now: Intern pool; `equals` vs `==` |
| `08-common-string-operations.md` | Technical | Not started | — | Teach now: `substring`, `split`, search, `strip` |
| `09-concatenation-and-performance.md` | Technical | Not started | — | Teach now: `+` in loops; when cost matters |
| `10-stringbuilder-and-stringbuffer.md` | Technical | Not started | — | Teach now: Mutable builders; `StringBuffer` thread-safety note |
| `11-text-blocks.md` | Technical | Not started | — | Teach now: Java 15+ text blocks; incidental whitespace |
| `12-charsets-unicode-and-encoding.md` | Technical | Not started | — | Teach now: UTF-8; `Charset`; bytes vs chars |
| [Module assessment](assessments/module-assessments/11-arrays-and-strings-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 11 status:** Not started (12 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 12 — Collections Framework

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-collections.md` | Technical | Not started | — | Teach now: Why not only arrays; interfaces vs implementations |
| `02-collection-hierarchy-and-contracts.md` | Technical | Not started | — | Teach now: `Iterable`/`Collection`/`List`/`Set`/`Queue`/`Map` |
| `03-iterators-and-iterable.md` | Technical | Not started | — | Teach now: Iterator; fail-fast; remove during iteration |
| `04-arraylist-and-list-operations.md` | Technical | Not started | — | Teach now: `ArrayList` growth; indexed access |
| `05-linkedlist-and-list-choice.md` | Technical | Not started | — | Teach now: `LinkedList` costs; rarely the default |
| `06-hashset-and-set-contracts.md` | Technical | Not started | — | Teach now: Uniqueness; `equals`/`hashCode` |
| `07-linkedhashset-treeset-and-ordering.md` | Technical | Not started | — | Teach now: Insertion vs sorted order; `Comparable` intro |
| `08-queues-and-deques.md` | Technical | Not started | — | Teach now: `Queue`/`Deque`; `ArrayDeque` |
| `09-hashmap-and-hashing.md` | Deep-dive | Not started | — | Teach now: Buckets, collisions, load factor; tree bins at high level |
| `10-linkedhashmap-treemap-and-enummap.md` | Technical | Not started | — | Teach now: Ordered and enum maps |
| `11-sequenced-collections.md` | Technical | Not started | — | Teach now: Java 21 sequenced lists/sets/maps |
| `12-unmodifiable-and-immutable-collections.md` | Technical | Not started | — | Teach now: `List.of`; unmodifiable vs immutable |
| `13-collections-utilities-and-sorting.md` | Technical | Not started | — | Teach now: `Collections`; `sort`; checked wrappers |
| `14-choosing-collections.md` | Technical | Not started | — | Teach now: Decision table; fail-fast; null policies |
| [Module assessment](assessments/module-assessments/12-collections-framework-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 12 status:** Not started (14 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 13 — Generics

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-generics.md` | Technical | Not started | — | Teach now: Type safety; raw `List` pain |
| `02-generic-classes-and-type-parameters.md` | Technical | Not started | — | Teach now: `class Box<T>`; type arguments |
| `03-generic-methods.md` | Technical | Not started | — | Teach now: `<T>` methods; inference |
| `04-raw-types-and-unchecked-warnings.md` | Technical | Not started | — | Teach now: Raw types; heap pollution preview |
| `05-bounded-type-parameters.md` | Technical | Not started | — | Teach now: `extends` bounds; multiple bounds |
| `06-wildcards-and-pecs.md` | Deep-dive | Not started | — | Teach now: `? extends` / `? super`; PECS |
| `07-type-erasure.md` | Deep-dive | Not started | — | Teach now: Erasure; what remains at runtime |
| `08-generic-restrictions-and-heap-pollution.md` | Technical | Not started | — | Teach now: No `new T[]`; primitive type args; pollution |
| `09-bridges-and-overriding.md` | Deep-dive | Not started | — | Teach now: Bridge methods; overriding generic methods |
| `10-generic-api-design.md` | Technical | Not started | — | Teach now: Designing generic APIs; `Comparator` |
| [Module assessment](assessments/module-assessments/13-generics-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 13 status:** Not started (10 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 14 — Exceptions and Error Handling

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-errors-exceptions-and-throwable.md` | Technical | Not started | — | Teach now: `Throwable` tree; `Error` vs `Exception` |
| `02-checked-versus-unchecked.md` | Technical | Not started | — | Teach now: Checked policy; when to use which |
| `03-try-catch.md` | Technical | Not started | — | Teach now: `try`/`catch`; multi-catch; catch order |
| `04-finally-and-cleanup.md` | Technical | Not started | — | Teach now: `finally`; return interactions |
| `05-try-with-resources.md` | Technical | Not started | — | Teach now: `AutoCloseable`; suppressed exceptions |
| `06-throw-and-throws.md` | Technical | Not started | — | Teach now: `throw` vs `throws`; rethrow |
| `07-custom-exceptions.md` | Technical | Not started | — | Teach now: Domain exceptions; wrapping |
| `08-exception-translation-and-chaining.md` | Technical | Not started | — | Teach now: Cause chains; don’t swallow |
| `09-stack-traces-and-debugging-failures.md` | Technical | Not started | — | Teach now: Read a stack trace |
| `10-exception-design.md` | Technical | Not started | — | Teach now: Fail fast; don’t use exceptions for control flow |
| [Module assessment](assessments/module-assessments/14-exceptions-and-error-handling-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 14 status:** Not started (10 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 15 — Enums, Records, and Sealed Types

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-enum-basics.md` | Technical | Not started | — | Teach now: Enum constants; `switch`; `values` |
| `02-enum-fields-methods-and-design.md` | Technical | Not started | — | Teach now: Fields, methods, constant-specific bodies |
| `03-records.md` | Technical | Not started | — | Teach now: Record components; accessors; equality |
| `04-record-constructors-and-design.md` | Technical | Not started | — | Teach now: Compact constructors; when not to use records |
| `05-sealed-classes.md` | Technical | Not started | — | Teach now: Deepen M07 intro; permitted subclasses |
| `06-sealed-interfaces.md` | Technical | Not started | — | Teach now: Sealed interfaces + records |
| `07-pattern-matching-for-switch.md` | Technical | Not started | — | Teach now: Record/type patterns; guards; exhaustiveness |
| `08-algebraic-data-modeling.md` | Technical | Not started | — | Teach now: Enums/records/sealed as domain model |
| [Module assessment](assessments/module-assessments/15-enums-records-and-sealed-types-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 15 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 16 — Lambdas and Functional Style

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-functional-style-in-java.md` | Technical | Not started | — | Teach now: Behavior as values; Java is not a pure FP language |
| `02-functional-interfaces.md` | Technical | Not started | — | Teach now: SAM; `java.util.function` overview |
| `03-lambda-syntax.md` | Technical | Not started | — | Teach now: Expression vs block; parameter forms |
| `04-target-typing.md` | Technical | Not started | — | Teach now: Target type; overload ambiguity |
| `05-effectively-final-and-capture.md` | Technical | Not started | — | Teach now: Capture rules; no mutating locals |
| `06-method-references.md` | Technical | Not started | — | Teach now: Static, instance, constructor refs |
| `07-composition-and-predicates.md` | Technical | Not started | — | Teach now: `and`/`or`/`negate`; `andThen` |
| `08-standard-functional-interfaces.md` | Technical | Not started | — | Teach now: `Function`/`Predicate`/`Consumer`/`Supplier` and primitives |
| [Module assessment](assessments/module-assessments/16-lambdas-and-functional-programming-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 16 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 17 — Stream API

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-stream-model.md` | Technical | Not started | — | Teach now: Pipeline; lazy; not a collection |
| `02-creating-streams.md` | Technical | Not started | — | Teach now: From collections, arrays, `of`, generate |
| `03-intermediate-operations.md` | Technical | Not started | — | Teach now: `map`/`filter`/`sorted`/`distinct`/`limit` |
| `04-terminal-operations.md` | Technical | Not started | — | Teach now: `collect`/`reduce`/`forEach`/`find`/`match` |
| `05-collectors.md` | Technical | Not started | — | Teach now: `toList`/`toMap`; collector contract intro |
| `06-grouping-and-partitioning.md` | Technical | Not started | — | Teach now: `groupingBy`/`partitioningBy`/`mapping` |
| `07-primitive-streams.md` | Technical | Not started | — | Teach now: `IntStream` etc.; boxing cost |
| `08-parallel-streams-and-pitfalls.md` | Deep-dive | Not started | — | Teach now: When parallel hurts; shared mutation; ordering |
| [Module assessment](assessments/module-assessments/17-stream-api-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 17 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 18 — Optional and Null Handling

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-null-as-a-design-problem.md` | Technical | Not started | — | Teach now: Deepen M10; API null policies |
| `02-nullpointerexception.md` | Technical | Not started | — | Teach now: Helpful NPEs (Java 14+); common sources |
| `03-optional-creation.md` | Technical | Not started | — | Teach now: `of`/`ofNullable`/`empty` |
| `04-optional-operations.md` | Technical | Not started | — | Teach now: `map`/`flatMap`/`orElse`/`orElseGet`/`orElseThrow` |
| `05-optional-in-apis.md` | Technical | Not started | — | Teach now: Return type, not fields/params typically |
| `06-optional-misuse.md` | Technical | Not started | — | Teach now: `get` without check; `Optional` of collections |
| [Module assessment](assessments/module-assessments/18-optional-and-null-handling-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 18 status:** Not started (6 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 19 — Modern Java (Java 21 map)

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-lts-and-java-versions.md` | Conceptual | Not started | — | Teach now: LTS vs feature; handbook targets 21; 25 awareness |
| `02-java-21-feature-map.md` | Technical | Not started | — | Teach now: What 21 includes and which module owns each feature |
| `03-sequenced-collections-recap.md` | Technical | Not started | — | Teach now: Pointer to M12; any leftover API notes |
| `04-virtual-threads-preview.md` | Technical | Not started | — | Teach now: What virtual threads are for |
| `05-features-after-java-21.md` | Technical | Not started | — | Teach now: Labeled awareness of later releases; not the course target |
| `06-preview-and-incubator.md` | Technical | Not started | — | Teach now: `--enable-preview`; structured concurrency status on 21 |
| `07-reading-jeps-and-release-notes.md` | Conceptual | Not started | — | Teach now: How to read a JEP safely |
| [Module assessment](assessments/module-assessments/19-modern-java-features-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 19 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 20 — Java Standard Library

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-java-lang-overview.md` | Technical | Not started | — | Teach now: `Object`, `System`, `Math`, `String` already known |
| `02-math-and-random.md` | Technical | Not started | — | Teach now: `Math`, `Random`, `RandomGenerator` |
| `03-objects-and-utility-classes.md` | Technical | Not started | — | Teach now: `Objects`, `Arrays` recap |
| `04-java-util-beyond-collections.md` | Technical | Not started | — | Teach now: `Scanner` recap, `UUID`, `Objects` helpers |
| `05-process-api.md` | Technical | Not started | — | Teach now: `ProcessBuilder` |
| `06-serviceloader.md` | Technical | Not started | — | Teach now: Service loading idea |
| `07-annotations-introduction.md` | Technical | Not started | — | Teach now: Declaration vs use; retention preview |
| `08-reflection-introduction.md` | Technical | Not started | — | Teach now: `Class`; inspect methods; costs/risks |
| [Module assessment](assessments/module-assessments/20-java-standard-library-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 20 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 21 — File I/O and Serialization

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-io-streams-model.md` | Technical | Not started | — | Teach now: Byte vs character streams; decorator idea |
| `02-byte-and-character-streams.md` | Technical | Not started | — | Teach now: `InputStream`/`Reader`; encoding |
| `03-path-and-files.md` | Technical | Not started | — | Teach now: `Path`/`Files` read/write |
| `04-directories-and-walking.md` | Technical | Not started | — | Teach now: List, walk, copy, delete |
| `05-buffering-and-resource-closing.md` | Technical | Not started | — | Teach now: Buffered I/O; try-with-resources |
| `06-nio-channels-and-buffers.md` | Technical | Not started | — | Teach now: Channels/buffers overview |
| `07-java-serialization.md` | Deep-dive | Not started | — | Teach now: `Serializable`; why it is dangerous |
| `08-data-formats-and-io-security.md` | Technical | Not started | — | Teach now: CSV/JSON as formats; path traversal |
| [Module assessment](assessments/module-assessments/21-file-io-and-serialization-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 21 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 22 — Date, Time, and Internationalization

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-java-time.md` | Technical | Not started | — | Teach now: Why `Date`/`Calendar` failed |
| `02-instant-duration-and-period.md` | Technical | Not started | — | Teach now: Machine time vs amounts |
| `03-local-date-time.md` | Technical | Not started | — | Teach now: `LocalDate`/`LocalTime`/`LocalDateTime` |
| `04-zones-and-dst.md` | Technical | Not started | — | Teach now: `ZonedDateTime`/`ZoneId`; DST gaps/overlaps |
| `05-formatting-and-parsing.md` | Technical | Not started | — | Teach now: `DateTimeFormatter` |
| `06-locale.md` | Technical | Not started | — | Teach now: `Locale`; locale-sensitive formatting |
| `07-resourcebundle-and-i18n.md` | Technical | Not started | — | Teach now: Message bundles; fallback |
| [Module assessment](assessments/module-assessments/22-date-time-and-internationalization-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 22 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 23 — Regular Expressions

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-regex-and-when-not.md` | Technical | Not started | — | Teach now: When regex helps; when a parser is better |
| `02-literals-and-character-classes.md` | Technical | Not started | — | Teach now: Literals, classes, escapes |
| `03-quantifiers-and-groups.md` | Technical | Not started | — | Teach now: Greedy/reluctant; capturing groups |
| `04-pattern-and-matcher.md` | Technical | Not started | — | Teach now: Compile once; `find` vs `matches` |
| `05-replace-split-and-flags.md` | Technical | Not started | — | Teach now: Replace, split, flags |
| `06-performance-and-catastrophic-backtracking.md` | Technical | Not started | — | Teach now: Backtracking risk; timeouts as design |
| [Module assessment](assessments/module-assessments/23-regular-expressions-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 23 status:** Not started (6 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 24 — Concurrency and Multithreading

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-concurrency-versus-parallelism.md` | Technical | Not started | — | Teach now: Overlap vs simultaneous; why threads exist |
| `02-threads-and-runnables.md` | Deep-dive | Not started | — | Teach now: `Thread`/`Runnable`; start/join |
| `03-thread-lifecycle-and-interruption.md` | Technical | Not started | — | Teach now: States; interrupt; don’t swallow |
| `04-race-conditions.md` | Deep-dive | Not started | — | Teach now: Shared mutable state; check-then-act |
| `05-synchronized.md` | Deep-dive | Not started | — | Teach now: Intrinsic locks; monitor; reentrancy |
| `06-volatile-wait-notify.md` | Deep-dive | Not started | — | Teach now: `volatile` visibility intro; `wait`/`notify` |
| `07-atomics.md` | Deep-dive | Not started | — | Teach now: `AtomicInteger`; CAS idea |
| `08-locks-and-conditions.md` | Technical | Not started | — | Teach now: `ReentrantLock`; `Condition` |
| `09-executors-and-thread-pools.md` | Technical | Not started | — | Teach now: Pools; shutdown; rejection |
| `10-futures-and-completablefuture.md` | Technical | Not started | — | Teach now: `Future`; `CompletableFuture` pipelines |
| `11-concurrent-collections.md` | Technical | Not started | — | Teach now: `ConcurrentHashMap`; blocking queues; per-method atomicity |
| `12-virtual-threads.md` | Deep-dive | Not started | — | Teach now: Java 21 virtual threads; pinning caveats; structured concurrency as **preview on 21** |
| [Module assessment](assessments/module-assessments/24-concurrency-and-multithreading-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 24 status:** Not started (12 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 25 — Java Memory Model

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-stack-heap-and-references.md` | Deep-dive | Not started | — | Teach now: Frames vs heap objects; reachability preview |
| `02-data-races-and-the-jmm.md` | Deep-dive | Not started | — | Teach now: What the JMM promises |
| `03-happens-before.md` | Deep-dive | Not started | — | Teach now: HB rules that programmers actually use |
| `04-visibility-and-reordering.md` | Deep-dive | Not started | — | Teach now: Why unsynchronized reads go stale |
| `05-volatile-and-synchronized-in-the-jmm.md` | Deep-dive | Not started | — | Teach now: How locks/volatile create HB |
| `06-safe-publication.md` | Deep-dive | Not started | — | Teach now: Publishing objects; unsafe publication |
| `07-final-fields-and-initialization-safety.md` | Deep-dive | Not started | — | Teach now: Final field semantics |
| [Module assessment](assessments/module-assessments/25-java-memory-model-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 25 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 26 — JVM Internals

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-jvm-architecture.md` | Deep-dive | Not started | — | Teach now: Spec machine vs HotSpot |
| `02-compilation-to-bytecode.md` | Deep-dive | Not started | — | Teach now: `javac` → class file |
| `03-class-loading.md` | Deep-dive | Not started | — | Teach now: Loaders; parent delegation |
| `04-linking-and-initialization.md` | Deep-dive | Not started | — | Teach now: Verify, prepare, resolve, `<clinit>` |
| `05-bytecode-and-execution.md` | Deep-dive | Not started | — | Teach now: Stack machine; common opcodes |
| `06-runtime-data-areas.md` | Deep-dive | Not started | — | Teach now: Heap, stacks, metaspace, PC |
| `07-native-methods-and-jni-overview.md` | Deep-dive | Not started | — | Teach now: Native boundary; why FFM exists |
| `08-jvm-diagnostics-introduction.md` | Deep-dive | Not started | — | Teach now: `jcmd`, thread dumps intro |
| [Module assessment](assessments/module-assessments/26-jvm-internals-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 26 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 27 — Garbage Collection

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-allocation-and-object-lifetime.md` | Deep-dive | Not started | — | Teach now: Allocation; why GC exists |
| `02-reachability-and-gc-roots.md` | Deep-dive | Not started | — | Teach now: Roots; live vs garbage |
| `03-generational-hypothesis.md` | Deep-dive | Not started | — | Teach now: Young/old; promotion |
| `04-g1.md` | Deep-dive | Not started | — | Teach now: G1 regions, pauses, typical default |
| `05-low-pause-collectors.md` | Deep-dive | Not started | — | Teach now: ZGC / Shenandoah orientation |
| `06-gc-logs-and-tuning.md` | Deep-dive | Not started | — | Teach now: Read logs; heap sizing mindset |
| `07-memory-leaks-and-cleaners.md` | Deep-dive | Not started | — | Teach now: Leak patterns; `Cleaner` vs finalizers |
| [Module assessment](assessments/module-assessments/27-garbage-collection-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 27 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 28 — JIT and Performance

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-interpreter-and-jit.md` | Deep-dive | Not started | — | Teach now: Why both exist |
| `02-tiered-compilation.md` | Deep-dive | Not started | — | Teach now: Tiers; warmup |
| `03-deoptimization.md` | Deep-dive | Not started | — | Teach now: Uncommon traps; why microbenchmarks lie |
| `04-inlining-and-escape-analysis.md` | Deep-dive | Not started | — | Teach now: Inlining; scalar replacement as concepts |
| `05-jmh.md` | Deep-dive | Not started | — | Teach now: JMH structure; blackholes; forks |
| `06-profiling.md` | Deep-dive | Not started | — | Teach now: Sampling vs tracing; JFR intro |
| `07-performance-method.md` | Technical | Not started | — | Teach now: Measure first; don’t micro-optimize |
| [Module assessment](assessments/module-assessments/28-jit-and-performance-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 28 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 29 — Build Tools and Dependency Management

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-packages-compile-and-classpath.md` | Technical | Not started | — | Teach now: Multi-file compile; classpath |
| `02-jars.md` | Technical | Not started | — | Teach now: JAR layout; manifest; runnable JAR |
| `03-maven-introduction.md` | Technical | Not started | — | Teach now: POM, coordinates, `mvn` lifecycle |
| `04-maven-dependencies-and-plugins.md` | Technical | Not started | — | Teach now: Scopes; BOMs intro; plugins |
| `05-gradle.md` | Technical | Not started | — | Teach now: Gradle model vs Maven; Java plugin |
| `06-java-platform-module-system.md` | Technical | Not started | — | Teach now: `module-info`; exports/requires |
| `07-versioning-and-publishing.md` | Technical | Not started | — | Teach now: SemVer; snapshots; repositories |
| `08-reproducible-builds.md` | Technical | Not started | — | Teach now: Locking versions; wrapper |
| [Module assessment](assessments/module-assessments/29-build-tools-and-dependency-management-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 29 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 30 — Testing and Quality

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-tests.md` | Technical | Not started | — | Teach now: Arrange/act/assert; what to test |
| `02-junit-5.md` | Technical | Not started | — | Teach now: Tests, lifecycle, assertions |
| `03-assertions-and-lifecycle.md` | Technical | Not started | — | Teach now: Assertions; setup/teardown |
| `04-parameterized-tests.md` | Technical | Not started | — | Teach now: Tables of cases |
| `05-test-design.md` | Technical | Not started | — | Teach now: Boundaries; naming; isolation |
| `06-mockito.md` | Technical | Not started | — | Teach now: Mocks vs stubs; don’t mock types you own carelessly |
| `07-integration-tests.md` | Technical | Not started | — | Teach now: Wider tests; Testcontainers idea |
| `08-static-analysis-and-ci.md` | Technical | Not started | — | Teach now: Checkstyle/SpotBugs idea; CI runs tests |
| [Module assessment](assessments/module-assessments/30-testing-and-quality-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 30 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 31 — Debugging and Troubleshooting

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-compiler-errors.md` | Technical | Not started | — | Teach now: Deepen M01 error reading |
| `02-stack-traces.md` | Technical | Not started | — | Teach now: Deepen M14 traces; cause chains |
| `03-ide-debugging.md` | Technical | Not started | — | Teach now: Breakpoints, step, watches |
| `04-jdb.md` | Technical | Not started | — | Teach now: Command-line debugger |
| `05-logging-for-diagnosis.md` | Technical | Not started | — | Teach now: `java.util.logging` / SLF4J idea |
| `06-dumps-and-flight-recorder.md` | Deep-dive | Not started | — | Teach now: Heap/thread dumps; JFR |
| `07-production-incidents.md` | Technical | Not started | — | Teach now: Reproduce, timeline, rollback mindset |
| [Module assessment](assessments/module-assessments/31-debugging-and-troubleshooting-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 31 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 32 — Networking and HTTP

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-network-model.md` | Technical | Not started | — | Teach now: IP, ports, TCP vs UDP orientation |
| `02-tcp-sockets.md` | Technical | Not started | — | Teach now: `Socket`/`ServerSocket`; streams |
| `03-udp.md` | Technical | Not started | — | Teach now: Datagrams; when UDP is used |
| `04-http-model.md` | Technical | Not started | — | Teach now: Methods, status, headers, bodies |
| `05-httpclient.md` | Technical | Not started | — | Teach now: Java 11+ `HttpClient` |
| `06-jdk-http-server.md` | Technical | Not started | — | Teach now: `HttpServer` for teaching |
| `07-tls.md` | Technical | Not started | — | Teach now: HTTPS; certificates at usage level |
| `08-timeouts-and-resilience.md` | Technical | Not started | — | Teach now: Timeouts, retries caution |
| [Module assessment](assessments/module-assessments/32-networking-and-http-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 32 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 33 — Databases and JDBC

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-relational-model-for-java.md` | Technical | Not started | — | Teach now: Tables, rows, keys; why JDBC exists |
| `02-jdbc-architecture.md` | Technical | Not started | — | Teach now: Driver, `Connection`, `DataSource` |
| `03-statements.md` | Technical | Not started | — | Teach now: `Statement`; why it is unsafe for input |
| `04-prepared-statements.md` | Technical | Not started | — | Teach now: Parameters; SQL injection defense |
| `05-resultset-mapping.md` | Technical | Not started | — | Teach now: Read rows; null SQL values |
| `06-jdbc-transactions.md` | Technical | Not started | — | Teach now: Commit/rollback; auto-commit |
| `07-connection-pooling.md` | Technical | Not started | — | Teach now: Why pools; lifecycle |
| `08-jdbc-pitfalls.md` | Technical | Not started | — | Teach now: Leaks, mapping bugs, injection |
| [Module assessment](assessments/module-assessments/33-databases-and-jdbc-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 33 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 34 — SQL and Data Access

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-select-where-order.md` | Technical | Not started | — | Teach now: Query shape; filtering |
| `02-joins.md` | Technical | Not started | — | Teach now: Inner/outer joins |
| `03-aggregation.md` | Technical | Not started | — | Teach now: `GROUP BY`/`HAVING` |
| `04-indexes-and-explain.md` | Technical | Not started | — | Teach now: Indexes; read a plan at intro level |
| `05-query-design.md` | Technical | Not started | — | Teach now: Set-based vs row-by-row from Java |
| `06-transactions-and-isolation.md` | Technical | Not started | — | Teach now: Isolation levels; anomalies |
| `07-schema-migrations.md` | Technical | Not started | — | Teach now: Versioned schema change |
| `08-sql-versus-orm.md` | Technical | Not started | — | Teach now: When SQL is clearer than ORM |
| [Module assessment](assessments/module-assessments/34-sql-and-data-access-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 34 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 35 — Hibernate and JPA

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-orm.md` | Technical | Not started | — | Teach now: Impedance mismatch; costs |
| `02-entities-and-identity.md` | Technical | Not started | — | Teach now: `@Entity`, ids, lifecycle states |
| `03-relationships.md` | Technical | Not started | — | Teach now: One-to-many etc.; owning side |
| `04-fetching-and-n-plus-one.md` | Deep-dive | Not started | — | Teach now: Lazy/eager; N+1 |
| `05-persistence-context.md` | Deep-dive | Not started | — | Teach now: Persistence context; flush; dirty checking |
| `06-jpa-transactions.md` | Technical | Not started | — | Teach now: Transaction boundaries with JPA |
| `07-caching.md` | Technical | Not started | — | Teach now: First-level vs second-level cache |
| `08-jpa-performance-pitfalls.md` | Deep-dive | Not started | — | Teach now: Open session, cartesian products, DTO queries |
| [Module assessment](assessments/module-assessments/35-hibernate-and-jpa-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 35 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 36 — Spring Framework

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-inversion-of-control.md` | Deep-dive | Not started | — | Teach now: IoC idea before annotations |
| `02-dependency-injection-styles.md` | Deep-dive | Not started | — | Teach now: Constructor vs setter vs field; prefer constructor |
| `03-application-context.md` | Deep-dive | Not started | — | Teach now: Container, bean definitions, refresh |
| `04-bean-lifecycle.md` | Deep-dive | Not started | — | Teach now: Init/destroy; aware callbacks |
| `05-bean-scopes.md` | Technical | Not started | — | Teach now: Singleton vs prototype; request scope preview |
| `06-aop-and-proxies.md` | Deep-dive | Not started | — | Teach now: JDK/CGLIB proxies; pointcuts |
| `07-transactional-proxies.md` | Deep-dive | Not started | — | Teach now: `@Transactional` via proxies; self-invocation trap |
| `08-spring-mvc-overview.md` | Technical | Not started | — | Teach now: DispatcherServlet idea; not Boot-first |
| `09-spring-data-overview.md` | Technical | Not started | — | Teach now: Repository idea; what it generates |
| `10-testing-spring-without-boot.md` | Technical | Not started | — | Teach now: Context tests; slice idea |
| [Module assessment](assessments/module-assessments/36-spring-framework-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 36 status:** Not started (10 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 37 — Spring Boot

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-boot-versus-spring.md` | Technical | Not started | — | Teach now: Boot accelerates; does not replace Spring |
| `02-starters-and-autoconfiguration.md` | Deep-dive | Not started | — | Teach now: Starters; conditionals; failure analysis |
| `03-boot-project-structure.md` | Technical | Not started | — | Teach now: Main class, packages, fat JAR |
| `04-configuration-properties.md` | Technical | Not started | — | Teach now: `application.yml`; `@ConfigurationProperties` |
| `05-profiles.md` | Technical | Not started | — | Teach now: Profiles; env-specific config |
| `06-web-layer-and-validation.md` | Technical | Not started | — | Teach now: Controllers; Bean Validation |
| `07-actuator.md` | Technical | Not started | — | Teach now: Health/metrics endpoints |
| `08-boot-testing-and-packaging.md` | Technical | Not started | — | Teach now: `@SpringBootTest`; slices; packaging |
| [Module assessment](assessments/module-assessments/37-spring-boot-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 37 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 38 — REST API Development

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-resources-and-representations.md` | Technical | Not started | — | Teach now: Resources, URIs, representations |
| `02-http-semantics.md` | Technical | Not started | — | Teach now: Safe/idempotent methods; status codes |
| `03-dtos-and-mapping.md` | Technical | Not started | — | Teach now: Don’t leak entities |
| `04-validation.md` | Technical | Not started | — | Teach now: Request validation; 400s |
| `05-error-model.md` | Technical | Not started | — | Teach now: Problem details; consistent errors |
| `06-versioning-and-pagination.md` | Technical | Not started | — | Teach now: Versioning; page/cursor |
| `07-openapi.md` | Technical | Not started | — | Teach now: Contract-first docs |
| `08-api-testing.md` | Technical | Not started | — | Teach now: HTTP tests; contract tests intro |
| [Module assessment](assessments/module-assessments/38-rest-api-development-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 38 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 39 — Authentication and Authorization

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-authentication-versus-authorization.md` | Technical | Not started | — | Teach now: Who vs what |
| `02-password-hashing.md` | Technical | Not started | — | Teach now: Never store plaintext; adaptive hashes |
| `03-sessions.md` | Technical | Not started | — | Teach now: Server sessions; cookies |
| `04-jwt.md` | Technical | Not started | — | Teach now: Signed tokens; pitfalls |
| `05-oauth2-and-oidc.md` | Technical | Not started | — | Teach now: Delegated auth orientation |
| `06-spring-security-filter-chain.md` | Deep-dive | Not started | — | Teach now: Filter chain; security context |
| `07-method-security.md` | Technical | Not started | — | Teach now: Method annotations; why they can be skipped |
| `08-csrf-and-cors.md` | Technical | Not started | — | Teach now: Browser threats at API boundary |
| [Module assessment](assessments/module-assessments/39-authentication-and-authorization-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 39 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 40 — Backend Architecture

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-layered-architecture.md` | Technical | Not started | — | Teach now: Layers; dependency direction |
| `02-hexagonal-architecture.md` | Technical | Not started | — | Teach now: Ports/adapters |
| `03-ddd-basics.md` | Technical | Not started | — | Teach now: Ubiquitous language; entities vs values |
| `04-bounded-contexts.md` | Technical | Not started | — | Teach now: Context maps intro |
| `05-modular-monolith.md` | Technical | Not started | — | Teach now: Modules inside one deployable |
| `06-microservices-tradeoffs.md` | Technical | Not started | — | Teach now: When not to split |
| `07-application-services.md` | Technical | Not started | — | Teach now: Use cases; transactions |
| `08-evolutionary-design.md` | Technical | Not started | — | Teach now: Change without big-bang rewrite |
| [Module assessment](assessments/module-assessments/40-backend-architecture-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 40 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 41 — Design Patterns

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-patterns.md` | Technical | Not started | — | Teach now: Patterns as named trade-offs |
| `02-factory-and-singleton.md` | Technical | Not started | — | Teach now: Creation; singleton hazards |
| `03-builder-and-prototype.md` | Technical | Not started | — | Teach now: Builders; copy |
| `04-adapter-and-decorator.md` | Technical | Not started | — | Teach now: Wrapping APIs |
| `05-facade-and-composite.md` | Technical | Not started | — | Teach now: Simplify; tree structures |
| `06-strategy-and-template-method.md` | Technical | Not started | — | Teach now: Vary algorithm |
| `07-observer-and-command.md` | Technical | Not started | — | Teach now: Events; commands |
| `08-pattern-misuse.md` | Technical | Not started | — | Teach now: Pattern fever; need before name |
| [Module assessment](assessments/module-assessments/41-design-patterns-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 41 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 42 — Clean Code and SOLID

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-naming-and-readability.md` | Technical | Not started | — | Teach now: Names, layout, intent |
| `02-functions-and-comments.md` | Technical | Not started | — | Teach now: Small functions; comments that earn their place |
| `03-refactoring.md` | Technical | Not started | — | Teach now: Behavior-preserving change; tests first |
| `04-solid-deep-dive.md` | Technical | Not started | — | Teach now: SOLID with Java examples; deepen M07 LSP |
| `05-code-smells.md` | Technical | Not started | — | Teach now: Common smells |
| `06-anti-patterns.md` | Technical | Not started | — | Teach now: God object, anemic model, etc. |
| `07-code-review.md` | Technical | Not started | — | Teach now: Review for design, not taste |
| [Module assessment](assessments/module-assessments/42-clean-code-and-solid-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 42 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 43 — Security

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-threat-modeling.md` | Technical | Not started | — | Teach now: Assets, attackers, trust boundaries |
| `02-owasp-for-java.md` | Technical | Not started | — | Teach now: OWASP Top 10 mapped to Java apps |
| `03-injection.md` | Technical | Not started | — | Teach now: SQL/command injection; parameterization |
| `04-xss-csrf-ssrf.md` | Technical | Not started | — | Teach now: Browser and server request forgery |
| `05-cryptography-basics.md` | Technical | Not started | — | Teach now: Hash vs encrypt; don’t invent crypto |
| `06-tls-and-secrets.md` | Technical | Not started | — | Teach now: TLS usage; secret storage |
| `07-deserialization-and-supply-chain.md` | Deep-dive | Not started | — | Teach now: Serialization risk; dependency CVEs |
| `08-security-testing.md` | Technical | Not started | — | Teach now: Tests, scans, dependency checks |
| [Module assessment](assessments/module-assessments/43-security-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 43 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 44 — Microservices and Distributed Systems

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-distributed-fallacies.md` | Technical | Not started | — | Teach now: Network is not reliable/local |
| `02-service-boundaries.md` | Technical | Not started | — | Teach now: Split by capability |
| `03-sync-versus-async-communication.md` | Technical | Not started | — | Teach now: HTTP vs messages |
| `04-timeouts-retries-and-backoff.md` | Technical | Not started | — | Teach now: Retry storms |
| `05-circuit-breakers.md` | Technical | Not started | — | Teach now: Fail fast; half-open |
| `06-consistency-models.md` | Technical | Not started | — | Teach now: Strong vs eventual |
| `07-sagas.md` | Technical | Not started | — | Teach now: Compensating actions |
| `08-distributed-tracing-introduction.md` | Technical | Not started | — | Teach now: Trace ids across services |
| [Module assessment](assessments/module-assessments/44-microservices-and-distributed-systems-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 44 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 45 — Messaging and Event-Driven Systems

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-messaging.md` | Technical | Not started | — | Teach now: Decouple time and availability |
| `02-queues-versus-logs.md` | Technical | Not started | — | Teach now: Work queues vs event logs |
| `03-kafka.md` | Technical | Not started | — | Teach now: Topics, partitions, consumer groups |
| `04-rabbitmq.md` | Technical | Not started | — | Teach now: Exchanges/queues orientation |
| `05-delivery-guarantees.md` | Technical | Not started | — | Teach now: At-most/least/exactly; duplicates |
| `06-outbox-pattern.md` | Technical | Not started | — | Teach now: DB + outbox |
| `07-idempotent-consumers.md` | Technical | Not started | — | Teach now: Dedup keys |
| [Module assessment](assessments/module-assessments/45-messaging-and-event-driven-systems-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 45 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 46 — Caching and Performance Engineering

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-why-cache.md` | Technical | Not started | — | Teach now: Hit/miss; stale data |
| `02-local-caches.md` | Technical | Not started | — | Teach now: In-process caches; size/TTL |
| `03-redis.md` | Technical | Not started | — | Teach now: Redis as remote cache |
| `04-invalidation.md` | Technical | Not started | — | Teach now: TTL vs explicit invalidation |
| `05-cache-stampede.md` | Technical | Not started | — | Teach now: Thundering herd |
| `06-http-caching.md` | Technical | Not started | — | Teach now: Cache-Control, ETag |
| `07-load-testing-and-capacity.md` | Technical | Not started | — | Teach now: Load vs stress; no fake numbers |
| [Module assessment](assessments/module-assessments/46-caching-and-performance-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 46 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 47 — Observability and Monitoring

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-logging.md` | Technical | Not started | — | Teach now: Structured logs; levels; PII |
| `02-metrics.md` | Technical | Not started | — | Teach now: Counters/gauges/histograms |
| `03-tracing.md` | Technical | Not started | — | Teach now: Spans; context propagation |
| `04-correlation.md` | Technical | Not started | — | Teach now: Request ids across logs/metrics/traces |
| `05-opentelemetry.md` | Technical | Not started | — | Teach now: OTel model for Java |
| `06-prometheus.md` | Technical | Not started | — | Teach now: Pull metrics; Boot/Micrometer |
| `07-slos-and-incidents.md` | Technical | Not started | — | Teach now: SLI/SLO; error budgets |
| [Module assessment](assessments/module-assessments/47-observability-and-monitoring-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 47 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 48 — DevOps and Deployment

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-packaging-the-jvm.md` | Technical | Not started | — | Teach now: JRE images; flags |
| `02-containers-and-the-jvm.md` | Technical | Not started | — | Teach now: cgroups; heap vs container memory |
| `03-continuous-integration.md` | Technical | Not started | — | Teach now: Build/test gates |
| `04-continuous-delivery.md` | Technical | Not started | — | Teach now: Artifacts; environments |
| `05-deployment-strategies.md` | Technical | Not started | — | Teach now: Rolling, blue/green, canary |
| `06-config-and-secrets-in-deploy.md` | Technical | Not started | — | Teach now: 12-factor config |
| `07-rollback.md` | Technical | Not started | — | Teach now: Forward fix vs rollback |
| [Module assessment](assessments/module-assessments/48-devops-and-deployment-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 48 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 49 — Cloud and Containerization

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-cloud-native-java.md` | Technical | Not started | — | Teach now: What “cloud native” means for JVM apps |
| `02-twelve-factor.md` | Technical | Not started | — | Teach now: Config, logs, disposability |
| `03-kubernetes-objects.md` | Technical | Not started | — | Teach now: Pod, Deployment, Service |
| `04-probes-and-resources.md` | Technical | Not started | — | Teach now: Liveness/readiness; CPU/memory |
| `05-service-networking.md` | Technical | Not started | — | Teach now: Ingress; service DNS |
| `06-graalvm-native-image.md` | Deep-dive | Not started | — | Teach now: Closed-world; reflection config |
| `07-cost-and-operations.md` | Technical | Not started | — | Teach now: Rightsizing; JVM in cloud |
| [Module assessment](assessments/module-assessments/49-cloud-and-containerization-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 49 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 50 — Advanced Java

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-reflection.md` | Deep-dive | Not started | — | Teach now: `Class`/`Method`; access; costs |
| `02-annotations-and-processing.md` | Deep-dive | Not started | — | Teach now: Retention; processors overview |
| `03-dynamic-proxies.md` | Deep-dive | Not started | — | Teach now: `Proxy`; invocation handlers |
| `04-method-handles.md` | Deep-dive | Not started | — | Teach now: `MethodHandle`; lookup |
| `05-varhandles.md` | Deep-dive | Not started | — | Teach now: VarHandle vs atomics |
| `06-foreign-function-and-memory.md` | Deep-dive | Not started | — | Teach now: FFM on 21; arenas |
| `07-bytecode-and-agents.md` | Deep-dive | Not started | — | Teach now: Instrumentation; `premain` |
| `08-invokedynamic.md` | Deep-dive | Not started | — | Teach now: `invokedynamic`; lambdas/string concat |
| [Module assessment](assessments/module-assessments/50-advanced-java-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 50 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 51 — Enterprise Java

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-large-codebases.md` | Technical | Not started | — | Teach now: Ownership; build graph; boundaries |
| `02-module-boundaries.md` | Technical | Not started | — | Teach now: API vs internals |
| `03-compatibility.md` | Technical | Not started | — | Teach now: Binary vs source compatibility |
| `04-migrations.md` | Technical | Not started | — | Teach now: JDK/Spring upgrades; expand-contract |
| `05-release-engineering.md` | Technical | Not started | — | Teach now: Versioning; changelogs; support windows |
| `06-production-readiness.md` | Technical | Not started | — | Teach now: Checklists: SLOs, backups, runbooks |
| `07-governance.md` | Technical | Not started | — | Teach now: Dependencies; security review cadence |
| [Module assessment](assessments/module-assessments/51-enterprise-java-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 51 status:** Not started (7 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 52 — Interview Preparation

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-how-to-interview.md` | Conceptual | Not started | — | Teach now: How to explain, not recite |
| `02-core-java-interviews.md` | Technical | Not started | — | Teach now: Types, strings, exceptions |
| `03-oop-and-collections-interviews.md` | Technical | Not started | — | Teach now: equals/hashCode, collections, generics |
| `04-concurrency-interviews.md` | Technical | Not started | — | Teach now: Races, locks, executors |
| `05-jvm-and-gc-interviews.md` | Technical | Not started | — | Teach now: Class loading, GC, JIT |
| `06-spring-and-backend-interviews.md` | Technical | Not started | — | Teach now: DI, transactions, REST |
| `07-system-design-interviews.md` | Technical | Not started | — | Teach now: Scope, APIs, data, scale |
| `08-behavioral-and-tradeoffs.md` | Technical | Not started | — | Teach now: Trade-off stories from real constraints |
| [Module assessment](assessments/module-assessments/52-interview-preparation-assessment.md) | — | Not started | — | Write after rewritten chapters are Completed; existing file is historical |

**Module 52 status:** Not started (8 planned chapters)  
**Next recommended:** planned after earlier modules in study order.

---

## Module 53 — Practical Projects

| Chapter | Profile | Status | Review | Outstanding |
|---------|---------|--------|--------|-------------|
| `01-cli-expense-tracker.md` | Technical | Not started | — | Teach now: Files, collections, exceptions, CLI |
| `02-student-gradebook-cli.md` | Technical | Not started | — | Teach now: OOP, validation, persistence to disk |
| `03-library-catalog-jdbc.md` | Technical | Not started | — | Teach now: SQL + JDBC + transactions |
| `04-bookmark-api-jdk-http.md` | Technical | Not started | — | Teach now: HTTP without Spring |
| `05-concurrent-download-scheduler.md` | Technical | Not started | — | Teach now: Executors/virtual threads, timeouts |
| `06-layered-inventory-service.md` | Technical | Not started | — | Teach now: Layers, tests, JDBC or JPA |
| `07-modular-order-platform.md` | Technical | Not started | — | Teach now: Modules/boundaries, messaging optional |
| `08-production-readiness-capstone.md` | Technical | Not started | — | Teach now: Security, observability, deploy checklist |
| Module 53 specs / portfolio assessment | — | Not started | — | Rewrite specs after language and backend modules; old `projects/` files are historical |

**Module 53 status:** Not started (8 planned specs)  
**Next recommended:** wait for map acceptance, then Module 00 chapter 01 for Track A.

---

## After the map is accepted

Track A first chapter: `00-programming-foundations/01-what-is-programming.md`.  
One chapter at a time. No empty stubs.
