# Primitive Types

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 02 — Primitive Types  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/02-primitive-types/PrimitiveTypes.java` compiled and ran, and the four broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **type** and explain why Java is **statically typed**.
- Name the **eight primitive types** and the values each one can hold.
- Choose `int`, `long`, `double`, `boolean`, and `char` as ordinary defaults, and say when `byte`, `short`, or `float` need a reason.
- Declare a local primitive variable and **assign** a compatible value to it.
- Explain that primitive assignment **copies** the value.
- Distinguish a primitive from a **reference type** such as `String` at a usable first level.
- Predict common assignment errors: wrong type, value that does not fit, missing `L` or `f` suffix, unread unassigned local.

## 2. Prerequisites

- [01-identifiers-keywords-and-comments.md](01-identifiers-keywords-and-comments.md) — names, keywords, comments
- [Module 01 Chapter 07 — First Program and main](../01-java-getting-started/07-first-program-and-main.md) — class, `main`, `println`

Refreshers used in this chapter:

- A **literal** is source text for a fixed value, such as `42`, `true`, or `"hi"`. Chapter 03 teaches literals and variables in more depth.
- `String` is Java’s text type. Chapter 06 teaches strings. `"42"` is text; `42` is a number.
- `+` between a string and a number builds printable text, as in `"int=" + count`.
- An **expression** is code that produces a value, such as `42` or `count`.
- A **block** is a group of statements inside `{` and `}`.
- Chapter 01 introduced Unicode escapes such as `'\u0000'`. This chapter uses that form only when naming the lowest `char` value.

Wrapper classes and boxing are Chapter 13. This chapter uses names such as `Integer.MAX_VALUE` and `Integer.BYTES` only as named constants. `Integer.BYTES` is the width of an `int` in 8-bit bytes: `4`. It is not an `Integer` object stored in a local variable.

## 3. Why This Concept Exists

A program stores values and then uses them. The language must know what kind of value a name holds:

- A retry count is a whole number.
- A temperature reading may have a fractional part.
- A “ready” flag is yes or no.
- A label is text.

If every name were just “some data,” `"42" + 1` and `42 + 1` could be confused, and a yes/no flag could be added like a number. Java’s answer is a **type**: a kind of value plus the operations that kind allows.

Primitive types are the built-in value kinds. They are small, copied on assignment, and known at compile time. Later chapters add objects. If primitive types and assignment stay vague, every later topic becomes memorized syntax.

## 4. Conceptual Explanation

### 4.1 What a type is

A **type** answers three questions:

1. Which values are allowed?
2. Which operations are allowed on those values?
3. How should those values be stored and passed around?

`int` allows whole numbers in a 32-bit range. `boolean` allows only `true` and `false`. You can add two `int` values. You cannot add two `boolean` values.

Java is **statically typed**: every variable and every expression has a type known at compile time. Java is also **strongly typed**: types limit values and operations, and they decide what an operation means. The JLS states that this helps detect errors at compile time.

That is why this fails before the program runs:

```java
int n = "42";
```

`"42"` is a `String`. `n` is an `int`. Those types do not match.

### 4.2 Primitive types and reference types

JLS Java SE 21 §4.1: Java has two kinds of types.

- **Primitive types** are predefined and named by keywords. There are eight.
- **Reference types** include class types, interface types, and array types. A reference value refers to an object, or is `null`.

`String` is a class type, so it is a reference type, not a primitive. That surprises beginners because text feels basic. The quotes are the clue: `"Java"` is a string literal, which is an object. `true` is a boolean literal, which is a primitive value.

This chapter’s job is the eight primitives. Reference types get a first contrast so assignment makes sense:

- A primitive variable holds the value itself.
- A reference variable holds a reference to an object.

`null` is not a primitive value. You cannot assign `null` to an `int`.

### 4.3 The eight primitive types

JLS §4.2: the primitive types are `boolean` and the numeric types. The numeric types are the integral types `byte`, `short`, `int`, `long`, and `char`, and the floating-point types `float` and `double`.

| Type | Kind | Width (JLS) | Values | Ordinary use |
|------|------|-------------|--------|--------------|
| `byte` | integral | 8-bit signed | −128 to 127 | Compact storage, binary data; not the default counter |
| `short` | integral | 16-bit signed | −32768 to 32767 | Rare in new application code |
| `int` | integral | 32-bit signed | −2147483648 to 2147483647 | Default whole numbers |
| `long` | integral | 64-bit signed | −9223372036854775808 to 9223372036854775807 | Whole numbers that may exceed `int` |
| `char` | integral | 16-bit unsigned | `'\u0000'` to `'\uffff'` (0 to 65535) | One UTF-16 code unit |
| `float` | floating-point | 32-bit IEEE 754 | binary32 values, plus infinities and NaN | Rare; prefer `double` unless a format requires `float` |
| `double` | floating-point | 64-bit IEEE 754 | binary64 values, plus infinities and NaN | Default fractional numbers |
| `boolean` | logical | not a numeric width in the JLS table | `true` or `false` | Conditions and flags |

IEEE 754 is the floating-point standard Java uses. **binary32** and **binary64** are its 32-bit and 64-bit formats. An **infinity** is a floating-point value larger in magnitude than any finite number of that type. **NaN** means “not a number,” a floating-point result such as an undefined operation. Chapter 04 explains those values. This chapter only needs to know that `float` and `double` are not limited to ordinary finite decimals.

Two’s-complement means the signed integer encodings Java uses. You do not need the bit pattern today. You do need the ranges: a `byte` cannot hold `200`.

`char` is an integral type in the JLS. Its values are UTF-16 code units, not “whatever a human calls a character.” Chapter 05 deepens `boolean`, `char`, and Unicode. This chapter needs the usable facts: write a `char` in single quotes, and do not treat `char` as a signed `short`.

`float` and `double` follow IEEE 754 binary floating-point. Many decimal fractions, including `0.1`, are not exact in binary. Chapter 04 teaches overflow, integer division, and why money is a poor `double`. This chapter needs the type choice: use `double` for ordinary fractional values, and do not expect printed decimals to be a proof of exactness.

`boolean` is not a number. Java will not treat `1` as true or `0` as false.

### 4.4 Variables, declarations, and assignment

A **variable** is a named storage location of a given type. A **local variable** is declared inside a method or block. Locals inside `main` are the variables this module uses first.

A declaration plus assignment looks like this:

```java
int count = 42;
```

| Piece | Role |
|-------|------|
| `int` | Type |
| `count` | Name |
| `=` | Assignment: put the right-hand value into the left-hand variable |
| `42` | Literal value |

You can also declare first and assign later:

```java
int count;
count = 42;
```

The second form is still one variable. The first `=` in `int count = 42;` is initialization. A later `count = 43;` is assignment. Both copy a value into the variable.

**Assignment requires a compatible type.** The compiler checks that the right-hand value can become a value of the left-hand type.

Rules you can use now:

- Same type is fine: `int a = 42;`
- A smaller whole-number value can **widen** into a larger integral type: `long widened = count;` is legal when `count` is an `int`, because every `int` fits in a `long`.
- An `int` **constant** may be assigned to `byte`, `short`, or `char` if the value fits. That is why `byte small = 100;` compiles. `byte b = 128;` does not, because 128 is outside −128 to 127.
- **Widening** converts to a type that can hold every value of the source type, such as `int` to `long`.
- **Narrowing** converts to a type that cannot hold every value of the source type, such as `int` to `byte`, or `double` to `float`. Narrowing can lose information. The compiler message often says `possible lossy conversion`, meaning the target type might not keep the original value.
- A **cast** is an explicit conversion written `(TargetType) value`, for example `(byte) 128`. This chapter only needs you to **recognize** that spelling. Do not add a cast just to silence an error. Chapter 07 teaches when a cast is the right tool.
- `boolean` only accepts `true` or `false`, or another `boolean`.
- A `String` cannot be assigned to a primitive.

The `=` operator is not mathematical equality. Equality is `==`, taught with operators in Chapter 08. At this stage, read `=` as “store.”

### 4.5 Primitive assignment copies the value

JLS §4.2: primitive values do not share state with other primitive values.

```java
int original = 5;
int copy = original;
original = 9;
```

After those lines, `original` is `9` and `copy` is still `5`. The assignment `copy = original` copied the number `5`. Changing one variable later does not rewrite the other.

That copy rule is the primitive mental model. Reference assignment copies a reference, not a deep clone of an object. Chapter 06 uses that distinction for strings. Do not apply the string story to `int`.

### 4.6 Locals must be assigned before they are read

A local variable has no default value. The compiler uses **definite assignment** rules: every path that reads the local must already have stored a value.

```java
int n;
System.out.println(n);
```

This does not compile. The message on JDK 21.0.9 was `variable n might not have been initialized`.

Fields and array slots do have default values. Chapter 03 teaches that contrast. Fields themselves are Module 06. Until then, initialize locals on the declaration when you can.

### 4.7 Enough literal syntax to assign values

Chapter 03 deepens literals. Assignment already needs these forms:

| Literal | Default type | Notes |
|---------|--------------|-------|
| `42` | `int` | Decimal whole number |
| `3_000_000_000L` | `long` | `L` or `l` suffix; without it, a too-large whole number is not a legal `int` literal |
| `3.14` | `double` | Fractional literals are `double` unless suffixed |
| `3.14f` | `float` | `f` or `F` required to assign this value to `float` without a cast |
| `'J'` | `char` | Single quotes, one code unit |
| `true` / `false` | `boolean` | The only boolean literals |
| `"42"` | `String` | Text, not a primitive |

Underscores such as `10_000` are for readers. They do not change the value.

`3000000000` without `L` fails with `integer number too large`, because the compiler first treats it as an `int` literal.

### 4.8 Choosing a type in ordinary code

Practical defaults for this handbook:

- Whole-number counts, indexes, and small arithmetic: `int`
- Whole numbers that can pass about two billion, such as many identifiers or millisecond timestamps: `long`
- Ordinary fractional values: `double`
- Yes/no: `boolean`
- One UTF-16 code unit: `char`
- `byte` when the data really is an 8-bit quantity
- `short` and `float` only with a reason, such as a file format or a library signature

`int` is 32 bits on every Java platform. That is a language rule, not a HotSpot accident.

## 5. Mechanism and Execution Flow

When `javac` reads `int count = 42;`:

1. It records the name `count` with type `int`.
2. It checks that `42` is an `int` literal, which is assignable to `int`.
3. If the types do not match, compilation fails. The program is not launched.

When the program later runs:

1. The JVM creates storage for the local `count`.
2. Assignment writes the bits of the value into that storage.
3. A later read of `count` uses that stored value.
4. `copy = original` reads `original` and writes a copy into `copy`.

```mermaid
flowchart TD
  source[Source: type name = value]
  check[javac checks type compatibility]
  fail[Compile error]
  run[JVM stores the value]
  copy[Later assignment copies the value]
  source --> check
  check -->|incompatible| fail
  check -->|compatible| run --> copy
```

Read the diagram from top to bottom. Type checking happens at compile time. The copy happens at run time. A failed type check never reaches the copy step.

Wrapper helper constants such as `Integer.MAX_VALUE` are compile-time named values from the class `Integer`. Using the constant does not mean your local variable is an `Integer` object. Chapter 13 teaches that distinction.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Type** | Kind of value, with allowed values and operations |
| **Primitive type** | One of the eight built-in non-reference types |
| **Reference type** | Type whose values refer to objects, or are `null` |
| **Statically typed** | Types are known at compile time |
| **Variable** | Named storage of a given type |
| **Local variable** | Variable declared inside a method or block |
| **Assignment** | Store a compatible value into a variable |
| **Widening** | Conversion to a type that can hold every value of the source type, such as `int` to `long` |
| **Narrowing** | Conversion to a type that cannot hold every source value, such as `int` to `byte` |
| **Cast** | Explicit conversion written `(TargetType) value` |
| **Literal** | Source text for a fixed value |

## 7. Syntax and Language Rules

```java
type name = value;
name = value;
```

- The type comes first. The name must be a legal identifier and not a reserved keyword.
- The value must be assignable to the type.
- A local must be assigned before it is read.
- `int` is the default type of a decimal whole-number literal.
- `double` is the default type of a fractional literal.
- `long` literals that do not fit in `int` need an `L` suffix.
- `float` literals need an `f` suffix.
- A narrowing assignment that is not a fitting constant is a compile error. Recognize a cast if you see one; do not add one just to silence the error.

## 8. Step-by-Step Examples

### 8.1 All eight primitives, copy assignment, and ranges (Verified)

File: `examples/02-fundamentals/02-primitive-types/PrimitiveTypes.java`

```powershell
cd examples\fundamentals\primitive-types
javac PrimitiveTypes.java
java PrimitiveTypes
```

Important source lines for the range and width prints:

```java
System.out.println("intMax=" + Integer.MAX_VALUE);
System.out.println("intBytes=" + Integer.BYTES);
System.out.println("doubleBytes=" + Double.BYTES);
```

`Integer.MAX_VALUE` is the largest `int`. `Integer.BYTES` is `4`. `Double.BYTES` is `8`. These are named constants on helper classes. They are not wrapper objects used as values.

**Verified** output on Oracle JDK 21.0.9:

```text
byte=100
short=10000
int=42
long=3000000000
float=3.14
double=3.141592653589793
char=J
boolean=true
original=9
copy=5
widened=42
byteMin=-128
byteMax=127
intMin=-2147483648
intMax=2147483647
longMin=-9223372036854775808
longMax=9223372036854775807
intBytes=4
longBytes=8
floatBytes=4
doubleBytes=8
```

How to read the important lines:

- The first eight lines print one value of each primitive. `10_000` printed as `10000` because underscores are not part of the value.
- `long=3000000000` is larger than `Integer.MAX_VALUE`, so that value needs `long`.
- `char=J` prints the character `J`. A `char` also has a numeric UTF-16 code; Chapter 05 prints that number. This program prints the character form.
- `boolean=true` prints the word, not `1`.
- `original=9` and `copy=5` show that primitive assignment copied `5`, and the later change to `original` left `copy` alone.
- `widened=42` shows an `int` assigned to a `long`.
- The `Min` / `Max` lines match the JLS ranges.
- `intBytes=4` means 32 bits. `longBytes=8` means 64 bits. `floatBytes=4` and `doubleBytes=8` match binary32 and binary64.

The teaching comments in the `.java` file explain the suffixes and the copy. `Integer.MAX_VALUE` is a named constant. Chapter 13 teaches `Integer` as a wrapper type.

### 8.2 Assigning text to an `int` (Verified `javac` error)

`BrokenAssignStringToInt.java` contains `int n = "42";`.

**Verified** `javac` output:

```text
BrokenAssignStringToInt.java:9: error: incompatible types: String cannot be converted to int
        int n = "42";
                ^
1 error
```

Quotes make a `String`. The compiler will not parse the digits for you.

### 8.3 A `byte` that does not fit (Verified `javac` error)

`BrokenByteLiteral.java` contains `byte b = 128;`.

**Verified** output:

```text
BrokenByteLiteral.java:10: error: incompatible types: possible lossy conversion from int to byte
        byte b = 128;
                 ^
1 error
```

`100` fits in a `byte`. `128` does not. The constant-narrowing rule applies only when the value fits. The message `possible lossy conversion` means storing 128 in a `byte` could lose information.

### 8.4 Reading an unassigned local (Verified `javac` error)

`BrokenUnassignedLocal.java` declares `int n;` and prints `n`.

**Verified** output:

```text
BrokenUnassignedLocal.java:10: error: variable n might not have been initialized
        System.out.println(n);
                           ^
1 error
```

A local is not automatically `0`. Assign a value first.

### 8.5 A `double` literal assigned to `float` (Verified `javac` error)

`BrokenFloatLiteral.java` contains `float f = 3.14;`.

**Verified** output:

```text
BrokenFloatLiteral.java:10: error: incompatible types: possible lossy conversion from double to float
        float f = 3.14;
                  ^
1 error
```

Write `3.14f` if the variable really must be `float`. Prefer `double precise = 3.14;` in ordinary code.

### 8.6 Other illegal assignments (Illustrative)

These follow the same type rule. A JDK 21.0.9 probe produced:

- `boolean ready = 1;` → `int cannot be converted to boolean`
- `char letter = "J";` → `String cannot be converted to char`
- `long big = 3000000000;` → `integer number too large`

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Treating `"42"` as the number 42 | `"42"` is a `String` |
| Using `1` or `0` as `boolean` | Java booleans are not numbers |
| Writing `char letter = "J"` | Double quotes make a `String`; a `char` uses `'J'` |
| Forgetting `L` on a large whole-number literal | The literal is checked as an `int` and may be too large |
| Assigning `3.14` to a `float` | `3.14` is a `double` |
| Assuming a local `int` starts at `0` | Locals must be assigned before use |
| Thinking `copy = original` links the two `int` variables | Primitive assignment copies the value |
| Using `byte` for every small-looking number | `int` is the ordinary whole-number type |
| Assigning `null` to an `int` | `null` is not a primitive value |
| Reading `=` as “equals” | `=` stores; `==` compares |

## 10. Edge Cases and Limitations

- **`int` range ends at 2147483647.** A larger whole number needs `long`. Chapter 04 teaches what happens if arithmetic overflows.
- **`byte small = 100` works; `byte b = count` does not** if `count` is a non-constant `int`, even when the run-time value is 100. The constant rule is about compile-time constants. Chapter 07 deepens that.
- **`char` is unsigned 16-bit.** It is not a drop-in `short`.
- **Floating-point values are binary.** Printed `3.14` is not a promise that every decimal fraction is exact. Chapter 04.
- **`float` has less precision than `double`.** That is why ordinary code prefers `double`.
- **Primitive types cannot be `null`.** Absence of a value is a reference-type idea, or a separate flag.
- **There are no unsigned `int` or `long` primitive types.** `char` is the unsigned integral primitive.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Eight primitive types | Cheap values, no object identity, clear ranges | More names than “one number type” |
| `int` as the default whole number | Matches most counters and APIs | Values above the `int` range need `long` |
| `double` as the default fraction | More precision than `float` | Still binary floating-point, not decimal money |
| Static type checks | Errors before run | You must write types and suffixes |
| Primitive copy assignment | Simple, independent locals | Later reference types need a different mental model |
| No unsigned `int` | Simpler language | Binary protocols sometimes need care with `byte` and masks |

## 12. Real-World Use Cases

- A loop counter or page size is usually an `int`.
- A database identifier or epoch millisecond value is often a `long`.
- A measured ratio or scientific value is usually a `double`.
- A feature flag is a `boolean`.
- A network packet length field may be a `byte` or a wider integer, matching the protocol, not matching “whatever looks small.”

These are ordinary choices. They are not a license to store money in `double`; Chapter 04 explains that limit.

## 13. Revision and Mastery

Track B:

1. Why is `byte small = 100` legal while `byte b = 128` is not?
2. Why does primitive assignment make `copy` stay `5` after `original = 9`?
3. Why is `String` not a primitive even though beginners meet it immediately?
4. Why must a `long` literal larger than `Integer.MAX_VALUE` use `L`?
5. Why is `boolean ready = 1` illegal in Java when some other languages allow it?

## 14. Exercises

### Beginner

1. List the eight primitive types.
2. Compile and run `PrimitiveTypes`. Which two lines prove primitive assignment copies?
3. Write `double price = 19.95;` and print it.

### Intermediate

4. Compile `BrokenAssignStringToInt.java`. What type did the compiler see on the right-hand side?
5. Why does `float f = 3.14f;` compile while `float f = 3.14;` does not?
6. A local `int total;` is printed with no assignment. What error do you expect?

### Advanced

7. Why can `long widened = count;` compile when `count` is an `int`, without a cast?
8. A protocol field holds values from 0 to 200. Why is `byte` the wrong default choice?

## 15. Solutions and Discussion

1. `byte`, `short`, `int`, `long`, `char`, `float`, `double`, `boolean`. Those eight are the primitive types named by keywords in JLS §4.2.
2. `original=9` and `copy=5`. The copy kept the earlier value `5` after `original` changed, so assignment copied the number instead of linking the two names.
3. The program should print `19.95`. `19.95` is a `double` literal, which matches a `double` variable.
4. `String`. The quotes make `"42"` text, and a `String` cannot be assigned to an `int`.
5. `3.14` has type `double`. Assigning a `double` to a `float` is narrowing. `3.14f` has type `float`, so the assignment matches.
6. `variable total might not have been initialized`. Locals have no default value, so the compiler rejects the read.
7. Every `int` value fits in a `long`, so this is widening assignment and needs no cast.
8. `byte` only goes up to 127. 200 does not fit. Use a wider type, usually `int`.

## 16. Interview Questions

1. **What are Java’s eight primitive types?**  
   `byte`, `short`, `int`, `long`, `char`, `float`, `double`, `boolean`.

2. **Is `String` a primitive?**  
   No. `String` is a class, so it is a reference type.

3. **What does primitive assignment do?**  
   It copies the value into the target variable.

## 17. Chapter Summary

- A type defines allowed values and operations. Java checks types at compile time.
- The eight primitives are `byte`, `short`, `int`, `long`, `char`, `float`, `double`, and `boolean`.
- Assignment stores a compatible value. Primitive assignment copies.
- Locals must be assigned before they are read.
- Ordinary defaults are `int`, `long`, `double`, `boolean`, and `char` when needed.
- The Verified program prints all eight types, copy assignment, widening, and official ranges. The broken files show type, range, initialization, and suffix errors.

## 18. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Literals, declaration, field defaults vs locals | Chapter 03 |
| Overflow, integer division, `double` precision, money | Chapter 04 |
| `boolean`, `char`, Unicode code units | [Chapter 05](05-booleans-chars-and-unicode.md) |
| Strings and reference assignment | [Chapter 06](06-strings-introduction.md) |
| Casts and full conversion rules | [Chapter 07](07-type-conversion-and-casting.md) |
| Operators, including `==` | [Chapter 08](08-operators-and-expressions.md) |
| Wrappers and boxing | [Chapter 13](13-wrapper-types-and-boxing.md) |
| Fields | Module 06 |

Next: [03-literals-and-variables.md](03-literals-and-variables.md).

## 19. References and Further Reading

- [JLS Java SE 21, Chapter 4 — Types, Values, and Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html)
- [JLS §4.2 Primitive Types and Values](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2)
- [JLS §5.2 Assignment Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.2)
- [JLS §4.12.5 Initial Values of Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.5)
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

- Performance → primitive vs object allocation cost waits until wrappers and the JVM modules.
- Security → no security mechanism in primitive assignment.
- Language comparisons → appendix later; this chapter stays on Java.
- IEEE bit layouts / NaN payload details → Chapter 04 and later numeric depth.
- Boxing → Chapter 13.
