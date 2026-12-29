# Assessment: Module 01 — Introduction to Java

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Prerequisites:** Rewritten Module 01 chapters 01–09  
> **Estimated time:** 75–100 minutes  
> **Solutions:** [01-java-getting-started-assessment-solutions.md](01-java-getting-started-assessment-solutions.md)

This assessment matches the rebuild curriculum.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.

## Part A — Conceptual Questions

1. What are the two halves of the definition of Java in Chapter 01?
2. Give two conditions required for “write once, run anywhere.”
3. Why does this handbook target Java 21 LTS rather than silently using the newest release?
4. Name one Go, one C#, and one Python false friend.
5. Define JDK, JRE, and JVM in one sentence each.
6. What should `JAVA_HOME` point to? What belongs on `PATH`?
7. What is the difference between `javac` and `java`?
8. Explain each part of `public static void main(String[] args)` at Module 01 level.
9. What does `import` do, and what does it not do?
10. How do you read a `javac` error?

## Part B — Coding Challenges

### B1. Beginner

Write `HelloMain.java` with a classic `main` that prints `Hello, Java!`. Compile and run it.

### B2. Intermediate

Write a program that prints `argCount=` and, only if an argument exists, `firstArg=`.

### B3. Packages

Create packages `lib` and `cli`. `lib.Banner` returns `"ready"`. `cli.Main` prints that value. Compile with `-d out` and run with `-cp out cli.Main`.

## Part C — Debugging Exercises

### C1. Missing semicolon

Predict the `javac` message shape for a `println` missing `;`, then confirm.

### C2. Classpath

After compiling packaged classes to `out`, run `java cli.Main` without `-cp out`. Explain the failure.

## Part D — Advanced / Expert Problems

1. A machine prints `java -version` as 21 but `javac` is not found. What can you still do? What can you not do?
2. Why is printing raw `Runtime.freeMemory()` a poor first GC lesson?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 01 index](../../01-java-getting-started/README.md)
- [examples/01-getting-started/](../../examples/01-getting-started/)
