# Console Input and Output

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 12 — Console Input and Output  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/12-console-input-output/ConsoleIo.java` compiled and ran with piped input `Ada` / `21` / `Hello Java`, both with argument `Ada` and with no arguments. `ConsoleIoProbes.java` compiled and ran. Four failure programs produced the recorded runtime exceptions. `BrokenMissingScannerImport.java` produced the recorded `javac` error. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Name the three standard streams: `System.in`, `System.out`, and `System.err`, and say what each is for.
- Use `print`, `println`, and `printf`, and predict whether a call ends the current line.
- Read a `printf` format string that uses `%s`, `%d`, `%.2f`, and `%n`.
- Explain why `printf` can depend on a `Locale`, and why `Locale.US` and `Locale.FRANCE` can print the same number differently.
- Guard `args[0]` with `args.length`, and name the runtime failure when that guard is missing.
- Create a `Scanner`, import `java.util.Scanner`, and read a token with `next` or `nextInt`.
- Distinguish token methods from `nextLine`, including leftover spaces and the leftover newline after `nextInt`.
- Predict `InputMismatchException`, `NoSuchElementException`, `IllegalFormatConversionException`, and `ArrayIndexOutOfBoundsException` from the programs in this chapter.
- Say that console input can fail, and check with `hasNextInt` or read a whole line first when the text may be wrong.

## 2. Prerequisites

- [Module 01 Chapter 07](../01-java-getting-started/07-first-program-and-main.md) — `main`, `System.out.println`, `args`
- [06-strings-introduction.md](06-strings-introduction.md) — `String` text, `isEmpty`
- [07-type-conversion-and-casting.md](07-type-conversion-and-casting.md) — `Integer.parseInt`, `NumberFormatException`
- [11-scope-shadowing-and-blocks.md](11-scope-shadowing-and-blocks.md) — locals; `if` blocks used for guards

Refreshers used here:

- A **runtime failure** happens after a successful compile, while `java` is running.
- Command-line arguments arrive as strings in `args`. The first argument is `args[0]` when `args.length` is at least 1.
- `"42"` is text. `Integer.parseInt("42")` converts decimal text to `int`.
- `+` between a string and a number builds printable text.
- `if (condition) { ... } else { ... }` runs one of two blocks. Module 03 teaches control flow. This chapter uses `if` to guard reads.

This chapter needs several extra forms. They are explained before the Verified programs use them:

- An **import** names a type from another package, such as `import java.util.Scanner;` or `import java.util.Locale;`.
- `new Scanner(...)` constructs a scanner object. `new` creates an object. Module 06 teaches constructors. This chapter uses `new` to build a `Scanner`.
- `Locale` is a language-and-region tag used for formatting. The simple name needs `java.util.Locale`. Module 22 deepens locales.
- `Closeable` is the interface for resources that can be closed. `Scanner` implements it. This chapter uses that fact only to explain why closing a scanner on `System.in` closes standard input.
- A **stack trace** is the runtime report of an uncaught exception: exception type, message, and the method and line.
- `try { ... } catch (InputMismatchException ex) { ... }` runs the first block and, if that exception occurs, runs the catch block. Module 14 teaches exceptions. This chapter uses `try` / `catch` only to observe a failed `nextInt`.

Full exception handling is Module 14. File and stream I/O is Module 21. Character encodings are Module 11.

## 3. Why This Concept Exists

A program that only prints hardcoded values cannot talk to a person, a script, or a shell.

Three everyday needs show up immediately:

1. The program must write a result, a prompt, or an error message.
2. The launcher may already have supplied values such as `java ConsoleIo Ada`.
3. The program may need to wait for text typed later, or for text piped from another command.

Java separates those jobs. `System.out` and `System.err` write. `args` holds values that arrived at launch. `System.in` is the stream that later text arrives on. `Scanner` turns that later text into tokens and numbers.

Console I/O also has a reliability problem. The person or the pipe can send missing arguments, missing tokens, or text that is not a number. Those cases compile. They fail at run time unless the program checks first.

## 4. Conceptual Explanation

### 4.1 Standard input, standard output, and standard error

`System` is a class in `java.lang`. Three of its fields are the **standard streams**:

| Field | Type | Usual job |
|-------|------|-----------|
| `System.in` | `InputStream` | supply input bytes |
| `System.out` | `PrintStream` | ordinary program output |
| `System.err` | `PrintStream` | error messages and notes that should stay visible |

The host environment usually connects those streams to the keyboard and the display. A shell can also **redirect** them: `System.out` can go to a file, and `System.in` can come from a pipe. By convention, error text goes to `System.err` so it can stay visible even when ordinary output is redirected.

`InputStream` and `PrintStream` are stream types. Module 21 teaches streams in depth. This chapter needs one usable fact: `System.out` and `System.err` already know how to print Java values as text. `System.in` supplies bytes. `Scanner` is the helper that reads that input as tokens and lines.

`PrintStream` converts characters to bytes. Java 21 `System.out` uses `Console.charset()` when a `Console` exists, and the `stdout.encoding` property otherwise. `System.err` uses `Console.charset()` when a `Console` exists, and `stderr.encoding` otherwise. `Console.charset()` has been part of `Console` since Java 17. Encoding details wait for Module 11.

`PrintStream` never throws `IOException`. A write problem sets an internal error flag that `checkError()` can test. Everyday teaching programs ignore that flag. File programs in Module 21 must take I/O errors more seriously.

### 4.2 `print`, `println`, and `printf`

`System.out` is a `PrintStream`. Three methods cover most console output:

| Method | What it writes | Ends the line? |
|--------|----------------|----------------|
| `print` | the value as text | no |
| `println` | the value as text | yes, with a line separator |
| `printf` | text built from a format string and extra arguments | only if the format asks for a line break |

```java
System.out.print("printSameLine=");
System.out.println("done");
```

Those two calls produce one line: `printSameLine=done`.

`println` with no argument still ends the line. `print` never adds a line separator of its own.

A `PrintStream` created with automatic flushing flushes after a `println` call, after a byte array write, or after a newline character `'\n'`. `System.out` is typically such a stream. `%n` writes the platform line separator, which on this Windows run is a flush trigger for that newline byte. Module 21 returns to buffering.

### 4.3 Format strings

`printf` takes a **format string** and then the values to insert:

```java
System.out.printf("count=%d%n", 42);
```

A format specifier has this shape:

```text
%[argument_index$][flags][width][.precision]conversion
```

This chapter uses four pieces of that language:

| Specifier | Meaning in this chapter |
|-----------|-------------------------|
| `%s` | format the argument as text |
| `%d` | format an integer in decimal |
| `%.2f` | format a floating-point value with two digits after the radix point |
| `%n` | write `System.lineSeparator()`, the platform line separator |

`%n` is the portable line ending for `printf`. The character `'\n'` is always Unicode line feed. On some platforms those two are the same byte sequence. `System.lineSeparator()` is `"\n"` on Unix-like systems and `"\r\n"` on Windows.

`%.2f` rounds for display. It does not change the stored `double`. If precision is omitted, `'f'` uses six digits after the radix point.

The conversion has to fit the argument. `%d` expects an integer. `"42"` is a `String`, so `printf("%d%n", "42")` throws `IllegalFormatConversionException`.

A missing argument throws `MissingFormatArgumentException`. Extra arguments after the last specifier are ignored. The Verified probe printed `extraIgnored=1` for `printf("extraIgnored=%d%n", 1, 2)`.

### 4.4 Locale and the decimal separator

A **`Locale`** is a language, region, and optional variant tag. Formatting rules such as the decimal separator come from a locale.

`printf(format, args)` uses the JVM’s default FORMAT locale. `printf(locale, format, args)` uses the locale you pass.

On the Verified run, `Locale.getDefault(Locale.Category.FORMAT)` printed `en_US`. Then:

- `printf(Locale.US, "priceUs=%.2f%n", 3.5)` printed `priceUs=3.50`
- `printf("priceDefault=%.2f%n", 3.5)` printed `priceDefault=3.50`
- `printf(Locale.FRANCE, "priceFrance=%.2f%n", 3.5)` printed `priceFrance=3,50`

`Locale.FRANCE` uses a comma as the decimal separator. A program that writes a report for people in one region should pass that locale explicitly. A program that writes a machine-readable number often pins `Locale.US` so the separator stays `.`.

`Scanner` also starts with the default FORMAT locale. Localized scanning of grouped numbers is Module 22. This chapter needs the fact that locale can change both output and number reading.

### 4.5 `System.err`

`System.err.println("stderr=note")` writes to the error stream. In an ordinary terminal, that line often appears mixed with `System.out`. The Verified process capture kept the two streams apart:

- stdout ended with the `ConsoleIo` lines listed in section 8
- stderr was exactly `stderr=note`

Use `System.err` for messages that describe a problem. Use `System.out` for the program’s ordinary result.

### 4.6 Command-line arguments

`java ConsoleIo Ada` passes one argument. `args.length` is 1 and `args[0]` is `"Ada"`.

`args` is an array of `String`. Arrays are Module 11. This chapter needs two facts already used in Module 01:

- `args.length` is the number of arguments.
- Index 0 is the first argument. Reading `args[0]` when the length is 0 throws `ArrayIndexOutOfBoundsException`.

```java
if (args.length > 0) {
    System.out.println("firstArg=" + args[0]);
} else {
    System.out.println("firstArg=missing");
}
```

`args` is known before `main` starts. It is the right tool for flags and values the launcher already has. It is the wrong tool for a question the program asks after it starts. That later question belongs on `System.in`.

Java `args` does not include the class name. The first element is the first user argument.

### 4.7 `Scanner` turns input into tokens

`Scanner` is a class in `java.util`. The simple name `Scanner` needs an import:

```java
import java.util.Scanner;
```

Without that import, `javac` reports `cannot find symbol` for `Scanner`.

```java
Scanner input = new Scanner(System.in);
String firstName = input.next();
```

A `Scanner` breaks its source into **tokens**. The default **delimiter** is whitespace, as recognized by `Character.isWhitespace()`. That method is `true` for ordinary spaces, tabs, and line separators, among other whitespace characters. Spaces, tabs, and line separators all count as delimiters here.

`next()` skips leading delimiters and returns the next token as a `String`. For input `Ada`, `next()` returns `"Ada"`. For input `Ada Lovelace`, `next()` returns only `"Ada"`. The space and `Lovelace` stay unread.

`nextInt()` skips delimiters, reads one token, and converts it to `int`. The token `"21"` becomes `21`. The token `"nope"` throws `InputMismatchException`. An exhausted source throws `NoSuchElementException`.

`Scanner` can read a `String` as well as `System.in`. `new Scanner("nope")` is useful for a short demo because it does not wait for the keyboard.

A scanning call **blocks** when it needs more input. On an interactive console, `next()` waits until a token and a following delimiter arrive, or until the input ends. Piped input in the Verified run supplied the three lines in advance, so the reads finished immediately.

`hasNextInt()` returns `true` when the next token can be read as an `int`. It does not consume that token. A careful program can ask first:

```java
if (input.hasNextInt()) {
    int age = input.nextInt();
}
```

`hasNextInt()` can also block while it waits for a token. A `true` result means the following `nextInt()` can succeed for that token.

### 4.8 Tokens versus lines

`nextLine()` is a different kind of read. It returns the rest of the current line, excluding the line separator, and moves to the start of the next line.

`nextLine()` does **not** skip leading whitespace. If the current position is just after `next()` on `Ada Lovelace`, the following `nextLine()` returns `" Lovelace"`, including the leftover space. The Verified probe printed `restOfLine=[ Lovelace]`.

That difference is the reason `Hello Java` cannot be read with `next()`. `next()` would stop at the space and return `"Hello"`. `nextLine()` returns `"Hello Java"`.

`nextLine()` can also read text that `nextInt()` would reject. The probe’s `nextLine()` of `"nope"` printed `lineText=nope`. A robust reader often reads a line first, then parses it with `Integer.parseInt`. Bad text then becomes `NumberFormatException` from Chapter 07, and the whole line is already consumed.

### 4.9 The leftover newline after `nextInt`

`nextInt()` consumes the number token. It leaves the line separator after that number unread.

If the input is:

```text
Ada
21
Hello Java
```

then this sequence happens:

1. `next()` reads `Ada`. The newline after `Ada` is still a delimiter, so a later token method can skip it.
2. `nextInt()` reads `21`. The newline after `21` stays in the stream.
3. The next `nextLine()` sees that leftover newline immediately. It returns `""`.
4. The following `nextLine()` reads `Hello Java`.

The Verified program prints `afterAgeEmpty=true` because that first `nextLine()` is empty, then prints `slogan=Hello Java`.

The usual repair is to call `nextLine()` once after `nextInt()` and ignore the leftover, then call `nextLine()` again for the real line. Another repair is to read every value with `nextLine()` and parse the numeric lines yourself.

### 4.10 Console input can fail

These failures compile. They happen while the program runs:

| Situation | Typical failure |
|-----------|-----------------|
| `args[0]` with no arguments | `ArrayIndexOutOfBoundsException` |
| `nextInt()` on token `nope` | `InputMismatchException` |
| `nextInt()` on empty input | `NoSuchElementException` |
| `printf("%d%n", "42")` | `IllegalFormatConversionException` |
| `Integer.parseInt("12x")` | `NumberFormatException` (Chapter 07) |

When `nextInt()` throws `InputMismatchException`, the scanner does **not** consume the bad token. The Verified probe caught the exception, then `next()` returned `"nope"`, then `nextInt()` returned `21`.

A teaching program may let the exception stop `main` and print a stack trace. A program that talks to a person should check first, or catch the failure and ask again. Module 14 teaches the catch machinery. This chapter needs the names and the “this can fail” habit.

### 4.11 Closing a `Scanner`

`Scanner` implements `Closeable`. Closing a scanner also closes its source when that source is `Closeable`. Closing `new Scanner(System.in)` therefore closes standard input.

The Verified `ConsoleIo` program leaves that scanner open. A short `main` that is about to exit can do that. A longer program that still needs `System.in` later must not close a scanner wrapped around `System.in`.

`System.console()` returns the unique `Console` for the JVM, or `null` when no console is attached. The Verified probe printed `consoleNull=true` in this redirected run. `Console` can hide password typing. That API waits until a program actually needs it. Everyday token and line reading in this chapter uses `Scanner`.

### 4.12 False friends

| Idea | Habit from some other tools | Java in this chapter |
|------|-----------------------------|----------------------|
| First command-line value | C `argv[0]` is the program name | `args[0]` is the first user argument |
| Read a name with spaces | some “read string” calls take the whole line | `Scanner.next()` stops at whitespace |
| After reading a number | some APIs consume the rest of the line | `nextInt()` leaves the newline |
| `%d` with text `"42"` | some languages coerce | `IllegalFormatConversionException` |
| `3.50` as a universal display | the point is locale-specific | `Locale.FRANCE` printed `3,50` |

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  launch["java ConsoleIo Ada"]
  out["print / println / printf write System.out"]
  err["println writes System.err"]
  argsArr["guarded args read"]
  scan["Scanner reads System.in"]
  token["next / nextInt skip whitespace and take a token"]
  line["nextLine takes the rest of the current line"]
  fail["bad token, missing input, or missing args can throw"]

  launch --> out --> err --> argsArr --> scan
  scan --> token
  scan --> line
  token --> fail
  line --> fail
  argsArr --> fail
```

The diagram follows `ConsoleIo`: output first, then the error line, then the guarded `args` read, then `Scanner`. Token methods and `nextLine` move through the same input in different-sized steps. A failed conversion, exhausted input, or an unguarded missing argument throws.

For `nextInt()` on piped `21`:

1. The scanner skips delimiter characters, including the newline left after `Ada`.
2. It reads the token `21`.
3. It converts that token to the `int` value `21`.
4. It leaves the newline after `21` unread.

For `nextLine()` immediately after that:

1. The scanner is already at the leftover newline.
2. It consumes that line separator and returns `""`.

`printf` walks the format string, copies ordinary characters, and replaces each specifier with the next matching argument, using the chosen locale.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Standard output** | `System.out`, the ordinary print stream |
| **Standard error** | `System.err`, the conventional error stream |
| **Standard input** | `System.in`, the ordinary input stream |
| **Redirect** | host or shell change of where a standard stream goes |
| **Format string** | `printf` text with ordinary characters and `%` specifiers |
| **Locale** | language and region tag that selects formatting conventions |
| **Token** | one delimiter-separated piece of scanner input |
| **Delimiter** | the pattern that separates tokens; default whitespace |
| **`next`** | skip delimiters and return one token |
| **`nextLine`** | return the rest of the current line |
| **Block** | wait until needed input arrives or the source ends |

## 7. Syntax and Language Rules

- `System.out` and `System.err` are `PrintStream` fields. `System.in` is an `InputStream` field.
- `print` keeps the cursor on the same line. `println` ends the line.
- `printf` needs a format string. `%n` writes the platform line separator.
- `%d` needs an integer argument. `%s` accepts text. `%.2f` formats a floating-point value.
- Pass a `Locale` to `printf` when the decimal separator or other localized text must be stable.
- `import java.util.Scanner;` is required for the simple name `Scanner`.
- `new Scanner(System.in)` reads standard input. `new Scanner("text")` reads that string.
- Check `args.length` before `args[0]`.
- `next` and `nextInt` skip delimiters. `nextLine` does not skip leftover spaces.
- After `nextInt`, consume the leftover line with `nextLine` before reading the next full line.
- `hasNextInt` tests the next token without consuming it.
- Closing a scanner on `System.in` closes standard input.

## 8. Step-by-Step Examples

### 8.1 Verified program: `ConsoleIo`

File: [`examples/02-fundamentals/12-console-input-output/ConsoleIo.java`](../examples/02-fundamentals/12-console-input-output/ConsoleIo.java)

The program prints with `print`, `println`, and `printf`, writes one `System.err` line, guards `args`, then reads three piped lines with `Scanner`.

Piped input:

```text
Ada
21
Hello Java
```

```powershell
javac ConsoleIo.java
@"
Ada
21
Hello Java
"@ | java ConsoleIo Ada
```

Stdout from that run, Oracle JDK 21.0.9, 2026-12-28:

```text
printSameLine=done
language=Java
count=42
priceUs=3.50
priceDefault=3.50
priceFrance=3,50
formatLocale=en_US
argCount=1
firstArg=Ada
firstName=Ada
age=21
agePlusOne=22
afterAgeEmpty=true
slogan=Hello Java
parsed=42
```

A separate capture of the same run recorded stderr as:

```text
stderr=note
```

The same piped input with `java ConsoleIo` and no argument printed `argCount=0` and `firstArg=missing`. The scanner lines stayed the same.

How to read the stdout:

- `printSameLine=done` is `print` followed by `println`.
- `language=Java` uses `%s`. `count=42` uses `%d`.
- `priceUs=3.50` pins `Locale.US`. `priceDefault=3.50` uses this JVM’s FORMAT locale `en_US`. `priceFrance=3,50` shows the comma separator.
- `firstName=Ada` is `next()`. `age=21` is `nextInt()`. `agePlusOne=22` shows the result is an `int`.
- `afterAgeEmpty=true` is the leftover newline consumed by the first `nextLine()`.
- `slogan=Hello Java` is the following `nextLine()`, spaces included.
- `parsed=42` is Chapter 07’s `Integer.parseInt`.

### 8.2 Verified probes: `ConsoleIoProbes`

File: [`examples/02-fundamentals/12-console-input-output/ConsoleIoProbes.java`](../examples/02-fundamentals/12-console-input-output/ConsoleIoProbes.java)

This program uses string scanners, so it does not wait for the keyboard.

```powershell
javac ConsoleIoProbes.java
java ConsoleIoProbes
```

```text
extraIgnored=1
mismatchCaught=true
afterMismatchNext=nope
afterMismatchInt=21
token=Ada
restOfLine=[ Lovelace]
lineText=nope
consoleNull=true
probeFrance=3,50
```

- `extraIgnored=1` shows that `printf` ignored the extra `2`.
- After `InputMismatchException`, `next()` still returned `nope`, then `nextInt()` returned `21`.
- `token=Ada` and `restOfLine=[ Lovelace]` show `next` versus `nextLine` on `Ada Lovelace`.
- `lineText=nope` shows `nextLine` reading text that `nextInt` would reject.
- `consoleNull=true` shows `System.console()` in this redirected run.
- `probeFrance=3,50` repeats the France separator.

### 8.3 Verified runtime failure: missing argument

File: [`examples/02-fundamentals/12-console-input-output/MissingArg.java`](../examples/02-fundamentals/12-console-input-output/MissingArg.java)

```java
System.out.println(args[0]);
```

```powershell
javac MissingArg.java
java MissingArg
```

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
	at MissingArg.main(MissingArg.java:10)
```

The compile succeeded. The array had length 0, so index 0 was illegal.

### 8.4 Verified runtime failure: `nextInt` on text

File: [`examples/02-fundamentals/12-console-input-output/BadScannerInt.java`](../examples/02-fundamentals/12-console-input-output/BadScannerInt.java)

```java
Scanner input = new Scanner("nope");
int age = input.nextInt();
```

```text
Exception in thread "main" java.util.InputMismatchException
	at java.base/java.util.Scanner.throwFor(Scanner.java:947)
	at java.base/java.util.Scanner.next(Scanner.java:1602)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2267)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2221)
	at BadScannerInt.main(BadScannerInt.java:14)
```

`nope` is a token. It is not an `int` token.

### 8.5 Verified runtime failure: exhausted input

File: [`examples/02-fundamentals/12-console-input-output/MissingScannerToken.java`](../examples/02-fundamentals/12-console-input-output/MissingScannerToken.java)

```java
Scanner input = new Scanner("");
int age = input.nextInt();
```

```text
Exception in thread "main" java.util.NoSuchElementException
	at java.base/java.util.Scanner.throwFor(Scanner.java:945)
	at java.base/java.util.Scanner.next(Scanner.java:1602)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2267)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2221)
	at MissingScannerToken.main(MissingScannerToken.java:13)
```

Empty input has no token to convert.

### 8.6 Verified runtime failure: `%d` with a `String`

File: [`examples/02-fundamentals/12-console-input-output/BadPrintfConversion.java`](../examples/02-fundamentals/12-console-input-output/BadPrintfConversion.java)

```java
System.out.printf("%d%n", "42");
```

```text
Exception in thread "main" java.util.IllegalFormatConversionException: d != java.lang.String
	at java.base/java.util.Formatter$FormatSpecifier.failConversion(Formatter.java:4515)
	at java.base/java.util.Formatter$FormatSpecifier.printInteger(Formatter.java:3066)
	at java.base/java.util.Formatter$FormatSpecifier.print(Formatter.java:3021)
	at java.base/java.util.Formatter.format(Formatter.java:2791)
	at java.base/java.io.PrintStream.implFormat(PrintStream.java:1367)
	at java.base/java.io.PrintStream.format(PrintStream.java:1346)
	at java.base/java.io.PrintStream.printf(PrintStream.java:1245)
	at BadPrintfConversion.main(BadPrintfConversion.java:10)
```

The format string compiled. The argument type did not match `%d` at run time.

### 8.7 Verified compile failure: missing `Scanner` import

File: [`examples/02-fundamentals/12-console-input-output/BrokenMissingScannerImport.java`](../examples/02-fundamentals/12-console-input-output/BrokenMissingScannerImport.java)

```text
BrokenMissingScannerImport.java:9: error: cannot find symbol
        Scanner input = new Scanner(System.in);
        ^
  symbol:   class Scanner
  location: class BrokenMissingScannerImport
BrokenMissingScannerImport.java:9: error: cannot find symbol
        Scanner input = new Scanner(System.in);
                            ^
  symbol:   class Scanner
  location: class BrokenMissingScannerImport
2 errors
```

`java.util.Scanner` is outside `java.lang`. The simple name needs an import, or the program must write `java.util.Scanner`.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `print` and `println` are the same | `println` ends the line. `print` leaves the cursor on the same line |
| `args[0]` is always present | Check `args.length` first |
| `Scanner.next()` reads a whole name | `next()` stops at whitespace. Use `nextLine()` for `Hello Java` |
| `nextInt()` then `nextLine()` reads the following line | The first `nextLine()` often returns the leftover empty rest of the number line |
| A failed `nextInt` skips the bad token | `InputMismatchException` leaves that token unread |
| `"42"` works with `%d` | `%d` needs an integer. Use `%s`, or pass the `int` 42 |
| `3.50` is the only `%.2f` display | Locale can change the decimal separator |
| Closing every `Scanner` is always harmless | Closing a scanner on `System.in` closes standard input |
| `System.console()` is always available | It can return `null` when no console is attached |

## 10. Edge Cases and Limitations

- `next()` on `Ada Lovelace` returns `Ada`. The rest of the line still holds a leading space.
- `nextInt()` accepts a locale-shaped integer token. Group separators and localized digits are Module 22.
- `nextInt()` throws `InputMismatchException` for a token outside the `int` range, as well as for text such as `nope`.
- `hasNextInt()` returns `false` for `nope` and does not throw. `nextInt()` is the call that throws.
- A pipe can end. Further `next` or `nextLine` calls then throw `NoSuchElementException`.
- Shell quoting decides whether `Hello Java` is one argument or two. Quoting is OS-specific.
- `System.out` and `System.err` can appear in either order in a combined terminal view, because they are separate streams.
- `PrintStream` hides `IOException`. A redirected write can fail without throwing.
- This chapter reads `System.in` as text tokens. Binary I/O and files are Module 21.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Values known at launch | `args` | no waiting; easy to script |
| A question asked while the program runs | `Scanner` on `System.in` | the program can prompt, then read |
| One word | `next` | skips whitespace and returns a token |
| A full line, including spaces | `nextLine` | keeps leftover spaces |
| A number from a person | `hasNextInt` then `nextInt`, or `nextLine` plus `parseInt` | bad text can be handled |
| Ordinary results | `System.out` | can be redirected as the program’s output |
| Problems | `System.err` | stays visible when stdout is redirected |
| Stable machine-readable numbers | `printf(Locale.US, ...)` | pins the decimal separator |

`Scanner` is convenient for teaching and small tools. It is slower and more magic than a dedicated parser. Later modules can replace it when the input format is large or binary.

## 12. Language Comparisons

| Topic | Java this chapter | Python 3 | C |
|-------|-------------------|----------|---|
| Print a line | `System.out.println` | `print` | `printf("...\n")` |
| Read a word | `Scanner.next` | `input().split()` or similar | `scanf("%s", ...)` |
| Read a line | `Scanner.nextLine` | `input()` | `fgets` |
| Command-line values | `args[0]` is the first user argument | `sys.argv[1]` is the first user argument | `argv[1]` is the first user argument |
| Bad integer text | `nextInt` throws `InputMismatchException` | `int("nope")` raises `ValueError` | `scanf` conversion result must be checked |

Python’s `input()` reads a line. Java’s `Scanner.next()` reads a token. Those two calls are easy to confuse.

## 13. Real-World Use Cases

- A script launches `java Report Ada` and reads the name from `args[0]` after checking `args.length`.
- A classroom program prints a prompt with `print`, then reads an age with `nextInt`.
- A tool writes results to `System.out` and a warning to `System.err`, so a redirect can save the results.
- A log-style line uses `printf("%s=%d%n", name, count)` so the layout stays stable.
- A money display for French readers uses `Locale.FRANCE`. A CSV-like number uses `Locale.US`.
- A name with spaces is read with `nextLine()`, because `next()` would keep only the first word.
- A reader that does not trust the typed text calls `hasNextInt()` before `nextInt()`, or parses a whole line.

## 14. Revision and Mastery

Track B:

1. When should a program use `args`, and when should it use `Scanner`?
2. Why does `print("a"); println("b");` produce one line?
3. What does `%n` write, and how is that different from always writing `'\n'`?
4. Why can `%.2f` print `3,50`?
5. Why does `next()` fail to read `Hello Java` as one value?
6. Why is `nextLine()` often empty immediately after `nextInt()`?
7. After `InputMismatchException`, is the bad token still available?
8. Why can closing `new Scanner(System.in)` surprise later code?
9. Which of the failures in this chapter are compile errors, and which are runtime failures?

## 15. Exercises

### Beginner

1. What is the difference between `System.out.print` and `System.out.println`?
2. Compile and run `ConsoleIo` with piped input `Ada` / `21` / `Hello Java` and argument `Ada`. What do `afterAgeEmpty` and `slogan` print?
3. Why does `BrokenMissingScannerImport.java` fail to compile?

### Intermediate

4. Write a guarded print of `args[0]`. What happens if the guard is omitted and the program is launched with no arguments?
5. Input is `Ada Lovelace`. What does `next()` return, and what does a following `nextLine()` return?
6. After `nextInt()` reads `21` from its own line, why does the next `nextLine()` often return `""`?

### Advanced

7. `nextInt()` throws `InputMismatchException` on token `nope`. What does a following `next()` return if the exception is caught?
8. Why can `printf("%d%n", "42")` compile and still fail at run time?
9. Why should a report that other programs will parse often pin `Locale.US` for `%.2f`?

## 16. Solutions and Discussion

1. `print` writes the text and stays on the same line. `println` writes the text and ends the line.
2. `afterAgeEmpty=true` and `slogan=Hello Java`. The first `nextLine()` consumes the leftover newline after `21`. The second `nextLine()` reads the slogan.
3. `Scanner` lives in `java.util`. The simple name is unknown until the file imports it.
4. `if (args.length > 0) { System.out.println(args[0]); }`. Without the guard, `java MissingArg` throws `ArrayIndexOutOfBoundsException`.
5. `next()` returns `Ada`. The following `nextLine()` returns ` Lovelace`, including the leftover space.
6. `nextInt()` consumes the digits and leaves the line separator. `nextLine()` then finds the end of that line immediately and returns an empty string.
7. `nope`. The scanner does not pass the mismatched token, so `next()` can still read it.
8. The compiler checks that `printf` received a format string and arguments. It does not prove that `"42"` fits `%d`. The mismatch is found when `printf` runs.
9. `Locale.US` uses `.` as the decimal separator. A parser that expects `3.50` can fail on `3,50`.

## 17. Interview Questions

1. **What are `System.in`, `System.out`, and `System.err`?**  
   The standard input, output, and error streams. Output and error are `PrintStream`s. Input is an `InputStream`.

2. **Why is `args[0]` unsafe without a length check?**  
   A launch with no arguments makes `args.length` 0. Index 0 then throws `ArrayIndexOutOfBoundsException`.

3. **What is the leftover-newline problem?**  
   `nextInt()` leaves the line separator unread. The next `nextLine()` consumes that separator and often returns `""`.

4. **Does `InputMismatchException` consume the bad token?**  
   No. The token stays available for another read.

## 18. Chapter Summary

- `System.out`, `System.err`, and `System.in` are the standard streams. `print`, `println`, and `printf` write output.
- `printf` uses format specifiers. `%n` is the platform line separator. Locale can change `%.2f`.
- `args` holds launch-time strings. Guard `args.length` before `args[0]`.
- `Scanner` reads tokens with `next` and `nextInt`, and lines with `nextLine`. Default tokens split on whitespace.
- After `nextInt`, a following `nextLine` often returns the empty rest of that line.
- Missing arguments, bad tokens, exhausted input, and mismatched format conversions compile, then fail at run time.
- The Verified programs print formatted output, guarded arguments, piped scanner input, leftover-newline behavior, and locale separators. The failure programs record the four runtime exceptions and the missing-import compile error.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Wrapper types and boxing | [Chapter 13](13-wrapper-types-and-boxing.md) |
| Statements, expressions, unreachable code | [Chapter 14](14-statements-expressions-and-blocks.md) |
| `if`, loops, and repeated prompting | Module 03 |
| Arrays in depth | Module 11 |
| Character encodings and `Console.charset()` | Module 11 |
| Full exception handling | Module 14 |
| Files, buffering, and stream types | Module 21 |
| Locale, resource bundles, localized parsing | Module 22 |
| Regular-expression delimiters | Module 23 |

Next chapter: [13-wrapper-types-and-boxing.md](13-wrapper-types-and-boxing.md).

## 20. References and Further Reading

- [JDK 21 `System.in`, `System.out`, `System.err`, `System.console`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/System.html)
- [JDK 21 `PrintStream`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/PrintStream.html)
- [JDK 21 `Scanner`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html)
- [JDK 21 `Formatter`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Formatter.html)
- [JDK 21 `Locale`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Locale.html)
- [Module 01 Chapter 07 — `main` and `args`](../01-java-getting-started/07-first-program-and-main.md)
- [Module 02 Chapter 07 — `Integer.parseInt`](07-type-conversion-and-casting.md)
- [Module 02 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 2–3 drafted for a Technical chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → token scanning cost is not the teaching goal of this first console chapter.
- Security → password input and untrusted-file parsing wait for later I/O and `Console` use.
- Full exception handling → names and “this can fail” only; Module 14 deepens `try` / `catch`.
- Stream class hierarchy → Module 21.
- Localized number scanning in depth → Module 22.
