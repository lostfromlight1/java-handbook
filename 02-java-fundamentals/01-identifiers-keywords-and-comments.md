# Identifiers, Keywords, and Comments

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 01 — Identifiers, Keywords, and Comments  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Conceptual  
> **Depth target:** Levels 1–2  
> **Verification note:** `examples/02-fundamentals/01-identifiers-keywords-comments/IdentifiersKeywordsComments.java` and `UnicodeEscapeInComment.java` compiled and ran, and the three broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define an **identifier**, a **keyword**, and a **comment**, and say what each is for.
- Form a legal Java name and reject names the compiler cannot accept.
- Distinguish **reserved keywords**, **contextual keywords**, and the literals `true`, `false`, and `null`.
- Write `//`, `/* ... */`, and documentation-comment forms, and say what the compiler does with each.
- Separate **rules the compiler enforces** from **naming conventions** people follow.
- Explain why Unicode escapes are processed before comments, and why that can make a `//` comment end early.
- Read a small `javac` error that comes from an illegal name.

## 2. Prerequisites

- [Module 01 Chapter 07 — First Program and main](../01-java-getting-started/07-first-program-and-main.md) — class, `main`, `System.out.println`, and `//` comments at first-program level
- [Module 01 Chapter 09 — Compiler Errors and Reading Programs](../01-java-getting-started/09-compiler-errors-and-reading-programs.md) — how to read a `javac` message

This chapter uses a few words from later Module 02 chapters. They are refreshed here:

- `int` is Java’s ordinary whole-number type. Chapter 02 teaches the eight primitive types.
- `String` is Java’s text type. Chapter 06 teaches strings.
- `==` between two `int` values asks whether the numbers are equal.
- A **character literal** is one character in single quotes, such as `'A'` or `'1'`. Chapter 05 teaches `char` in depth. This chapter uses character literals only to ask whether one character may appear in a name.
- `Character.isJavaIdentifierStart(c)` asks whether character `c` may **start** a Java name. `Character.isJavaIdentifierPart(c)` asks whether `c` may appear **later** in a name. Both return `true` or `false`.
- `'\u0391'` is a character literal written with a Unicode escape. `\u` plus four hexadecimal digits names one UTF-16 code unit. Hexadecimal uses `0`–`9` and `A`–`F`. Section 4.9 explains escapes further.

You do not need methods beyond `main`, or control flow, for the Verified program.

## 3. Why This Concept Exists

A Java source file is text. Before the compiler can understand classes, types, or `main`, it must split that text into pieces:

- **names** you invent
- **reserved words** the language owns
- **punctuation and values**
- **comments** meant for people

If those pieces are wrong, later rules never get a fair chance. A missing space can glue two keywords into one name. A keyword used as a variable makes the parser lose its place. A comment that is not actually a comment can run code you thought was disabled.

This chapter teaches the vocabulary rules. Types, variables, and operators come next.

## 4. Conceptual Explanation

### 4.1 Source is a sequence of tokens

The Java Language Specification (JLS) describes a first pass called **lexical** analysis: the compiler turns characters into **tokens**. A token is one meaningful piece, such as the keyword `class`, the identifier `lessonCount`, the literal `21`, or the separator `{`.

White space and comments separate tokens. They are not tokens themselves. After that split, the parser uses the tokens to check grammar.

You do not need to implement a lexer. You do need the practical result:

```java
public static void main(String[] args)
```

is several tokens. If you write `publicstatic`, that is **one** identifier, not two keywords. A JDK 21.0.9 probe of `publicstatic void unused()` produced `javac` errors, including `not a statement`.

### 4.2 Identifiers are names

An **identifier** is a name you give to something in the program: a class, a method, a variable, a package, and later other declarations.

JLS Java SE 21 §3.8: an identifier is a sequence of Java letters and Java digits, and the **first** character must be a Java letter.

A **Java letter** is not only `A`–`Z` and `a`–`z`. It also includes:

- the underscore `_`
- the dollar sign `$`
- many Unicode letters, such as Greek or Cyrillic letters

A **Java digit** includes `0`–`9`, and also some Unicode digits. Digits may appear after the first character. They may not start the name.

Legal examples:

```java
lessonCount
LessonCount
maxItems
__ok
αρετη
```

Illegal examples:

```java
1count      // starts with a digit
first-name  // hyphen is not a Java letter or digit; it is the minus operator
class       // reserved keyword
true        // boolean literal, not a legal name
_           // a lone underscore is a keyword
```

Java names are **case-sensitive**. `lessonCount` and `LessonCount` are two different identifiers. The Verified program stores `1` in one and `2` in the other.

Identifiers have unlimited length in the language. Very long names are still a readability problem, not a compiler problem.

### 4.3 What the compiler cares about versus what people agree

The compiler cares that a name is a legal identifier and is not a reserved word or `true` / `false` / `null`.

The compiler does **not** require:

- `camelCase` for variables
- `PascalCase` for classes
- `UPPER_SNAKE` for constants

Those are **conventions**. Shared Java code almost always follows them, because readers expect them. A variable named `MAX_VALUE_DEMO` can still compile. Module 42 later discusses clean-code judgment. This chapter only needs the split:

| Kind of rule | Who enforces it | Example |
|--------------|-----------------|---------|
| Identifier grammar | `javac` | `1count` is illegal |
| Reserved keywords | `javac` | `int class = 1;` is illegal |
| File name matches a public class | `javac` in the usual one-class file workflow | Taught in Module 01 |
| `camelCase` / `PascalCase` | People, reviews, style guides | `lessonCount` is conventional; `lessoncount` still compiles |

The JLS also says `$` should appear only in mechanically generated source, or rarely when you must call a pre-existing name. `$` is legal. This handbook does not use it in ordinary examples.

### 4.4 Keywords are reserved spellings

A **keyword** is a character sequence the language reserves. You cannot use a reserved keyword as an identifier.

JLS Java SE 21 §3.9 lists **51 reserved keywords**, including familiar words such as `class`, `public`, `static`, `void`, `int`, `if`, and `return`. It also reserves two unused words, `const` and `goto`, so a compiler can give a clearer error if C-family habits leak in. `strictfp` is still reserved and is obsolete for new code.

The full reserved list:

```text
abstract   continue   for          new         switch
assert     default    if           package     synchronized
boolean    do         goto         private     this
break      double     implements   protected   throw
byte       else       import       public      throws
case       enum       instanceof   return      transient
catch      extends    int          short       try
char       final      interface    static      void
class      finally    long         strictfp    volatile
const      float      native       super       while
_ (underscore)
```

You do not need to memorize all 51 today. You do need the habit: if the word has a special job in the language, try a different name.

A lone `_` has been a keyword since Java 9. Names such as `__ok` or `max_items` remain legal, because they are longer than one character. Java 21 also has **unnamed variables** as a **preview** feature. Preview means the feature is not on unless you pass `--enable-preview`. This handbook’s default is ordinary Java 21 without preview. Writing `int _ = 1;` therefore fails to compile.

### 4.5 Contextual keywords are keywords only in some places

Java 21 also has **17 contextual keywords**. They look like ordinary words in many places, and like keywords only in specific grammar positions.

```text
exports      opens      requires     uses   yield
module       permits    sealed       var
non-sealed   provides   to           when
open         record     transitive   with
```

Examples you can understand now:

- `var` is a contextual keyword for local-variable type inference ([Chapter 09](09-var-and-type-inference.md)). A class may **not** be named `var`. A local variable **may** be named `var`, which the probe `int var = 1;` confirmed on JDK 21.0.9. Do not name locals `var` in real code; the point is the language rule.
- `record` names a special kind of type declaration (Module 15). A local variable may still be named `record`.
- `yield` is special inside switch expressions (Module 03). A method may still be named `yield`. A JDK 21.0.9 probe rejected a call written as `yield()`, because that spelling can also mean a switch `yield` statement. Methods and switch are later topics; today, simply do not use `yield` as a name.
- `when` is special in some Java 21 `switch` pattern guards (Module 03). Treat it like the other contextual words: avoid it as a name.

Contextual keywords exist so older programs that already used words such as `var` or `record` as names would not all break when the language grew.

Some names are further restricted even when they can be identifiers in other places. JLS §3.8: a **type name** cannot be `permits`, `record`, `sealed`, `var`, or `yield`.

### 4.6 `true`, `false`, and `null` are literals, not keywords

The JLS is precise here. `true` and `false` are **boolean literals**. `null` is the **null literal**. They are not listed as keywords.

They still cannot be identifiers. If a spelling can be a keyword or a literal, tokenization prefers the keyword or literal. So `int true = 1;` does not compile, even though `true` is “not a keyword.”

Chapter 05 teaches `boolean`. This chapter only needs the naming rule: never use `true`, `false`, or `null` as names.

### 4.7 Comments are notes the compiler discards

A **comment** is text for humans. JLS §3.7 defines **two** comment forms:

1. **End-of-line comment:** `//` through the end of the line.
2. **Traditional comment:** `/*` through the next `*/`.

Properties that trip beginners:

- Traditional comments **do not nest**. The first `*/` ends the comment. Leftover text can then become illegal source.
- Inside `//`, the characters `/*` and `*/` have no special meaning.
- Inside `/* ... */`, the characters `//` have no special meaning.
- Comments do **not** start inside string literals. `"// still text"` is text, not a comment.

A **documentation comment** starts with `/**` and ends with `*/`. To the language, that is still a traditional comment. The `javadoc` tool can read those comments and build API pages. `javac` itself ignores the text. Full Javadoc practice is not this chapter’s job; knowing that `/** ... */` does not change compilation is enough.

Comments should explain **why** something is done, or record a non-obvious rule. A comment that only repeats the next line adds noise. Longer comment essays wait for Module 42.

### 4.8 Unicode is allowed, and look-alikes are different names

Java source is Unicode. Identifiers may use letters from many scripts. That is why `αρετη` compiled and ran in the Verified program.

Two names are the same only when their Unicode characters match. Letters that **look** alike on screen can still be different identifiers. LATIN CAPITAL LETTER `A` (Unicode U+0041) is not GREEK CAPITAL LETTER ALPHA (Unicode U+0391). The Verified program compares those two **characters** with `'A' == '\u0391'` and prints `latinAEqualsGreekAlpha=false`. That character test is the same distinction: look-alike letters from different scripts are not the same spelling.

Shared projects usually stick to ASCII names so every reader, tool, and code review sees the same spelling. The language permission is wider than the usual team rule.

### 4.9 Unicode escapes run before comments

Before comments are recognized, the compiler translates **Unicode escapes** of the form `\u` plus four hexadecimal digits (`0`–`9` and `A`–`F`). `\u000a` becomes a line feed.

Because that translation happens **first**, this line is not entirely a comment:

```java
// this looks like a comment \u000a System.out.println("escaped-newline-ran");
```

After `\u000a` becomes a real line break, the `//` comment ends, and `System.out.println("escaped-newline-ran");` becomes a real statement. The Verified trap program printed:

```text
escaped-newline-ran
after-escape-comment
```

Never hide Unicode escapes in comments. A `\u000a` inside a string is also translated, so it does not stay as the six characters `\`, `u`, `0`, `0`, `0`, `a`. Chapter 06 shows how to write a literal backslash-u sequence in text.

## 5. Mechanism and Execution Flow

For a source file, the compiler’s early steps are:

```mermaid
flowchart TD
  raw[Raw source characters]
  escapes[Translate Unicode escapes]
  lines[Split into lines]
  tokens[Form tokens; discard white space and comments]
  parse[Parse declarations and statements]
  raw --> escapes --> lines --> tokens --> parse
```

Read the diagram from top to bottom as time order. Escape translation happens **before** comment recognition. That is why `\u000a` can end a `//` comment. After comments disappear, `lessonCount` is an identifier token, `int` is a keyword token, and `class` used as a name is still a keyword token, which then fails the grammar.

`Character.isJavaIdentifierStart` and `Character.isJavaIdentifierPart` are the library methods the JLS names for “Java letter” and “Java letter-or-digit.” They answer questions about **one character**. They do not, by themselves, reject keywords. `_` is a legal identifier **start** character, and `_` is still a keyword when it stands alone.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Token** | One lexical piece of source: identifier, keyword, literal, separator, or operator |
| **Identifier** | A name that matches the Java letter / letter-or-digit rules and is not a reserved keyword or `true` / `false` / `null` |
| **Reserved keyword** | One of 51 spellings that are always keywords, including `_` |
| **Contextual keyword** | A spelling that is a keyword only in certain grammar positions, such as `var` or `record` |
| **Literal** | Source text for a fixed value, such as `21`, `true`, or `"hi"` |
| **Comment** | `//` or `/* ... */` text discarded by the compiler |
| **Convention** | A naming habit people follow even though `javac` does not require it |
| **Unicode escape** | `\u` plus four hex digits, translated before comments are recognized |

## 7. Syntax and Language Rules

**Identifier rules the compiler enforces**

- First character: Java letter, including `_`, `$`, and Unicode letters.
- Later characters: Java letters or Java digits.
- No spaces, hyphens, or other punctuation inside the name.
- Cannot be a reserved keyword.
- Cannot be `true`, `false`, or `null`.
- Case matters.

**Keyword rules**

- Reserved keywords cannot be identifiers.
- Contextual keywords depend on position.
- Type names cannot be `permits`, `record`, `sealed`, `var`, or `yield`.

**Comment rules**

- `//` ends at the line terminator.
- `/*` ends at the next `*/`.
- Comments do not nest.
- `/** ... */` is a traditional comment to `javac`.

## 8. Step-by-Step Examples

### 8.1 Legal names, comments, and character tests (Verified)

File: `examples/02-fundamentals/01-identifiers-keywords-comments/IdentifiersKeywordsComments.java`

```powershell
cd examples\fundamentals\identifiers-keywords-comments
javac -encoding UTF-8 IdentifiersKeywordsComments.java
java IdentifiersKeywordsComments
```

UTF-8 is a Unicode file encoding. The `-encoding UTF-8` flag tells `javac` how to read the Greek identifier in this source file.

**Verified** output on Oracle JDK 21.0.9:

```text
lessonCount=1
LessonCount=2
sameSpellingDifferentCase=false
maxItems=21
doubleUnderscore=1
notAComment=// still text
localNameVar=9
recordAsLocalName=3
greekName=7
startLetterA=true
startDigit1=false
partDigit1=true
startDollar=true
startUnderscore=true
startHyphen=false
latinAEqualsGreekAlpha=false
commentsAreIgnored=ok
```

The character-test lines in the source look like this:

```java
System.out.println("startLetterA=" + Character.isJavaIdentifierStart('A'));
System.out.println("startDigit1=" + Character.isJavaIdentifierStart('1'));
System.out.println("partDigit1=" + Character.isJavaIdentifierPart('1'));
System.out.println("latinAEqualsGreekAlpha=" + ('A' == '\u0391'));
```

`'A'` is the character A. `Character.isJavaIdentifierStart('A')` asks whether A may start a name. `'A' == '\u0391'` asks whether Latin A and Greek Alpha are the same character.

How to read the important output lines:

- `lessonCount` and `LessonCount` printed different values, so the names are distinct.
- `sameSpellingDifferentCase=false` because `1` is not equal to `2`.
- `doubleUnderscore=1` shows that `__ok` is a legal identifier.
- `notAComment=// still text` shows that `//` inside a string is ordinary text.
- `localNameVar=9` and `recordAsLocalName=3` show contextual words used as local names. That is legal and still a bad habit.
- `greekName=7` shows a Unicode identifier. The handbook still recommends ASCII names for shared code.
- `startLetterA=true` because `A` may start a name.
- `startDigit1=false` and `partDigit1=true` match the “digits may not start a name” rule.
- `startUnderscore=true` does **not** make `_` a legal identifier, because `_` is a keyword.
- `startHyphen=false` matches the failed `first-name` probe.
- `latinAEqualsGreekAlpha=false` because Latin `A` and Greek Alpha are different characters, so names built from them would be different identifiers.
- `commentsAreIgnored=ok` ran even though comments sit above the statements.

The teaching comments in the `.java` file explain each construct. The `int` and `String` declarations are there so the names have values to print. Chapter 02 and Chapter 06 teach those types properly.

### 8.2 A reserved keyword used as a name (Verified `javac` error)

`BrokenKeywordName.java` contains `int class = 1;`.

**Verified** `javac BrokenKeywordName.java` on the same JDK:

```text
BrokenKeywordName.java:9: error: not a statement
        int class = 1;
        ^
BrokenKeywordName.java:9: error: ';' expected
        int class = 1;
           ^
BrokenKeywordName.java:9: error: <identifier> expected
        int class = 1;
                 ^
3 errors
```

The compiler does not say “you used a keyword as a name” in one friendly sentence. It expected an identifier after `int`, saw the keyword `class`, and lost the plot. When you see `<identifier> expected`, check whether the next word is reserved.

### 8.3 A lone underscore (Verified `javac` error)

`BrokenUnderscoreName.java` writes `int _ = 1;`.

**Verified** output:

```text
BrokenUnderscoreName.java:11: error: unnamed variables are a preview feature and are disabled by default.
        int _ = 1;
            ^
  (use --enable-preview to enable unnamed variables)
BrokenUnderscoreName.java:12: error: as of release 9, '_' is a keyword, and may not be used as an identifier
        System.out.println(_);
                           ^
2 errors
```

Two messages appear because `_` is both a Java 21 preview unnamed-variable spelling and a keyword. Without `--enable-preview`, this is not legal handbook Java 21.

### 8.4 A class named `var` (Verified `javac` error)

`BrokenVarTypeName.java` declares `class var`.

**Verified** output:

```text
BrokenVarTypeName.java:7: error: 'var' not allowed here
class var {
      ^
  as of release 10, 'var' is a restricted type name and cannot be used for type declarations
1 error
```

Compare that with the successful local name `int var = 9` in the main program. Same spelling, different grammar position, different result.

### 8.5 Unicode escape inside a `//` comment (Verified trap)

`UnicodeEscapeInComment.java` looks as if the `println` is commented out. After escape translation, it is not.

**Verified** output:

```text
escaped-newline-ran
after-escape-comment
```

Use this file as a warning. Do not copy the comment style.

### 8.6 Nested traditional comments (Illustrative)

```java
/* outer /* inner */ leftover */
```

The first `*/` closes the comment. `leftover */` is then ordinary source and fails to compile. A JDK 21.0.9 probe of that snippet reported `illegal start of expression`. Write two separate comments, or one comment with no inner `*/`.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Treating `lessonCount` and `LessonCount` as the same name | They are different identifiers |
| Using `class`, `int`, or `public` as a variable name | Reserved keyword; compile error |
| Assuming `true` is allowed because “it is not a keyword” | It is a boolean literal and cannot be an identifier |
| Using `_` as a throwaway name | `_` is a keyword; Java 21 unnamed variables are preview |
| Starting a name with a digit | Illegal |
| Putting a hyphen in a name | `-` is an operator, not part of the identifier |
| Believing `javac` requires `camelCase` | Convention, not a language rule |
| Nesting `/* /* */ */` | The first `*/` ends the comment |
| Putting `//` in a string and expecting a comment | Strings do not start comments |
| Trusting a `//` comment that contains `\u000a` | The escape becomes a line break first |
| Naming a class `var` or `record` | Restricted type names |

## 10. Edge Cases and Limitations

- **Look-alike Unicode letters** can hide two different names in one file. Prefer ASCII in shared code.
- **Ignorable Unicode characters** exist in identifier comparison (JLS §3.8). Two names that look identical may still differ. This is a reason to avoid clever Unicode names.
- **Composed versus decomposed accents** are different identifier spellings. `Á` as one character is not `A` followed by a combining accent.
- **`$` is legal** and still a poor choice in handwritten code.
- **Missing spaces** glue tokens: `publicstatic` is one identifier.
- **`javac` messages** for illegal names are often secondary grammar errors, not a single “bad identifier” sentence.
- **Preview unnamed variables** are outside this handbook’s default Java 21 path.
- **Contextual keywords** make “is this word reserved?” depend on position. If you are unsure, pick a clearer name.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Unicode identifiers | People can write names in their own scripts | Look-alikes and tooling friction |
| `$` allowed | Generated and legacy names keep working | Handwritten `$` looks like machine output |
| Contextual keywords | New language features without breaking every old name | “Can I use this word?” depends on position |
| `const` and `goto` reserved unused | Clearer errors for C-family habits | Two words you still cannot use as names |
| Comments discarded | Source can explain itself to humans | A lying comment is worse than no comment |

## 12. Revision and Mastery

Track B:

1. Why is `var` illegal as a class name and legal as a local variable name?
2. Why does `Character.isJavaIdentifierStart('_')` return true even though `_` is not a legal identifier?
3. Why can a `//` comment fail to comment out the rest of the line?
4. Why is `true` forbidden as a name if the JLS does not call it a keyword?

## 13. Exercises

### Beginner

1. Which of these are legal identifiers: `maxItems`, `2fast`, `item_count`, `class`, `_count`, `_`?
2. Compile and run `IdentifiersKeywordsComments`. Which printed line proves names are case-sensitive?
3. Write a `//` comment and a `/* ... */` comment in a tiny `main`. Confirm the program still prints.

### Intermediate

4. Compile `BrokenKeywordName.java`. Why does the compiler say `<identifier> expected`?
5. Explain why `"// still text"` prints those slashes.
6. A teammate names a class `record`. Which rule rejects that, and why can a local variable still be named `record`?

### Advanced

7. Predict the output of `UnicodeEscapeInComment` before running it. Then run it and explain the first printed line.
8. Why is a nested `/*` inside a traditional comment not a second comment?

## 14. Solutions and Discussion

1. Legal: `maxItems`, `item_count`, `_count`. Illegal: `2fast` (digit start), `class` (reserved keyword), `_` (keyword).
2. `lessonCount=1` and `LessonCount=2`, or `sameSpellingDifferentCase=false`.
3. Comments do not change printed output if they only wrap notes.
4. After `int`, the grammar wants an identifier. `class` is a keyword token, so the parser reports that an identifier was expected.
5. Comment markers inside a string literal are characters of the string.
6. `record` is a restricted type name, so it cannot name a class. A local variable name is an ordinary identifier, and `record` is only a contextual keyword in a record declaration.
7. The first line is `escaped-newline-ran`. `\u000a` became a line feed before comment recognition, so the `println` was no longer inside the `//` comment.
8. JLS §3.7: traditional comments do not nest. The first `*/` ends the comment.

## 15. Interview Questions

1. **What is the difference between a reserved keyword and a contextual keyword?**  
   A reserved keyword is always a keyword. A contextual keyword is a keyword only in certain grammar positions.

2. **Are `true` and `null` keywords?**  
   No. They are literals. They still cannot be identifiers.

3. **Does Java require camelCase?**  
   No. camelCase is a convention. The compiler requires a legal identifier.

## 16. Chapter Summary

- Identifiers name program elements. They start with a Java letter and continue with Java letters or digits.
- Reserved keywords, `true`, `false`, and `null` cannot be names. Contextual keywords depend on position.
- Comments are `//` or `/* ... */`. The compiler discards them **after** Unicode-escape translation.
- The compiler enforces identifier grammar. camelCase is a human convention.
- The Verified program shows legal names, comments, and `Character` identifier tests. The broken files show keyword, underscore, and restricted-type errors.

## 17. Topics Deferred / Next Steps

These topics were named only as far as this chapter needed.

| Topic | Where it is taught |
|-------|--------------------|
| Eight primitive types | Chapter 02 |
| Literals and variables | Chapter 03 |
| `boolean` in depth | [Chapter 05](05-booleans-chars-and-unicode.md) |
| Strings | [Chapter 06](06-strings-introduction.md) |
| `var` type inference | [Chapter 09](09-var-and-type-inference.md) |
| Scope and shadowing | [Chapter 11](11-scope-shadowing-and-blocks.md) |
| Records | Module 15 |
| Switch `yield` | Module 03 |
| Clean-code naming essays | Module 42 |
| Javadoc as a documentation tool | Later tooling / API practice |

Next: [02-primitive-types.md](02-primitive-types.md).

## 18. References and Further Reading

- [JLS Java SE 21, Chapter 3 — Lexical Structure](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html)
- [JLS §3.7 Comments](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.7)
- [JLS §3.8 Identifiers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.8)
- [JLS §3.9 Keywords](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.9)
- [JDK 21 `Character.isJavaIdentifierStart`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Character.html#isJavaIdentifierStart(int))
- [Module 02 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 1–2 passed for a Conceptual chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included for Track B
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → naming and comments are not a performance chapter.
- Security → no security mechanism beyond the Unicode-escape trap.
- Language comparisons → Go/C# identifier rules belong in the appendix later; this chapter stays on Java.
- Internal HotSpot lexer → JLS lexical rules are the authority; no HotSpot claim is needed.
