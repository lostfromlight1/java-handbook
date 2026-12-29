# What Is Java?

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 01 — What Is Java?  
> **Audience:** Track A beginners who skipped Module 00 for now, and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Conceptual  
> **Depth target:** Levels 1–2  
> **Verification note:** `examples/01-getting-started/01-what-is-java-platform/WhatIsJavaPlatform.java` compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define Java as both a programming language and a platform.
- Distinguish the language specification, the Java SE libraries, a JVM, and a JDK distribution.
- Explain the “write once, run anywhere” idea and the caveats that make it true only under stated conditions.
- Explain why this handbook targets Java 21 LTS, and how that differs from a newer LTS such as Java 25.
- Read a small program that asks the running platform for its version, vendor, and VM name.
- Name the ideas this chapter teaches now and the ideas later Module 01 chapters deepen.

## 2. Prerequisites

Module 00 is the Track A prerequisite in the roadmap. This writing pass skipped Module 00, so the minimum computing vocabulary is refreshed here.

You need only these ideas:

- A **program** is a precise set of instructions a computer can follow.
- **Source code** is the human-readable text of those instructions, stored in files.
- A **compiler** translates source code into another form the machine or runtime can use.
- A **runtime** is the environment that actually executes the translated program.

You do **not** need prior Java syntax. Unfamiliar words in the examples are explained before they are used. Installation details wait until Chapter 05; the Verified commands below assume a JDK 21 is already available.

Track B readers who already write Java can skim the beginner refreshers and use **Revision and Mastery**.

## 3. Why This Concept Exists

People say “Java” for several different things: a language, a download, a virtual machine, a company product, or a whole ecosystem of libraries. Mixing those meanings causes real mistakes:

- Installing “Java” and then discovering the compiler is missing.
- Believing a program will run unchanged on every device, including ones with no JVM.
- Treating a vendor JDK, the language rules, and a framework such as Spring as if they were the same thing.
- Learning an old Java version’s habits and assuming they are the Java 21 baseline.

This chapter gives a stable map. Later chapters install tools, compile programs, and teach syntax. Those steps make sense only after “Java” has a precise meaning.

## 4. Conceptual Explanation

### 4.1 A working definition

**Java** is a general-purpose, statically typed, class-based object-oriented programming language, plus the platform that compiles and runs programs written in that language.

The Java Language Specification (JLS), Java SE 21 Edition, describes the language this way: it is concurrent, class-based, and object-oriented; it is strongly and statically typed; compile time normally translates programs into a machine-independent bytecode representation; run time includes loading classes, optional machine-code generation, and execution.

That definition has two halves:

1. The **language**: the words, punctuation, types, and rules that make a `.java` file legal or illegal.
2. The **platform**: the runtime, standard libraries, and tools that let a compiled program actually do work.

A useful mental model:

> You write Java source. A Java compiler produces bytecode. A Java Virtual Machine on a particular computer loads that bytecode and runs it, using the Java SE libraries.

If you remember only one sentence from this chapter, remember that one.

### 4.2 Four meanings of “Java”

| Name people say | What it actually is | Example |
|-----------------|---------------------|---------|
| Java language | Syntax and meaning defined by the JLS | `class`, types, methods, compilation rules |
| Java SE platform | Language + JVM specification + standard libraries | `java.lang.String`, collections, I/O |
| JVM | Abstract machine that executes class-file bytecode | Loads classes, runs bytecode, manages memory |
| JDK distribution | A concrete product that implements Java SE | Oracle JDK 21, Eclipse Temurin 21 |

These layers cooperate. They are not interchangeable.

- The **JLS** says what a Java program means. It does not tell you which installer to download.
- The **Java Virtual Machine Specification (JVMS)** defines the class-file format and the bytecode machine. A JVM “knows” class files, not Java source.
- The **Java SE API** is the standard library: types such as `String` and `System` that programs call.
- A **JDK** (Java Development Kit) is a distribution that typically includes the compiler, the runtime, and the libraries. Distributions can share Java SE 21 and still differ in vendor, license, and support.

Chapter 04 deepens JDK, JRE, and JVM. This chapter only needs the distinctions above so later names are not magic.

### 4.3 Language: static typing, classes, and safety goals

The JLS states that Java is **strongly and statically typed**. In ordinary language:

- Every variable and expression has a type known to the compiler.
- Many mistakes are rejected at compile time, before the program runs.
- Some mistakes still happen at run time; Java distinguishes those cases rather than pretending every error can be found in advance.

Java is **class-based**. Programs are organized into classes (and related kinds of types). You do not need the full object model yet. For now, a class is a named unit of Java code. Chapter 07 teaches `class` and `main` as syntax. Module 05 introduces the object-oriented model.

Java includes **automatic storage management**, typically a garbage collector. The programmer does not manually free every object the way C’s `free` or C++’s `delete` require. “Typically” matters: the language specification describes automatic storage management; a particular JVM implements it. Collector algorithms are a later Module 27 topic.

Java is a **production language**. The JLS introduction says the design avoided including new and untested features. Preview features still exist in modern JDKs so the platform can gather feedback. This handbook’s main path uses **final** Java 21 features. Preview features are labeled when they appear.

### 4.4 Platform: bytecode and the JVM

Java source is **normally compiled** to the bytecode format defined by the JVMS. Bytecode is not the machine language of your CPU. It is the instruction set of the JVM.

The JVMS describes the JVM as an **abstract computing machine**. It has an instruction set and runtime memory areas. An implementation can interpret bytecode, compile it to native machine code, or mix both. The widely used OpenJDK implementation is **HotSpot**. HotSpot is an implementation, not the Java language.

The JVM does not read `.java` files. It reads **class files**. That is why a Java program is usually a two-step process:

1. Compile source to class files.
2. Launch a JVM that loads those class files.

Other languages can also target the JVM if they produce valid class files. This handbook teaches the Java language. The platform fact still matters: the JVM is a shared runtime, not a synonym for Java syntax.

### 4.5 “Write once, run anywhere”

The classic Java promise is: write a program once, compile it to bytecode, and run that bytecode on any machine that supplies a compatible Java runtime.

The JVMS historical introduction states the portability goal directly: compiled code should survive transport, run on different hosts, and remain independent of a particular machine. That goal is real. It is also easy to over-claim.

**Write once, run anywhere is true when:**

- The program is compiled to Java class files (or a JAR of those class files).
- The target machine has a **compatible JVM** for the Java version the class files require.
- The program uses Java SE APIs that exist on that runtime.
- The program does not depend on unspecified behavior, native libraries, or operating-system quirks.

**It is not true when:**

- The target has no JVM, or only an older JVM that cannot load newer class files.
- The program calls **native** code that exists only on one OS or CPU. On Java 21 the stable native path is JNI. The Foreign Function & Memory API (`java.lang.foreign`) is a **preview** feature in Java 21 and needs `--enable-preview`; it is not part of this chapter’s baseline.
- The program assumes Windows paths, a particular file encoding, or a GUI toolkit that is absent.
- The program was compiled for Java 21 and is launched on a Java 17 runtime.
- Two “Java 21” runtimes differ in unspecified or vendor-specific behavior that the program accidentally depends on.

Portability is a **platform property with conditions**, not a slogan that erases operating systems. The Verified example in this chapter prints `os.name` for that reason: the same Java program can run on Windows, Linux, or macOS, and the OS is still allowed to be different.

### 4.6 Java 21 LTS as the handbook baseline

Java ships a feature release every six months. Some releases are **Long-Term Support (LTS)** releases: versions intended for longer production support windows.

Oracle’s Java SE Support Roadmap (updated 20 October 2026) lists these LTS releases: 8, 11, 17, **21**, and 25. Java 21 reached general availability on **19 September 2023**. Java 25 is the later LTS (September 2025). Non-LTS releases such as 22–24 and 26–27 exist; they are real Java versions with shorter support windows.

This handbook’s primary path is **Java 21 LTS**. Examples are compiled and run on JDK 21. Newer LTS features may appear in version notes or Module 19. They are not silent defaults in beginner chapters.

Why pin a version at all?

- Language rules and libraries change.
- A tutorial that mixes Java 8, 17, and 21 without labels teaches contradictions.
- Production teams often stay on an LTS line for years.

Java 21 is not “the newest Java.” It is the **stable teaching baseline**. Java 25 awareness belongs in later version notes, not in the first program.

Licensing is vendor-specific and changes over time. Oracle’s roadmap states that Oracle JDK 21 update releases as of 20 October 2026 are offered under the OTN license, while Oracle JDK 25 is under a no-fee license for all users. Other distributions (for example Eclipse Temurin) have their own licenses. This chapter does not choose a vendor for you. It does insist that you know **which JDK** you are running.

### 4.7 What Java is for

Java is used for server backends, Android-related ecosystems (with platform caveats), enterprise systems, tools, and teaching. Those are common uses, not a complete census.

Java is a strong fit when a team wants:

- A statically typed language with a large standard library.
- A portable bytecode runtime.
- Mature tooling, libraries, and long-lived production deployments.

Java is a weaker fit when the constraint is a tiny native binary with no JVM, hard real-time guarantees, or a domain already standardized on another stack. Those are trade-offs, not moral rankings.

Spring Boot, JDBC, and cloud deployment are later handbook modules. They sit **on** Java. They are not Java itself.

## 5. Mechanism and Execution Flow

This chapter’s pipeline is the minimum needed to understand “language versus platform.” Chapter 06 teaches the `javac` / `java` workflow in depth. The pipeline is still explained here so the platform idea is usable now.

```mermaid
flowchart LR
  source["Source file: WhatIsJavaPlatform.java"]
  compiler["javac compiler"]
  classfile["Class file: WhatIsJavaPlatform.class"]
  launcher["java launcher"]
  jvm["JVM loads classes and runs bytecode"]
  libs["Java SE libraries"]
  output["Console output"]

  source --> compiler --> classfile --> launcher --> jvm
  libs --> jvm
  jvm --> output
```

Read the diagram left to right:

1. You write source text in `WhatIsJavaPlatform.java`.
2. `javac` checks the language rules and, if the program is legal, writes `WhatIsJavaPlatform.class`.
3. The `java` launcher starts a JVM and asks it to run the class named `WhatIsJavaPlatform`.
4. The JVM loads that class, links it with the Java SE libraries it needs, and executes the bytecode for `main`.
5. `System.out.println` writes text to the console.

Two different failures live at two different steps:

- A **compile-time error** means `javac` refused the source. No trustworthy class file is produced for that compilation.
- A **runtime failure** means the program compiled, then something went wrong while the JVM was running it.

The Verified run in this chapter uses Oracle JDK 21.0.9 on Windows 11. Another machine can print a different `java.vendor`, `java.vm.name`, or `os.name` and still be a correct Java 21 run, provided `java.specification.version` is 21.

## 6. Terminology

| Term | Meaning in this chapter |
|------|-------------------------|
| **Program** | Precise instructions a computer can follow |
| **Source code** | Human-readable program text, for Java usually a `.java` file |
| **Compiler** | Translator from source to another form; Java’s usual compiler is `javac` |
| **Bytecode** | JVM instructions stored in class files |
| **Class file** | Binary file the JVM loads; typically `.class` |
| **JVM** | Java Virtual Machine: the abstract machine that executes bytecode |
| **Java SE** | Java Platform, Standard Edition: language + JVM + standard libraries |
| **JDK** | Java Development Kit: a distribution used to develop Java programs |
| **LTS** | Long-Term Support release, such as Java 21 |
| **Distribution** | A concrete JDK build from a vendor |
| **HotSpot** | A widely used JVM implementation, not the language |
| **WORA** | Write once, run anywhere: portable bytecode, with caveats |

## 7. Syntax and Language Rules

This chapter is not a syntax course. The Verified program still uses a few rules that must be explained now.

A minimal Java program is a **class** with a **`main` method**. The launcher starts execution at `main`. The words `public`, `static`, `void`, and `String[] args` will be taught properly in later chapters. For now:

- `public class WhatIsJavaPlatform` declares a class whose name matches the file name `WhatIsJavaPlatform.java`.
- `public static void main(String[] args)` is the entry point the `java` launcher looks for.
- `{` and `}` mark the start and end of a class or method body.
- `System.out.println(...)` prints a line of text.
- `System.getProperty("java.version")` asks the platform for a named property and returns text.
- `//` starts a comment: text for humans that the compiler ignores.

Those are enough rules to read the example. They are not the full language.

## 8. Step-by-Step Examples

### 8.1 Minimal identity of a running platform

**File:** [`examples/01-getting-started/01-what-is-java-platform/WhatIsJavaPlatform.java`](../examples/01-getting-started/01-what-is-java-platform/WhatIsJavaPlatform.java)

The program asks the runtime who it is. That is the right first program for this chapter: it demonstrates the platform, not a tour of syntax.

```java
public class WhatIsJavaPlatform {
    public static void main(String[] args) {
        String specVersion = System.getProperty("java.specification.version");
        String runtimeVersion = System.getProperty("java.version");
        String vmName = System.getProperty("java.vm.name");
        String vendor = System.getProperty("java.vendor");
        String osName = System.getProperty("os.name");
        Runtime.Version version = Runtime.version();

        System.out.println("java.specification.version=" + specVersion);
        System.out.println("java.version=" + runtimeVersion);
        System.out.println("java.vm.name=" + vmName);
        System.out.println("java.vendor=" + vendor);
        System.out.println("os.name=" + osName);
        System.out.println("Runtime.version=" + version);
    }
}
```

Important lines:

- `System.getProperty("java.specification.version")` reads the Java SE specification version. On a Java 21 runtime this should be `21`.
- `java.version` is the implementation version of **this** JDK build, such as `21.0.9`.
- `java.vm.name` names the JVM implementation. On this handbook machine it is HotSpot.
- `java.vendor` names the distributor.
- `os.name` shows that the operating system is a separate fact from the Java version.
- `Runtime.version()` is the modern API for the runtime version object.

From the example directory:

```bash
javac WhatIsJavaPlatform.java
java WhatIsJavaPlatform
```

**Verified** on Oracle JDK 21.0.9, 2026-12-28:

```text
java version "21.0.9" 2025-10-21 LTS
Java(TM) SE Runtime Environment (build 21.0.9+7-LTS-338)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.9+7-LTS-338, mixed mode, sharing)
javac 21.0.9
```

Program output from that run:

```text
java.specification.version=21
java.version=21.0.9
java.vm.name=Java HotSpot(TM) 64-Bit Server VM
java.vendor=Oracle Corporation
os.name=Windows 11
Runtime.version=21.0.9+7-LTS-338
```

Do not treat the vendor, VM name, OS name, or patch version as universal. Treat `java.specification.version=21` as the handbook baseline. If your `java.specification.version` is not `21`, you are not on the handbook’s primary runtime.

A second **Verified** run with one argument:

```bash
java WhatIsJavaPlatform handbook
```

printed the same six lines plus:

```text
firstArg=handbook
```

The extra line appears only because `args.length > 0`. Command-line arguments are a later workflow topic; here they only show that `main` receives values from the launcher.

### 8.2 Why this shape

The class name matches the file name because this compilation uses a public class. The program prints keys and values rather than a single “hello” line because the learning goal is platform identity. Hello-world belongs to Chapter 07, after this map exists.

The source file under `examples/` contains teaching comments. Those comments are part of the textbook artifact. The shorter snippet above omits some comments so the structure stays visible; the file is the complete teaching version. The file also contains the `args` branch that printed `firstArg=handbook`. The snippet above omits that branch.

### 8.3 Incorrect mental model

This is **not** a Java program:

```text
print java.version
```

It looks like an instruction, but it is not Java source. `javac` would reject it. Java has exact spelling, braces, and types. Informal notes are useful for planning. They are not compilable programs.

Another incorrect model: “If `java -version` prints something, I have a JDK.” Some machines have a runtime without `javac`. Development needs the compiler. Chapter 04 and Chapter 05 separate those tools.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Java is just a language | Java is a language **and** a platform |
| Java is the JVM | The JVM runs class files; Java is one language that targets it |
| Java is Oracle | Oracle maintains a JDK and the Java brand; Java SE is a specification with multiple implementations |
| Write once, run anywhere means no caveats | Compatible JVM + Java APIs + no native/OS assumptions |
| Any `java` on `PATH` is Java 21 | Check `java.specification.version` or `java -version` |
| Java 25 being newer means this handbook should silently switch | The curriculum baseline is Java 21 LTS |
| Spring is Java | Spring is a framework that runs on the Java platform |
| HotSpot behavior is Java law | JLS/JVMS specify the language and VM; HotSpot is one implementation |

## 10. Edge Cases and Limitations

- **Class-file version:** bytecode compiled for Java 21 generally will not run on an older JVM. Portability assumes a compatible runtime, not “any JVM ever shipped.”
- **Preview features:** Java 21 included preview features. Preview code needs `--enable-preview` and can change. This chapter’s example uses only stable APIs.
- **Native code:** JNI, and other native libraries, can make a program OS-specific. The WORA story then applies only to the Java portion, if at all. Java 21’s Foreign Function & Memory API is preview and is deferred to later advanced chapters.
- **Undefined or unspecified behavior:** the specifications leave some behavior open. Portable programs stay inside specified rules.
- **Android:** Android uses Java language skills and a different runtime history. This handbook teaches Java SE 21, not Android’s platform.
- **Headless servers:** a JDK can run without a graphical display. “Java” does not mean “desktop window.”

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Compile to bytecode + JVM | Portability across OS/CPU when a compatible JVM exists | Target machines need a runtime; startup and packaging differ from native binaries |
| Static typing | Many errors found at compile time | More ceremony than dynamically typed languages |
| Automatic memory management | Fewer manual free/delete bugs | GC pauses and memory behavior become operational concerns later |
| Large standard library | Many programs start without extra dependencies | The platform is bigger than the language grammar |
| LTS baseline | Stable teaching and production line | Newer language features wait for version notes |

These trade-offs explain Java’s shape. They do not make Java the best choice for every program.

## 12. Language Comparisons

A short false-friend table is enough here. Chapter 03 and the appendix carry the long form. Comparisons never replace the Java explanation above.

| Question | Java 21 | Go (typical) | C# | Python |
|----------|---------|--------------|----|--------|
| What do you usually ship? | Class files / JAR plus a JVM, or a packaged runtime | Native executable for a target OS/CPU | Assemblies plus a .NET runtime | Source or bytecode plus a Python interpreter |
| Typing | Static | Static | Static | Dynamic |
| Runtime independence | JVM provides OS independence for bytecode | Build is target-specific | Runtime provides portability across .NET hosts | Interpreter/runtime must match |

Java learners coming from Python often expect to run `.java` files directly. The usual path is compile, then launch. Java learners coming from Go often expect a single native binary. Java’s usual unit of portability is bytecode plus a JVM.

Longer notes: [appendix/java-vs-go.md](../appendix/java-vs-go.md), [appendix/java-vs-csharp.md](../appendix/java-vs-csharp.md), [appendix/java-vs-python.md](../appendix/java-vs-python.md).

## 13. Real-World Use Cases

- A backend team compiles services on CI with JDK 21 and runs them on servers that provide a Java 21 runtime. The bytecode is the portable artifact; the servers still need that runtime unless the app is packaged with one.
- A library author ships a JAR. Consumers on Windows and Linux can use it if their JVM supports the class-file version and the library stays on Java SE APIs.
- An operator diagnosing “it works on my machine” first prints `java -version` and `java.specification.version`. Many production incidents are version or vendor mismatches, not syntax bugs.

## 14. Revision and Mastery

Track B readers should be able to answer these without notes:

1. What does the JLS specify, and what does it not specify?
2. Why can the JVM run Kotlin or Scala class files without “being” those languages?
3. Give two reasons a Java 21 JAR might fail on another machine even though both machines “have Java.”
4. Why is HotSpot mentioned in `java.vm.name` but absent from the JLS as a language rule?
5. Why does this handbook refuse to treat Java 25 as the silent default?

Common Track B gaps: collapsing JDK, JRE, and JVM into one word; treating vendor flags as language features; assuming WORA covers JNI.

## 15. Exercises

### Beginner

1. In your own words, what are the two halves of the definition of Java in §4.1?
2. Compile and run `WhatIsJavaPlatform`. Record your `java.specification.version`, `java.vendor`, and `os.name`.
3. If a friend says “I installed Java,” which follow-up question tells you whether they can compile programs?

### Intermediate

4. A class file was compiled with `javac` 21. The other machine has only a Java 17 JVM. What is the likely result, and why is that compatible with WORA rather than a contradiction of it?
5. Name two properties the Verified output prints that can legally differ on another Java 21 machine.

### Advanced

6. A program uses only Java SE APIs, is compiled for 21, and runs on Temurin 21 on Linux and Oracle JDK 21 on Windows. Which part of WORA is being demonstrated? Which facts may still differ?
7. Why is “Java is interpreted” an incomplete description of modern JVMs?

## 16. Solutions and Discussion

1. The language (syntax and meaning) and the platform (runtime, libraries, and tools that execute compiled programs).
2. Your numbers will vary. On the handbook machine, specification version was `21`, vendor was `Oracle Corporation`, and OS was `Windows 11`. The reasoning check is: specification version should be 21 for this handbook.
3. “Do you have `javac`, and is it version 21?” A runtime alone may not compile. Version matters because this handbook targets 21.
4. The Java 17 JVM will typically refuse the newer class-file version. WORA requires a **compatible** runtime. An older JVM is not a compatible Java 21 runtime.
5. `java.vendor`, `java.vm.name`, `os.name`, and often the patch part of `java.version` can differ. `java.specification.version` should still be 21 on a Java 21 runtime.
6. It demonstrates that the same Java program can run on different operating systems given compatible Java 21 runtimes. Vendor, VM name, OS name, and patch version may still differ.
7. The JVMS says the JVM is not inherently interpreted. Implementations may interpret, compile bytecode to native code, or mix both. HotSpot’s mixed mode is an implementation strategy.

## 17. Interview Questions

1. **What is the difference between Java the language and the JVM?**  
   The language is defined by the JLS. The JVM is the abstract machine defined by the JVMS that executes class-file bytecode. The JVM does not read Java source.

2. **What does write once, run anywhere actually require?**  
   Bytecode, a compatible JVM, Java APIs available on that runtime, and no accidental dependence on native or OS-specific behavior.

3. **Why might two Java 21 programs print different `java.vendor` values?**  
   Java SE 21 can be implemented by different distributions. The specification version can match while the vendor does not.

## 18. Chapter Summary

- Java is a statically typed, class-based language **and** the platform that compiles and runs it.
- Source is normally compiled to bytecode; a JVM loads class files and uses the Java SE libraries.
- WORA is real under compatibility conditions and false as an unconditional slogan.
- This handbook targets Java 21 LTS. Java 25 is a later LTS, documented as awareness, not as the silent baseline.
- The Verified example shows how a program can ask the running platform for specification version, vendor, VM, and OS.

## 19. Topics Deferred / Next Steps

These topics were named only as far as this chapter needed. They are not substitutes for the explanations above.

| Topic | Where it is taught |
|-------|--------------------|
| Why Java was created; design philosophy | Chapter 02 |
| Longer Java vs Go/C#/Python notes | Chapter 03 and the appendix |
| JDK, JRE, JVM in operational detail | Chapter 04 |
| Installing JDK 21 | Chapter 05 |
| `javac`, `java`, classpath, JShell | Chapter 06 |
| First program and `main` in depth | Chapter 07 |
| Java 21 feature map | Module 19 |
| JVM internals, GC algorithms | Modules 26–27 |

Next planned chapter: `02-history-and-design-philosophy.md`.

## 20. References and Further Reading

- [The Java Language Specification, Java SE 21 Edition, Chapter 1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-1.html)
- [The Java Virtual Machine Specification, Java SE 21 Edition, Chapter 1](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-1.html)
- [OpenJDK JDK 21 project page](https://openjdk.org/projects/jdk/21/)
- [Oracle Java SE Support Roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html)
- [JDK 21 API documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [appendix/java-version-history.md](../appendix/java-version-history.md)
- [REFERENCES.md](../REFERENCES.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 1–4 passed for a Conceptual chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included for Track B
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → not a performance chapter; GC/JIT wait for later modules.
- Security → no security mechanism is taught here beyond a one-line WORA/native caveat.
- Internal behavior / Level 4 → Conceptual profile; JVM internals are Module 26.
- Advanced examples → one Verified platform-identity program is the right depth for Chapter 01.
