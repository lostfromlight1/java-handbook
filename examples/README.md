# Examples

Runnable programs for the rewritten handbook chapters. Compile each program from its own folder with the commands in that folder’s `README.md`.

## Current layout

| Folder | Module |
|--------|--------|
| `01-getting-started/` | Module 01 — Introduction to Java |
| `02-fundamentals/` | Module 02 — Java Fundamentals |
| `03-control-flow/` | Module 03 — Control Flow |
| `04-methods/` | Module 04 — Methods |
| `05-oop/` | Module 05 — Object-Oriented Programming |
| `06-classes/` | Module 06 — Classes and Objects |
| `07-inheritance/` | Module 07 — Inheritance and Polymorphism |
| `08-interfaces/` | Module 08 — Interfaces and Abstraction |

Each example folder starts with its chapter number, so the folders stay in study order. For example, `08-interfaces/01-why-interfaces/` belongs to Module 08 Chapter 01.

Pre-rebuild demo trees were removed on 2026-12-29. New examples are added when their rewritten chapter is written.

## IDE note (Cursor / VS Code Java)

Most demos are standalone `javac` programs in the default package. They are not one multi-module Maven or Gradle app.

If the Java language server reports false errors such as `The type X is already defined`, run **Java: Clean Java Language Server Workspace** and reload the window.
