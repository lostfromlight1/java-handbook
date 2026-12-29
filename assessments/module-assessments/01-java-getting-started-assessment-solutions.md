# Solutions: Module 01 — Introduction to Java

> **Assessment:** [01-java-getting-started-assessment.md](01-java-getting-started-assessment.md)  
> Attempt the assessment before reading these solutions.

## Part A — Conceptual Questions

1. The language (syntax and meaning) and the platform (runtime, libraries, and tools).
2. Any two of: compatible JVM for the class-file version; Java SE APIs available on that runtime; no accidental dependence on native or OS-specific behavior.
3. Java 21 is the stable LTS teaching baseline. Newer releases exist; they are version notes, not silent defaults.
4. Examples: Go — expecting a native binary from `javac`; C# — assuming JVM and CLR details match because the syntax looks similar; Python — expecting to run `.java` like a script.
5. JVM executes class-file bytecode. JRE is runtime + libraries to run programs. JDK is development tools, including `javac`, plus a runtime.
6. `JAVA_HOME` is the JDK root. `PATH` needs the JDK `bin` directory.
7. `javac` compiles source to class files. `java` launches a JVM and runs a class.
8. `public` — launcher can call it; `static` — no object construction required; `void` — no return value to the launcher; `main` — entry-point name; `String[] args` — command-line strings.
9. `import` shortens a name from another package. It does not copy code or download a library.
10. Read file, line, message, source line, and caret. Fix the first error and recompile.

## Part B — Coding Challenges

### B1

```java
public class HelloMain {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

```bash
javac HelloMain.java
java HelloMain
```

The public class name matches the file name. `java` uses the class name, not `HelloMain.java`.

### B2

```java
public class ArgsShow {
    public static void main(String[] args) {
        System.out.println("argCount=" + args.length);
        if (args.length > 0) {
            System.out.println("firstArg=" + args[0]);
        }
    }
}
```

The `if` prevents reading `args[0]` when the array is empty.

### B3

`lib/Banner.java`:

```java
package lib;

public class Banner {
    public static String text() {
        return "ready";
    }
}
```

`cli/Main.java`:

```java
package cli;

import lib.Banner;

public class Main {
    public static void main(String[] args) {
        System.out.println(Banner.text());
    }
}
```

```bash
javac -d out lib/Banner.java cli/Main.java
java -cp out cli.Main
```

Expected output: `ready`. The launch name is the fully qualified class name.

## Part C — Debugging Exercises

### C1

`javac` reports `';' expected` with a caret near the missing semicolon. Exact spacing can vary; the message and line number are the check.

### C2

The class files are under `out`. Without `-cp out`, the JVM searches the default classpath and cannot find `cli.Main`. Typical message: `Could not find or load main class cli.Main`.

## Part D — Advanced / Expert Problems

1. You can run already compiled compatible class files if `java` is a 21 runtime. You cannot compile new `.java` files without `javac`. Install or select a full JDK 21.
2. `freeMemory()` is a snapshot that changes as the program runs. GC reclaims unreachable objects; a single byte count does not teach that mechanism.

## Scoring notes

Award reasoning, not only matching output. A correct classpath explanation is worth more than a memorized error string.
