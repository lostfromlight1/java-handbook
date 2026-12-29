# Java Learning Textbook and Engineering Handbook

A comprehensive, technically accurate Java textbook and professional reference—from absolute beginner programming foundations through advanced JVM internals, Spring Boot, and production backend engineering.

**Primary curriculum version:** Java 21 LTS  
**Local validation JDK (rebuild):** Oracle JDK 21.0.9  
**Latest LTS (documented, not primary):** Java 25  
**Latest feature release (awareness):** Java 27 (non-LTS)

This repository is being rebuilt to textbook depth. Old `Completed` rows are historical. Old chapter files are deleted as rewritten replacements land.

## Who this is for

| Track | Audience | How to use |
|-------|----------|------------|
| **Track A — Complete beginner** | Never programmed before | Follow [LEARNING-ROADMAP.md](LEARNING-ROADMAP.md) from Module 00 in study order |
| **Track B — Revision and mastery** | Existing Java developers | Take the [diagnostic](assessments/diagnostic/README.md), then revise gap chapters once rewritten modules exist |

## How to navigate

1. Read [LEARNING-ROADMAP.md](LEARNING-ROADMAP.md) for prerequisites, study order, and both learning tracks.
2. Read [REBUILD-PLAN.md](REBUILD-PLAN.md). Phase 2 is the new curriculum map; chapter writing starts only after that map is accepted.
3. Check [PROGRESS.md](PROGRESS.md) for rebuild status (planned ≠ complete).
4. Follow [DOCUMENTATION-STANDARDS.md](DOCUMENTATION-STANDARDS.md) if you contribute content.
5. Use [GLOSSARY.md](GLOSSARY.md) for shared terminology.
6. Prefer official sources listed in [REFERENCES.md](REFERENCES.md).

## Repository map

| Path | Purpose |
|------|---------|
| `00-…`–`53-…` | Curriculum modules (indexes list planned chapters; write chapters one at a time) |
| `examples/` | Runnable Java examples validated on JDK 21 |
| `assessments/` | Diagnostics, module assessments, challenges |
| `projects/` | Progressive project specifications |
| `appendix/` | Quick reference, version history, language comparisons |
| `templates/` | Chapter, exercise, project, and assessment templates |
| `.cursor/` | Rules, agents, and documentation skill for consistent authoring |

## Core principles

- **Quality over quantity** — no shallow chapters; no fabricated compiler or benchmark results.
- **Explain it now, expand it later** — introduce concepts properly when they first appear; deepen them in later modules.
- **Standalone chapters** — each completed chapter should be usable for learning and revision without constantly opening other files.
- **Core Java before Spring Boot** — frameworks explain mechanisms; they do not replace fundamentals.
- **Spec vs implementation** — distinguish JLS, JVMS, HotSpot, and framework behavior.
- **Honest progress** — only mark work complete after the quality checklist passes.

## Start here

- Beginners: Module 00 remains the Track A prerequisite in the roadmap, but Module 00 was skipped for now. Start reading at [What Is Java?](01-java-getting-started/01-what-is-java.md). Module 01 is rewritten.
- Experienced developers: [assessments/diagnostic/README.md](assessments/diagnostic/README.md)

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) and `.cursor/skills/java-documentation/SKILL.md`.
