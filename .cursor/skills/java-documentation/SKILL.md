---
name: java-documentation
description: Builds and maintains the Java textbook—new chapters, expansions, research, examples, JVM notes, exercises, reviews, assessments, and progress updates. Use when working on handbook markdown, examples, appendix, assessments, roadmap, or PROGRESS.md.
---

# Java documentation skill

Reusable workflow for this repository. Details live in linked files; keep this skill actionable.

Read `REBUILD-PLAN.md` first. The handbook is being rebuilt; historical `Completed` rows are not the new standard.

## Default speed pipeline (quality preserved)

Prefer a **thin default path**. Full multi-agent fan-out is the exception, not the baseline.

**Default chapter path (foundations / most Technical chapters):**

1. Brief self-scope (objectives, teach-now vs defer, profile) — write it; do **not** launch `curriculum-architect` unless needed (below).
2. Draft with `java-instructor` **or** write directly using the template + depth gate.
3. One Verified `examples/` program (`javac` / `java` as needed); teaching comments required.
4. Short comparison table **in the draft** when a false friend exists; link the appendix for long form.
5. **One** `documentation-reviewer` pass — **blockers only** for `Completed`.
6. Patch blockers in place; **at most one** re-review, and only if a blocker was fixed.
7. Update `PROGRESS.md` / module README / glossary to match reality.

**Do not cut (quality floor):**

- Depth gate + Levels 1–4 / chapter profile fit
- Honest Verified / Illustrative labels (never invent output)
- JLS / JVMS vs HotSpot / framework labeling when making implementation claims
- Explain-before-use; no “later chapter” substitute for needed teaching
- Valid markdown presentation
- Enough chapters per module that each topic can reach its depth target

**Skip or defer by default (speed):**

- Launching curriculum + internals + backend agents on every chapter
- Second/third review rounds for nits
- Regenerating a whole chapter to fix one wrong sentence or diagram node
- Re-running examples after comment-only or checklist-only edits
- Filler Interview / Security / Performance sections when they add no teaching value (record omission)

### When to launch subagents

| Agent | Launch when | Skip when |
|-------|-------------|-----------|
| `curriculum-architect` | Rebuild curriculum pass, module start, ambiguous scope, suspected wrong order, a module is too thin, user asks to scope/split | Ordinary sequential chapter with a clear roadmap row after the curriculum is fixed |
| `java-internals-researcher` | JVM/GC/JMM/class-loading/bytecode claims, or Deep-dive topics | Pure syntax/API chapters with only JLS/API claims |
| `java-instructor` | Drafting or expanding a chapter | Tiny metadata/PROGRESS-only edits |
| `backend-engineer` | Production HTTP/DB/Spring patterns after language foundations | Early language chapters |
| `documentation-reviewer` | After a substantial draft, before `Completed` | Nit-only follow-ups already decided as optional |

**Full pipeline** (curriculum → internals → draft → review): use for Deep-dive chapters, JVM/JMM/concurrency, or when the user explicitly asks for maximum care.

## Before any write

1. Read `REBUILD-PLAN.md`, `PROGRESS.md`, and the relevant module `README.md`.
2. Read `LEARNING-ROADMAP.md` for prerequisites—do not skip foundations. During rebuild phase “curriculum”, the roadmap may still be the old thin map; do not write chapters against it until the plan says the new map is accepted.
3. Read `DOCUMENTATION-STANDARDS.md` and `templates/chapter-template.md`.
4. Inspect existing files; do not overwrite casually. Pre-rebuild chapters are not exemplars. Delete old chapter files as rewritten replacements land, and retarget live links.
5. If improving existing docs after writing has started: identify shallow definitions, unexplained first appearances, improper deferrals, and **broken markdown presentation** before rewriting.

## Create or expand a chapter

1. **Scope** — objectives, teach-now vs defer, chapter profile. Self-scope by default; use `curriculum-architect` only per the table above.
2. **Research** — follow source hierarchy: JLS → JVMS → API docs → OpenJDK → framework docs → books. Use `java-internals-researcher` only for implementation-specific or Deep-dive claims.
3. **Draft** — use master template; include **mandatory pedagogical elements**; omit conditional sections that lack value (record omissions); write **Mechanism and Execution Flow** when applicable.
4. **Markdown presentation** — H1 + metadata blockquote; ATX `##`/`###`; fence `java` / `bash` / `powershell`; GFM tables; valid `mermaid` only; markdown links.
5. **Explain-before-use** — define terminology and unfamiliar syntax before examples rely on them.
6. **Standalone pass** — reader can understand without constantly opening others; brief prerequisite refreshers + links for depth.
7. **Claim qualification** — typical/common language; educational vs production; no absolute claims without caveats.
8. **Internals** — verify JVM/compiler claims when made; label JLS/JVMS vs HotSpot; never treat one runtime detail as universal law.
9. **Examples** — place under `examples/`; label **Verified** / **Compile-verified** / **Illustrative**; run Verified on JDK 21; record real output and `java`/`javac` version.
    - **Teaching comments** required for new/rewritten `examples/**/*.java`. Follow `.cursor/rules/example-teaching-comments.mdc`.
    - Capture output **once** before embedding. Re-run only if the program or claimed output changes.
10. **Exercises** — tiered sets with solutions that explain reasoning. Keep Interview / Revision proportional.
11. **Review** — one `documentation-reviewer` pass. **Blockers** must be fixed before `Completed`. **Nits** may ship. At most one re-review after blockers.
12. **Progress** — update statuses only after depth gate, Mandatory Depth Review, presentation quality, and checklist pass.

## Depth gate (mandatory)

For each major concept include when applicable:

- Detailed conceptual explanation (what / why / how / when / trade-offs)
- Progressive examples (minimal → realistic → advanced)
- Real-world use cases
- Edge cases and limitations
- Incorrect implementations and why they are wrong
- Internal behavior when relevant
- Practical and advanced applications
- Design trade-offs

## Mandatory Depth Review (Levels 1–4) and profiles

| Profile | Typical depth |
|---------|---------------|
| Conceptual | Levels 1–2 |
| Technical | Levels 2–3 (core language/APIs usually ≥ 3) |
| Deep-dive | Levels 3–4 (Level 4 on critical mechanisms) |

Reject Level-1-only drafts. Reject strong prose with broken markdown.

### How to achieve depth (writing order per major concept)

1. Motivation
2. Full definition with a concrete scenario
3. Mechanism and execution flow (then internals if needed)
4. Contrast with the wrong approach
5. Progressive examples with verification labels
6. Limits, trade-offs, version caveats (labeled)
7. Revision and Mastery for Track B / Technical / Deep-dive

Do not inflate line counts with repetition.

## Progressive explanation rules

- **First appearance:** meaning, purpose, basic behavior, simple example.
- **Later dedicated chapter:** deepen. Never use a later chapter as a substitute.
- After local teaching, orientation chapters may list deferred topics.
- Do not copy-paste unchanged text across modules.

## Assessments

- After all chapters in a module are `Completed` under the **new** standards, create `assessments/module-assessments/NN-*-assessment.md`.
- Solutions in `NN-*-assessment-solutions.md` only.
- Do not create empty placeholders. Old assessments do not count until their module is rewritten.

## Diagrams and citations

- Mermaid when it teaches structure or flow; explain every diagram; never force diagrams.
- Source hierarchy: JLS → JVMS → API docs → OpenJDK → framework docs → books.
- Never fabricate citations or execution results.
- Primary baseline: **Java 21 LTS**.

## Additional resources

- Plan: [REBUILD-PLAN.md](../../../REBUILD-PLAN.md)
- Standards: [DOCUMENTATION-STANDARDS.md](../../../DOCUMENTATION-STANDARDS.md)
- Chapter template: [templates/chapter-template.md](../../../templates/chapter-template.md)
- Assessment template: [templates/assessment-template.md](../../../templates/assessment-template.md)
- Review checklist: [review-checklist.md](review-checklist.md)
