# Installing JDK 21

> **Status:** Completed  
> **Module:** 01 — Introduction to Java  
> **Chapter:** 05 — Installing JDK 21  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Conceptual  
> **Depth target:** Levels 1–2  
> **Verification note:** On 2026-12-28 the handbook machine reported Oracle JDK 21.0.9 (`javac 21.0.9`), `JAVA_HOME=C:\Program Files\Java\jdk-21`, and `java`/`javac` resolving through `C:\Program Files\Common Files\Oracle\Java\javapath\`. `InstallCheck.java` compiled and ran on that JDK.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Choose a JDK 21 distribution from a trusted vendor.
- Explain `PATH` and `JAVA_HOME` and what each should point to.
- Verify an install with `java -version`, `javac -version`, and a tiny program.
- Recognize “command not found” and “wrong Java” failures.
- Record the JDK you actually used.

## 2. Prerequisites

- [04-jdk-jre-and-jvm.md](04-jdk-jre-and-jvm.md) — you need a JDK to develop, not only a runtime.

This chapter does not teach Java syntax. The check program is provided.

## 3. Why This Concept Exists

Most early failures are environment failures. The compiler is missing, the terminal still sees an old Java, or `JAVA_HOME` points at `bin` instead of the JDK root. Fixing the install once makes every later Verified example trustworthy.

## 4. Conceptual Explanation

### 4.1 What to install

Install a **JDK**, version **21**, from a trusted source. Vendors include Oracle JDK, Eclipse Temurin, Amazon Corretto, and others. They can all implement Java SE 21. They can differ in license and support.

This handbook’s validation machine uses Oracle JDK 21 at `C:\Program Files\Java\jdk-21`. Your path will differ. The check is the version, not the folder name.

Official starting points:

- [Oracle Java downloads](https://www.oracle.com/java/technologies/downloads/)
- [Eclipse Temurin](https://adoptium.net/)
- [Oracle Java SE Support Roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html)

Do not install a random “Java updater” bundle from an unofficial site.

### 4.2 PATH

**PATH** is the operating system’s ordered list of directories searched for commands. When you type `javac`, the shell looks for `javac` / `javac.exe` in those directories.

Add the JDK’s **`bin`** directory to PATH, for example `C:\Program Files\Java\jdk-21\bin`. After changing PATH, open a **new** terminal. Old terminals keep the old environment.

Verify which binary wins:

- Windows: `where java` and `where javac`
- macOS/Linux: `which java` and `which javac`

On the handbook Windows machine, `where java` resolved to:

```text
C:\Program Files\Common Files\Oracle\Java\javapath\java.exe
```

That is Oracle’s `javapath` shim. It is acceptable **if** `java -version` and `javac -version` both report 21. Always confirm with the version commands, not only with `where`.

### 4.3 JAVA_HOME

**JAVA_HOME** is an environment variable that should point at the **JDK root**, the directory that contains `bin`, not at `bin` itself.

On the handbook machine:

```text
JAVA_HOME=C:\Program Files\Java\jdk-21
```

IDEs and later build tools (Module 29) often read `JAVA_HOME`. During learning, `PATH` and `JAVA_HOME` should describe the same JDK.

### 4.4 Version commands

```bash
java -version
javac -version
```

For this handbook both should report 21. The handbook machine reported:

```text
java version "21.0.9" 2025-10-21 LTS
Java(TM) SE Runtime Environment (build 21.0.9+7-LTS-338)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.9+7-LTS-338, mixed mode, sharing)
javac 21.0.9
```

`java -version` prints to the standard error stream on many JDKs. That is normal. It is not a failed install.

### 4.5 Installation outline by OS

Exact click paths change. The durable steps are:

**Windows**

1. Download a JDK 21 installer or zip from a trusted vendor.
2. Install or unpack it.
3. Set `JAVA_HOME` to the JDK root.
4. Add `%JAVA_HOME%\bin` to PATH.
5. Open a new terminal and run the version commands.

**macOS**

1. Install a JDK 21 `.pkg` or use a version manager if you already use one.
2. Confirm `/usr/libexec/java_home -V` lists 21 if that helper exists.
3. Set `JAVA_HOME` to the 21 home.
4. Ensure `java` and `javac` on PATH are the 21 tools.

**Linux**

1. Install a JDK 21 package from your distribution or vendor archive.
2. Set `JAVA_HOME` to the JDK root, often under `/usr/lib/jvm/`.
3. Put `$JAVA_HOME/bin` first on PATH if several Java versions exist.

IDE setup is useful and optional. This handbook’s Verified examples use the command line so the toolchain stays visible.

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  download["Download JDK 21"]
  install["Install or unpack"]
  home["Set JAVA_HOME to JDK root"]
  path["Put JDK bin on PATH"]
  term["Open a new terminal"]
  versions["java -version and javac -version"]
  program["Compile and run InstallCheck"]

  download --> install --> home --> path --> term --> versions --> program
```

If version commands fail, the later program check is meaningless. If version commands report 17, you installed or selected the wrong JDK for this handbook, even if Java “works.”

## 6. Terminology

| Term | Meaning |
|------|---------|
| **JDK root** | Installation directory containing `bin` |
| **`bin`** | Directory of tools such as `java` and `javac` |
| **PATH** | Search list for commands |
| **JAVA_HOME** | Variable naming the JDK root |
| **Shim** | Small launcher that forwards to a real JDK, such as Oracle `javapath` |
| **Distribution** | A vendor’s JDK build |

## 7. Step-by-Step Examples

### 7.1 Environment check on the handbook machine

**Verified** 2026-12-28:

```text
JAVA_HOME=C:\Program Files\Java\jdk-21
where java=C:\Program Files\Common Files\Oracle\Java\javapath\java.exe
where javac=C:\Program Files\Common Files\Oracle\Java\javapath\javac.exe
java version "21.0.9" 2025-10-21 LTS
javac 21.0.9
```

### 7.2 Program check

**File:** [`examples/01-getting-started/05-install-check/InstallCheck.java`](../examples/01-getting-started/05-install-check/InstallCheck.java)

```bash
javac InstallCheck.java
java InstallCheck
```

**Verified** output:

```text
java.specification.version=21
java.home=C:\Program Files\Java\jdk-21
isJava21=true
```

`java.home` is printed by the running JVM. It should match the JDK you intend, even if `where java` showed a shim path.

## 8. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Any Java is fine | This handbook needs JDK 21 |
| `JAVA_HOME` should be `...\bin` | `JAVA_HOME` is the JDK root |
| Changing PATH updates open terminals | Open a new terminal |
| `where java` is enough | Also run `java -version` and `javac -version` |
| JRE-only is enough to do the exercises | Exercises compile code; install a JDK |

## 9. Edge Cases and Limitations

- Multiple JDKs can coexist. PATH order decides which `java` wins.
- Corporate machines may lock environment variables.
- macOS may have a system stub `java` that prompts to install a JDK. Read the message; do not assume 21 is present.
- License terms differ by vendor and version. Check the vendor’s current license page; this chapter does not give legal advice.

## 10. Revision and Mastery

Track B:

1. Why can `where java` show a path that is not `JAVA_HOME\bin` while the install is still usable?
2. What two version commands must both report 21?
3. Why is a new terminal required after PATH changes?

## 11. Exercises

### Beginner

1. Record your `java -version` and `javac -version`.
2. Record `JAVA_HOME`.
3. Compile and run `InstallCheck`.

### Intermediate

4. Explain the difference between PATH and JAVA_HOME.
5. `javac` is not recognized. Name two likely causes.

### Advanced

6. Two JDKs are installed. Describe how you would make terminals use 21 without deleting the other JDK.

## 12. Solutions and Discussion

1. Your patch version may differ. Both commands should report 21 for this handbook.
2. It should be a JDK 21 root on your machine.
3. `isJava21=true` and specification version `21`. `java.home` should be your runtime home.
4. PATH finds commands. JAVA_HOME names the JDK root for tools that need the installation directory.
5. JDK not installed; `bin` not on PATH; terminal not restarted; PATH points at a runtime without a compiler.
6. Put the JDK 21 `bin` earlier on PATH and set JAVA_HOME to the 21 root. Confirm with version commands. Production multi-JDK policy is Module 48.

## 13. Chapter Summary

- Install a trusted JDK 21.
- `JAVA_HOME` is the JDK root; PATH needs `bin`.
- Verify with version commands and a tiny compiled program.
- Record the JDK you actually ran.
- The handbook machine used Oracle JDK 21.0.9.

## 14. Topics Deferred / Next Steps

| Topic | Where |
|-------|-------|
| `javac` / `java` / JShell | Chapter 06 |
| Multiple JDKs in production | Module 48 |
| Maven toolchains | Module 29 |

Next: [06-javac-java-and-jshell.md](06-javac-java-and-jshell.md)

## 15. References and Further Reading

- [Oracle Java downloads](https://www.oracle.com/java/technologies/downloads/)
- [Eclipse Temurin](https://adoptium.net/)
- [Oracle Java SE Support Roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html)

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

- Language comparisons → not an install topic.
- Internals / Performance / Security → not this chapter.
- Click-by-click installer screenshots → vendor UIs change; durable PATH/JAVA_HOME checks matter more.
