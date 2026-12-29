# Booleans, Chars, and Unicode

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 05 — Booleans, Chars, and Unicode  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/05-booleans-chars-unicode/BooleansCharsUnicode.java` compiled and ran, and the three broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. The recorded run used UTF-8 stdout so `Ω` could print. A plain `java BooleansCharsUnicode` run on the same Windows console printed `omega=?` while `omegaCode=937` stayed the same. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Use `boolean` as a two-value type: `true` or `false`. Refuse `0`, `1`, and other numbers as booleans.
- Combine boolean values with `&&`, `||`, `!`, and `==`, and explain **short-circuit** evaluation of `&&` and `||`.
- Say why control-flow conditions require a `boolean` or `Boolean` expression.
- Treat `char` as one **UTF-16 code unit**, a 16-bit unsigned integer from 0 to 65535, rather than as “one human character.”
- Read a `char` as a number with `(int)`, and write the next code unit with a cast after `+`.
- Distinguish a **code unit**, a **code point**, and a user-perceived character.
- Explain why `String.length()` can be `2` for one emoji, and why `codePointCount` then reports `1`.
- Use `Character.isLetter`, `isDigit`, `isHighSurrogate`, and `isLowSurrogate` at a usable level.

## 2. Prerequisites

- [02-primitive-types.md](02-primitive-types.md) — eight primitives, `boolean` is not a number, `char` is 16-bit unsigned
- [03-literals-and-variables.md](03-literals-and-variables.md) — `true` / `false`, `'A'`, Unicode escapes
- [04-numeric-types-and-overflow.md](04-numeric-types-and-overflow.md) — `int` arithmetic; integer promotion idea

Refreshers used here:

- A **type** decides which values and operations are legal.
- `=` stores a value. `==` tests primitive equality. Chapter 08 teaches operators in depth.
- A **cast** is `(TargetType) value`. Chapter 02 introduced the spelling. Chapter 07 deepens conversion.
- `String` is text. Chapter 06 teaches strings as a working type. This chapter uses a `String` only as a sequence of UTF-16 code units.
- Chapter 01 taught Unicode escapes such as `'\u03A9'`: `\u` plus four hexadecimal digits names one UTF-16 code unit.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- `&&`, `||`, and `!` are boolean operators. `&&` means “and.” `||` means “or.” `!` means “not.”
- `length()` is a method call: `text.length()` returns the number of UTF-16 code units in `text`.
- `charAt(0)` returns the code unit at index `0`. Indexes start at `0`.
- `codePointAt(0)` returns the Unicode code point that starts at that code-unit index.
- `codePointCount(0, text.length())` counts code points in that range.
- `Character.isLetter('A')` asks a classification question and returns a `boolean`.

Control-flow statements such as `if` are Module 03. This chapter uses boolean values without writing `if`.

## 3. Why This Concept Exists

Chapter 02 named `boolean` and `char`. Those two types cause a different class of bugs from overflow.

Three failures show up immediately:

1. `boolean ready = 1;` does not compile. Java will not treat `1` as true.
2. `char letter = "A";` does not compile. Double quotes make a `String`.
3. An emoji can look like one character on screen and still make `length()` return `2`.

A type is a contract. `boolean` is the contract for yes/no. `char` is the contract for one UTF-16 code unit. Unicode text sits on top of those units. If the contracts stay vague, conditions become numeric tricks and string indexes split characters in half.

## 4. Conceptual Explanation

### 4.1 `boolean` is a logical quantity

JLS §4.2.5: the `boolean` type represents a logical quantity with two possible values, written `true` and `false`.

A **flag** is a boolean that records a yes/no fact: `ready`, `done`, `isLetterA`. Printing a boolean writes the words `true` or `false`, never `1` or `0`.

The default value of a `boolean` field is `false`. Chapter 03 taught that locals have no default and must be assigned before they are read.

Useful mental model: a `boolean` is a light switch. It is on or off. It is not a dimmer, and it is not a counter.

### 4.2 Boolean operators used in this chapter

This chapter needs four operators. Chapter 08 deepens operators and precedence. Module 03 uses these operators inside conditions.

| Operator | Name | Result |
|----------|------|--------|
| `&&` | conditional and | `true` only when both operands are `true` |
| `\|\|` | conditional or | `true` when at least one operand is `true` |
| `!` | logical complement | flips `true` and `false` |
| `==` / `!=` | equality / inequality | `true` when two booleans match or differ |

```java
boolean ready = true;
boolean done = false;
boolean both = ready && done;   // false
boolean either = ready || done; // true
boolean notReady = !ready;      // false
```

`ready == true` is legal and equals `ready`. Prefer `ready` when the value is already a boolean. The Verified program prints `readyEqTrue=true` only to show that `==` works on booleans.

Java also has boolean `&`, `|`, and `^`. Those always evaluate both operands. This chapter uses `&&` and `||` because they are the ordinary “and” / “or” forms. Chapter 08 returns to `&` versus `&&`.

### 4.3 Short-circuit evaluation

**Short-circuit** means the right operand is skipped when the left operand already decides the result.

JLS §15.23: `&&` evaluates its right-hand operand only if the left-hand operand is `true`.  
JLS §15.24: `||` evaluates its right-hand operand only if the left-hand operand is `false`.

| Expression | Left result | Right operand |
|------------|-------------|---------------|
| `false && anything` | already false | not evaluated |
| `true && x` | still unknown | `x` is evaluated |
| `true \|\| anything` | already true | not evaluated |
| `false \|\| x` | still unknown | `x` is evaluated |

This matters when the right operand has a side effect or can fail. Module 03 uses that fact in conditions. This chapter needs the rule so `&&` is not mistaken for a promise that both sides always run.

The Verified program’s operands are plain boolean variables, so short-circuit does not change the printed `true` / `false` results. The rule is still part of how `&&` and `||` work.

### 4.4 Booleans are not numbers

Java has no conversion from `int` to `boolean`. There are no casts between integral types and `boolean` (JLS §4.2.1). `boolean ready = 1;` is a compile-time error.

JLS §4.2.5 gives the explicit conversions some other languages hide:

- A numeric `x` becomes a boolean with `x != 0`.
- A reference `obj` becomes a boolean with `obj != null`.

Write those tests when that is what you mean. Do not write `if (count)` or `boolean ready = 1`. Only `boolean` and `Boolean` expressions can be used as control-flow conditions.

`Boolean` is the wrapper class for `boolean`. Chapter 13 teaches wrappers. This chapter uses the primitive.

### 4.5 `char` is one UTF-16 code unit

JLS §4.2.1: `char` values are 16-bit unsigned integers representing UTF-16 code units, from `'\u0000'` to `'\uffff'`, that is, from 0 to 65535.

A **character literal** uses single quotes: `'A'`, `'9'`, `'\n'`, `'\u03A9'`. Double quotes make a `String`: `"A"` is text of length 1, not a `char`.

`char` is an integral type, so a `char` has a numeric code. `'A'` has code 65. Casting to `int` prints that code:

```java
char letter = 'A';
int letterCode = (int) letter; // 65
```

`Character.MIN_VALUE` is `'\u0000'`. `Character.MAX_VALUE` is `'\uffff'`. The Verified program prints those limits as `0` and `65535`.

A `char` is unsigned. It is not a signed `short`. Chapter 02 already warned against that mix-up.

### 4.6 Unicode, code points, and code units

**Unicode** assigns numbers to characters used in writing systems, plus symbols and emoji. Those numbers are **code points**, written `U+` plus hex digits. `U+0041` is LATIN CAPITAL LETTER A. `U+03A9` is GREEK CAPITAL LETTER OMEGA. `U+1F600` is GRINNING FACE.

Java stores text as **UTF-16**. UTF-16 is an encoding that uses 16-bit **code units**. A `char` is one of those units. A `String` is a sequence of those units.

Most commonly used characters, including Latin letters and Greek omega, fit in one code unit. Their code point is the same number as the `char` code. Omega is `937` either way.

Code points above `U+FFFF` do not fit in one `char`. Unicode and Java call those **supplementary** characters. UTF-16 stores each supplementary character as a pair of code units called a **surrogate pair**:

- A **high surrogate** is a code unit from `U+D800` to `U+DBFF`.
- A **low surrogate** is a code unit from `U+DC00` to `U+DFFF`.

The grinning-face emoji is `U+1F600`. In UTF-16 it is the pair `\uD83D` then `\uDE00`. Those units print as `55357` and `56832`.

A surrogate code unit is not a character by itself. `Character.isHighSurrogate` and `Character.isLowSurrogate` detect those halves.

### 4.7 `length()` counts code units

`String.length()` returns the number of Unicode code units in the string, not the number of user-perceived characters.

| Text | What a reader sees | `length()` | `codePointCount` |
|------|--------------------|------------|------------------|
| `"Java"` | 4 letters | 4 | 4 |
| `"Ω"` | 1 letter | 1 | 1 |
| grinning-face emoji | 1 emoji | 2 | 1 |

`charAt(index)` returns one code unit. For the emoji, `charAt(0)` is the high surrogate and `charAt(1)` is the low surrogate. Neither half is the emoji by itself.

`codePointAt(0)` looks at the unit at index `0`. If that unit starts a valid surrogate pair, the method returns the supplementary code point `128512` (`U+1F600`).

`codePointCount(begin, end)` counts code points in a code-unit range. Unpaired surrogates count as one code point each.

Even a code point is not always one thing a person sees. `e` followed by a combining acute accent can look like `é` and still contain two code points. This chapter’s job is the Java storage rule: `char` and `length()` count UTF-16 code units. Full Unicode text processing, grapheme clusters, and charsets are Module 11.

### 4.8 `Character` helpers

`java.lang.Character` is a class of helper methods for Unicode classification and conversion. This chapter uses a few of them:

- `Character.isLetter(ch)` — `true` if that `char` is a letter
- `Character.isDigit(ch)` — `true` if that `char` is a digit
- `Character.isHighSurrogate(ch)` / `isLowSurrogate(ch)` — surrogate tests
- `Character.MIN_VALUE` / `MAX_VALUE` — the `char` range limits

The `char` overloads cannot classify a supplementary character. `Character.isLetter` on a lone high surrogate returns `false`, even when that unit plus a following low surrogate would form a letter. Methods that take an `int` code point can classify supplementary characters. Module 11 returns to that distinction.

`Character.isJavaIdentifierStart` from Chapter 01 is a different question: “may this character start a Java name?” A character can be a letter and still be illegal as the first character of a name, and the reverse questions are separate too.

### 4.9 `char` arithmetic promotes to `int`

`char` is integral, so `letter + 1` is allowed. Binary numeric promotion makes that addition an `int` addition. The result of `'A' + 1` is `66`, not `'B'`, until you cast:

```java
char next = (char) (letter + 1);
```

`char next = letter + 1;` does not compile: possible lossy conversion from `int` to `char`. Chapter 07 teaches widening and narrowing in depth. This chapter needs the usable rule: after arithmetic, a `char` result needs a cast.

### 4.10 False friends

| Idea | Habit from some other languages | Java |
|------|----------------------------------|------|
| True and false | `1` / `0`, or any nonzero number | only `true` / `false` |
| Condition | `if (count)` | condition must be `boolean` or `Boolean` |
| `char` | “one character the user typed” | one UTF-16 code unit |
| String length | number of visible characters | number of UTF-16 code units |
| `"A"` vs `'A'` | sometimes interchangeable | `String` versus `char` |

## 5. Mechanism and Execution Flow

For a boolean expression such as `ready && done`:

1. Evaluate the left operand.
2. If it is `false`, the result is `false` and the right operand is skipped.
3. If it is `true`, evaluate the right operand. That value is the result of `&&`.

For `||`, a `true` left operand skips the right operand.

For a `char` printed as text, `println` writes the character form. Casting the same `char` to `int` writes the UTF-16 code-unit number.

For a `String`:

1. `length()` counts code units.
2. `charAt(i)` returns the unit at index `i`.
3. `codePointAt(i)` returns the code point that starts at unit `i`, combining a surrogate pair when the pair is valid.
4. `codePointCount` walks the range and counts those code points.

```mermaid
flowchart TD
  text[String text]
  units[UTF-16 code units]
  bmp{Code point fits in one char?}
  one[One code unit]
  pair[High surrogate then low surrogate]
  length["length() counts units"]
  points["codePointCount counts code points"]
  text --> units
  units --> bmp
  bmp -->|yes| one
  bmp -->|no| pair
  one --> length
  pair --> length
  one --> points
  pair --> points
```

Read the diagram from top to bottom. Storage is always a sequence of code units. A BMP character uses one unit. A supplementary character uses a surrogate pair. `length()` always counts units. `codePointCount` counts code points, so a valid pair counts as one.

### 5.1 Internal note (JLS / JVMS, labeled)

The language type `boolean` has only `true` and `false`. JVMS §2.3.4: the JVM gives `boolean` limited support. Boolean expressions in Java source are compiled using JVM `int` values. Compilers encode `true` as `1` and `false` as `0` in that mapping. That bytecode fact does **not** make `boolean ready = 1` legal Java. The language type check happens in `javac`, before bytecode runs.

JVMS also says most operations on `char` are performed with `int` instructions, and a `char` is zero-extended when widened. That matches the source rule that `letter + 1` is an `int`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Boolean** | Logical type with values `true` and `false` |
| **Flag** | A boolean that records a yes/no fact |
| **Short-circuit** | Skipping the right operand of `&&` or `\|\|` when the left operand already decides the result |
| **Code point** | A Unicode number for a character, such as `U+0041` or `U+1F600` |
| **Code unit** | One 16-bit UTF-16 storage piece; a Java `char` |
| **UTF-16** | Unicode encoding that uses 16-bit code units; Java `String` storage |
| **BMP** | Basic Multilingual Plane: code points `U+0000` to `U+FFFF` |
| **Supplementary character** | Code point above `U+FFFF` |
| **Surrogate pair** | Two UTF-16 code units that together encode one supplementary character |
| **High / low surrogate** | First / second half of a surrogate pair |

## 7. Syntax and Language Rules

```java
boolean ready = true;
boolean both = ready && false;
boolean either = ready || false;
boolean flipped = !ready;

char letter = 'A';
char omega = '\u03A9';
int code = (int) letter;
char next = (char) (letter + 1);

String grin = "\uD83D\uDE00";
int units = grin.length();
int point = grin.codePointAt(0);
```

- `boolean` accepts only `true`, `false`, or another boolean expression.
- `&&` and `||` short-circuit. `&` and `|` do not.
- A `char` literal uses single quotes and holds one UTF-16 code unit.
- `char` arithmetic produces `int`. A `char` result needs a cast.
- `String.length()` counts code units, not user-perceived characters.
- Source files with non-ASCII characters should be compiled with `-encoding UTF-8`. The Verified example uses Unicode escapes so the source stays ASCII-safe.

## 8. Step-by-Step Examples

### 8.1 Booleans, `char` codes, and a supplementary character (Verified)

File: `examples/02-fundamentals/05-booleans-chars-unicode/BooleansCharsUnicode.java`

```powershell
cd examples\fundamentals\booleans-chars-unicode
javac -encoding UTF-8 BooleansCharsUnicode.java
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" BooleansCharsUnicode
```

**Verified** output on Oracle JDK 21.0.9:

```text
ready=true
done=false
readyAndDone=false
readyOrDone=true
notReady=false
readyEqTrue=true
letter=A
letterCode=65
omega=Ω
omegaCode=937
nextLetter=B
charMin=0
charMax=65535
isLetterA=true
isDigit9=true
asciiLength=4
omegaLength=1
grinLength=2
grinChar0=55357
grinChar1=56832
grinCodePoint=128512
grinCodePointCount=1
isHighSurrogate=true
isLowSurrogate=true
```

How to read the important lines:

- `readyAndDone=false` because `true && false` is false. `readyOrDone=true` because `true || false` is true.
- `letterCode=65` is the UTF-16 code of `'A'`.
- `omegaCode=937` is `U+03A9`. On this UTF-8 run, `omega=Ω` also printed. A separate run of `java BooleansCharsUnicode` without those encoding flags printed `omega=?` on the same Windows console. Trust the numeric code when a console cannot draw the glyph.
- `nextLetter=B` is `(char) ('A' + 1)`.
- `asciiLength=4` and `omegaLength=1` match the visible letter counts for those BMP strings.
- `grinLength=2` is the storage length. `grinCodePointCount=1` is the supplementary-character count.
- `grinChar0=55357` is high surrogate `U+D83D`. `grinChar1=56832` is low surrogate `U+DE00`.
- `grinCodePoint=128512` is `U+1F600`.

### 8.2 `boolean` is not an `int` (Compile-verified error)

`BrokenBooleanFromInt.java` assigns `1` to a `boolean`.

**Compile-verified** `javac` output on the same JDK:

```text
BrokenBooleanFromInt.java:9: error: incompatible types: int cannot be converted to boolean
        boolean ready = 1;
                        ^
1 error
```

### 8.3 `"A"` is not a `char` (Compile-verified error)

`BrokenCharFromString.java` assigns a `String` literal to a `char`.

**Compile-verified** `javac` output:

```text
BrokenCharFromString.java:9: error: incompatible types: String cannot be converted to char
        char letter = "A";
                      ^
1 error
```

### 8.4 `char` plus `int` does not stay a `char` (Compile-verified error)

`BrokenCharPlusInt.java` writes `char next = letter + 1;`.

**Compile-verified** `javac` output:

```text
BrokenCharPlusInt.java:12: error: incompatible types: possible lossy conversion from int to char
        char next = letter + 1;
                           ^
1 error
```

The addition is legal. The assignment back to `char` needs `(char) (letter + 1)`.

### 8.5 Numeric test instead of a boolean (Illustrative)

```java
int count = 3;
boolean hasItems = count != 0;
```

`count != 0` is the Java form of “nonzero means true.” `boolean hasItems = count;` is illegal.

### 8.6 Combining mark versus one code point (Illustrative)

```java
String composed = "\u00E9";          // é as one code point
String decomposed = "e\u0301";       // e plus combining acute
```

Both can display as `é`. `composed.length()` is `1`. `decomposed.length()` is `2`. This is why “number of characters on screen” is not a Java length. Module 11 returns to normalization.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| `boolean ready = 1;` | Compile error: `int` cannot be converted to `boolean` |
| Using a number as a condition | Control flow requires `boolean` or `Boolean` |
| Writing `ready == true` everywhere | Legal, but redundant when `ready` is already boolean |
| Assuming `&&` always evaluates both sides | `&&` skips the right side when the left side is `false` |
| `char letter = "A";` | `"A"` is a `String` |
| Treating `char` as a signed `short` | `char` is unsigned 0 to 65535 |
| `char next = letter + 1;` | `letter + 1` is an `int` |
| Trusting `length()` as a visible-character count | `length()` counts UTF-16 code units |
| Calling `charAt` on half of a surrogate pair | Each half is only a code unit |
| Using `Character.isLetter` on one surrogate `char` | `char` overloads do not see the supplementary letter |

## 10. Edge Cases and Limitations

- **Console glyphs can lie.** A code unit can be stored correctly and still print as `?` if the console encoding cannot represent it. Print `(int)` codes when the number matters.
- **Unpaired surrogates are legal `char` values** and can appear in a `String`. They are not well-formed Unicode text. `codePointAt` returns the surrogate value itself when the pair is incomplete.
- **Indexes are code-unit indexes.** `codePointAt(1)` on the grinning-face string starts at the low surrogate, not at a second character.
- **`char` arithmetic wraps only after you cast back.** `(char) (Character.MAX_VALUE + 1)` becomes `'\u0000'` because the `int` sum is narrowed to 16 bits. Chapter 07 covers narrowing.
- **`Character` `char` methods ignore supplementary characters.** Use `int` code-point overloads when the input may be supplementary.
- **This chapter does not teach charsets.** UTF-8 bytes on disk are not the same thing as UTF-16 `char` values in a `String`. Module 11 teaches that mapping.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Strict `boolean` | Conditions stay yes/no; no accidental `if (count)` | Extra comparisons such as `count != 0` |
| Short-circuit `&&` / `\|\|` | Skip work and avoid some failures | Side effects on the right may not run |
| UTF-16 `char` | Fixed 16-bit units; simple indexing | Supplementary characters occupy two indexes |
| `length()` as unit count | Fast, matches storage | Not a user-perceived character count |
| `codePointAt` / `codePointCount` | See whole Unicode code points | Still not a full grapheme-cluster count |
| `Character` helpers | Named classification | `char` overloads miss supplementary letters |

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | C | Python 3 | Java |
|-------|---|----------|------|
| Boolean values | `_Bool` / `bool`; integers often used as conditions | `True` / `False`; many values are truthy | `boolean` only `true` / `false` |
| Condition from a number | `if (count)` is ordinary | `if count:` is ordinary | `if (count)` is illegal |
| Character type | `char` is a small integer, encoding-dependent | no `char`; `str` is Unicode text | `char` is one UTF-16 code unit |
| Text length | byte-oriented in classic C strings | `len` counts Unicode code points | `String.length()` counts UTF-16 code units |

Java’s strict boolean rule is a language-design choice. It removes a large class of “forgot to compare” bugs. Java’s `char` rule is historical: the language adopted 16-bit Unicode storage before supplementary characters were common. The storage width stayed 16 bits, so those later characters use surrogate pairs.

## 13. Real-World Use Cases

- A feature flag is a `boolean`: `paymentsEnabled`.
- A parser asks `Character.isDigit(ch)` before reading a number.
- A password rule can require `length` in code units and still need a separate code-point or grapheme check for emoji.
- UI text that truncates by `length()` can split an emoji into two replacement glyphs. Truncate by code points when the text may contain supplementary characters.
- Source files and consoles need a known encoding. `-encoding UTF-8` is the compile-side start. Module 11 covers the rest.

## 14. Revision and Mastery

Track B:

1. Why is `boolean ready = 1;` illegal when the JVM later encodes `true` as `1`?
2. When does `a && b` skip `b`?
3. Why is `char` an integral type and still not a number type you should add to a counter without a plan?
4. Why can `length()` be `2` for one emoji?
5. Why is `Character.isLetter(grin.charAt(0))` the wrong test for “is this emoji a letter?”
6. Why is `(int) 'A'` useful even when `println('A')` already shows `A`?

## 15. Exercises

### Beginner

1. What are the only two values of type `boolean`?
2. Compile and run `BooleansCharsUnicode`. What do `readyAndDone` and `readyOrDone` print?
3. Why does `char letter = "A";` fail to compile?

### Intermediate

4. What does `grinLength=2` count? What does `grinCodePointCount=1` count?
5. Why does `char next = letter + 1;` fail, while `(char) (letter + 1)` works?
6. A Windows console printed `omega=?` and `omegaCode=937`. Which line tells you the character was stored correctly?

### Advanced

7. For `"\uD83D\uDE00"`, what does `codePointAt(1)` return, and why?
8. Why is `count != 0` the Java replacement for treating a number as a boolean?

## 16. Solutions and Discussion

1. `true` and `false`.
2. `readyAndDone=false` and `readyOrDone=true`. `true && false` is false. `true || false` is true.
3. `"A"` is a `String`. A `char` literal uses `'A'`.
4. `grinLength=2` counts UTF-16 code units. `grinCodePointCount=1` counts the supplementary code point those two units encode.
5. `letter + 1` promotes to `int`. An `int` is not automatically stored in a `char`. The cast narrows the value back to a code unit.
6. `omegaCode=937`. The glyph failed because of console encoding. The stored code unit is still omega.
7. It returns the low-surrogate value `56832` (`U+DE00`). Index `1` is the second code unit, not the start of a new character. `codePointAt` combines a pair only when the unit at the given index is a high surrogate followed by a low surrogate.
8. Java conditions must be boolean. `count != 0` produces a boolean. The number itself is not a boolean.

## 17. Interview Questions

1. **Is `boolean` a numeric type in Java?**  
   No. It has values `true` and `false`. There is no conversion from `int`.

2. **What does `&&` do if the left operand is `false`?**  
   The result is `false`, and the right operand is not evaluated.

3. **What is a Java `char`?**  
   One UTF-16 code unit, an unsigned 16-bit value.

4. **Why can `String.length()` disagree with the number of emoji on screen?**  
   `length()` counts code units. A supplementary character uses two code units.

## 18. Chapter Summary

- `boolean` is `true` or `false`. Java does not treat numbers as booleans.
- `&&` and `||` short-circuit. `!` flips a boolean. `==` compares boolean values.
- `char` is one UTF-16 code unit from 0 to 65535. Cast to `int` to see the code.
- Unicode code points at or below `U+FFFF` usually occupy one `char`. Supplementary characters occupy a surrogate pair.
- `String.length()` counts code units. `codePointCount` counts code points. Neither is always “what the user sees.”
- The Verified program shows boolean operators, `char` codes, and the emoji length split. The broken programs show the three compile errors.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Strings as a working text type | [Chapter 06](06-strings-introduction.md) |
| Casts and promotions in depth | [Chapter 07](07-type-conversion-and-casting.md) |
| Operators, `&` versus `&&`, precedence | [Chapter 08](08-operators-and-expressions.md) |
| `if`, loops, conditions in statements | Module 03 |
| `Boolean` and `Character` wrappers | [Chapter 13](13-wrapper-types-and-boxing.md) |
| Charsets, encoding, grapheme-level text | Module 11 |

Next chapter: [06-strings-introduction.md](06-strings-introduction.md).

## 20. References and Further Reading

- [JLS Java SE 21, §4.2.1 Integral Types and Values](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.1)
- [JLS §4.2.5 The `boolean` Type and boolean Values](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.5)
- [JLS §15.23 Conditional-And Operator `&&`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.23)
- [JLS §15.24 Conditional-Or Operator `||`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.24)
- [JVMS §2.3.4 The `boolean` Type](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.3.4)
- [JDK 21 `Character`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Character.html)
- [JDK 21 `String.length`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#length())
- [JDK 21 `String.codePointAt`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#codePointAt(int))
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

- Performance → `length()` versus code-point walks named only as an indexing cost; no benchmarks.
- Security → encoding confusion is named as a console/storage issue; hostile Unicode attacks wait for Module 11 / security modules.
- Full Unicode normalization and charsets → Module 11.
- Control-flow statements → Module 03; this chapter teaches the boolean values those statements require.
