# First Program and main

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 07 — First Program and main  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/01-getting-started/07-first-program/FirstProgram.java` compiled and run with and without an argument on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Read and write a minimal public class with a `main` method.
- Explain why the class name matches the file name in this workflow.
- Explain each part of `public static void main(String[] args)` at a usable level.
- Use `System.out.println` and `//` comments.
- Pass a command-line argument and read `args.length` safely.
- Name what is deferred to methods, `static`, and packages.

## 2. Prerequisites

- [06-javac-java-and-jshell.md](06-javac-java-and-jshell.md) — compile and launch
- Chapter 01’s idea of a class as a named unit of code

Methods in depth are Module 04. `static` in depth is Module 06. Packages are Chapter 08.

## 3. Why This Concept Exists

Every later example uses this shape. If `main` is a spell you copy without reading, compiler errors and launch errors stay mysterious. This chapter makes the shape honest: what each word is for, and what can wait.

## 4. Conceptual Explanation

### 4.1 The file and the class

A public class named `FirstProgram` belongs in `FirstProgram.java`. The compiler expects that match for a public top-level class.

The class body is wrapped in `{` and `}`. Java is case-sensitive: `FirstProgram` and `firstprogram` are different names.

### 4.2 main is the entry point

When you run `java FirstProgram`, the launcher looks for:

```java
public static void main(String[] args)
```

Each part, at this stage:

| Part | Usable meaning now | Deepened later |
|------|--------------------|----------------|
| `public` | The launcher must be allowed to call `main` | Access modifiers, Module 09 |
| `static` | The launcher calls `main` without constructing a `FirstProgram` object | Module 06 |
| `void` | `main` does not return a value to the launcher | Methods, Module 04 |
| `main` | The required method name for this entry point | — |
| `String[] args` | Array of command-line argument strings | Arrays, Module 11 |

Java 21 also has preview unnamed classes and instance `main` methods. Those are **preview** features in 21 and are **not** the handbook default. This chapter uses the classic `public static void main(String[] args)` form.

### 4.3 Printing

`System.out` is the standard output stream. `println` prints a value and ends the line. `System.out.println("Hello, Java!")` prints that text.

`System` is a class in `java.lang`. You do not import `java.lang` types; they are available automatically.

### 4.4 Comments

`//` starts a comment to the end of the line. `/* ... */` is a block comment. Comments are for humans. The compiler ignores them.

### 4.5 Command-line arguments

`args` holds the strings after the class name:

```bash
java FirstProgram Ada
```

Then `args.length` is 1 and `args[0]` is `Ada`. If you read `args[0]` when `args.length` is 0, the program fails at run time. Check the length first.

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  launch["java FirstProgram Ada"]
  load["JVM loads FirstProgram"]
  main["Calls public static void main"]
  args["args contains Ada"]
  print["println writes lines"]

  launch --> load --> main --> args --> print
```

1. The JVM loads the class.
2. It calls `main` with the argument array.
3. Statements in `main` run from top to bottom unless a later control-flow chapter changes that.
4. When `main` returns, the program ends (for this simple case).

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Class** | Named unit of Java code |
| **Method** | Named block of behavior; `main` is a method |
| **Entry point** | Where the launcher starts the program |
| **`String`** | Text type |
| **`args`** | Command-line arguments |
| **`println`** | Print and end the line |
| **Comment** | Ignored by the compiler; written for people |

## 7. Syntax and Language Rules

- File name and public class name match.
- Statements usually end with `;`.
- Text literals use double quotes: `"Hello, Java!"`.
- `args.length` is the count of arguments.
- Indexes start at 0. The first argument is `args[0]`.
- Braces group the class body and the method body.

## 8. Step-by-Step Examples

**File:** [`examples/01-getting-started/07-first-program/FirstProgram.java`](../examples/01-getting-started/07-first-program/FirstProgram.java)

```java
public class FirstProgram {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.println("argCount=" + args.length);
        if (args.length > 0) {
            System.out.println("firstArg=" + args[0]);
        }
    }
}
```

The `if` statement runs its body only when the condition is true. Module 03 teaches conditions fully. Here it exists so the program does not read a missing argument.

```bash
javac FirstProgram.java
java FirstProgram
```

**Verified** output with no arguments, Oracle JDK 21.0.9, 2026-12-28:

```text
Hello, Java!
argCount=0
```

```bash
java FirstProgram Ada
```

**Verified** output:

```text
Hello, Java!
argCount=1
firstArg=Ada
```

### Incorrect variation

```java
System.out.println(args[0]);
```

If you run with no arguments, this fails at run time because index 0 does not exist. The Verified program checks `args.length > 0` first.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `main` can be named freely | This entry point must be `main` with the expected signature |
| File name does not matter | Public class `FirstProgram` belongs in `FirstProgram.java` |
| `java FirstProgram` looks for a method you choose | The launcher looks for `main` |
| `args[0]` is always safe | Check `args.length` first |
| Comments change program behavior | Comments are ignored by the compiler |

## 10. Edge Cases and Limitations

- `java FirstProgram "Ada Lovelace"` passes one argument if the shell keeps the quotes grouped. Shell quoting is OS-specific.
- A class can have other methods; the launcher still starts at `main`.
- Exit codes and `System.exit` are useful later; they are not required for this first program.
- Preview instance `main` is not used here.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Classic static `main` | Matches production code and this handbook | More words than a script |
| Checking `args.length` | Avoids a runtime failure | Extra lines |
| Matching file and class names | Predictable compile for public classes | Less flexible file naming |

## 12. Revision and Mastery

Track B:

1. Why is `main` `static` in the classic entry point?
2. What happens if the public class name and file name disagree?
3. Why is preview instance `main` not the default in this handbook?

## 13. Exercises

### Beginner

1. Compile and run `FirstProgram` with no arguments.
2. Run it with your name as an argument.
3. What does `void` mean in `main` at this stage?

### Intermediate

4. Explain `args.length` versus `args[0]`.
5. Why does the file need braces around `main`?

### Advanced

6. Write, on paper, a `main` that prints `argCount` only. Then add a safe print of the first argument. You may implement it as a copy of the Verified program with different print text.

## 14. Solutions and Discussion

1. `Hello, Java!` and `argCount=0`.
2. Also prints `argCount=1` and `firstArg=` plus the name you passed.
3. `main` does not return a value to the launcher.
4. `length` is how many arguments exist. `args[0]` is the first argument and is valid only when length is at least 1.
5. Braces mark the method body: the statements that run when `main` is called.
6. Same structure as the Verified program: print the count, then guard `args[0]` with `if (args.length > 0)`.

## 15. Interview Questions

1. **Explain `public static void main(String[] args)`.** Public entry point, called without constructing the class, no return value, receives command-line strings.
2. **Why must the file name match a public class?** The compiler and conventional layout expect `PublicName.java` for public class `PublicName`.

## 16. Chapter Summary

- A first program is a public class with `main`, compiled and launched as in Chapter 06.
- `System.out.println` prints a line. Comments document the code.
- `args` holds command-line strings; check the length before indexing.
- Classic `main` is the Java 21 handbook default. Preview simpler forms are not.

## 17. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| Methods | Module 04 |
| `static` | Module 06 |
| Arrays | Module 11 |
| Packages | Chapter 08 |
| Compiler errors | Chapter 09 |

Next: [08-packages-classpath-and-project-layout.md](08-packages-classpath-and-project-layout.md)

## 18. References and Further Reading

- [JLS Java SE 21, Chapter 12 — execution, including `main`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html)
- [JDK 21 `java` launcher](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html)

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

- Language comparisons → Chapter 03.
- Internals of class loading → Module 26.
- Performance / Security → not this chapter.
