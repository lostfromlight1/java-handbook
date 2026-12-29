# Literals and Variables

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 03 — Literals and Variables  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/03-literals-and-variables/LiteralsAndVariables.java` compiled and ran, and the three broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **literal**, a **declaration**, **initialization**, and **assignment**.
- Write integer literals in decimal, hexadecimal, binary, and octal, including `_` separators and the `L` suffix.
- Write floating-point, boolean, character, string, text-block, and `null` literals at a usable level.
- Declare locals, initialize them, and assign later values.
- Explain why a **field** with no initializer receives a default value, while a **local** must be assigned before it is read.
- Predict common literal and initialization errors.

## 2. Prerequisites

- [01-identifiers-keywords-and-comments.md](01-identifiers-keywords-and-comments.md) — names and comments
- [02-primitive-types.md](02-primitive-types.md) — eight primitives, assignment, locals must be assigned

Refreshers:

- A **type** decides which values and operations are legal.
- `=` stores a value. It is not the equality test.
- `==` asks whether two primitive values are equal, or whether two references refer to the same object. Chapter 08 teaches operators. This chapter uses `==` only in those two simple tests.
- A **cast** is written `(TargetType) value`. This chapter uses `(int) defaultLetter` only to print the numeric code of a default `char`.
- `String` is text. Chapter 06 deepens strings. This chapter teaches string **literals**.
- `System.out.println` prints a value and ends the line. `System.out.print` prints without ending the line.

Fields in depth are Module 06. This chapter needs a short field refresher because default values differ from locals.

## 3. Why This Concept Exists

Chapter 02 named the eight primitive types. A program still needs two more pieces:

1. How values are **written in source**: `42`, `0xFF`, `3.14f`, `'J'`, `"Java"`.
2. How names **receive** those values: declare, initialize, assign.

If literals stay vague, `010` looks like ten, `08` looks legal, and `3.14` looks like a `float`. If initialization stays vague, a local `int` is assumed to start at `0`. Java does not make that assumption.

## 4. Conceptual Explanation

### 4.1 Literals write values in source

A **literal** is the source-code representation of a fixed value. JLS Java SE 21 §3.10: a literal can represent a primitive value, a `String`, or `null`.

`count` is a name. `42` is a literal. The name can change later. The literal is the spelling of one value.

### 4.2 Integer literals

An integer literal may be decimal, hexadecimal, octal, or binary.

| Form | Prefix | Digits | Example | Decimal value |
|------|--------|--------|---------|---------------|
| Decimal | none | `0`–`9` | `42` | 42 |
| Hexadecimal | `0x` or `0X` | `0`–`9`, `a`–`f`, `A`–`F` | `0xFF` | 255 |
| Binary | `0b` or `0B` | `0`, `1` | `0b1010` | 10 |
| Octal | leading `0` | `0`–`7` | `010` | 8 |

The leading-zero rule surprises people. `010` is not ten. It is octal eight. `08` is illegal because `8` is not an octal digit. Prefer decimal unless a bit pattern or file format is clearer in hex or binary.

An integer literal is type `int` unless it ends with `L` or `l`. Prefer `L`. The letter `l` looks like the digit `1`.

Underscores may separate digits: `1_000_000`. They may not start or end the numeral, sit next to `0x` or `0b`, or sit next to the `L` suffix. `1_` is illegal.

The largest decimal `int` literal that can stand alone is `2147483647`. `2147483648` is legal only as the operand of unary minus, as in `-2147483648`. A larger decimal integer needs `L`.

Hex, octal, and binary literals can represent negative `int` values when the high bit is set. `0xFFFF_FFFF` is `-1` as an `int`. That fact belongs here as a literal rule. Bit operations wait for later chapters.

### 4.3 Floating-point literals

A floating-point literal may include a whole-number part, a decimal point, a fraction, and an exponent.

| Literal | Type | Notes |
|---------|------|-------|
| `3.14` | `double` | Default fractional type |
| `3.14d` | `double` | Optional `d` / `D` suffix |
| `3.14f` | `float` | `f` / `F` required for type `float` |
| `1.0e3` | `double` | Scientific notation: 1.0 × 10³ |
| `.3` | `double` | Fraction-only form is legal |
| `2.` | `double` | Trailing point is legal |

A floating-point literal is `float` only with an `f` suffix. Otherwise it is `double`. `1e3` is a legal `double` literal with an exponent and no decimal point.

Hexadecimal floating-point literals exist, such as `0x1.0p2`. They are rare in ordinary application code. This chapter only needs you to recognize `p` as the hex-float exponent marker.

Chapter 04 teaches precision, overflow, and why money is a poor `double`.

### 4.4 Boolean, character, string, text-block, and null literals

`true` and `false` are the boolean literals.

A **character literal** uses single quotes: `'J'`, `'\n'`, `'\''`, `'\\'`. It is always type `char`. It represents exactly one UTF-16 code unit. Chapter 05 deepens `char` and Unicode.

Useful escapes in character and string literals:

| Escape | Meaning |
|--------|---------|
| `\n` | line feed |
| `\t` | tab |
| `\\` | backslash |
| `\'` | single quote |
| `\"` | double quote |

Do not write `'\u000a'` for a newline character. Chapter 01 taught that Unicode escapes are translated first, so `\u000a` becomes a real line break and breaks the literal. Use `'\n'`. The same trap applies to `"\u000a"` inside a string literal. Use `"\n"`.

A **string literal** uses double quotes: `"Java"`. A line break cannot appear raw inside `"..."`. Use `"\n"` or a text block.

A **text block** starts with `"""`, then a line terminator, then the content, then closing `"""`. `"""hello"""` on one line is not a legal text block, because the opening delimiter must be followed by a line terminator. Text blocks may contain real line breaks. Incidental indentation shared by the content lines is removed. Chapter 06 uses text blocks again when strings are the main topic. This chapter only needs the literal form.

```java
String block = """
        line-one
        line-two
        """;
```

`null` is the null literal. It can be assigned to a reference type such as `String`. It cannot be assigned to a primitive.

### 4.5 Variables: declaration, initialization, assignment

A **variable** is named storage of a given type.

A **declaration** introduces the name and type:

```java
int later;
```

**Initialization** gives the first value as part of the declaration:

```java
int decimal = 42;
```

**Assignment** stores a value with `=` after the variable already exists:

```java
later = 7;
decimal = 43;
```

`later = 7` is assignment even though it is the first store of `later`. `decimal = 43` is also assignment, and it is a later store. Initialization is the first value written **in the declaration**. Both initialization and assignment require a compatible type. JLS §4.12.5: a local must receive a value by initialization or assignment before it is used.

You may declare more than one variable of the same type in one statement: `int width = 3, height = 4;`. Separate declarations are usually clearer.

### 4.6 Locals versus fields

A **local variable** is declared inside a method or block. The locals in `main` are locals.

A **field** is a variable declared on a class, outside any method. Fields come in two practical kinds that Module 06 will separate carefully:

- an **instance field**, one per object
- a **class variable**, declared `static`, one for the class

This chapter uses `static` fields only so `main` can read them without constructing an object. `static` in depth is Module 06.

The initialization rule is the point:

| Kind | If you omit an initializer | If you read too early |
|------|----------------------------|------------------------|
| Local | No default value | Compile error: might not have been initialized |
| Field | Default value is stored | Legal, but the default may be a poor design choice |

JLS §4.12.5 default field values:

| Type | Default |
|------|---------|
| numeric primitives | `0` or `0.0` |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| reference types, including `String` | `null` |

A default is not the same as a meaningful value. `defaultLabelIsNull=true` in the Verified program means the `String` field started as `null`, not as `""`. Prefer explicit initialization even for fields.

### 4.7 Why locals are stricter

A local often lives for one method call. Forgetting to initialize it is a common bug. The compiler’s definite-assignment check catches many of those bugs before the program runs.

A field lives with the class or object. Java still gives it a defined starting value so the program does not read leftover bits. That safety net is not permission to skip initialization.

## 5. Mechanism and Execution Flow

For the Verified program:

1. `javac` checks that every literal is well-formed and that every local read happens after assignment.
2. When the class is prepared, static fields receive default values: `0`, `false`, `'\u0000'`, `null`.
3. `main` starts. Each initialized local receives its literal value.
4. `later` is declared, then assigned `7`, then read.
5. `print(block)` writes the text-block characters, including line breaks. `println` then writes `blockEnd` on the next line.

```mermaid
flowchart TD
  compile[javac checks literals and local assignment]
  fields[Static fields receive defaults]
  mainStart[main begins]
  locals[Initialized locals receive values]
  laterAssign[later = 7]
  print[Print values]
  compile --> fields --> mainStart --> locals --> laterAssign --> print
```

Read the diagram from top to bottom. Field defaults exist before `main` runs. Local values exist only after initialization or assignment.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Literal** | Source spelling of a fixed value |
| **Declaration** | Introduce a variable’s type and name |
| **Initialization** | Give a variable its first value in the declaration |
| **Assignment** | Store a value with `=` after the variable already exists; this may be the first store or a later store |
| **Local variable** | Variable declared inside a method or block |
| **Field** | Variable declared on a class |
| **Default value** | Starting value Java stores in a field that has no initializer |
| **Text block** | Multi-line string literal delimited by `"""` |

## 7. Syntax and Language Rules

```java
int decimal = 42;
int hex = 0xFF;
int binary = 0b1010;
int octal = 010;
long big = 3_000_000_000L;
float single = 3.14f;
double ordinary = 3.14;
char letter = 'J';
boolean ready = true;
String label = "Java";
String missing = null;
```

- Decimal integer literals have no prefix.
- A leading `0` plus more digits is octal, not decimal.
- `L` makes an integer literal a `long`.
- `f` makes a floating-point literal a `float`.
- Locals must be assigned before use.
- Fields without initializers receive defaults.

## 8. Step-by-Step Examples

### 8.1 Literals, locals, and field defaults (Verified)

File: `examples/02-fundamentals/03-literals-and-variables/LiteralsAndVariables.java`

```powershell
cd examples\fundamentals\literals-and-variables
javac LiteralsAndVariables.java
java LiteralsAndVariables
```

**Verified** output on Oracle JDK 21.0.9:

```text
decimal=42
hex=255
binary=10
octal=8
grouped=1000000
big=3000000000
ordinary=3.14
single=3.14
scientific=1000.0
letter=J
newlineIsChar=true
ready=true
label=Java
blockStart
line-one
line-two
blockEnd
later=7
defaultCount=0
defaultReady=false
defaultLetterCode=0
defaultLabelIsNull=true
```

How to read the important lines:

- `hex=255` because `0xFF` is 15×16 + 15.
- `binary=10` because `0b1010` is 8+2.
- `octal=8` because `010` is octal, not decimal ten.
- `grouped=1000000` because underscores disappeared from the value.
- `scientific=1000.0` because `1.0e3` means 1000.
- `newlineIsChar=true` because `'\n'` is the newline character.
- The text block printed `line-one` and `line-two` on separate lines. `System.out.print(block)` did not add an extra label on those lines. Incidental indentation was stripped.
- `later=7` shows declare-then-assign.
- `defaultCount=0`, `defaultReady=false`, `defaultLetterCode=0`, and `defaultLabelIsNull=true` are field defaults. The cast `(int) defaultLetter` prints the numeric code of the default character.

### 8.2 Octal literal with digit 8 (Verified `javac` error)

`BrokenOctalEight.java` contains `int n = 08;`.

**Verified** output:

```text
BrokenOctalEight.java:9: error: ';' expected
        int n = 08;
                 ^
1 error
```

The leading `0` started an octal literal. `8` cannot continue it. The compiler then expected the statement to end. Write `8` for decimal eight.

### 8.3 Trailing underscore (Verified `javac` error)

`BrokenTrailingUnderscore.java` contains `int n = 1_;`.

**Verified** output:

```text
BrokenTrailingUnderscore.java:9: error: illegal underscore
        int n = 1_;
                 ^
1 error
```

Underscores must sit between digits.

### 8.4 Uninitialized local (Verified `javac` error)

`BrokenUninitializedLocal.java` prints `count` with no assignment.

**Verified** output:

```text
BrokenUninitializedLocal.java:10: error: variable count might not have been initialized
        System.out.println(count);
                           ^
1 error
```

The same name as a field would have printed `0`. Locals do not get that default.

### 8.5 Other literal mistakes (Illustrative)

These follow the same rules:

- `int n = 0x_FF;` is illegal because an underscore cannot follow `0x`.
- `String s = "hello` plus a raw line break is illegal; use `\n` or a text block.
- `int n = null;` is illegal because `null` is not a primitive value.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Reading `010` as ten | Leading `0` means octal; the value is 8 |
| Writing `08` | `8` is not octal; compile error |
| Assuming a local `int` starts at `0` | Locals have no default |
| Assuming a `String` field starts as `""` | The default is `null` |
| Writing `3.14` into a `float` without `f` | `3.14` is a `double` |
| Using `l` when `L` is clearer | Both work; `L` is preferred |
| Putting `_` at the end of a number | Illegal underscore |
| Putting a raw newline in `"..."` | String literals cannot contain line terminators |
| Using `'\u000a'` as a newline char literal | The escape becomes a real line break first |
| Treating `null` as zero | `null` is for references |

## 10. Edge Cases and Limitations

- **Octal is easy to type by accident** when copying zero-padded numbers. Prefer decimal.
- **`0` alone is decimal zero**, not octal.
- **`2147483648` without minus or `L`** is too large for an `int` literal.
- **Hex/binary `int` literals can be negative** when printed as decimal, because they fill 32 bits.
- **A default `char` prints as a blank or invisible character.** Printing the numeric code is clearer.
- **Text-block indentation depends on the closing delimiter and common leading spaces.** Check the printed lines.
- **Field defaults can hide missing initialization.** Explicit values are safer.
- **`null` on a `String` field is not an empty string.** Calling a method on it fails at run time. Chapter 06 and Module 14 deepen that.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Several integer bases | Hex and binary match bit patterns | Leading-zero octal is a trap |
| `_` in numerals | Large numbers stay readable | Placement rules are picky |
| Locals have no defaults | Uninitialized reads fail at compile time | Beginners must initialize |
| Fields have defaults | Fields never hold leftover bits | Defaults can look like real data |
| Text blocks | Multi-line text stays readable | Indentation rules need care |
| `L` and `f` suffixes | Literal type is explicit | Easy to forget |

## 12. Real-World Use Cases

- Decimal literals for ordinary counts and sizes.
- Hex literals for color channels, masks, and protocol bytes.
- `long` literals with `L` for millisecond timestamps and large identifiers.
- Text blocks for small multi-line messages or test fixtures.
- Explicit field initialization in real classes, even though defaults exist.

## 13. Revision and Mastery

Track B:

1. Why is `010` equal to 8, not 10?
2. Why does a static `int` field print `0` while a local `int` with no assignment fails to compile?
3. Why is a default `String` field `null` rather than `""`?
4. Why should `'\n'` be used instead of `'\u000a'`?
5. When does a floating-point literal have type `float`?

## 14. Exercises

### Beginner

1. What decimal values are `0x10`, `0b100`, and `010`?
2. Compile and run `LiteralsAndVariables`. Which line proves `010` is not ten?
3. Declare `int pages;`, assign `12`, and print it.

### Intermediate

4. Compile `BrokenOctalEight.java`. Why does the message say `';' expected`?
5. A `static String title;` field is printed with no initializer. What value appears, and why is that different from `""`?
6. Why does `float ratio = 1.5;` fail while `float ratio = 1.5f;` compiles?

### Advanced

7. Why can a field be read before any assignment in `main`, while a local cannot?
8. A teammate writes `int mask = 0x_FF;`. Which underscore rule rejects that?

## 15. Solutions and Discussion

1. `0x10` is 16. `0b100` is 4. `010` is octal 8.
2. `octal=8`.
3. After `pages = 12;`, printing `pages` shows `12`. The local must be assigned before the read.
4. The leading `0` started octal parsing. `8` cannot appear there, so the compiler reports that the statement did not end as expected.
5. `null`. The default for a reference field is `null`, not an empty string object.
6. `1.5` is a `double` literal. `1.5f` is a `float` literal.
7. Fields receive default values when the class or object is prepared. Locals have no default, so the compiler requires assignment before a read.
8. Underscores may not appear immediately after `0x`.

## 16. Interview Questions

1. **What is the difference between initialization and assignment?**  
   Initialization writes the first value in the declaration, as in `int decimal = 42;`. Assignment uses `=` after the variable already exists. `later = 7` after `int later;` is assignment even though it is the first store.

2. **Do Java locals have default values?**  
   No. Fields do.

3. **What type is `3.14`?**  
   `double`, unless it is written `3.14f`.

## 17. Chapter Summary

- Literals are source spellings of values: integer bases, `L` / `f` suffixes, chars, strings, text blocks, and `null`.
- A leading `0` starts octal. `010` is 8.
- Declaration introduces a name. Initialization and assignment store values.
- Locals must be assigned before use. Fields without initializers receive default values.
- The Verified program prints several literal forms, a text block, declare-then-assign, and field defaults. The broken files show octal, underscore, and local-initialization errors.

## 18. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Overflow, integer division, floating-point precision | Chapter 04 |
| `boolean`, `char`, Unicode in depth | [Chapter 05](05-booleans-chars-and-unicode.md) |
| Strings, interning, `equals` | [Chapter 06](06-strings-introduction.md) |
| Casts | [Chapter 07](07-type-conversion-and-casting.md) |
| Operators | [Chapter 08](08-operators-and-expressions.md) |
| `var` | [Chapter 09](09-var-and-type-inference.md) |
| `final` | [Chapter 10](10-final-and-constants.md) |
| Scope and definite assignment in depth | [Chapter 11](11-scope-shadowing-and-blocks.md) |
| Fields, `static`, objects | Module 06 |

Next: [04-numeric-types-and-overflow.md](04-numeric-types-and-overflow.md).

## 19. References and Further Reading

- [JLS Java SE 21, §3.10 Literals](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.10)
- [JLS §4.12.5 Initial Values of Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.5)
- [JLS §4.12 Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12)
- [Module 02 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 2–3 passed for a Technical chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → literal spelling is not a performance chapter.
- Security → no security mechanism beyond the `null` field warning.
- Language comparisons → appendix later; Go zero values are a different language rule.
- String interning depth → [Chapter 06](06-strings-introduction.md); pool mechanics Module 11.
- Full field and `static` rules → Module 06.
