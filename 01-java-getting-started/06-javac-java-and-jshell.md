# javac, java, and JShell

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 06 — javac, java, and JShell  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `CompileRunJshell.java` compiled and run, and `jshell session.jsh` executed, on Oracle JDK 21.0.9 (`javac 21.0.9`, JShell 21.0.9) on 2026-12-28.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Compile a single source file with `javac` and launch it with `java`.
- Explain why the `java` command uses a class name, not a `.java` file name.
- Explain classpath, at this stage, as “where the JVM looks for classes.”
- Use JShell for small experiments without replacing the compile-and-run workflow.
- Recognize common launch failures: missing class, wrong directory, using `.class` in the `java` command.

## 2. Prerequisites

- [04-jdk-jre-and-jvm.md](04-jdk-jre-and-jvm.md)
- [05-installing-jdk-21.md](05-installing-jdk-21.md)

Chapter 07 teaches `main` in depth. Chapter 08 teaches packages and multi-file layout. This chapter stays with one class in the current directory, plus a first look at classpath.

## 3. Why This Concept Exists

IDEs hide the pipeline. When something fails, you still need the two-step model: compile source, then launch a class. JShell is useful for experiments, but it is not how applications are usually shipped.

## 4. Conceptual Explanation

### 4.1 javac

`javac` is the Java compiler in the JDK. For a single file in the current directory:

```bash
javac CompileRunJshell.java
```

If compilation succeeds, you get `CompileRunJshell.class` in that directory (unless you asked for another output directory). If compilation fails, `javac` prints errors and you should not launch the old class file as if it were the new program.

`javac` reads **source**. It does not run `main`.

### 4.2 java

`java` launches a JVM. For a class in the current directory:

```bash
java CompileRunJshell
```

Use the **class name**. Do not write `java CompileRunJshell.java` or `java CompileRunJshell.class` for this simple case. The launcher looks for a class, then calls `main`.

Java 11+ can also run some source files directly (`java CompileRunJshell.java`). That convenience still compiles in memory. This handbook’s main path stays **`javac` then `java`** so the pipeline remains visible.

### 4.3 Classpath, first usable definition

The **classpath** is the list of places `javac` and the JVM search for classes: directories and, later, JAR files.

If you do not set a classpath, the simple default for these early commands includes the current directory. That is why `java CompileRunJshell` works when `CompileRunJshell.class` is in the directory where you run the command.

If you change directory and run `java CompileRunJshell` without telling the JVM where the class file is, the launch fails with a “could not find or load main class” error.

Chapter 08 uses an explicit `-cp` with packages. Module 29 adds JARs and build tools.

### 4.4 JShell

**JShell** is the JDK’s REPL (read-eval-print loop). You type a snippet, JShell compiles and runs it, and prints a result.

Use JShell to try an expression or a `println`. Use source files, `javac`, and `java` for programs you keep.

Start and leave:

```bash
jshell
/exit
```

## 5. Mechanism and Execution Flow

```mermaid
flowchart LR
  src["CompileRunJshell.java"]
  javac["javac"]
  cls["CompileRunJshell.class"]
  javaCmd["java CompileRunJshell"]
  find["JVM searches classpath"]
  main["main runs"]

  src --> javac --> cls --> javaCmd --> find --> main
```

JShell’s flow is different: the tool accepts a snippet, compiles it internally, runs it, and waits for the next snippet. There is no `CompileRunJshell.class` workflow unless you later save code into files.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`javac`** | Compiler: source → class files |
| **`java`** | Launcher: starts a JVM and runs a class |
| **Class name** | Name used by `java`, without `.java` or `.class` |
| **Classpath** | Where tools look for classes |
| **Current directory** | Folder your terminal is in; default search location for these early commands |
| **JShell** | JDK REPL |
| **REPL** | Interactive loop: read, evaluate, print |

## 7. Syntax and Language Rules

| Command | Meaning |
|---------|---------|
| `javac File.java` | Compile that source file |
| `java ClassName` | Run that class |
| `java -cp path ClassName` | Run with an explicit classpath |
| `jshell` | Start the REPL |
| `/exit` | Leave JShell |

The current directory matters. Compile and run from the folder that contains the source, unless you pass paths.

## 8. Step-by-Step Examples

### 8.1 Compile and run

**File:** [`examples/01-getting-started/06-compile-run-jshell/CompileRunJshell.java`](../examples/01-getting-started/06-compile-run-jshell/CompileRunJshell.java)

```bash
javac CompileRunJshell.java
java CompileRunJshell
```

**Verified** on Oracle JDK 21.0.9, 2026-12-28:

```text
compiledThenLaunched=ok
className=CompileRunJshell
```

### 8.2 Wrong launch names

These are incorrect for the simple workflow:

```bash
java CompileRunJshell.java
java CompileRunJshell.class
```

The handbook path is `java CompileRunJshell`. Direct source launch is a later convenience, not the teaching default.

### 8.3 JShell

**Verified** JShell 21.0.9 running `session.jsh` on 2026-12-28 printed:

```text
jshell-ok
```

That file contains `System.out.println("jshell-ok")` and `/exit`. This script invocation printed only the program output. Interactive JShell also evaluates expressions such as `1 + 1`; use it to experiment, then put lasting programs in `.java` files.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `java File.java` is the only workflow | Teaching default is `javac` then `java ClassName` |
| `java` compiles `.java` files in the simple command `java ClassName` | `java ClassName` expects a class already on the classpath |
| Classpath is only for experts | Even “current directory” is a classpath default |
| JShell replaces source files | JShell is for experiments |
| After a failed compile, the old `.class` is the new program | Recompile successfully before trusting a run |

## 10. Edge Cases and Limitations

- If both an old class file and a newer source file exist, launching without recompiling runs the old class file.
- Paths with spaces need quoting in the shell.
- Package names change the `java` command (`java app.App`). Chapter 08 covers that.
- JAR launch (`java -jar`) waits for Module 29.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Explicit `javac` then `java` | Visible pipeline | Two commands |
| Default current-directory classpath | Easy first programs | Easy to run from the wrong folder |
| JShell | Fast experiments | Not a substitute for project layout |

## 12. Revision and Mastery

Track B:

1. What does `java ClassName` search for?
2. Why can a successful `java` run still be executing yesterday’s class file?
3. When is JShell the wrong tool?

## 13. Exercises

### Beginner

1. Compile and run `CompileRunJshell`.
2. Start JShell, print a line, and exit.
3. What is the classpath at this stage, in one sentence?

### Intermediate

4. You compiled in folder A, then opened a terminal in folder B and ran `java CompileRunJshell`. Why can that fail?
5. Why is `java CompileRunJshell.class` the wrong command in the simple workflow?

### Advanced

6. You changed the source, `javac` failed, and `java` still printed the old message. What happened?

## 14. Solutions and Discussion

1. Expected: `compiledThenLaunched=ok` and `className=CompileRunJshell`.
2. Use `jshell`, a `println`, then `/exit`.
3. The places the compiler and JVM search for classes; for these commands, typically the current directory.
4. The class file is not on the default classpath of folder B.
5. The launcher wants a class name, not a file name with an extension.
6. Compilation failed, so the class file was not replaced. `java` ran the previous class file.

## 15. Interview Questions

1. **What is the difference between `javac` and `java`?** `javac` compiles source. `java` launches a JVM.
2. **What is a classpath?** The search path for classes and, later, JARs.

## 16. Chapter Summary

- `javac` compiles; `java` launches a class by name.
- Classpath means where classes are found; the current directory is the early default.
- JShell is a REPL for experiments.
- Recompile after source changes; a failed compile can leave an old class file in place.

## 17. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| `main` in depth | Chapter 07 |
| Packages and `-d` / `-cp` | Chapter 08 |
| JARs and Maven | Module 29 |

Next: [07-first-program-and-main.md](07-first-program-and-main.md)

## 18. References and Further Reading

- [JDK 21 `javac`](https://docs.oracle.com/en/java/javase/21/docs/specs/man/javac.html)
- [JDK 21 `java`](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html)
- [JShell User’s Guide](https://docs.oracle.com/en/java/javase/21/jshell/introduction-jshell.pdf)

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
- Internals of class loading → Module 26.
- Performance / Security → not this chapter.
