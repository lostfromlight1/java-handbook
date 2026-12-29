# History and Design Philosophy

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 02 — History and Design Philosophy  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Conceptual  
> **Depth target:** Levels 1–2  
> **Verification note:** `examples/01-getting-started/02-history-runtime/HistoryRuntime.java` compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain why Java was created and which problems shaped its design.
- Describe Java’s original consumer-device goal and the later Internet retargeting.
- Relate readability, safety, libraries, and compatibility to everyday Java work.
- Place OpenJDK, Oracle’s stewardship, and the six-month release cadence on a simple timeline.
- Print the runtime version of the JDK executing a program and connect that fact to “Java evolves.”

## 2. Prerequisites

Read [01-what-is-java.md](01-what-is-java.md) first. You should already distinguish:

- the **language** (rules for Java source),
- the **platform** (JVM + Java SE libraries),
- a **JDK distribution** (a concrete product that implements Java SE).

You do not need installation or syntax depth yet. Chapter 05 covers installing JDK 21. Chapter 07 covers `main` in depth. This chapter uses a small program only to show that a running Java platform has a version.

## 3. Why This Concept Exists

Java’s syntax looks the way it does because of design choices, not because of fashion. If you skip the history, later rules feel arbitrary:

- Why compile to bytecode instead of shipping a Windows `.exe`?
- Why does the language refuse some C habits, such as unchecked pointer arithmetic?
- Why does an old JAR often still run on a newer JDK?
- Why does this handbook pin Java 21 instead of “whatever is newest this month”?

History does not replace the language rules. It explains the pressures those rules were meant to serve.

## 4. Conceptual Explanation

### 4.1 Origin: a language for many kinds of machines

The JLS preface records that the language was originally called **Oak** and was designed by James Gosling for embedded consumer-electronic applications. The JVMS historical introduction says the platform was initially developed for networked consumer devices: compiled code had to survive transport, run on different hosts, and give the client some assurance that the code was safe to run.

Those constraints produced lasting design goals:

- **Portable compiled code** rather than one binary per CPU and OS.
- **A virtual machine** that implementations can host on different hardware.
- **Safety checks** so downloaded or shared code is less able to smash memory the way unchecked native code can.
- **A standard library** so programs can do useful work without rewriting networking, files, and text handling for every device.

The World Wide Web made those properties more interesting. Browsers could load pages that looked similar across machines. HTML alone could not express every interactive program. The HotJava browser demonstrated embedding Java programs in pages. The public story of “write a program once and run it anywhere a Java runtime exists” belongs to that period.

Java was announced publicly in 1995. Oracle’s historical materials describe the Green Project at Sun Microsystems starting in 1991 and Oak later renamed Java. Java 1.0 shipped in January 1996. Treat marketing timelines as orientation. The specifications are the authority for what the language and JVM mean.

### 4.2 Retargeting and the Internet

The JLS preface states that after experience with the language, it was retargeted to the Internet, renamed, and substantially revised. The first-edition preface also states the portability goal in specification language: except for timing or other nondeterminism, and given sufficient time and memory, a Java program should compute the same result on all machines and implementations.

That sentence is a design aim, not a guarantee that every program is portable. Chapter 01 already listed the caveats: compatible JVM, Java SE APIs, no accidental dependence on native or OS-specific behavior.

### 4.3 Design philosophy you can observe in the language

The JLS Chapter 1 introduction says Java is intended to be a **production language**, not a research language, and that the design avoided new and untested features. It also says Java is related to C and C++ but organized rather differently, with several C/C++ aspects omitted.

Observable consequences for a beginner:

| Design aim | What you will notice while learning Java |
|------------|------------------------------------------|
| Readability and a production language | Source is class-based; braces and types are explicit |
| Safety | Array bounds are checked; there is no Java equivalent of free pointer arithmetic |
| Portability | You compile to class files; a JVM runs them |
| Libraries | `System`, `String`, and later collections come with the platform |
| Compatibility | New releases try hard not to break existing programs |

**Safety** here means the language and JVM restrict some classes of mistakes. It does not mean every Java program is secure, correct, or free of bugs. Logic errors, injection bugs, and bad designs still happen. Module 43 treats application security.

**Readability** does not mean Java is the shortest language. Explicit types and class structure cost keystrokes and buy a compiler that can reject many mistakes early.

### 4.4 Stewardship: Sun, OpenJDK, Oracle

Sun Microsystems created Java. In 2006–2007 Sun released major parts of the platform as open source, which became **OpenJDK**. OpenJDK is the open-source reference implementation project for Java SE. Other vendors ship JDK distributions built from OpenJDK sources or from closely related trees.

Oracle announced an agreement to acquire Sun in 2009 and completed the acquisition in 2010. Since then Oracle has been a primary steward of Java SE and a major OpenJDK contributor. Java is still a specification with multiple implementations. “Oracle JDK” is one distribution, not the language.

### 4.5 How Java evolves now

For many years Java releases were infrequent and large. Starting with Java 9, the platform moved to a **six-month feature cadence**. Some releases are **LTS** (long-term support). This handbook’s baseline is **Java 21 LTS** (GA 19 September 2023). Java 25 is a later LTS. Post-21 features belong in Module 19, not in this history chapter.

Compatibility remains a design constraint. That is why old APIs sometimes linger after better replacements exist. Deprecation is a warning, not always immediate removal. Version notes must say which.

### 4.6 Philosophy versus folklore

Common slogans need qualification:

- “Java is verbose.” Often true compared with Python. The verbosity is partly explicit types and class structure.
- “Java is slow.” Startup and warmup differ from a native binary; steady-state performance depends on the JVM, the program, and measurement. Module 28 treats JIT and benchmarking.
- “Java is only for enterprise.” Enterprise use is common. The language and platform are general-purpose.

## 5. Mechanism and Execution Flow

History becomes concrete when a program asks the running platform for its version.

```mermaid
flowchart LR
  origin["Oak / consumer devices"]
  internet["Retargeted to Internet, named Java"]
  se["Java SE specifications"]
  jdk["A JDK 21 distribution"]
  run["This program prints its runtime version"]

  origin --> internet --> se --> jdk --> run
```

Read the diagram as a timeline of *responsibility*, not as a claim that every historical detail is shown. The last step is the only one you can verify on your machine today: the program reports the Java SE version of the runtime that loaded it.

The Verified example prints `java.specification.version` and `Runtime.version()`. If those values show Java 21, you are on the handbook baseline. The history explains why that version number exists. It does not change how `javac` and `java` work; Chapter 06 teaches that workflow.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Oak** | Original name of the language that became Java |
| **Sun Microsystems** | Company where Java originated |
| **OpenJDK** | Open-source project that produces the Java SE reference implementation |
| **Steward** | Organization leading specification and implementation work; Oracle is the current primary steward |
| **Feature release** | Six-month Java release that may add language or API features |
| **LTS** | Long-term support release, such as 21 |
| **Compatibility** | Effort to keep existing programs working on newer releases |
| **Deprecation** | Marking an API as discouraged; it may still run |

## 7. Step-by-Step Examples

**File:** [`examples/01-getting-started/02-history-runtime/HistoryRuntime.java`](../examples/01-getting-started/02-history-runtime/HistoryRuntime.java)

```java
public class HistoryRuntime {
    public static void main(String[] args) {
        String spec = System.getProperty("java.specification.version");
        Runtime.Version version = Runtime.version();
        System.out.println("handbookBaseline=21");
        System.out.println("java.specification.version=" + spec);
        System.out.println("Runtime.version=" + version);
        System.out.println("feature=" + version.feature());
    }
}
```

`version.feature()` returns the feature number of the runtime, such as 21. That is the number people mean when they say “Java 21.”

```bash
javac HistoryRuntime.java
java HistoryRuntime
```

**Verified** on Oracle JDK 21.0.9, 2026-12-28:

```text
handbookBaseline=21
java.specification.version=21
Runtime.version=21.0.9+7-LTS-338
feature=21
```

`Runtime.version` includes the patch and build of **this** JDK. Another Java 21 distribution can print a different patch string and still be Java 21.

## 8. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Java was invented for Android | Android came later; Java SE is the handbook platform |
| Java means Oracle | Oracle stewards Java SE; OpenJDK and other distributions exist |
| New Java versions replace the need to learn 21 | This handbook’s baseline is 21 LTS |
| Compatibility means nothing ever changes | New features arrive; removals are slower and labeled |
| History is trivia | Design goals explain bytecode, safety checks, and libraries |

## 9. Edge Cases and Limitations

- Historical web applets are not the modern deployment model. Browser plugins are not how this handbook runs programs.
- Vendor support dates differ from the language version. A company may support a distribution on its own calendar.
- Preview features exist so the platform can gather feedback. They are labeled when they appear and are not the beginner default.

## 10. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Conservative language evolution | Existing codebases survive | New syntax arrives more slowly than in some languages |
| Bytecode + JVM | Portability across hosts with a compatible runtime | A runtime must be present or packaged |
| Large standard library | Shared vocabulary across programs | The platform is bigger than the grammar |
| Six-month cadence | Predictable delivery of features | Teams must choose LTS vs latest |

## 11. Revision and Mastery

Track B:

1. Why did consumer-device constraints push Java toward a virtual machine?
2. What is the difference between OpenJDK and a vendor JDK distribution?
3. Why does compatibility pressure keep some older APIs visible?
4. Why is “Java 25 exists” not a reason to ignore the Java 21 baseline in this handbook?

## 12. Exercises

### Beginner

1. What was the language originally called, and what kind of applications was it first aimed at?
2. Run `HistoryRuntime` and record `feature`.
3. Name two design aims from §4.3.

### Intermediate

4. Why did the Internet make Java’s portability goals more visible?
5. What changed about the release cadence around Java 9?

### Advanced

6. A teammate says “OpenJDK is not real Java.” How do you answer using specification vs implementation?
7. Why can a compatibility-focused platform still have deprecated APIs?

## 13. Solutions and Discussion

1. Oak; embedded consumer-electronic / networked consumer devices.
2. On the handbook machine, `feature=21`. Your patch string may differ.
3. Any two of: readability/production language, safety, portability, libraries, compatibility.
4. Browsers and networked delivery made host-independent code useful to a much larger audience.
5. Java moved to a six-month feature cadence, with designated LTS releases.
6. Java SE is specified by the JLS/JVMS and related specs. OpenJDK is a major open-source implementation project. Distributions implement the specs.
7. Deprecation warns that a better approach exists while giving code time to migrate. Removal is a separate, later step.

## 14. Chapter Summary

- Java began as Oak for consumer devices, then was retargeted to the Internet.
- Design aims include portability, safety, libraries, readability, and compatibility.
- OpenJDK is the open-source reference implementation project; Oracle is the current primary steward of Java SE.
- This handbook teaches Java 21 LTS on a six-month release world with designated LTS lines.
- The Verified program shows that evolution is visible as a runtime version, not only as a history story.

## 15. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| Java vs Go/C#/Python false friends | Chapter 03 |
| JDK / JRE / JVM operations | Chapter 04 |
| Post-21 features | Module 19 |
| JIT and performance measurement | Module 28 |

Next: [03-java-versus-other-languages.md](03-java-versus-other-languages.md)

## 16. References and Further Reading

- [JLS Java SE 21, Chapter 1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-1.html)
- [JLS first-edition preface](https://docs.oracle.com/javase/specs/jls/se7/html/jls-0-preface1.html)
- [JVMS Java SE 21, Chapter 1](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-1.html)
- [OpenJDK](https://openjdk.org/)
- [Oracle Java SE Support Roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html)
- [appendix/java-version-history.md](../appendix/java-version-history.md)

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

- Performance / Security / Internals → not this chapter’s job.
- Language comparisons → Chapter 03 owns them.
- Interview questions → Revision and Mastery already covers Track B.
