# Java versus Other Languages

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 03 — Java versus Other Languages  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Conceptual  
> **Depth target:** Levels 1–2  
> **Verification note:** `examples/01-getting-started/03-java-on-its-own-terms/JavaOnItsOwnTerms.java` compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. Other-language snippets are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain Java on its own terms before comparing it with another language.
- Name the main false friends for readers coming from Go, C#, or Python.
- Contrast compile-then-run Java with typical Python and Go workflows at orientation level.
- Read a small typed Java program that would be written differently in those languages.
- Know where the long comparison notes live.

## 2. Prerequisites

- [01-what-is-java.md](01-what-is-java.md) — language vs platform
- [02-history-and-design-philosophy.md](02-history-and-design-philosophy.md) — design aims

You do not need to know Go, C#, or Python. Comparisons are optional orientation. If you have never programmed in those languages, read §4.1 and the Verified Java example, then skim the tables.

## 3. Why This Concept Exists

People transfer habits. A Python habit (“run the source file”), a Go habit (“ship one native binary”), or a C# habit (“this looks like Java, so the details match”) can produce wrong Java.

This chapter prevents those false friends. It does not teach the other languages. Long tables belong in the appendix.

## 4. Conceptual Explanation

### 4.1 Java on its own terms

Java is a statically typed, class-based language that normally compiles to bytecode and runs on a JVM with the Java SE libraries.

A typical learning workflow is:

1. Write a `.java` file.
2. Compile with `javac`.
3. Launch with `java`.

Types are part of the source. A variable declared as `int` is not a string. The compiler checks many of those rules before the program runs.

That is enough Java to compare. Do not start from “Java is Python with types” or “Java is C# without properties.”

### 4.2 False friends

A **false friend** is a familiar-looking idea that behaves differently.

| If you know… | Tempting assumption | Java reality at this stage |
|--------------|---------------------|----------------------------|
| Python | Run the `.java` file like a script | Usual path is compile, then launch |
| Python | Names are dynamically typed | Java checks types at compile time |
| Go | The compiler always emits a native OS binary | Java’s usual portable artifact is bytecode for a JVM |
| Go | Errors are always returned as values | Java commonly uses exceptions; details in Module 14 |
| C# | Same keyword means the same runtime | C# typically runs on .NET/CLR, not the JVM |
| C# | `null` and exceptions match exactly | Similar surface, different details; do not assume identity |

Java also has features that look like other languages but are still Java: `var` is local type inference, not dynamic typing (Module 02). Records are Java types, not C# records (Module 15).

### 4.3 Execution model, briefly

```mermaid
flowchart TD
  javaSrc["Java source"] --> javac["javac"] --> bytecode["class files"] --> jvm["JVM"]
  pySrc["Python source"] --> pyRun["Python runtime"]
  goSrc["Go source"] --> goBuild["Go toolchain"] --> native["Target-specific executable"]
  csSrc["C# source"] --> csharp["C# compiler"] --> clr[".NET runtime"]
```

These are typical models, not the only packaging options. Java can be packaged with a runtime. Python can be frozen. Go can use cgo. C# can use Native AOT. The diagram shows the default mental model a beginner should start with.

### 4.4 What not to do with comparisons

- Do not rank languages as better or worse in general.
- Do not copy syntax from another language into a `.java` file.
- Do not skip the Java explanation because a comparison table exists.

## 5. Mechanism and Execution Flow

For the Verified Java program:

1. `javac` checks Java types and syntax.
2. If the source is legal, it writes a class file.
3. `java` starts a JVM and runs `main`.
4. The program prints a language name, the handbook baseline, and a boolean result of a typed comparison.

A Python interpreter would not apply that compile step in the same way. A Go build would usually produce an executable for one OS/CPU pair. Those differences are workflow differences, not proof that one language cannot write the same idea.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **False friend** | A familiar idea that does not transfer unchanged |
| **Static typing** | Types checked before the program runs, typically at compile time |
| **Dynamic typing** | Many type checks happen while the program runs |
| **Bytecode** | JVM instructions in class files |
| **Native executable** | Machine code for a particular OS and CPU |
| **CLR** | Common Language Runtime used by .NET |

## 7. Step-by-Step Examples

### 7.1 Java, Verified

**File:** [`examples/01-getting-started/03-java-on-its-own-terms/JavaOnItsOwnTerms.java`](../examples/01-getting-started/03-java-on-its-own-terms/JavaOnItsOwnTerms.java)

```java
public class JavaOnItsOwnTerms {
    public static void main(String[] args) {
        String language = "Java";
        int baseline = 21;
        System.out.println("language=" + language);
        System.out.println("baseline=" + baseline);
        System.out.println("typed=" + (baseline > 0));
    }
}
```

`String` and `int` are different types. `baseline > 0` is a boolean test on an `int`. The `+` in `println` builds the printed text.

```bash
javac JavaOnItsOwnTerms.java
java JavaOnItsOwnTerms
```

**Verified** on Oracle JDK 21.0.9, 2026-12-28:

```text
language=Java
baseline=21
typed=true
```

### 7.2 Illustrative contrasts

These snippets are **Illustrative**. They were not compiled in Go, C#, or Python for this chapter. They only show shape.

Python-style script idea:

```python
language = "Java"
baseline = 21
print("language=" + language)
```

Go-style entry point idea:

```go
package main
import "fmt"
func main() {
    language := "Java"
    baseline := 21
    fmt.Println("language=" + language, baseline)
}
```

C#-style entry point idea:

```csharp
class Program {
    static void Main() {
        string language = "Java";
        int baseline = 21;
        System.Console.WriteLine("language=" + language);
    }
}
```

C# looks closest. That closeness is exactly why false friends are dangerous: similar braces do not make the runtimes, libraries, or type systems identical.

## 8. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| I can run `.java` the way I run `.py` | Use `javac` then `java` for the usual JDK workflow |
| Java compiles like Go, so I get `program.exe` from `javac` | `javac` produces class files |
| C# and Java are the same language | Shared C-family syntax; different platforms |
| Python’s lack of declared types means types do not matter | Java’s compiler uses declared types |
| Comparisons replace learning Java | Java is taught on its own terms |

## 9. Edge Cases and Limitations

- JShell can evaluate Java snippets without a named class file on disk. That is still Java, not Python. Chapter 06 covers JShell.
- Java 21 has preview features for simpler beginner entry points. They are not the main path of this handbook and must be labeled when used.
- Other JVM languages (Kotlin, Scala) can look different and still run on a JVM. This chapter compares Java with Go, C#, and Python only.

## 10. Revision and Mastery

Track B:

1. Why is C# the most dangerous false friend for syntax, and not for runtime?
2. What artifact does `javac` produce?
3. Why is `var` in Java not evidence that Java is dynamically typed?
4. When should you open the appendix comparison notes?

## 11. Exercises

### Beginner

1. Run the Verified Java program.
2. In one sentence, what does `javac` produce?
3. Name one Python false friend.

### Intermediate

4. Why might a Go developer be surprised by needing a JVM?
5. Why is “C# looks like Java” incomplete?

### Advanced

6. A program must ship to machines with no preinstalled runtime. Which packaging questions appear for Java, Go, and Python? Stay at orientation level; do not design a full installer.

## 12. Solutions and Discussion

1. Expected output: `language=Java`, `baseline=21`, `typed=true`.
2. Class files containing bytecode, not a portable native executable as the usual default.
3. Running source as a script, or dynamic typing of names.
4. Java’s usual portable artifact is bytecode; a compatible JVM must run it unless a runtime is packaged with the app.
5. The syntax is similar; the platforms (JVM vs CLR), libraries, and many language details differ.
6. Java: ship class files plus a JVM, or a packaged runtime. Go: ship a target-specific executable, watching native dependencies. Python: ship an interpreter/runtime or a frozen bundle. Exact packaging is a later deployment topic (Module 48).

## 13. Chapter Summary

- Learn Java as a statically typed, compile-then-run JVM language first.
- Go, C#, and Python each create different false friends.
- C# looks closest and still is not Java.
- The Verified example is ordinary Java, not a hybrid of other languages.
- Long comparisons live in the appendix.

## 14. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| Long Java vs Go/C#/Python notes | [appendix/java-vs-go.md](../appendix/java-vs-go.md), [java-vs-csharp.md](../appendix/java-vs-csharp.md), [java-vs-python.md](../appendix/java-vs-python.md) |
| JDK tools | Chapter 04 |
| `var` | Module 02 |
| Exceptions | Module 14 |

Next: [04-jdk-jre-and-jvm.md](04-jdk-jre-and-jvm.md)

## 15. References and Further Reading

- [JLS Java SE 21, Chapter 1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-1.html)
- [appendix/java-vs-go.md](../appendix/java-vs-go.md)
- [appendix/java-vs-csharp.md](../appendix/java-vs-csharp.md)
- [appendix/java-vs-python.md](../appendix/java-vs-python.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate passed for Conceptual Levels 1–2
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated after review

**Omissions (section → reason):**

- Performance / Security / Internals → not needed for this orientation chapter.
- Interview questions → Revision and Mastery is enough here.
