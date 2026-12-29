# Documentation Standards

These standards govern every chapter, appendix section, assessment, and example in this handbook.

**Target Java version:** 21 LTS (examples validated on the JDK recorded in `PROGRESS.md`)

**Rebuild note:** Chapters written before `REBUILD-PLAN.md` are not exemplars. Match this document, not the old thin chapters. Until rewritten Module 00–01 chapters exist, use these presentation rules rather than copying old files.

## Audiences

- **Track A:** Absolute beginners—define every term before using it; no unexplained jargon.
- **Track B:** Experienced developers—every major / Technical / Deep-dive chapter includes a **Revision and Mastery** section.

Serve both in the same document. Beginner explanations must remain accessible. Advanced sections must remain technically meaningful.

## Core teaching principles

### Explain it now. Expand it later.

When a concept first appears, give a **complete enough** explanation for the current chapter: what it is, why it exists, what problem it solves, how it behaves at a basic level, and a simple example when useful.

You may say that a later chapter goes deeper. You must **never** use a future chapter as a substitute for explaining the idea now.

Forbidden as a replacement for explanation:

- “We will learn this in a later chapter.”
- “This is beyond the scope of this chapter.”
- “See the next chapter for an explanation.”

Allowed: a short current explanation, then a link for deeper study. Orientation chapters may include an honest **Topics deferred** / **Recommended study order** list after the local explanation is complete—never instead of it.

### Standalone readability

Every completed chapter should work as a useful learning and revision resource on its own.

When depending on another concept:

1. Briefly explain the prerequisite.
2. Give enough background for the current topic.
3. Include a simple example if appropriate.
4. Link to the dedicated chapter for deeper study.

Cross-links **supplement** explanations; they never replace them.

### Progressive depth across the curriculum

Important concepts appear more than once. Do not copy-paste the same paragraph. Deepen intentionally:

| Stage | What to teach |
|-------|----------------|
| First introduction | Meaning, purpose, basic behavior, simple example |
| Intermediate | Practical rules, common uses, common mistakes |
| Advanced | Internals, design, performance, edge cases, trade-offs |
| Specialized deep dive | JVM mechanisms, implementation details, advanced engineering |

### Detailed definitions for major concepts

Do not stop at dictionary-style one-liners. For each major concept, cover when applicable: what it is, why it exists, how it works, how it is used in Java, when developers use it, internal behavior when relevant, limitations and trade-offs.

### Claim qualification

Prefer precise, qualified language. Distinguish educational examples from production designs. Do not claim “always” or “never” for JVM, GC, or framework behavior without a labeled caveat.

### Mental models and takeaways

When a concept is easy to misread, state the useful mental model. Prefer false-friend tables over vague warnings.

## Depth gate (non-negotiable)

A major concept is **incomplete** if it only has a short definition and one code sample.

For every major concept, include when applicable:

1. Detailed conceptual explanation
2. Multiple progressively complex code examples
3. Real-world use cases
4. Edge cases and limitations
5. Incorrect implementations and why they fail
6. Internal / runtime behavior when relevant (labeled)
7. Practical and advanced applications
8. Clear design trade-offs

Chapters that fail this gate stay `Needs revision`, never `Completed`. Length is not the goal. Complete explanations are the goal.

## Mandatory Depth Review (Levels 1–4)

**Do not confuse topic coverage with topic understanding.**

| Level | Name | What the reader gains |
|-------|------|------------------------|
| **1** | Introduction | Basic definitions and awareness |
| **2** | Understanding | Clear purpose, behavior, and explained examples |
| **3** | Practical mastery | Real-world usage, common problems, limitations, trade-offs |
| **4** | Technical depth | Internal mechanisms, implementation details, performance/security, advanced edge cases |

### Required level by topic

- Simple orientation topics may stop at Level 2 if genuinely introductory.
- Core language topics (types, OOP, collections, generics, exceptions) normally require **at least Level 3**.
- JVM, concurrency, memory/GC, class loading, JMM, Spring lifecycle, AOP/proxies, transactions, and Boot autoconfiguration require **Level 3 with Level 4 on the critical mechanisms**.
- When unsure, aim higher.

### Ten-question teaching review

Before `Completed`, answer for every important concept:

1. Is the concept properly defined?
2. Is its purpose explained?
3. Does the reader understand why it exists?
4. Is the mechanism explained at the level this topic requires?
5. Are terms introduced before they are used?
6. Are there enough progressive examples?
7. Are the examples explained?
8. Are use cases, limitations, and common mistakes covered?
9. Can a beginner understand this without a future chapter as a substitute?
10. Is there enough depth for revision?

If important answers are **no**, the chapter stays `Needs revision` or `In progress`.

### Writing order per major concept

1. Motivation
2. Definition
3. Mechanism
4. Contrast
5. Progressive examples
6. Limits and trade-offs
7. Revision

Anti-patterns: term tables with no walkthrough; annotation recipes without the Java mechanism; “See Module N” as a substitute; diagrams with no prose; `Completed` because headings exist.

## Chapter profiles

| Profile | Suitable topics | Expected depth |
|---------|-----------------|----------------|
| **Conceptual** | Orientation, history, basic syntax, tooling tours | Levels **1–2** |
| **Technical** | Types, OOP, collections, generics, I/O, JDBC usage, stdlib APIs | Levels **2–3** (normally **≥ 3** for core topics) |
| **Deep-dive** | JVM, concurrency, JMM, GC, class loading, Spring lifecycle/AOP/transactions | Levels **3–4** |

Record the profile in the chapter header. Topic-driven section titles are preferred over forcing every chapter into identical labels.

A module with only two or three overview chapters cannot carry this depth. Split modules so each chapter has one teachable job.

## Mechanism and Execution Flow

Most Technical and Deep-dive chapters need:

1. Conceptual — what and why
2. Mechanism and execution flow — sequence of events
3. Internal behavior — JLS/JVMS vs HotSpot/framework, labeled

If no separate mechanism exists, merge a short execution note and record the merge.

## Five explanation levels

1. Conceptual
2. Language-level
3. Practical
4. Internal (spec vs implementation labeled)
5. Professional

## Explain before using

Do not introduce unfamiliar terminology, syntax, APIs, or JVM mechanisms without explaining their purpose first.

## Progressive examples

Move from minimal → practical → realistic → advanced when warranted. For each substantial example: filename, imports, compile/run commands, actual output, important lines, why this shape, and an incorrect variation when useful.

Prefer in-chapter snippets plus `examples/` links.

### Example verification levels

| Label | Meaning |
|-------|---------|
| **Verified** | Compiled **and** executed on the documented JDK; output recorded from that run |
| **Compile-verified** | Compiled successfully; not executed |
| **Illustrative** | Conceptual snippet; not independently runnable or not re-executed |

Never invent output. Record `java -version` and `javac -version` for Verified results.

## Reasoning, trade-offs, and practical context

Explain why an approach is used, why an alternative may be worse, and what trade-offs matter. Connect to real development when it adds value. Do not force strained examples.

## Markdown presentation (required)

| Element | Rule |
|---------|------|
| Title | Single `#` H1 |
| Sections | ATX `##` / `###`; never bare `1. Title` lines |
| Header metadata | Blockquote: Status, Module, Chapter, Audience, profile, depth, Java version, review date, verification note |
| Java code | Fenced with ` ```java ` |
| Shell | Fenced with ` ```bash ` or ` ```powershell ` |
| Tables | GFM pipe tables |
| Diagrams | ` ```mermaid ` only; explain every diagram |
| Links | Markdown links |
| Checklists | `- [ ]` / `- [x]` under Review Checklist |

Broken presentation fails review even if prose is strong.

## Chapter format

Use [templates/chapter-template.md](templates/chapter-template.md). Sections are conditional unless mandatory. Record omissions.

| Mandatory for most chapters | Conditional |
| --------------------------- | ----------- |
| Learning objectives | Internal behavior |
| Prerequisites | Performance |
| Why this exists | Security |
| Conceptual explanation | Language comparisons |
| Mechanism and execution flow (or merge note) | Advanced examples |
| Terminology | Real-world use cases |
| Examples with honest labels | Design trade-offs |
| Common mistakes | Compatibility / version notes |
| Summary and references | Interview questions; Revision and Mastery |
| Review checklist | Deferred topics after local teaching |

**Exercise pattern:** tiered exercises, then solutions that explain reasoning. Keep solutions out of the exercise list.

## Code examples

- Idiomatic Java 21
- Fence with `java`
- Self-contained programs under `examples/`
- Teaching comments required for new or rewritten `examples/**/*.java`
- Honest verification labels
- Record JDK version
- Do not present insecure demos as production-ready
- Do not commit `.class` files

## Guarantees vs implementation

- Distinguish JLS from Java SE APIs
- Distinguish JVMS from HotSpot
- Distinguish framework behavior from language rules
- Label preview, incubator, deprecated, and removed features
- Never present HotSpot or Spring internals as universal Java law

## Version policy

- Primary path: **Java 21 LTS**
- Newer LTS and feature releases may appear in version notes; do not silently change the baseline
- For version-sensitive claims: version introduced, status, production notes

## Curriculum philosophy

- Foundations and core Java before Spring Boot
- Split modules finely enough for textbook depth
- Exercises, assessments, and projects stay separate from explanatory chapters where practical
- Main documentation is both textbook and revision reference

## Citations

1. JLS
2. JVMS
3. Official Java API documentation
4. OpenJDK source and documentation
5. Framework documentation
6. Authoritative books and articles

Never fabricate citations or results.

## Status vocabulary

| Status | Meaning |
|--------|---------|
| Not started | Planned only |
| In progress | Actively being written |
| Drafted | Full draft; not yet reviewed |
| Needs review | Awaiting review |
| Needs revision | Review found gaps |
| Completed | Passed depth gate + Mandatory Depth Review + checklist + valid markdown |

Never mark `Completed` for a light edit, Level-1 awareness on a Level-3 topic, or broken markdown.

Pre-rebuild `Completed` rows remain visible as history until that chapter is rewritten. They do not satisfy this standard.

## Assessments and solutions

- Solutions in separate `*-solutions.md` files
- After all chapters in a rewritten module are `Completed`, create the module assessment
- Do not create empty placeholders
- Solutions explain reasoning, not only code

## Incremental writing

Work module-by-module, chapter-by-chapter, following `REBUILD-PLAN.md`. Report incomplete work honestly in `PROGRESS.md`.
