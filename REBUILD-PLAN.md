# Java handbook rebuild plan

Read this file first in every new chat. Do not ask the user to restate the goal.

## Goal

Rebuild this repository to the same authoring bar as `D:\Codes\golang-handbook`:

- Textbook depth per chapter (Levels 1–4, Verified examples, one reviewer pass)
- Many chapters per module, not two or three overview chapters
- Rules, skill, agents, and standards already aligned (phase 1, done)

Old chapter files and old `Completed` rows are **historical**. They are not the new standard.

## Audience and baseline

- Track A beginners and Track B revision
- Java **21 LTS**
- Local JDK seen on 2026-12-28: Oracle JDK **21.0.9** (`javac 21.0.9`). Re-check with `java -version` and `javac -version` before new Verified runs.

## Phases

| Phase | Status | What |
|-------|--------|------|
| 1. Authoring system | **Done** (2026-12-28) | Rules, skill, agents, standards, templates, this plan |
| 2. Curriculum | **Done** (2026-12-28); **accepted** | New `LEARNING-ROADMAP.md`, module READMEs, and `PROGRESS.md` list 455 planned chapters across folders 00–53. User accepted the map and chose to skip Module 00 for now. |
| 3. Write chapters | **In progress** | User skipped Module 00. Start at **Module 01, chapter 01**. One chapter at a time, full depth, Verified example, documentation-reviewer, then `Completed`. |
| 4. Assessments | **In progress** | Modules 01–08 assessments rewritten after each module’s rewritten chapters were `Completed`. Later modules: write the assessment after that module’s rewritten chapters are `Completed`. |

## Phase 2 instructions (complete; accepted 2026-12-28)

The map is accepted. User chose to skip Module 00 and start at Module 01 chapter 01. Module 00 remains `Not started` until rewritten later.

## Phase 2 instructions (historical)

When the user says `continue` or opens a new chat:

1. Read this plan, `DOCUMENTATION-STANDARDS.md`, `.cursor/skills/java-documentation/SKILL.md`, `LEARNING-ROADMAP.md`, and `PROGRESS.md`.
2. Launch `curriculum-architect` (or do the same work directly) to propose a new curriculum.
3. Requirements for the new map:
   - Keep a foundations-first order: programming/Java start → language → OOP → collections/generics → exceptions → concurrency/JVM later → backend/Spring only after language.
   - Each module gets a numbered chapter list comparable in density to the Go handbook. Foundations modules should usually have many chapters, not 2–5 surveys.
   - Name files `NN-short-topic.md`. Do not create the chapter markdown until that chapter is being written.
   - Record teach-now vs defer per chapter.
4. Update `LEARNING-ROADMAP.md`, module `README.md` indexes, and `PROGRESS.md` to the **new** map. Mark new chapters `Not started`. Do not keep pretending old chapters are Completed under the new standard—move old status into a short “pre-rebuild archive” note in `PROGRESS.md`.
5. Stop after the curriculum is written and summarized. **Do not start Module 01 chapter 01 until the user accepts the chapter list**, unless the user already said to proceed.
6. Update the phase table in this file when phase 2 finishes.

## Phase 3 instructions

- User asked to restart writing from **Module 01, chapter 01**.
- After map acceptance, the user chose to skip Module 00.
- Module 01 rewritten chapters 01–09 are Completed (user exception: finish the basic module without stopping).
- Module 02 chapters 01–14 and the Module 02 assessment are Completed.
- Module 03 chapters 01–10 and the Module 03 assessment are Completed. Pre-rebuild Module 03 chapter files were removed when rewriting began.
- Module 04 chapters 01–10 and the Module 04 assessment are Completed. Pre-rebuild Module 04 chapter files were removed when rewriting began.
- Module 05 chapters 01–09 and the Module 05 assessment are Completed. Pre-rebuild Module 05 chapter files were removed when rewriting began.
- Module 06 chapters 01–12 and the Module 06 assessment are Completed. Pre-rebuild Module 06 chapter files were removed when rewriting began.
- Module 07 chapters 01–09 and the Module 07 assessment are Completed. Pre-rebuild Module 07 chapter files were removed when rewriting began.
- Module 08 chapters 01–09 and the Module 08 assessment are Completed. Pre-rebuild Module 08 chapter files were removed when rewriting began. Next: Module 09 chapter 01, unless the user asks otherwise.
- Module 00 remains planned and `Not started`; rewrite it later unless the user asks sooner.
- Pipeline per chapter: self-scope → draft → one Verified example on JDK 21 → one documentation-reviewer pass → patch blockers → `Completed` → update `PROGRESS.md`.
- From Module 02 onward: one chapter at a time. No empty stubs.
- Default: do not launch every specialist agent on every chapter. See the skill table.
- Delete pre-rebuild chapter files as rewritten replacements land. After Module 01 was Completed, its old chapter files were removed. Module 02 old chapter files and the old Module 02 assessment were removed when rewriting started. Do the same for later modules: when rewriting a module begins, delete that module’s old chapter files; when the rewritten module assessment is written, it replaces any old assessment.

## Resume phrases

- `continue` → do the current phase in this file.
- After phase 2 acceptance, `continue` writes the next unfinished chapter in the accepted map.
- Do not restart phase 1.
- Do not deepen the old 00–53 curriculum unless the user asks for a scoped salvage of one file.

## Done in phase 1

- `.cursor/rules/*` rewritten for the Go-handbook workflow, plus rebuild and teaching-comment rules
- `.cursor/skills/java-documentation/` rewritten
- Agents aligned: curriculum-architect, java-instructor, java-internals-researcher, documentation-reviewer, backend-engineer
- Removed separate `jvm-specialist` and `java-code-reviewer` agents; their duties sit in the internals researcher, instructor, and reviewer
- `DOCUMENTATION-STANDARDS.md` and chapter/assessment templates updated
- This plan added

## Done in phase 2

- Kept folders `00`–`53`; expanded planned chapters to 455 (`NN-short-topic.md`)
- Study order: 00–23, then 29–31, then 24–28, then 32–53
- Teach-now vs defer recorded per planned chapter
- Old chapter files were left on disk during phase 2; phase 3 now deletes them as rewritten replacements land
- No chapter bodies and no empty stubs

## Out of scope until later phases

- Rewriting appendix comparisons
- Handbook-wide deletion of every remaining old module in one pass; delete module-by-module as rewriting reaches that module
- Marking any new chapter Completed without the depth gate and review
