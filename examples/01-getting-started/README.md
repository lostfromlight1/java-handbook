# Getting-started examples (Module 01)

Verified on Oracle JDK 21.0.9 (`javac 21.0.9`), 2026-12-28. Teaching comments are in the `.java` files.

| Directory | Chapter | Run |
|-----------|---------|-----|
| `what-is-java-platform/` | 01 | `javac WhatIsJavaPlatform.java` then `java WhatIsJavaPlatform` |
| `history-runtime/` | 02 | `javac HistoryRuntime.java` then `java HistoryRuntime` |
| `java-on-its-own-terms/` | 03 | `javac JavaOnItsOwnTerms.java` then `java JavaOnItsOwnTerms` |
| `jdk-runtime-jvm/` | 04 | `javac JdkRuntimeJvm.java` then `java JdkRuntimeJvm` then `javap -c JdkRuntimeJvm` |
| `install-check/` | 05 | `javac InstallCheck.java` then `java InstallCheck` |
| `compile-run-jshell/` | 06 | `javac CompileRunJshell.java` then `java CompileRunJshell`; `jshell session.jsh` |
| `first-program/` | 07 | `javac FirstProgram.java` then `java FirstProgram` |
| `packages-layout/` | 08 | `javac -d out app/App.java greet/Greeter.java` then `java -cp out app.App` |
| `read-programs/` | 09 | `javac ReadPrograms.java` then `java ReadPrograms`; broken files are intentional `javac` error demos |

Do not commit `.class` files or `packages-layout/out/`.
