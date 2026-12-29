# Type Conversion and Casting

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 07 — Type Conversion and Casting  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/07-type-conversion-casting/TypeConversionCasting.java` compiled and ran, `BadParseInt.java` produced the recorded runtime exception, and the three broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **conversion**, a **widening** conversion, a **narrowing** conversion, and a **cast**.
- Assign a wider numeric type without a cast, and explain why some widenings, such as `int` to `float`, can still lose precision.
- Use a cast for a narrowing conversion, and predict common losses: `(byte) 128` becomes `-128`, `(int) 3.9` becomes `3`.
- Explain why `byte small = 100;` compiles and `byte small = value;` does not when `value` is an `int` variable.
- Explain **numeric promotion**: `byte` and `short` arithmetic produces `int`, and `char + 1` is an `int`.
- Explain why `left += 20` compiles for a `byte` while `left = left + 20` does not.
- Convert decimal text with `Integer.parseInt`, and distinguish that library conversion from a primitive cast.
- Refuse conversions Java does not allow, including `boolean` to `int` and `String` to `int` by cast or assignment.

## 2. Prerequisites

- [02-primitive-types.md](02-primitive-types.md) — eight primitives, ranges, widening versus narrowing at first mention
- [03-literals-and-variables.md](03-literals-and-variables.md) — `int` and `double` default literal types, `L` and `f` suffixes
- [04-numeric-types-and-overflow.md](04-numeric-types-and-overflow.md) — integer wrap, truncation toward zero
- [05-booleans-chars-and-unicode.md](05-booleans-chars-and-unicode.md) — `char` codes, `char` arithmetic needs a cast
- [06-strings-introduction.md](06-strings-introduction.md) — `"42"` is text, not an `int`

Refreshers used here:

- A **type** decides which values and operations are legal.
- `=` stores a compatible value. The compiler checks the conversion.
- A **cast** is written `(TargetType) value`. Previous chapters used that spelling. This chapter teaches when it is the right tool.
- `byte` ranges from −128 to 127. `char` ranges from 0 to 65535. `int` is the ordinary whole-number type.
- `+` adds numbers. If either operand is a `String`, `+` concatenates text instead.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- `+=` is a **compound assignment**: `left += 20` means add 20 and store the result back in `left`.
- `Integer.parseInt("42")` is a method call that reads decimal text and returns an `int`.
- `NumberFormatException` is the runtime failure when `parseInt` cannot read the text. Module 14 teaches exceptions. This chapter uses the name so the recorded stack trace is readable.
- An `if` statement runs a block only when its boolean condition is `true`. Module 03 teaches `if`. Section 8.6 uses one Illustrative range check so the cast is not mistaken for a range test.
- `Byte.MIN_VALUE` is `-128`. `Byte.MAX_VALUE` is `127`.

Reference casts such as `(String) value`, boxing, and operator precedence in depth are later topics.

## 3. Why This Concept Exists

Java is statically typed. An `int` is not a `byte`, a `double` is not an `int`, and `"42"` is not a number. Programs still need to move values between those types.

Three failures show up immediately:

1. `byte small = value;` fails even when `value` currently holds `100`, because `value` is an `int` variable.
2. `(byte) 128` compiles and stores `-128`. The cast silenced the compiler and kept the low bits.
3. `int n = "42";` fails. Text is not a number until a library method parses it.

A conversion is a type change with rules. Widening is usually automatic. Narrowing needs a cast and can lose information. A cast is a promise from the programmer, not a proof that the value still fits.

## 4. Conceptual Explanation

### 4.1 A conversion changes the type of a value

JLS Chapter 5: when an expression appears where another type is expected, Java may convert the value to that **target type**. If no allowed conversion exists, the compiler reports an error.

This chapter’s conversions are mainly **primitive** conversions among the eight primitives. Two nearby conversions also appear:

- **String conversion**, already used by `+` in Chapter 06: a number can become text.
- **Library parsing**, such as `Integer.parseInt`, which reads text and returns a number.

A cast is the explicit spelling of a conversion: `(byte) 128`, `(int) 3.9`, `(char) (letter + 1)`.

Useful mental model: assignment without a cast is allowed only when the language can prove the conversion is a widening, or a fitting constant narrowing. A cast is you telling the compiler to perform a conversion it would otherwise refuse.

### 4.2 Widening conversions

JLS §5.1.2 lists 19 **widening primitive conversions**. The everyday ones are:

| From | To |
|------|----|
| `byte` | `short`, `int`, `long`, `float`, `double` |
| `short` | `int`, `long`, `float`, `double` |
| `char` | `int`, `long`, `float`, `double` |
| `int` | `long`, `float`, `double` |
| `long` | `float`, `double` |
| `float` | `double` |

`char` does **not** widen to `short`, and `short` does not widen to `char`. Those two 16-bit types convert only with a narrowing cast, because one is signed and one is unsigned.

Widening assignment needs no cast:

```java
int count = 42;
long widened = count;
```

A widening conversion never throws. That does not mean every widening is exact.

JLS §5.1.2: widening from one integral type to another integral type preserves the value. Widening from `int` to `double` is exact. Widening from `int` to `float`, `long` to `float`, or `long` to `double` **may lose precision**. The result is a correctly rounded floating-point value.

The Verified program converts `1234567890` to `float` and then back to `int`. The difference is `-46`. `float` cannot keep every 32-bit integer exactly. Chapter 04 already warned that floating-point values are rounded. Widening to `float` is one place that rounding appears.

`char` to `int` **zero-extends**. `'A'` becomes `65`, never a negative number. Signed types such as `byte` **sign-extend**: `(byte) -1` widened to `int` stays `-1`.

### 4.3 Narrowing conversions

JLS §5.1.3 lists 22 **narrowing primitive conversions**, including:

- `int` to `byte`, `short`, or `char`
- `long` to `int`
- `double` to `int` or `float`
- `char` to `byte` or `short`

Narrowing can lose magnitude, precision, or both. A narrowing primitive conversion never throws. Out-of-range values are converted by the rules below, not by an exception.

**Integer to a smaller integer:** keep the low bits. For `byte`, that is the low 8 bits.

```java
byte narrowed = (byte) 128; // -128
byte minusOne = (byte) 255; // -1
```

`128` is `10000000` in the low 8 bits, which is `-128` as a signed `byte`. `255` is `11111111`, which is `-1`.

**Floating-point to integer:** convert toward zero, then narrow further if the target is `byte`, `short`, or `char`.

```java
int truncated = (int) 3.9;    // 3
int negTruncated = (int) -3.9; // -3
```

The fraction is discarded. This is not rounding to nearest. `NaN` converts to integer `0`. A too-large float becomes the target type’s maximum or minimum. Those edges are in the JLS examples; ordinary code should check ranges before narrowing hostile input.

**`double` to `float`:** IEEE 754 conversion. Precision can be lost. A huge finite `double` can become `float` infinity.

### 4.4 Constant narrowing versus variable narrowing

JLS §5.2: assignment usually allows identity and widening. In addition, if the expression is a **constant expression** of type `byte`, `short`, `char`, or `int`, a narrowing conversion may be used when the variable is `byte`, `short`, or `char` **and the value fits**.

That is why these compile:

```java
byte small = 100;
char letter = 65;
```

`100` is an `int` constant that fits in a `byte`. `65` fits in a `char`.

These do not:

```java
byte tooBig = 128;     // 128 does not fit in byte
int value = 100;
byte fromVar = value;  // value is not a constant expression
```

The constant rule is a compile-time convenience for literals. A variable might hold any `int` at run time, so the compiler requires a cast even if you just stored `100`.

```java
byte fromVar = (byte) value;
```

The cast is required. If `value` later holds `128`, the stored `byte` becomes `-128`. The compiler will not save you from that loss.

### 4.5 Casts make narrowing explicit

A **casting context** (JLS §5.5) allows widening, narrowing, and the special `byte` to `char` conversion. Primitive casts do not throw.

```java
int count = 42;
byte stored = (byte) count;
```

Use a cast when:

- you must store a wider value in a narrower variable, and
- you have decided that losing high bits or a fraction is acceptable, or you have already checked the range.

Do not add a cast only to silence `possible lossy conversion`. That warning is the compiler telling you information may disappear.

`(int) count` is legal and does nothing useful: the type is already `int`. Prefer casts that change the type for a reason.

There is no cast between `boolean` and any numeric type. `(boolean) 1` and `(int) true` are illegal.

### 4.6 `byte` to `char` widens, then narrows

JLS §5.1.4: the only **widening and narrowing** primitive conversion is `byte` to `char`.

1. The `byte` widens to `int` (sign-extended).
2. That `int` narrows to `char` (low 16 bits).

A negative `byte` therefore becomes a large `char` code, not a negative character. This chapter’s ordinary `char` work uses `'A'` and `(int) letter`. The `byte` to `char` path matters when binary data meets text.

### 4.7 Numeric promotion in arithmetic

JLS §5.6: operands of numeric operators are promoted to a common type before the operation.

**Binary numeric promotion** for `+`, `-`, `*`, `/`, `%`:

1. If either operand is `double`, both become `double`.
2. Otherwise if either is `float`, both become `float`.
3. Otherwise if either is `long`, both become `long`.
4. Otherwise both become `int`.

That last rule is why `byte + byte` is an `int`, and why `char + 1` is an `int`.

```java
byte left = 10;
byte right = 20;
int byteSum = left + right;     // 30
byte broken = left + right;     // compile error
byte narrowed = (byte) (left + right);
```

Unary numeric promotion also turns a lone `byte`, `short`, or `char` operand of unary `-` into `int`.

Promotion is why Chapter 04 said `byte` and `short` arithmetic is not done in 8 or 16 bits. Overflow of `int` can still happen after promotion if the `int` result is huge; ordinary `byte` values added together stay well inside `int`.

### 4.8 Compound assignment includes a hidden cast

JLS §15.26.2: `E1 op= E2` is equivalent to `E1 = (T) ((E1) op (E2))`, where `T` is the type of `E1`. `E1` is evaluated only once.

```java
byte left = 10;
left += 20;        // compiles: equivalent to left = (byte) (left + 20)
left = left + 20;  // compile error: left + 20 is an int
```

The Verified program uses `left += 20` and prints `30`. The hidden cast is convenient and also a place where a large right-hand value can narrow silently. Prefer `left = left + 20` with an explicit plan, or keep the sum in an `int`, when the range matters.

Chapter 08 deepens `+=` with the other assignment operators. This chapter needs the conversion rule.

### 4.9 Parsing text is not a primitive cast

`"42"` is a `String`. `int n = "42";` is a compile error. `(int) "42"` is also illegal: a primitive cast cannot convert a `String`.

`Integer.parseInt("42")` is a library method. It reads a signed decimal `int` from the whole string and returns that `int`.

```java
int parsed = Integer.parseInt("42");
```

The whole string must be a valid `int`. `"12x"` throws `NumberFormatException`. `null` and `""` also throw. Values outside the `int` range throw.

`parseInt` is the conversion from decimal text to `int`. `+` with a string does the opposite conversion, number to text. They are not interchangeable.

[Chapter 12](12-console-input-and-output.md) reads console input, which often arrives as text. This chapter teaches the parse step those programs need.

### 4.10 False friends

| Idea | Habit from some other languages | Java |
|------|----------------------------------|------|
| Narrowing assignment | often allowed with a warning | compile error unless a fitting constant, or you write a cast |
| Cast of out-of-range int | implementation-defined in some languages | Java keeps the low bits; the conversion never throws |
| `(int) 3.9` | sometimes rounds | truncates toward zero: `3` |
| `"42"` as a number | sometimes coerced | illegal; use `Integer.parseInt` |
| `byte + byte` | may stay `byte` | promotes to `int` |
| `true` as `1` | common | illegal; no boolean/numeric conversion |

## 5. Mechanism and Execution Flow

For `long widened = count;` when `count` is `int`:

1. The compiler sees assignment of `int` to `long`.
2. That is a widening primitive conversion.
3. At run time the 32-bit value is sign-extended to 64 bits.
4. No cast is required. The value is unchanged.

For `byte narrowed = (byte) 128;`:

1. The cast requests a narrowing conversion from `int` to `byte`.
2. The runtime keeps the low 8 bits of `128`.
3. Those bits are `10000000`, stored as `byte` value `-128`.

For `int truncated = (int) 3.9;`:

1. The cast requests `double` to `int`.
2. `3.9` is rounded toward zero to `3`.
3. `3` fits in `int`, so that is the result.

For `byteSum = left + right` when both are `byte`:

1. Binary numeric promotion converts both operands to `int`.
2. The addition is an `int` addition.
3. The result type is `int`. Storing it in a `byte` needs a cast.

For `left += 20`:

1. The current `byte` value is saved.
2. `20` is added after promotion to `int`.
3. The `int` result is cast back to `byte` and stored.

For `Integer.parseInt("42")`:

1. The method reads the characters of the string.
2. If they form a signed decimal `int`, that `int` is returned.
3. Otherwise it throws `NumberFormatException`.

```mermaid
flowchart TD
  value[Numeric value]
  target{Target type}
  widen[Widening: no cast]
  fitConst{Fitting int/short/char/byte constant?}
  narrowConst[Constant narrowing allowed]
  needCast[Cast required]
  lose[May lose bits or fraction]
  value --> target
  target -->|wider or same| widen
  target -->|narrower| fitConst
  fitConst -->|yes| narrowConst
  fitConst -->|no| needCast --> lose
```

Read the diagram from top to bottom. A wider target usually needs no cast. A narrower target is allowed without a cast only for a fitting constant. Otherwise a cast is required, and the conversion may lose information.

### 5.1 Internal note (JLS, labeled)

Primitive widening and narrowing are language conversions, not library calls. The JLS specifies sign-extension, zero-extension of `char`, low-bit narrowing, and toward-zero floating-to-integer conversion. Those rules are not HotSpot accidents.

`Integer.parseInt` is a Java SE API. Its failure mode is `NumberFormatException`, not a compile error.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Conversion** | Changing a value from one type to another |
| **Target type** | The type a context expects |
| **Widening** | Conversion to a type that can hold every source value; some widenings still lose floating-point precision |
| **Narrowing** | Conversion to a type that cannot hold every source value |
| **Cast** | Explicit conversion written `(TargetType) value` |
| **Constant expression** | An expression whose value the compiler can compute, such as `100` |
| **Numeric promotion** | Widening operands to a common type before a numeric operator runs |
| **Compound assignment** | An operator such as `+=` that computes and stores, with an implicit cast to the variable type |
| **parseInt** | Library conversion from decimal text to `int` |

## 7. Syntax and Language Rules

```java
long widened = count;                 // int to long, no cast
byte small = 100;                     // fitting int constant
byte narrowed = (byte) 128;           // explicit narrowing
int truncated = (int) 3.9;            // toward zero
int sum = leftByte + rightByte;       // bytes promote to int
leftByte += 20;                       // hidden cast back to byte
int parsed = Integer.parseInt("42");  // text to int
```

- Widening assignment needs no cast. It can still lose floating-point precision.
- Narrowing assignment of a non-constant, or of a constant that does not fit, needs a cast.
- A primitive narrowing cast never throws. It may change the value.
- `byte`, `short`, and `char` arithmetic promotes to `int`.
- `+=` includes a cast back to the variable type.
- `String` does not convert to `int` by assignment or primitive cast.
- `boolean` does not convert to or from numeric types.

## 8. Step-by-Step Examples

### 8.1 Widening, narrowing, promotion, and parsing (Verified)

File: `examples/02-fundamentals/07-type-conversion-casting/TypeConversionCasting.java`

```powershell
cd examples\fundamentals\type-conversion-casting
javac TypeConversionCasting.java
java TypeConversionCasting
```

**Verified** output on Oracle JDK 21.0.9:

```text
widened=42
intToFloatLoss=-46
smallByte=100
byte128=-128
byte255=-1
doubleToInt=3
negDoubleToInt=-3
letterCode=65
nextLetter=B
byteSum=30
leftAfterPlusEquals=30
parsed=42
parsedPlusOne=43
```

How to read the important lines:

- `widened=42` is lossless `int` to `long`.
- `intToFloatLoss=-46` is the JLS example: `int` to `float` rounded, then the difference after converting back.
- `smallByte=100` is constant narrowing that fits.
- `byte128=-128` and `byte255=-1` keep the low 8 bits.
- `doubleToInt=3` and `negDoubleToInt=-3` truncate toward zero.
- `letterCode=65` is `char` to `int` widening.
- `nextLetter=B` is `(char) ('A' + 1)`.
- `byteSum=30` stores the promoted `int` sum in an `int`.
- `leftAfterPlusEquals=30` shows `+=` compiling for a `byte`.
- `parsed=42` is `Integer.parseInt("42")`. `parsedPlusOne=43` shows the result is a real `int`.

### 8.2 `int` variable to `byte` without a cast (Compile-verified error)

`BrokenIntVariableToByte.java` assigns an `int` variable holding `100` to a `byte`.

**Compile-verified** `javac` output:

```text
BrokenIntVariableToByte.java:12: error: incompatible types: possible lossy conversion from int to byte
        byte small = value;
                     ^
1 error
```

`100` fits, but `value` is not a constant expression. Write `(byte) value` only if narrowing is intended.

### 8.3 `byte + byte` stored in a `byte` (Compile-verified error)

`BrokenBytePlusByte.java` assigns `left + right` to a `byte`.

**Compile-verified** `javac` output:

```text
BrokenBytePlusByte.java:13: error: incompatible types: possible lossy conversion from int to byte
        byte sum = left + right;
                        ^
1 error
```

The sum is an `int`. Store it in an `int`, or cast if a `byte` result is required.

### 8.4 `String` assigned to `int` (Compile-verified error)

`BrokenStringToInt.java` writes `int n = "42";`.

**Compile-verified** `javac` output:

```text
BrokenStringToInt.java:10: error: incompatible types: String cannot be converted to int
        int n = "42";
                ^
1 error
```

Quotes make text. Parse the text if it holds digits.

### 8.5 `parseInt` of invalid text (Verified runtime failure)

`BadParseInt.java` calls `Integer.parseInt("12x")`.

**Verified** runtime output on the same JDK:

```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "12x"
	at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
	at java.base/java.lang.Integer.parseInt(Integer.java:662)
	at java.base/java.lang.Integer.parseInt(Integer.java:778)
	at BadParseInt.main(BadParseInt.java:14)
```

The program compiled. The failure happened while `java` ran it. `"12x"` is not a complete decimal `int`.

### 8.6 Checked range before narrowing (Illustrative)

```java
int value = 100;
byte stored;
if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
    stored = (byte) value;
}
```

Module 03 teaches `if`. The idea belongs here: a cast does not check the range. Check first when loss is not acceptable.

`Byte.MIN_VALUE` is `-128`. `Byte.MAX_VALUE` is `127`.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| `byte b = intVariable;` | Compile error, even if the current value fits |
| Adding a cast only to silence the compiler | The value may change, as `(byte) 128` becomes `-128` |
| Expecting `(int) 3.9` to be `4` | Toward-zero truncation yields `3` |
| Expecting a narrowing cast to throw | Primitive narrowing never throws |
| `byte sum = left + right;` | `left + right` is an `int` |
| `left = left + 20;` for a `byte` | The sum is an `int`; `left += 20` compiles because of the hidden cast |
| `int n = "42";` | `String` is not an `int` |
| `(int) true` | No conversion between `boolean` and numbers |
| Treating `int` to `float` as always exact | Large `int` values can lose precision |

## 10. Edge Cases and Limitations

- **`(byte) 128` is `-128`.** The low 8 bits of 128 are the `byte` minimum.
- **`(char) -1` is `'\uffff'`.** Narrowing keeps the low 16 bits.
- **`(int) Double.NaN` is `0`.** `(int) Double.POSITIVE_INFINITY` is `Integer.MAX_VALUE`.
- **Widening after a narrowing cast does not restore lost bits.** `(int) (byte) 128` is `-128`, not `128`.
- **`parseInt` does not skip leftover text.** `"42 "` with a trailing space throws. `strip()` the text first if spaces are allowed.
- **`parseInt` rejects values outside `int`.** Use `Long.parseLong` for larger whole numbers.
- **Compound assignment can hide overflow of the narrow type.** `byte` `+=` still wraps into 8 bits after the hidden cast.
- **Reference casts are a different mechanism.** `(String) object` may throw `ClassCastException`. Module 10 teaches that. Primitive casts do not throw.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Automatic widening | Everyday `int` to `long` stays simple | `int` to `float` looks safe and can round |
| Constant narrowing | `byte b = 100;` stays readable | Easy to think all fitting values convert automatically |
| Required cast for other narrowing | Loss is visible in source | Casts can hide loss if used casually |
| Low-bit narrowing, no exception | Matches two’s-complement hardware | Bugs stay quiet |
| Toward-zero float-to-int | Predictable, matches many integer conversions | Not rounding to nearest |
| Promotion of `byte` arithmetic to `int` | Avoids tiny-type overflow in the operator | Result cannot be stored back in `byte` without a cast |
| `parseInt` for text | Explicit, rejects junk | Throws on bad input |

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | C | Python 3 | Java |
|-------|---|----------|------|
| Narrowing assignment | often implicit | `int` is unbounded; conversion is explicit with `int()` | implicit only for fitting constants; otherwise a cast |
| Out-of-range integer cast | implementation-defined historically | N/A for unbounded `int` | low bits kept; never throws |
| `"42"` to number | `atoi` / `strtol` | `int("42")` | `Integer.parseInt("42")` |
| Boolean/numeric mix | common | `True` equals `1` | illegal |

Java’s required cast is a readability tool. It does not make the conversion safe. Range checks remain the programmer’s job.

## 13. Real-World Use Cases

- A file size that starts as `int` bytes is widened to `long` before multiplying by a count.
- A protocol field stored in a `byte` is widened to `int` before arithmetic.
- A percentage computed as `double` is cast to `int` only after deciding that truncation is acceptable.
- User input `"42"` becomes an `int` with `parseInt`, and bad input is rejected when parsing throws.
- Image or binary data uses `byte` values; converting a negative `byte` to an unsigned 0–255 view needs an explicit mask or `Byte.toUnsignedInt`. That API is a later library detail; the widening/sign-extension rule is the language fact.

## 14. Revision and Mastery

Track B:

1. Why can widening from `int` to `float` lose information if widening is supposed not to lose magnitude?
2. Why does `byte b = 100;` compile while `byte b = value;` does not?
3. Why is `(byte) 255` equal to `-1`?
4. Why does `(int) -3.9` equal `-3` rather than `-4`?
5. Why is `left + right` an `int` when both operands are `byte`?
6. Why does `left += 20` compile for a `byte`?
7. Why is `Integer.parseInt` not a cast?

## 15. Exercises

### Beginner

1. Does `long widened = 42;` need a cast?
2. Compile and run `TypeConversionCasting`. What do `byte128` and `doubleToInt` print?
3. Why does `int n = "42";` fail to compile?

### Intermediate

4. Why does `byte small = value;` fail when `value` is an `int` holding `100`?
5. What does `(int) 3.9` produce, and why is it not `4`?
6. Run `BadParseInt`. Which exception is thrown?

### Advanced

7. After `int big = 1234567890; float approx = big;`, why is `big - (int) approx` not `0`?
8. A `byte` field must receive an `int` from user input. What two steps should happen before the value is stored?

## 16. Solutions and Discussion

1. No. `42` is an `int`, and `int` to `long` is widening.
2. `byte128=-128` and `doubleToInt=3`. The cast to `byte` keeps low bits. The cast to `int` truncates toward zero.
3. `"42"` is a `String`. Assignment does not parse decimal text.
4. `value` is a variable, not a constant expression. The compiler cannot treat it as a fitting constant.
5. `3`. Floating-point to integer conversion rounds toward zero, so the fraction is discarded.
6. `NumberFormatException`. `"12x"` is not a complete decimal `int`.
7. `float` cannot represent every `int` exactly. `1234567890` rounds, and converting back does not recover the original bits.
8. Check that the `int` is between `Byte.MIN_VALUE` and `Byte.MAX_VALUE`, then cast. The cast alone does not reject out-of-range values.

## 17. Interview Questions

1. **What is the difference between widening and narrowing?**  
   Widening converts to a type that can hold every source value’s magnitude. Some widenings, such as `int` to `float`, can still lose precision. Narrowing converts to a type that cannot hold every source value, and may lose information.

2. **Does a primitive narrowing cast throw on overflow?**  
   No. Integer narrowing keeps the low bits. Floating-point to integer truncates toward zero.

3. **Why is `byte b = 10 + 20;` legal while `byte b = x + y;` is not, when `x` and `y` are bytes?**  
   `10 + 20` is a constant that fits in a `byte`. `x + y` is an `int` expression after promotion.

4. **How do you convert `"42"` to an `int`?**  
   `Integer.parseInt("42")`. Assignment and primitive casts cannot convert a `String` to an `int`.

## 18. Chapter Summary

- Conversions change types. Widening usually needs no cast. Some widenings to floating-point still lose precision.
- Narrowing needs a cast unless a constant fits in `byte`, `short`, or `char`. Narrowing can keep low bits or truncate a fraction, and it does not throw.
- `byte`, `short`, and `char` arithmetic promotes to `int`. `+=` casts back to the variable type.
- `"42"` is text. `Integer.parseInt` converts decimal text to `int` and throws on bad input.
- The Verified program shows widening, narrowing, promotion, `+=`, and parsing. The broken files show the three compile errors. `BadParseInt` shows the runtime parse failure.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Operators, precedence, and `+=` with other operators | [Chapter 08](08-operators-and-expressions.md) |
| `if` range checks | Module 03 |
| Boxing and unboxing | [Chapter 13](13-wrapper-types-and-boxing.md) |
| Reference casts and `ClassCastException` | Module 10 |
| Console input of numeric text | [Chapter 12](12-console-input-and-output.md) |
| Exceptions in depth | Module 14 |

Next chapter: [08-operators-and-expressions.md](08-operators-and-expressions.md).

## 20. References and Further Reading

- [JLS Java SE 21, Chapter 5 Conversions and Contexts](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)
- [JLS §5.1.2 Widening Primitive Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.2)
- [JLS §5.1.3 Narrowing Primitive Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.3)
- [JLS §5.2 Assignment Contexts](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.2)
- [JLS §5.6 Numeric Contexts](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.6)
- [JLS §15.26.2 Compound Assignment Operators](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.26.2)
- [JDK 21 `Integer.parseInt`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Integer.html#parseInt(java.lang.String))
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

- Performance → conversion cost is negligible next to correctness; no benchmarks.
- Security → hostile numeric text is named as a `parseInt` failure; injection waits for later modules.
- Reference conversions and boxing → Module 10 and Chapter 13.
- Full `if` syntax → Module 03; the range-check snippet is Illustrative and labeled.
- Shift and bitwise conversions → Chapter 08 / later bit chapters.
