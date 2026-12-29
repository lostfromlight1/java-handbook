# JDK, JRE, and JVM

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 04 — JDK, JRE, and JVM  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/01-getting-started/04-jdk-runtime-jvm/JdkRuntimeJvm.java` compiled, run, and inspected with `javap -c` on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. Heap byte counts are intentionally not recorded; they change between runs.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define JDK, JRE, and JVM and say which one you need to develop programs.
- Explain bytecode at orientation level and inspect it with `javap`.
- Explain garbage collection as “the runtime reclaims unused objects,” without collector algorithms.
- Distinguish specification (JLS/JVMS) from a JVM implementation such as HotSpot.
- Print `java.home`, specification version, and VM name from a running program.

## 2. Prerequisites

- [01-what-is-java.md](01-what-is-java.md)
- [02-history-and-design-philosophy.md](02-history-and-design-philosophy.md)

Chapter 05 covers installation. Chapter 06 covers `javac` and `java` in workflow depth. This chapter names those tools because JDK vs runtime cannot be taught without them.

## 3. Why This Concept Exists

“Install Java” is ambiguous. A machine may have a runtime that can launch programs and still lack `javac`. A program may print a HotSpot VM name, which is not the same thing as the Java language. Teams lose hours when those words are treated as synonyms.

## 4. Conceptual Explanation

### 4.1 Three nested ideas

| Name | What it is | What you use it for |
|------|------------|---------------------|
| **JVM** | Java Virtual Machine: the abstract machine that loads class files and executes bytecode | Running a compiled Java program |
| **JRE** | Java Runtime Environment: a JVM plus the libraries needed to run Java programs | Running programs you are not compiling |
| **JDK** | Java Development Kit: tools for developing Java programs, including `javac`, plus a runtime | Writing, compiling, and running programs |

For this handbook you install a **JDK 21**. The JDK includes the compiler. A runtime-only install is not enough for the exercises.

Historically, vendors shipped a separate JRE download. Modern JDK distributions are the normal way to obtain a runtime. You may still hear “JRE” in older docs and in conversation. The useful beginner rule is: **develop with a JDK; run with a compatible runtime**.

### 4.2 JVM: specification versus implementation

The JVMS defines the JVM as an abstract computing machine with an instruction set and runtime memory areas. It does not require one implementation technique. A JVM may interpret bytecode, compile it to native machine code, or mix both.

**HotSpot** is the widely used OpenJDK JVM implementation. On the handbook machine, `java.vm.name` prints `Java HotSpot(TM) 64-Bit Server VM`. That is an implementation fact. The JLS does not say “HotSpot.”

The JVM knows class files, not `.java` source. That is why compilation is a separate step.

### 4.3 Bytecode, briefly

**Bytecode** is the instruction set of the JVM, stored in class files. You can inspect a class file with `javap`, a JDK tool. You do not need to memorize opcodes in this module. You only need to see that `javac` did not emit Java source and did not emit your CPU’s native instructions as the portable artifact.

Class loading, linking, and the full instruction set belong to Module 26.

### 4.4 Garbage collection, briefly

Java objects live in runtime-managed memory, commonly called the **heap**. When an object is no longer reachable, the garbage collector **may reclaim** that memory. The JLS describes automatic storage management, typically a garbage collector.

What you need now:

- You do not call `free` for ordinary Java objects.
- GC is performed by the runtime, not by `javac`.
- Timing is not something a beginner program should depend on.
- `Runtime.freeMemory()` is a snapshot, not a lesson in collector algorithms.

Collector names (G1, ZGC) and tuning belong to Module 27.

### 4.5 Tools that come with a JDK

| Tool | Role at this stage |
|------|--------------------|
| `javac` | Compiles Java source to class files |
| `java` | Launches a JVM to run a class or JAR |
| `javap` | Disassembles class files |
| `jshell` | REPL for Java snippets (Chapter 06) |
| `jar` | Packages class files (Module 29) |

You do not need every JDK tool in Module 01.

## 5. Mechanism and Execution Flow

```mermaid
flowchart LR
  src["JdkRuntimeJvm.java"]
  javac["javac in the JDK"]
  cls["JdkRuntimeJvm.class bytecode"]
  javaCmd["java launcher"]
  jvm["JVM implementation"]
  gc["GC may reclaim unused objects"]
  out["Printed properties"]

  src --> javac --> cls --> javaCmd --> jvm --> out
  jvm --> gc
```

1. The JDK compiler `javac` reads source and writes a class file.
2. The `java` launcher starts a JVM from the runtime.
3. The JVM loads `JdkRuntimeJvm` and runs `main`.
4. The program asks the runtime for `java.home`, specification version, and VM name.
5. Separately, `javap -c` reads the class file and prints bytecode. That inspection does not run the program.

GC is not a step you invoke in this example. The runtime manages object lifetime while the program runs and after objects become unreachable.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **JVM** | Abstract machine that executes class-file bytecode |
| **JRE** | Runtime environment: JVM + libraries to run programs |
| **JDK** | Development kit: compiler and tools + runtime |
| **Bytecode** | JVM instructions in a class file |
| **`javap`** | JDK tool that prints class-file information |
| **Heap** | Runtime memory area for objects |
| **Garbage collection** | Runtime reclamation of unreachable objects |
| **HotSpot** | Common OpenJDK JVM implementation |
| **`java.home`** | Runtime installation directory of the running JVM |

## 7. Syntax and Language Rules

`javap -c ClassName` disassembles the named class. Run it in the directory that contains `ClassName.class`, after a successful `javac`. Do not add `.class` or `.java` to the class name argument for this simple case.

`Runtime.getRuntime()` returns the `Runtime` object for the current JVM process. `availableProcessors()`, `totalMemory()`, and `freeMemory()` are queries. They are not a GC tutorial.

## 8. Step-by-Step Examples

**File:** [`examples/01-getting-started/04-jdk-runtime-jvm/JdkRuntimeJvm.java`](../examples/01-getting-started/04-jdk-runtime-jvm/JdkRuntimeJvm.java)

```bash
javac JdkRuntimeJvm.java
java JdkRuntimeJvm
javap -c JdkRuntimeJvm
```

**Verified** program output on Oracle JDK 21.0.9, 2026-12-28:

```text
java.home=C:\Program Files\Java\jdk-21
java.specification.version=21
java.vm.name=Java HotSpot(TM) 64-Bit Server VM
availableProcessors=8
memorySnapshot=printed
totalMemory>0=true
freeMemory>=0=true
```

`availableProcessors=8` is this machine’s reported processor count, not a Java language rule. `java.home` is this machine’s JDK path.

**Verified** `javap -c` excerpt from the same class file (full disassembly is longer; this is the start of `main`):

```text
Compiled from "JdkRuntimeJvm.java"
public class JdkRuntimeJvm {
  public static void main(java.lang.String[]);
    Code:
       0: getstatic     #7                  // Field java/lang/System.out:Ljava/io/PrintStream;
       3: ldc           #13                 // String java.home
```

The important observation: the class file contains JVM instructions such as `getstatic` and `ldc`, not the original Java source text. Module 26 explains those opcodes. Here they only prove that bytecode exists.

The example prints boolean checks on memory (`totalMemory>0`) instead of raw byte counts so the Verified output stays stable. Raw `freeMemory()` values change between runs and must not be copied as if they were constants.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| JDK, JRE, and JVM are three names for one download | They name tools, runtime, and virtual machine |
| If `java` works, I can compile | Compiling needs `javac` from a JDK |
| `javac` starts the JVM and runs `main` | `javac` compiles; `java` launches |
| HotSpot is the Java language | HotSpot is a JVM implementation |
| GC means memory bugs cannot happen | Leaks and unexpected retention still happen; GC only reclaims unreachable objects |
| `javap` runs the program | `javap` inspects a class file |

## 10. Edge Cases and Limitations

- `java.home` can point at a JDK or at a runtime image, depending on how Java was installed or packaged.
- A packaged application may carry its own runtime. End users might not install a JDK at all.
- `freeMemory()` can change immediately after the call. Do not write tests that expect an exact byte count.
- Other JVM implementations exist. Do not treat HotSpot output as JVMS law.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Separate compiler and launcher | Clear pipeline; source is not required at run time | Two commands for beginners |
| Bytecode | Portable across hosts with a compatible JVM | Need a JVM; `javap` looks unfamiliar |
| Automatic GC | Fewer manual free errors | Memory behavior is runtime-managed and later operational work |

## 12. Revision and Mastery

Track B:

1. What can a JRE do that a JVM-only mental model misses?
2. Why can `javap` succeed even if you never run `java`?
3. Why is printing `freeMemory()` a poor GC lesson by itself?
4. Which claims in this chapter are JVMS claims, and which are HotSpot observations?

## 13. Exercises

### Beginner

1. Define JDK, JRE, and JVM in one sentence each.
2. Run `JdkRuntimeJvm` and record `java.specification.version`.
3. Run `javap -c JdkRuntimeJvm` and copy one bytecode instruction name.

### Intermediate

4. A machine has `java` but not `javac`. Can you run an already compiled class? Can you compile a new `.java` file?
5. Why does this chapter refuse to record exact heap byte counts as Verified constants?

### Advanced

6. `java.vm.name` on the handbook machine names HotSpot. What would change if another JVM implementation ran the same class file, and what should stay the same if both implement Java SE 21?

## 14. Solutions and Discussion

1. JVM: executes bytecode. JRE: runtime + libraries to run programs. JDK: development tools including the compiler, plus a runtime.
2. Handbook machine: `21`.
3. Any instruction from your listing, for example `getstatic` or `ldc`.
4. Running may work if the runtime and class-file version match. Compiling requires `javac`.
5. Those numbers are process snapshots. They are not stable teaching outputs.
6. Implementation details such as VM name, diagnostics, and performance may differ. Specified language and class-file behavior should match Java SE 21.

## 15. Interview Questions

1. **What is the difference between JDK and JVM?** The JDK is the development kit (compiler and tools plus a runtime). The JVM is the abstract machine that executes bytecode.
2. **Does the JVM execute `.java` files?** No. It loads class files.

## 16. Chapter Summary

- Develop with a JDK 21. The JVM runs class files. The JRE idea is “runtime + libraries.”
- Bytecode is visible with `javap` and is not Java source.
- GC reclaims unused objects; algorithms wait for Module 27.
- HotSpot is an implementation. JVMS is the specification.
- The Verified program prints runtime identity; `javap` shows that compilation produced bytecode.

## 17. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| Installing JDK 21 | Chapter 05 |
| `javac` / `java` / JShell workflow | Chapter 06 |
| Class loading and bytecode depth | Module 26 |
| GC collectors | Module 27 |

Next: [05-installing-jdk-21.md](05-installing-jdk-21.md)

## 18. References and Further Reading

- [JVMS Java SE 21, Chapter 1](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-1.html)
- [JLS Java SE 21, Chapter 1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-1.html)
- [JDK 21 `javap` documentation](https://docs.oracle.com/en/java/javase/21/docs/specs/man/javap.html)
- [JDK 21 API: `Runtime`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Runtime.html)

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

- Security → no security mechanism beyond GC/safety orientation.
- Performance → collector and JIT tuning deferred.
- Language comparisons → Chapter 03 already oriented false friends.
- Full `javap` listing in prose → excerpt is enough; full dump is in the Verified run notes and can be reproduced.
