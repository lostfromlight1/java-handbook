# Console input and output (Module 02 Chapter 12)

Pipe three lines of input: a name, an age, and a slogan.

```bash
javac ConsoleIo.java
printf 'Ada\n21\nHello Java\n' | java ConsoleIo Ada
```

PowerShell:

```powershell
@"
Ada
21
Hello Java
"@ | java ConsoleIo Ada
```

Example piped input:

```text
Ada
21
Hello Java
```

Probes that do not need piped `System.in`:

```bash
javac ConsoleIoProbes.java
java ConsoleIoProbes
```

Failure demos:

```bash
javac MissingArg.java
java MissingArg

javac BadScannerInt.java
java BadScannerInt

javac MissingScannerToken.java
java MissingScannerToken

javac BadPrintfConversion.java
java BadPrintfConversion

javac BrokenMissingScannerImport.java
```

Do not commit `.class` files.
