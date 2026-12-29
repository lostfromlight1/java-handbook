# Packages, Classpath, and Project Layout

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 08 — Packages, Classpath, and Project Layout  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/01-getting-started/08-packages-layout` compiled with `javac -d out app/App.java greet/Greeter.java` and run with `java -cp out app.App` on Oracle JDK 21.0.9 on 2026-12-28. A launch without `-cp out` failed as recorded below.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a `package` and place the source file in a matching folder.
- Use `import` to shorten a name from another package.
- Compile several files into an output directory with `javac -d`.
- Launch a packaged class with `java -cp` and a fully qualified name.
- Explain why launching without `-cp out`, or launching the short name `App`, fails after classes live in packages.
- Keep one public top-level type per file.

## 2. Prerequisites

- [06-javac-java-and-jshell.md](06-javac-java-and-jshell.md) — classpath as search path
- [07-first-program-and-main.md](07-first-program-and-main.md) — class and `main`

JPMS modules (`module-info.java`) are Module 29. Access-modifier design is Module 09. This chapter uses `public` only as “other packages may use this type.”

## 3. Why This Concept Exists

Real programs are not one file in one folder. Packages prevent name clashes (`app.App` vs another `App`) and match directories on disk. If folders and package names diverge, the compiler or launcher fails even when the Java looks right.

## 4. Conceptual Explanation

### 4.1 Package

A **package** is a namespace for types. The declaration is the first statement in the file, after optional comments:

```java
package greet;
```

The file `Greeter.java` then belongs in a folder named `greet`. The **fully qualified name** of the class is `greet.Greeter`.

The unnamed package (no `package` line) is what Chapters 06–07 used. It is fine for tiny experiments. It is a poor default for multi-file programs.

### 4.2 Folders match packages

```text
packages-layout/
  app/App.java
  greet/Greeter.java
  out/          (created by javac -d)
```

`package app;` requires directory `app`. Nested packages use nested folders (`com.example.billing` → `com/example/billing`). This chapter uses one-level packages.

### 4.3 import

```java
import greet.Greeter;
```

`import` lets `App` write `Greeter` instead of `greet.Greeter`. Import does **not** copy code, download a library, or run anything. It only shortens names.

`java.lang` types such as `String` do not need imports.

### 4.4 One public type per file

A source file may contain only one public top-level class. The file name matches that public class. Helper types can exist, but this handbook’s early examples keep one public class per file.

### 4.5 Compile with -d and run with -cp

```bash
javac -d out app/App.java greet/Greeter.java
java -cp out app.App
```

- `-d out` writes class files under `out/app` and `out/greet`.
- `-cp out` tells the JVM to search `out` for classes.
- The launch name is `app.App`, the fully qualified class name, not `App` and not `app/App.java`.

## 5. Mechanism and Execution Flow

```mermaid
flowchart LR
  src["app/App.java and greet/Greeter.java"]
  javac["javac -d out"]
  out["out/app/App.class and out/greet/Greeter.class"]
  javaCmd["java -cp out app.App"]
  greet["Greeter.greet"]
  print["Hello, world!"]

  src --> javac --> out --> javaCmd --> greet --> print
```

1. `javac` reads both sources, checks packages against folders, and writes class files under `out`.
2. `java -cp out app.App` searches `out` for `app.App`.
3. `App.main` calls `Greeter.greet`.
4. If you omit `-cp out`, the JVM searches the default classpath (current directory) and does not find `app.App`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Package** | Namespace for types |
| **Fully qualified name** | Package plus type, e.g. `app.App` |
| **`import`** | Shortens a name; does not copy code |
| **`-d`** | `javac` output directory |
| **`-cp` / classpath** | Search path for classes |
| **Unnamed package** | No `package` declaration |

## 7. Syntax and Language Rules

- `package` first (after comments).
- Folder names match package names.
- `import greet.Greeter;` after the package declaration.
- Launch packaged classes with the dotted name.
- Compile from the directory that contains the package folders.

## 8. Step-by-Step Examples

Sources:

- [`greet/Greeter.java`](../examples/01-getting-started/08-packages-layout/greet/Greeter.java)
- [`app/App.java`](../examples/01-getting-started/08-packages-layout/app/App.java)

`Greeter.java` lives in folder `greet` because it declares `package greet`. The helper method is `public static`: `public` so `app` can call it, `static` so the call uses the class name `Greeter` without constructing a `Greeter` object. Methods are deepened in Module 04; `static` is deepened in Module 06.

```java
package greet;

public class Greeter {
    public static String greet(String name) {
        return "Hello, " + name + "!";
    }
}
```

`App.java` lives in folder `app`. `import greet.Greeter` shortens the name. `main` uses the `if` guard from Chapter 07, then calls `Greeter.greet(name)` and prints the returned text.

```java
package app;

import greet.Greeter;

public class App {
    public static void main(String[] args) {
        String name = "world";
        if (args.length > 0) {
            name = args[0];
        }
        System.out.println(Greeter.greet(name));
    }
}
```

The launch name is the fully qualified class name `app.App`, not `App`.

From `examples/01-getting-started/08-packages-layout`:

```bash
javac -d out app/App.java greet/Greeter.java
java -cp out app.App
java -cp out app.App Ada
```

**Verified** on Oracle JDK 21.0.9, 2026-12-28:

```text
Hello, world!
Hello, Ada!
```

**Verified** failure when launching without the classpath, from the same directory:

```bash
java app.App
```

```text
Error: Could not find or load main class app.App
Caused by: java.lang.ClassNotFoundException: app.App
```

The class files existed under `out`, but the JVM was not told to search `out`.

### Incorrect layout

Putting `package greet;` in a file that sits in `app/` is wrong. The package declaration and the folder must agree.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Package is only documentation | It is part of the type’s name and usually its folder |
| `import` copies `Greeter` into `App` | Import only shortens the name |
| `java App` still works after adding packages | Use `java -cp out app.App` |
| `javac App.java` from the wrong folder is fine | Paths and package folders matter |
| Classpath is the source folder | At run time the classpath must find **class** files |

## 10. Edge Cases and Limitations

- The unnamed package and named packages do not mix cleanly in larger programs; prefer named packages.
- `*` imports (`import greet.*`) import public types from one package, not subpackages. Prefer explicit imports while learning.
- Windows and Unix path separators differ; Java package names always use dots.
- JAR files on the classpath wait for Module 29.
- `module-info.java` is not required for this layout.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Named packages | Unique names; clear layout | Longer launch names |
| `javac -d out` | Keeps `.class` files out of source folders | Must set `-cp out` |
| Explicit imports | Readable; fewer surprises | More lines than `*` |

## 12. Revision and Mastery

Track B:

1. Why is the launch name `app.App` rather than `App`?
2. What does `-d out` change, and why does run time then need `-cp out`?
3. What does `import` not do?

## 13. Exercises

### Beginner

1. Compile and run the packages-layout example.
2. What folder must contain `Greeter.java` if the package is `greet`?
3. What does `import` do?

### Intermediate

4. Why did `java app.App` fail in the Verified session?
5. Write the fully qualified name of `App`.

### Advanced

6. You compiled with `-d out` but ran `java -cp . app.App`. Explain the failure.

## 14. Solutions and Discussion

1. `Hello, world!` with no args; `Hello, Ada!` with `Ada`.
2. Folder `greet`.
3. Lets you use a short name for a type from another package.
4. Class files were under `out`, and the default classpath did not include `out`.
5. `app.App`.
6. `-cp .` searches the current directory, not `out`. The class files are under `out`.

## 15. Interview Questions

1. **What is a package?** A namespace for types, usually matching directories.
2. **What is the classpath?** Where the compiler and JVM search for classes and JARs.

## 16. Chapter Summary

- Packages name types and match folders.
- `import` shortens names.
- `javac -d out` writes class files under `out`; `java -cp out app.App` runs the packaged class.
- One public top-level class per file is the early rule.

## 17. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| Access modifiers | Module 09 |
| JARs, Maven, JPMS | Module 29 |
| Compiler error reading | Chapter 09 |

Next: [09-compiler-errors-and-reading-programs.md](09-compiler-errors-and-reading-programs.md)

## 18. References and Further Reading

- [JLS Java SE 21, Chapter 7 — packages](https://docs.oracle.com/javase/specs/jls/se21/html/jls-7.html)
- [JDK 21 `javac`](https://docs.oracle.com/en/java/javase/21/docs/specs/man/javac.html)
- [JDK 21 `java`](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html)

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
- JPMS internals → Module 29.
- Performance / Security → not this chapter.
