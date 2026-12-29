# Strings Introduction

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 06 — Strings Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/06-strings-introduction/StringsIntroduction.java` compiled and ran, `NullStringCall.java` produced the recorded runtime exception, and `BrokenRawNewlineInString.java` produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Treat `String` as a **reference type** whose objects hold text, and distinguish a `String` variable from the characters it refers to.
- Write string literals and a simple text block, and explain why a raw line break cannot sit inside `"..."`.
- Explain **immutability**: a `String` object’s character sequence does not change; methods that look like edits return a new `String`.
- Use `+` to concatenate text, including conversion of numbers, and predict left-associative traps such as `"n=" + 1 + 2`.
- Compare string **content** with `equals`, and explain why `==` asks whether two references point to the same object.
- Call everyday methods: `length`, `isEmpty`, `charAt`, `substring`, `indexOf`, `contains`, `startsWith`, `strip`, `toLowerCase`, and `equalsIgnoreCase`.
- Distinguish `null` from `""`, and recognize the `NullPointerException` that follows a method call on `null`.

## 2. Prerequisites

- [02-primitive-types.md](02-primitive-types.md) — `String` is a reference type; `"42"` is text, not an `int`
- [03-literals-and-variables.md](03-literals-and-variables.md) — string literals, text-block spelling, `null`
- [05-booleans-chars-and-unicode.md](05-booleans-chars-and-unicode.md) — `char`, UTF-16 code units, `length()` counts units

Refreshers used here:

- A **type** decides which values and operations are legal.
- `=` stores a value. For a `String` variable, that value is a **reference** to a `String` object, or `null`.
- `==` compares primitive values. Chapter 05 used it on booleans. This chapter explains `==` on references.
- A **method call** is written `receiver.method(arguments)`. Chapter 05 used `text.length()`.
- `new BigDecimal("0.1")` in Chapter 04 constructed an object. `new String("Java")` constructs a `String` object.
- Chapter 05 taught that `length()` counts UTF-16 code units. This chapter keeps that storage fact and uses `String` as working text.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- `equals` compares the character sequences of two strings.
- `substring`, `indexOf`, `contains`, `startsWith`, `strip`, and `toLowerCase` are `String` methods.
- `NullPointerException` is the runtime failure from using `null` as if it referred to an object. Module 14 teaches exceptions. This chapter uses the name so the recorded stack trace is readable.

String pool internals, `StringBuilder`, regular expressions, and charsets are later topics.

## 3. Why This Concept Exists

Programs spend a large share of their time on names, messages, paths, and protocol text. Java’s type for that text is `String`.

Three failures show up immediately:

1. `==` reports that two strings with the same letters are different, because it compared object identity.
2. `"n=" + 1 + 2` becomes `"n=12"`, not `"n=3"`.
3. A method call on a `null` string crashes, while `""` is a real empty string.

`String` is not “just text.” It is an immutable object with reference identity, concatenation rules, and a method API. If those stay vague, content checks fail and number-to-text expressions print the wrong digits.

## 4. Conceptual Explanation

### 4.1 `String` is an object that holds text

JLS §4.3.3: instances of class `String` represent sequences of Unicode code points. A `String` object has a constant, unchanging value. String literals and text blocks are references to `String` objects. The public `length()` and index methods still count UTF-16 code units, as Chapter 05 taught. For `"Java"` those two counts match. For a supplementary character they do not.

Chapter 02 already said `String` is a class type, so it is a **reference type**. The variable does not hold the letters inline the way an `int` holds 42. It holds a reference to an object that holds the letters.

```java
String language = "Java";
```

`"Java"` is a string literal. `language` refers to that `String` object.

Useful mental model: `language` is a label tied to a sealed text object. You can retie the label to a different object. You cannot open the object and change its letters.

`String` is not a primitive. You cannot assign `"42"` to an `int`. Chapter 02 recorded that compile error.

### 4.2 Literals, escapes, and text blocks

Chapter 03 taught the spellings:

- A **string literal** uses double quotes: `"Java"`.
- Escapes such as `\n`, `\t`, `\\`, and `\"` write special characters.
- A raw line break cannot appear inside `"..."`.
- A **text block** starts with `"""` and a line terminator, then content, then closing `"""`. Real line breaks are allowed.

```java
String line = "Java\n21";
String block = """
        line-one
        line-two
        """;
```

Unicode escapes are translated before the literal is parsed. Chapter 01 and Chapter 03 warned that `"\u000a"` becomes a real line break and can break a string literal. Write `"\n"` when you want a newline character in text.

The Verified program uses a text block and asks `startsWith` (does the text begin with a prefix?) and `contains` (does the text include a substring?) rather than printing the raw lines, so the recorded output stays one fact per line. Section 4.7 lists those methods with the other everyday calls.

### 4.3 Immutability

**Immutability** means that after a `String` is created, its character sequence cannot change.

Methods that look like edits return a **new** `String`:

```java
String language = "Java";
String exclaimed = language.concat("!");
```

`language` still refers to `"Java"`. `exclaimed` refers to `"Java!"`. The Verified program prints both facts.

`toLowerCase`, `strip`, `substring`, and `concat` follow the same rule. If you want the new text, keep the returned reference:

```java
language = language.concat("!");
```

That assignment reties `language`. It does not edit the old object.

Why immutability exists here: shared text can be reused safely, and a method that receives a `String` cannot secretly rewrite the caller’s characters. The cost is that repeated concatenation can create many temporary strings. `StringBuilder` is the mutable builder; Module 11 teaches it.

### 4.4 Concatenation with `+`

JLS §15.18.1: if at least one operand of `+` is a `String`, the other operand is converted to a string, and the result is a new `String` unless the expression is a constant expression.

```java
String message = "Java " + 21; // "Java 21"
```

`+` is **left-associative**. `a + b + c` means `(a + b) + c`.

That rule creates a classic trap:

| Expression | Evaluation | Result |
|------------|------------|--------|
| `"n=" + 1 + 2` | `("n=" + 1)` then `+ 2` | `"n=12"` |
| `1 + 2 + "n"` | `(1 + 2)` then `+ "n"` | `"3n"` |

The first expression becomes string concatenation as soon as the left side is a `String`. The second expression adds the numbers first, because both operands of `1 + 2` are integers.

Parentheses make the intent visible: `"n=" + (1 + 2)` is `"n=3"`.

`concat` also joins two strings. `+` is the ordinary spelling, and it accepts non-string operands.

### 4.5 `==` versus `equals`

For reference types, JLS §15.21.3: `==` is `true` when both operands are `null` or both refer to the **same object**. `equals` on a `String` compares character sequences.

JLS §15.21.3 also says: `==` may be used on `String` references, but it tests identity. Distinct `String` objects with the same characters make `==` false. Use `s.equals(t)` for content.

| Test | Question | `"Java"` and `new String("Java")` |
|------|----------|-------------------------------------|
| `==` | Same object? | `false` |
| `equals` | Same characters? | `true` |

Always use `equals` when the question is “does this text match?” Use `==` when the question is “is this the same object?” or “is this reference `null`?”

`equals` returns `false` if the argument is `null` or is not a `String`. `"Java".equals(null)` is `false`. `null.equals("Java")` throws, because there is no object to call.

Prefer `"Java".equals(input)` when `input` might be `null`. The literal is never `null`.

`equalsIgnoreCase` compares content without regard to case. The Verified program prints `equalsIgnoreCase=true` for `"Java"` and `"JAVA"`. Locale-sensitive case rules are later.

### 4.6 Interned literals, taught only as far as `==` needs

JLS §3.10.5: a string literal always refers to the same instance of class `String`. String literals, and more generally strings that are the values of constant expressions, are **interned** so as to share unique instances.

That is why the Verified program prints `literalIdentity=true` for two `"Java"` literals. Both names refer to one interned object, so `==` happens to be true.

`new String("Java")` asks for a distinct object with the same characters. The API documentation says this constructor copies the argument and is unnecessary unless an explicit copy is needed. The Verified program prints `constructedIdentity=false` and `constructedEquals=true`.

Do **not** treat `==` as a content test just because literals often share identity. Content that arrives at runtime, from concatenation of non-constants, from files, or from `new String`, may be a different object.

The string **pool** is the intern table behind this sharing. Module 11 teaches pool mechanics, `intern()`, and when identity sharing matters. This chapter needs the usable rule: literals may share identity; content still belongs to `equals`.

### 4.7 Everyday `String` methods

Indexes start at `0`. `length()` counts UTF-16 code units, as Chapter 05 taught.

| Method | Meaning | `"Java"` example |
|--------|---------|------------------|
| `length()` | code-unit count | `4` |
| `isEmpty()` | `true` when `length()` is `0` | `"".isEmpty()` is `true` |
| `charAt(0)` | code unit at that index | `'J'` |
| `substring(1, 3)` | units from index 1 inclusive to 3 exclusive | `"av"` |
| `indexOf("va")` | first index of that text, or `-1` | `2` |
| `contains("av")` | `true` if the text occurs | `true` |
| `startsWith("Ja")` | `true` if the text begins with that prefix | `true` |
| `strip()` | new string without leading/trailing Unicode whitespace | `"  Java  ".strip()` is `"Java"` |
| `toLowerCase()` | new string with lower-case mapping | `"java"` |

`substring(begin, end)` includes `begin` and excludes `end`. `"Java".substring(1, 3)` is `"av"`, not `"ava"`.

`indexOf` returns `-1` when the text is absent. `-1` is a sentinel, not a valid index.

`strip()` uses Unicode whitespace. Older `trim()` removes only characters with codes `U+0020` and below. Prefer `strip()` for ordinary cleanup of spaces.

An invalid index, such as `charAt(4)` on `"Java"`, throws at run time. This chapter’s Verified program stays inside valid indexes.

### 4.8 `null` is not an empty string

`null` means the reference points to no object. `""` is a real `String` whose length is `0`.

| Value | Object? | `length()` |
|-------|---------|------------|
| `null` | no | throws `NullPointerException` |
| `""` | yes | `0` |

A `String` **field** with no initializer starts as `null`, not `""`. Chapter 03 taught that default. A local must be assigned before it is read.

`missing == null` is the identity test for “no object.” After that test, it is safe to call methods on a non-null reference. Module 03 writes that test with `if`. This chapter records the crash that happens when the test is skipped.

### 4.9 False friends

| Idea | Habit from some other languages | Java |
|------|----------------------------------|------|
| Text equality | `==` or `=` compares letters | `==` compares identity; `equals` compares content |
| Mutable strings | change a character in place | `String` is immutable |
| `+` of numbers and text | language-specific | left-associative; first `String` operand switches later `+` to concatenation |
| Empty versus missing | sometimes the same | `""` is empty text; `null` is no object |
| Length | visible characters or code points | `length()` counts UTF-16 code units |

## 5. Mechanism and Execution Flow

For `String language = "Java";`:

1. The compiler treats `"Java"` as a string literal.
2. At run time, that literal refers to an interned `String` object.
3. The variable `language` stores a reference to that object.

For `language.concat("!")`:

1. The call reads the characters of `language`.
2. A new `String` is created with those characters plus `!`.
3. The original object is unchanged.
4. The caller must keep the returned reference if the new text matters.

For `"n=" + 1 + 2`:

1. `"n=" + 1` concatenates and produces `"n=1"`.
2. `"n=1" + 2` concatenates and produces `"n=12"`.

For `language.equals(constructed)`:

1. The call checks that `constructed` is a non-null `String`.
2. It compares the character sequences.
3. Matching sequences yield `true`, even if the objects are distinct.

For `missing.length()` when `missing` is `null`:

1. The runtime tries to invoke `length` on the reference.
2. There is no object.
3. The JVM throws `NullPointerException`.

```mermaid
flowchart TD
  var[String variable]
  ref{Reference value}
  none[null: no object]
  obj[String object with constant characters]
  id["== asks: same object?"]
  content["equals asks: same characters?"]
  var --> ref
  ref -->|null| none
  ref -->|object| obj
  obj --> id
  obj --> content
```

Read the diagram from top to bottom. A `String` variable holds a reference. That reference may be `null`. If it refers to an object, `==` inspects identity and `equals` inspects characters. The object’s characters stay constant.

### 5.1 Internal note (API / compiler, labeled)

The `String` class documentation says concatenation implementation is left to the compiler, as long as the result matches the JLS. A given `javac` may use `StringBuilder` or `StringConcatFactory`. That is an implementation choice. The language result of `"n=" + 1 + 2` is still `"n=12"`.

Compact strings and other HotSpot storage details are not language rules. This chapter’s claims stay at JLS and `String` API level.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **String** | Immutable object holding text; `length()` and indexes count UTF-16 code units |
| **String literal** | Text in double quotes, such as `"Java"` |
| **Text block** | Multiline string literal delimited by `"""` |
| **Reference** | Value that points to an object, or `null` |
| **Immutability** | Character sequence cannot change after construction |
| **Concatenation** | Joining text, commonly with `+` |
| **Identity** | Whether two references point to the same object |
| **Content equality** | Whether two strings have the same characters |
| **Interning** | Sharing one `String` instance for equal constant text |
| **Empty string** | `""`, a real object with length 0 |
| **Null** | Absence of an object reference |

## 7. Syntax and Language Rules

```java
String language = "Java";
String copy = new String("Java");
String joined = language + " " + 21;
boolean sameContent = language.equals(copy);
boolean languageIsNull = language == null;
String slice = language.substring(1, 3);
String cleaned = "  Java  ".strip();
```

- `String` is a reference type. A variable holds a reference, not inline characters.
- String literals and text-block constants are interned.
- `String` objects are immutable. Editing methods return new strings.
- `+` concatenates when at least one operand is a `String`, and groups left to right.
- Use `equals` for content. Use `==` for identity or a `null` test.
- `null` is not `""`. A method call on `null` throws `NullPointerException`.
- Indexes start at `0`. `substring` excludes the end index. `indexOf` returns `-1` when absent.

## 8. Step-by-Step Examples

### 8.1 Text, concatenation, methods, and equality (Verified)

File: `examples/02-fundamentals/06-strings-introduction/StringsIntroduction.java`

```powershell
cd examples\fundamentals\strings-introduction
javac StringsIntroduction.java
java StringsIntroduction
```

**Verified** output on Oracle JDK 21.0.9:

```text
language=Java
length=4
isEmptyLiteral=true
charAt0=J
afterConcatOriginal=Java
concatResult=Java!
plusLiteral=Java 21
plusRightNumbers=n=12
plusLeftNumbers=3n
substring13=av
indexOfVa=2
indexOfZ=-1
containsav=true
startsWithJa=true
stripped=Java
paddedUnchanged=true
lower=java
equalsIgnoreCase=true
literalIdentity=true
literalEquals=true
constructedIdentity=false
constructedEquals=true
blockStarts=true
blockContainsTwo=true
missingIsNull=true
emptyLength=0
```

How to read the important lines:

- `afterConcatOriginal=Java` shows immutability. `concatResult=Java!` is the new string.
- `plusRightNumbers=n=12` is left-associative concatenation. `plusLeftNumbers=3n` added the integers first.
- `substring13=av` uses a half-open index range.
- `indexOfZ=-1` means `"z"` is absent.
- `paddedUnchanged=true` shows that `strip()` did not edit `padded`.
- `literalIdentity=true` is interned-literal identity. `constructedIdentity=false` shows that `new String("Java")` is a different object.
- `constructedEquals=true` is the content test that still succeeds.
- `missingIsNull=true` and `emptyLength=0` separate `null` from `""`.

### 8.2 Method call on `null` (Verified runtime failure)

`NullStringCall.java` calls `missing.length()` when `missing` is `null`.

**Verified** runtime output on the same JDK, compiled with default `javac`:

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null
	at NullStringCall.main(NullStringCall.java:15)
```

The program compiled. The failure happened while `java` ran it. Default `javac` debug information does not keep the local name `missing`, so this run reported `<local1>`. A compile with extra debug names can print `missing` instead. The exception type and the failed call are the facts that matter.

### 8.3 Raw line break in a string literal (Compile-verified error)

`BrokenRawNewlineInString.java` puts a real line break inside `"..."`.

**Compile-verified** `javac` output:

```text
BrokenRawNewlineInString.java:9: error: unclosed string literal
        String broken = "line-one
                        ^
BrokenRawNewlineInString.java:10: error: unclosed string literal
line-two";
        ^
BrokenRawNewlineInString.java:10: error: not a statement
line-two";
    ^
3 errors
```

The first line’s quote never closed, so the next line is no longer inside the string. Use `"line-one\nline-two"` or a text block.

### 8.4 Parentheses around numeric addition (Illustrative)

```java
String three = "n=" + (1 + 2); // "n=3"
```

The parentheses force integer addition before concatenation.

### 8.5 `equals` from the literal side (Illustrative)

```java
boolean match = "Java".equals(input);
```

If `input` is `null`, this returns `false`. `input.equals("Java")` would throw.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| `language == copy` for content | `==` compares identity |
| `language.concat("!")` and ignoring the result | The original string is unchanged |
| `"n=" + 1 + 2` expecting `"n=3"` | Result is `"n=12"` |
| Treating `null` as `""` | `null.length()` throws |
| Calling `input.equals("Java")` when `input` may be `null` | Throws if `input` is `null` |
| `substring(1, 3)` expecting three characters | End index is exclusive |
| Using `indexOf` result `-1` as an index | `-1` means absent |
| Raw line break in `"..."` | Compile error |
| Assuming every equal string is `==` | Only interned constants are guaranteed to share identity |

## 10. Edge Cases and Limitations

- **`length()` is still a code-unit count.** Chapter 05’s emoji example still applies. This chapter’s `"Java"` length happens to match the visible letters.
- **`equals` is case-sensitive.** `"Java".equals("JAVA")` is `false`. Use `equalsIgnoreCase` only when case should not matter.
- **`strip()` does not change the original.** Keep the returned string.
- **`charAt` and `substring` throw on illegal indexes.** Check `length()` before indexing untrusted positions.
- **`indexOf` on a `null` argument throws.** Search text must be a real string.
- **Constant concatenation can still be interned.** `"Ja" + "va"` is a constant expression and refers to the interned `"Java"`. Runtime concatenation is not that guarantee.
- **This chapter does not teach encoding.** A `String` is already decoded text. Bytes and charsets are Module 11.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Immutable `String` | Safe sharing; callers cannot rewrite your text | Repeated `+` in a loop creates temporaries |
| `equals` for content | Correct text comparison | Easy to write `==` by habit |
| Interned literals | Saves memory for repeated constants | Makes `==` look correct in toy examples |
| `+` concatenation | Readable for a few pieces | Left-associativity surprises; loops want `StringBuilder` |
| `null` as missing text | Matches other reference types | Every unchecked call can throw |
| `""` as empty text | Safe to call methods | Must still distinguish missing from empty |

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | C | Python 3 | Java |
|-------|---|----------|------|
| Text type | `char` arrays, often NUL-terminated | `str`, immutable Unicode text | `String`, immutable object |
| Content equality | `strcmp` | `==` compares `str` content | `equals` compares content; `==` compares identity |
| Missing text | null pointer | `None` | `null` |
| Concatenation | library functions | `+` | `+` or `concat` |

Java’s `==` on strings matches Java’s reference model, not Python’s `str` equality. The extra method call is the correct content test.

## 13. Real-World Use Cases

- A login name check uses `equals`, not `==`.
- A config value read from a file should be `strip()`ed before comparison.
- A log line such as `"count=" + count` relies on `+` converting the number.
- A search reports “not found” when `indexOf` returns `-1`.
- User input may be `null` or blank. Test `null` first, then `isEmpty()` or `isBlank()`. `isBlank()` is `true` when the string is empty or only whitespace.

## 14. Revision and Mastery

Track B:

1. Why does `language.concat("!")` leave `language` unchanged?
2. Why is `"n=" + 1 + 2` equal to `"n=12"`?
3. Why can two `"Java"` literals be `==` while `new String("Java")` is not `==` to them?
4. Why is `equals` the content test even when a toy `==` check happens to pass?
5. Why is `null` different from `""`?
6. Why does `"Java".substring(1, 3)` return `"av"`?

## 15. Exercises

### Beginner

1. Is `String` a primitive type?
2. Compile and run `StringsIntroduction`. What do `concatResult` and `afterConcatOriginal` print?
3. What does `"n=" + 1 + 2` produce?

### Intermediate

4. Why is `constructedIdentity=false` while `constructedEquals=true`?
5. What does `"Java".indexOf("z")` return, and what must you not do with that value?
6. Run `NullStringCall`. Which exception is thrown, and why?

### Advanced

7. Why is `"Java".equals(input)` safer than `input.equals("Java")` when `input` may be `null`?
8. A loop builds a long report with `report = report + line`. Why can that be costly, and which later type is the usual fix?

## 16. Solutions and Discussion

1. No. `String` is a class type, so it is a reference type.
2. `concatResult=Java!` and `afterConcatOriginal=Java`. `concat` returns a new string.
3. `"n=12"`. `+` groups left to right, and after `"n=" + 1` the left side is already a string.
4. `new String("Java")` creates a distinct object, so `==` is false. The characters still match, so `equals` is true.
5. `-1`. Do not use `-1` as a `charAt` or `substring` index.
6. `NullPointerException`. `missing` refers to no object, so `length()` cannot run.
7. The literal is never `null`, and `equals` returns `false` for a `null` argument. Calling a method on a `null` `input` throws.
8. Each `+` can create a new string and copy the previous text. `StringBuilder` appends in a mutable buffer. Module 11 teaches that type.

## 17. Interview Questions

1. **Are Java strings mutable?**  
   No. A `String` object’s character sequence is constant. Methods such as `concat` return a new string.

2. **What is the difference between `==` and `equals` for strings?**  
   `==` tests whether two references point to the same object. `equals` tests whether the character sequences match.

3. **What is `"n=" + 1 + 2`?**  
   `"n=12"`, because `+` is left-associative.

4. **What happens if you call a method on a `null` string?**  
   The JVM throws `NullPointerException`.

## 18. Chapter Summary

- `String` is an immutable reference type for text. Literals and text blocks refer to `String` objects.
- `+` concatenates and converts other operands to text. Grouping is left to right.
- `equals` compares content. `==` compares identity. Interned literals can make `==` true without making `==` a safe content test.
- Everyday methods inspect or return new strings. They do not edit the original.
- `null` is no object. `""` is empty text. A method call on `null` throws.
- The Verified program shows concatenation, methods, interned identity, and `new String`. The null-call program shows the runtime exception. The broken file shows the raw-newline compile error.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Casts and conversions | [Chapter 07](07-type-conversion-and-casting.md) |
| Operators and precedence in depth | [Chapter 08](08-operators-and-expressions.md) |
| `if` tests for `null` and empty text | Module 03 |
| String pool, `intern`, builders, encoding | Module 11 |
| Exceptions in depth | Module 14 |
| Console input of strings | [Chapter 12](12-console-input-and-output.md) |

Next chapter: [07-type-conversion-and-casting.md](07-type-conversion-and-casting.md).

## 20. References and Further Reading

- [JLS Java SE 21, §3.10.5 String Literals](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.10.5)
- [JLS §4.3.3 The Class `String`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.3.3)
- [JLS §15.18.1 String Concatenation Operator `+`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.18.1)
- [JLS §15.21.3 Reference Equality Operators `==` and `!=`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21.3)
- [JDK 21 `String`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
- [JDK 21 `String.equals`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#equals(java.lang.Object))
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

- Performance → concatenation cost is named; no benchmarks. `StringBuilder` is Module 11.
- Security → untrusted indexes and `null` input are named as correctness checks; injection waits for later modules.
- Full pool / intern API → Module 11; this chapter teaches only what `==` versus `equals` requires.
- Regular expressions and formatting → later string / I/O chapters.
- `isBlank` → named in use cases; `isEmpty` is the Verified method.
