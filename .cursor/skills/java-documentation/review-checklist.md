# Review checklist

Use before marking a chapter `Completed`.

## Triage (speed)

Separate findings before recommending status:

| Class | Examples | Effect on `Completed` |
|-------|----------|------------------------|
| **Blocker** | Wrong Java claim; dishonest Verified label; missing Level 3/4 on a core concept; “later chapter” substitute; broken fences/mermaid; mechanism contradicts verified output | Must fix |
| **Nit** | Missing glossary row; soft wording; optional Interview padding; forward link to a planned-but-unwritten chapter file | Optional follow-up; do not reopen review |

Default: **one** reviewer pass. Re-review only listed blockers after a patch.

## Mandatory Depth Review (Levels 1–4)

- [ ] Chapter **profile** recorded and appropriate
- [ ] Claimed quality level matches profile + topic requirements
- [ ] Core Technical topics reach **≥ Level 3** when required; Deep-dive includes **Level 4** on critical mechanisms
- [ ] Ten-question teaching review answered “yes” for every important concept
- [ ] No tables-only / term-dump / annotation-recipe teaching for major concepts
- [ ] Examples are explained, not merely presented
- [ ] No “later chapter” substitute for a needed current explanation

## Structure and markdown

- [ ] Mandatory pedagogical elements present; conditional sections only when valuable
- [ ] Omissions recorded
- [ ] Mechanism and execution flow explained where applicable (or merge noted)
- [ ] H1 + metadata blockquote
- [ ] ATX headings; `java` and shell fences; GFM tables; valid mermaid
- [ ] Chapter understandable without repeatedly consulting other chapters

## Educational and technical quality

- [ ] Dual-track: beginner-clear and Track B Revision and Mastery when required
- [ ] Prerequisites briefly explained in place
- [ ] Terms and syntax explained before use
- [ ] Claims qualified; JLS/JVMS vs HotSpot/framework labeled
- [ ] Java 21 claims correct; JDK version recorded for Verified runs
- [ ] New/rewritten `examples/**/*.java` include teaching comments
- [ ] Verification labels honest; output from a real run
- [ ] Solutions explain reasoning
- [ ] `PROGRESS.md` accurate

## Status recommendation

- All applicable items pass → recommend `Completed`
- Otherwise → recommend `Needs revision` with a concrete fix list
