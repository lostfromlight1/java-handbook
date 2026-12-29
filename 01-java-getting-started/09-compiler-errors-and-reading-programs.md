# Compiler Errors and Reading Programs

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 09 — Compiler Errors and Reading Programs  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `ReadPrograms.java` compiled and run, and the two broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Read a small Java program from top to bottom: class, `main`, statements, braces.
- Read a `javac` error: file, line, message, and caret.
- Recognize missing semicolons, unknown names, and mismatched braces as common first errors.
- Distinguish a compile-time error from a runtime failure.
- Fix the first error before chasing later messages.
- Know that IDE debuggers come later; this chapter uses the compiler’s text.

## 2. Prerequisites

- [07-first-program-and-main.md](07-first-program-and-main.md)
- [08-packages-classpath-and-project-layout.md](08-packages-classpath-and-project-layout.md)

Module 03 teaches `if` fully. This chapter uses only the reading skill: follow braces and statements. Module 31 deepens debugging tools.

## 3. Why This Concept Exists

Beginners often treat compiler output as noise. The compiler is reporting a specific rule failure at a specific place. If you can read that report, you can fix programs without guessing. If you can read a small program, you can predict what it prints before you run it.

## 4. Conceptual Explanation

### 4.1 How to read a small program

Read in this order:

1. **File and class name** — do they match?
2. **Package and imports** — if present, do folders match?
3. **`main`** — this is where a simple program starts.
4. **Statements** — usually end with `;`.
5. **Braces** — each `{` needs a matching `}`.
6. **Names** — a name must be declared before this chapter’s simple uses. (Fields and methods have their own rules later.)

Then predict the output. Then compile and run.

### 4.2 Compile-time versus runtime

- A **compile-time error** comes from `javac`. The source is not accepted. Fix the source.
- A **runtime failure** happens after a successful compile, while `java` is running. Chapter 07’s unguarded `args[0]` is an example.

Do not try to “run past” a compile error. There is no trustworthy new class file for that failed compilation.

### 4.3 Anatomy of a javac error

A typical error has:

- file name and line number,
- the word `error`,
- a message,
- the source line,
- a caret `^` pointing near the problem.

Read the **first** error first. Later errors are often consequences of the first one.

### 4.4 Common first errors

| Symptom | Common cause |
|---------|----------------|
| `';' expected` | Missing semicolon |
| `cannot find symbol` | Typo or undeclared name |
| `reached end of file while parsing` | Missing `}` |
| `class X is public, should be declared in a file named X.java` | File/class name mismatch |
| `Could not find or load main class` | Launch problem, not always a compile problem |

The last row is a **runtime/launch** message from `java`, not from `javac`. Chapter 08 showed that failure when the classpath was wrong.

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  src["Source file"]
  javac["javac"]
  ok{"Legal Java?"}
  err["Print errors; stop"]
  cls["Class file"]
  javaCmd["java"]
  run{"Runtime OK?"}
  out["Output"]
  fail["Runtime failure"]

  src --> javac --> ok
  ok -->|no| err
  ok -->|yes| cls --> javaCmd --> run
  run -->|yes| out
  run -->|no| fail
```

Reading a program is the reverse skill: look at source, predict `out`, then use the compiler and launcher to check the prediction.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Compile-time error** | `javac` rejected the source |
| **Runtime failure** | The program compiled, then failed while running |
| **Caret** | `^` marking the compiler’s position |
| **Symbol** | A name the compiler tried to resolve |
| **Parse** | Reading source according to the grammar |

## 7. Syntax and Language Rules

This chapter does not add new syntax. It insists on rules already used:

- statements end with `;`
- names are declared
- braces match
- public class name matches the file name
- Java is case-sensitive: `message` and `mesage` are different names

## 8. Step-by-Step Examples

### 8.1 A readable program

**File:** [`examples/01-getting-started/09-read-programs/ReadPrograms.java`](../examples/01-getting-started/09-read-programs/ReadPrograms.java)

```java
public class ReadPrograms {
    public static void main(String[] args) {
        String topic = "compiler-errors";
        int chapter = 9;
        System.out.println("topic=" + topic);
        System.out.println("chapter=" + chapter);
        System.out.println("readable=ok");
    }
}
```

Reading: two local variables, then three print lines, in order.

```bash
javac ReadPrograms.java
java ReadPrograms
```

**Verified** output, Oracle JDK 21.0.9, 2026-12-28:

```text
topic=compiler-errors
chapter=9
readable=ok
```

### 8.2 Missing semicolon

**File:** `BrokenMissingSemicolon.java` (intentionally broken)

**Verified** `javac` output:

```text
BrokenMissingSemicolon.java:11: error: ';' expected
        System.out.println("this line is missing a semicolon")
                                                              ^
1 error
```

The caret sits at the end of the line because the compiler expected `;` there. Add the semicolon and recompile.

### 8.3 Unknown name

**File:** `BrokenUnknownName.java`

**Verified** `javac` output:

```text
BrokenUnknownName.java:9: error: cannot find symbol
        System.out.println(mesage);
                           ^
  symbol:   variable mesage
  location: class BrokenUnknownName
1 error
```

The name `mesage` was never declared. The intended name in a fixed program might be `message`. The compiler reports the name it saw, not the name you meant.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Compiler errors are random | They name a file, line, and rule |
| Fix every error message at once | Fix the first error, then recompile |
| `cannot find symbol` means Java is broken | A name was not found; check spelling and declarations |
| If `javac` failed, `java` will show the same error | `java` runs class files; it does not replace the compiler |
| Reading a program means running it first | Predict first, then run |

## 10. Edge Cases and Limitations

- The caret is near the problem, not always on the exact missing character. A missing `}` may be reported at end of file.
- Some errors produce many follow-on messages. Recompile after the first fix.
- IDE squiggles are helpful and can lag or use a different JDK than the terminal. The handbook’s authority for Verified work is `javac` on JDK 21.
- Runtime exceptions have stack traces. Module 14 and Module 31 teach those. This chapter stops at compile errors and the compile/run split.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Compiler rejects illegal source | Errors appear before a bad run | Beginners must learn to read messages |
| First-error discipline | Faster fixes | Tempting to edit every line mentioned |
| Terminal `javac` | Same tool as CI and this handbook | Less cozy than an IDE |

## 12. Revision and Mastery

Track B:

1. Why recompile after fixing the first error instead of trusting later messages?
2. Why is `ClassNotFoundException` at launch not a `javac` error?
3. Why can the caret sit at end of line for a missing semicolon?

## 13. Exercises

### Beginner

1. Read `ReadPrograms` and predict the output, then run it.
2. Compile `BrokenMissingSemicolon.java` and identify the line number in the error.
3. What is the difference between a compile-time error and a runtime failure?

### Intermediate

4. Why does `BrokenUnknownName` mention `mesage` rather than `message`?
5. You see `reached end of file while parsing`. What should you inspect?

### Advanced

6. A program compiles, then throws when reading `args[0]`. Which tool reported the problem, and what should the program have checked?

## 14. Solutions and Discussion

1. `topic=compiler-errors`, `chapter=9`, `readable=ok`.
2. The Verified error is on line 11 of that file.
3. Compile-time: `javac` rejects source. Runtime: compiled program fails while `java` runs it.
4. The compiler reports the undeclared name as written.
5. Missing closing brace or incomplete structure.
6. The JVM reported a runtime failure. The program should have checked `args.length` first.

## 15. Interview Questions

1. **How do you read a javac error?** File, line, message, source line, caret; fix the first error; recompile.
2. **Compile error vs runtime error?** Compile error: source rejected. Runtime error: program ran and failed.

## 16. Chapter Summary

- Read class, `main`, statements, braces, and names; predict output.
- `javac` errors name a place and a rule. Fix the first one.
- Compile-time errors and runtime failures are different stages.
- The Verified broken files show a missing semicolon and an unknown name.

## 17. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| Types and variables in depth | Module 02 |
| Control flow | Module 03 |
| Exceptions and stack traces | Module 14 |
| IDE debugger | Module 31 |

Next module: [02-java-fundamentals](../02-java-fundamentals/README.md)

## 18. References and Further Reading

- [JLS Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/)
- [JDK 21 `javac`](https://docs.oracle.com/en/java/javase/21/docs/specs/man/javac.html)
- [Module 01 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate passed for Technical Levels 2–3
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated after review

**Omissions (section → reason):**

- Language comparisons → not needed.
- Debugger internals → Module 31.
- Performance / Security → not this chapter.
