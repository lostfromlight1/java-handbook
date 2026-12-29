# Numeric Types and Overflow

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 04 — Numeric Types and Overflow  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/04-numeric-types-overflow/NumericTypesOverflow.java` compiled and ran, and `IntegerDivideByZero.java` produced the recorded runtime exception, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Use `int`, `long`, and `double` as the ordinary numeric types, and say why `byte`, `short`, and `float` are narrower tools.
- Predict **integer overflow**: Java integer operators wrap and do not throw.
- Use `Math.addExact` when overflow must be reported.
- Distinguish **integer division** from **floating-point division**, including truncation toward zero and remainder `%`.
- Explain integer division by zero versus floating-point division by zero.
- Explain why `0.1 + 0.2` is not exactly `0.3` in `double`, and why money-like decimals belong in `BigDecimal` built from strings.
- Recognize `Infinity`, `NaN`, and the fact that `NaN == NaN` is false.

## 2. Prerequisites

- [02-primitive-types.md](02-primitive-types.md) — `int`, `long`, `double`, ranges
- [03-literals-and-variables.md](03-literals-and-variables.md) — numeric literals, `L` and `f` suffixes

Refreshers used here:

- `==` compares primitive values. Chapter 08 teaches operators in depth.
- A **cast** is `(TargetType) value`. Chapter 02 introduced the spelling.
- `+` between a string and a number builds printable text.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- `+`, `-`, `*`, `/`, and `%` are arithmetic operators. `%` is the remainder.
- An **import** names a type from another package: `import java.math.BigDecimal;`
- `new BigDecimal("0.1")` constructs a `BigDecimal` object from decimal text.
- `tenth.add(fifth)` calls a method that returns the sum. `BigDecimal` values are objects, so `+` is not the decimal-add operator for them.
- `try { ... } catch (ArithmeticException overflow) { ... }` runs the first block and, if that exception occurs, runs the catch block. Module 14 teaches exceptions. This chapter uses `try` / `catch` only to observe `Math.addExact`.
- A **stack trace** is the runtime report of an uncaught exception: exception type, message, and the method and line.

`java.math` APIs beyond this “why `BigDecimal`” sketch are Module 20.

## 3. Why This Concept Exists

Chapter 02 said `int` is 32-bit and `double` is the ordinary fraction type. Those facts become bugs when arithmetic leaves the range or when `/` silently drops a fraction.

Three failures show up immediately:

1. `Integer.MAX_VALUE + 1` becomes a negative number, with no error.
2. `5 / 2` is `2`, not `2.5`.
3. `0.1 + 0.2` is not exactly `0.3`.

A type is not only a range. It also decides how operators behave when the mathematical result does not fit, or cannot be represented exactly.

## 4. Conceptual Explanation

### 4.1 Ordinary numeric choices

| Need | Ordinary type | Why |
|------|---------------|-----|
| Counts, indexes, most whole numbers | `int` | 32-bit; default integer type |
| Values that may pass about two billion | `long` | 64-bit |
| Ordinary fractional values | `double` | 64-bit IEEE 754 |
| Decimal money or exact base-10 fractions | `BigDecimal` | Not a primitive; decimal arithmetic |
| Compact 8-bit or 16-bit storage | `byte` / `short` | Rare in new application arithmetic |
| Memory-tight 32-bit floats | `float` | Less precision than `double` |

`byte` and `short` arithmetic is promoted to `int` before `+`, `-`, `*`, `/`, or `%`. Adding two `byte` values produces an `int`. That promotion rule matters in Chapter 07 and Chapter 08. This chapter’s overflow examples use `int` and `long`.

### 4.2 Integer overflow wraps

JLS §4.2.2: the integer operators do not indicate overflow or underflow in any way.

If the mathematical result does not fit in the result type, Java keeps the low bits of the two’s-complement result. For `int`, that means a 32-bit wrap:

- `Integer.MAX_VALUE + 1` becomes `Integer.MIN_VALUE`
- `Integer.MIN_VALUE - 1` becomes `Integer.MAX_VALUE`

The Verified program printed exactly those wraps.

`1_000_000 * 1_000_000` is `1_000_000_000_000`, which does not fit in an `int`. The `int` product printed `-727379968`. The same multiply with a `long` operand printed `1000000000000`.

Overflow is silent. A counter that wraps can look like a logic bug. If overflow must fail, use the exact methods:

```java
Math.addExact(a, b)
Math.subtractExact(a, b)
Math.multiplyExact(a, b)
```

Those methods throw `ArithmeticException` when the `int` or `long` result does not fit. The Verified program caught that exception from `Math.addExact(Integer.MAX_VALUE, 1)`.

An out-of-range **literal** is different: `3000000000` without `L` is a compile error, because that spelling cannot be an `int` literal. A constant **expression** such as `Integer.MAX_VALUE + 1` still compiles and wraps. Overflow of values at run time is the silent wrap.

### 4.3 Integer division and remainder

When both operands of `/` are integers, Java performs **integer division**. The fractional part is discarded toward zero:

- `5 / 2` is `2`
- `-5 / 2` is `-2`

`%` is the remainder of that division: `5 % 2` is `1`.

If either operand is a floating-point value, `/` is floating-point division: `5 / 2.0` is `2.5`.

A common bug is `(a / b) * b` for integers. That reconstructs `a` only when `a` is divisible by `b`.

### 4.4 Division by zero

Integer `/` or `%` by zero throws `ArithmeticException` at run time. The program `IntegerDivideByZero` compiled, then failed with:

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

Floating-point division by zero does not throw. `1.0 / 0.0` is `Infinity`. `0.0 / 0.0` is `NaN`.

Check integer divisors before dividing. Do not assume `/` always produces a number.

### 4.5 `double` is binary floating-point

`float` and `double` follow IEEE 754 binary formats. Many decimal fractions, including `0.1`, are repeating fractions in binary. The stored value is the nearest representable binary number, not the decimal you typed.

The Verified program printed:

```text
tenthPlusFifth=0.30000000000000004
tenthPlusFifthEq03=false
```

So `0.1 + 0.2 == 0.3` is false for these `double` literals.

This does **not** mean `double` is useless. It means `double` is the wrong tool when the contract is decimal exactness, especially money in major currency units. Prefer integer minor units, such as cents in a `long`, or `BigDecimal`.

Chapter 02 already named `Infinity` and `NaN`. Two more facts:

- `NaN` is unordered. `Double.NaN == Double.NaN` is `false`.
- Use `Double.isNaN(x)` to test NaN. That method is named here so the equality trap has a correct test. Full floating-point APIs can wait.

### 4.6 Why `BigDecimal` exists

`BigDecimal` is a class in `java.math`. It represents a decimal number with an integer unscaled value and a scale. You do not need the internal layout today. You need the reason it exists: decimal arithmetic that matches decimal writing.

```java
BigDecimal tenth = new BigDecimal("0.1");
BigDecimal fifth = new BigDecimal("0.2");
System.out.println(tenth.add(fifth));
```

The Verified program printed `bigDecimalSum=0.3`.

Build `BigDecimal` from a **string** or from an integer. `new BigDecimal(0.1)` would first store `0.1` as a `double`, so the inexact binary value would already be inside the decimal object. That constructor exists and is the wrong starting point for money.

`BigDecimal` is immutable: `add` returns a new object. It is slower and wordier than `double`. Use it when the extra exactness is the requirement.

### 4.7 Choosing a numeric type in practice

- Loop counters and list sizes: `int`
- Millisecond timestamps and many identifiers: `long`
- Measurements and graphics: often `double`
- Invoice totals in dollars and cents: `long` cents or `BigDecimal`, not `double`
- A product of two large `int` values: cast or assign one operand to `long` **before** multiplying, or use `Math.multiplyExact`

## 5. Mechanism and Execution Flow

For `intMaxPlusOne`:

1. `max` holds `2147483647`.
2. `max + 1` is computed as a 32-bit `int` addition.
3. The mathematical result `2147483648` does not fit.
4. The low 32 bits are kept, which is `-2147483648`.
5. No exception is thrown.

For `5 / 2`:

1. Both operands are `int`.
2. Integer division produces `2`.
3. The remainder `1` is discarded by `/` and returned by `%`.

For `0.1 + 0.2`:

1. Each literal is rounded to the nearest `double`.
2. The sum is rounded again.
3. The printed decimal is `0.30000000000000004`.

```mermaid
flowchart TD
  expr[Numeric expression]
  ints{Both operands integers?}
  intOp[Integer operation in int or long width]
  wrap[If result does not fit, wrap low bits]
  fp[Floating-point operation]
  round[Round to float or double]
  expr --> ints
  ints -->|yes| intOp --> wrap
  ints -->|no| fp --> round
```

Read the diagram from top to bottom. Integer overflow wraps. Floating-point overflow becomes infinity, and inexact decimals round. Those are different failure modes.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Overflow** | A result outside the representable range of the type |
| **Wrap** | Integer overflow that keeps the low bits instead of throwing |
| **Integer division** | `/` on two integers; fraction discarded toward zero |
| **Remainder** | `%` result paired with integer division |
| **IEEE 754** | Binary floating-point standard used by `float` and `double` |
| **Infinity** | Floating-point value beyond finite range |
| **NaN** | Not-a-Number floating-point result |
| **BigDecimal** | Decimal numeric class for exact base-10 arithmetic |

## 7. Syntax and Language Rules

```java
int wrapped = Integer.MAX_VALUE + 1;
long wide = 1_000_000L * 1_000_000L;
int quotient = 5 / 2;
int remainder = 5 % 2;
double exactish = 5 / 2.0;
BigDecimal sum = new BigDecimal("0.1").add(new BigDecimal("0.2"));
```

- Integer operators wrap on overflow.
- Integer `/` truncates toward zero.
- Integer `/` or `%` by zero throws `ArithmeticException`.
- Floating `/` by zero yields `Infinity` or `NaN`.
- `double` equality is a poor test for decimal fractions such as `0.1 + 0.2`.

## 8. Step-by-Step Examples

### 8.1 Overflow, division, `double`, and `BigDecimal` (Verified)

File: `examples/02-fundamentals/04-numeric-types-overflow/NumericTypesOverflow.java`

```powershell
cd examples\fundamentals\numeric-types-overflow
javac NumericTypesOverflow.java
java NumericTypesOverflow
```

**Verified** output on Oracle JDK 21.0.9:

```text
intMax=2147483647
intMaxPlusOne=-2147483648
intMinMinusOne=2147483647
millionSquaredInt=-727379968
millionSquaredLong=1000000000000
intDiv=2
negIntDiv=-2
intRem=1
doubleDiv=2.5
tenthPlusFifth=0.30000000000000004
tenthPlusFifthEq03=false
oneOverZeroDouble=Infinity
zeroOverZeroDouble=NaN
nanEqNan=false
bigDecimalSum=0.3
addExactOverflow=true
```

How to read the important lines:

- `intMaxPlusOne=-2147483648` is wrap, not a thrown error.
- `millionSquaredInt=-727379968` is the wrapped 32-bit product. `millionSquaredLong=1000000000000` is the mathematical product in 64 bits.
- `intDiv=2` and `negIntDiv=-2` show truncation toward zero.
- `doubleDiv=2.5` shows that one `double` operand changes `/`.
- `tenthPlusFifthEq03=false` is the binary-fraction trap.
- `oneOverZeroDouble=Infinity` and `zeroOverZeroDouble=NaN` are floating-point results, not exceptions.
- `nanEqNan=false` shows NaN is not equal to itself.
- `bigDecimalSum=0.3` is the decimal sum from string-built `BigDecimal` values.
- `addExactOverflow=true` means `Math.addExact` threw and the catch block ran.

### 8.2 Integer division by zero (Verified runtime failure)

`IntegerDivideByZero.java` evaluates `1 / 0`.

**Verified** runtime output on the same JDK:

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at IntegerDivideByZero.main(IntegerDivideByZero.java:10)
```

The program compiled. The failure happened while `java` ran it. That is a runtime exception, not a `javac` error.

### 8.3 Building `BigDecimal` from `double` (Illustrative)

```java
BigDecimal wrong = new BigDecimal(0.1);
```

This stores the already-rounded binary value of `0.1`. Prefer `new BigDecimal("0.1")` when the source of truth is decimal text.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Expecting `int` overflow to throw | Operators wrap |
| Multiplying two large `int` values and assigning to `long` | The multiply happens in `int` first, then widens the wrapped result |
| Writing `5 / 2` and expecting `2.5` | Integer division yields `2` |
| Using `double` for money | Decimal fractions may be inexact |
| Testing `0.1 + 0.2 == 0.3` | Often false |
| Dividing integers by zero and expecting `Infinity` | Throws `ArithmeticException` |
| Testing NaN with `==` | `NaN == NaN` is false |
| `new BigDecimal(0.1)` for a decimal tenth | Captures the `double` rounding |

## 10. Edge Cases and Limitations

- **`Integer.MIN_VALUE / -1`** overflows in two’s complement; the `int` result is `Integer.MIN_VALUE`. Remainder of that division is `0`. This is a JLS corner, not a reason to use `int` for hostile input without checks.
- **Widening after overflow does not repair the value.** `(long) (million * million)` still sees the wrapped `int` product.
- **`float` has less precision than `double`.** Prefer `double` unless a format requires `float`.
- **Printing a `double` is not a proof of exactness.**
- **`BigDecimal` division can be non-terminating**, such as `1/3`. Scale and rounding modes are Module 20.
- **`Math.addExact` helps detection; it does not change ordinary `+`.**

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Silent integer wrap | Fast, matches two’s-complement hardware | Overflow bugs stay quiet |
| `Math.addExact` | Overflow becomes an exception | Extra calls and handling |
| Integer `/` | Simple whole-number quotients | Dropped fractions surprise beginners |
| `double` | Fast, compact, good for many measurements | Binary rounding |
| `BigDecimal` | Decimal exactness | Verbose, slower, needs scale care |
| `long` cents | Exact money in minor units | Display must insert the decimal point |

## 12. Real-World Use Cases

- Pagination math uses `int` until counts can exceed the `int` range.
- Epoch milliseconds use `long`.
- A cart total of `19.99 + 0.01` should not be a `double` equality check.
- Sensor averages often use `double`.
- A retry counter that can overflow should use a wider type or an exact check.

## 13. Revision and Mastery

Track B:

1. Why does `Integer.MAX_VALUE + 1` print a negative number instead of throwing?
2. Why is `(long) (1_000_000 * 1_000_000)` not a safe repair?
3. Why is `-5 / 2` equal to `-2` rather than `-3`?
4. Why is `new BigDecimal("0.1")` safer than `new BigDecimal(0.1)` for decimal tenths?
5. Why is `Double.NaN == Double.NaN` false?

## 14. Exercises

### Beginner

1. What does `7 / 2` evaluate to? What does `7 / 2.0` evaluate to?
2. Compile and run `NumericTypesOverflow`. Which line shows `int` wrap after `MAX_VALUE + 1`?
3. Run `IntegerDivideByZero` and name the exception type.

### Intermediate

4. Why does `million * million` print a negative `int` in the Verified program?
5. Why is `(0.1 + 0.2) == 0.3` false?
6. A price is stored as `double dollars`. Name two safer representations.

### Advanced

7. You write `long product = 1_000_000 * 1_000_000;`. What is stored, and how do you get `1000000000000`?
8. When would you choose `Math.addExact` instead of ordinary `+`?

## 15. Solutions and Discussion

1. `7 / 2` is `3` because both operands are `int`. `7 / 2.0` is `3.5` because one operand is `double`.
2. `intMaxPlusOne=-2147483648`.
3. `ArithmeticException`, message `/ by zero`.
4. The mathematical product `1000000000000` does not fit in 32 bits, so the `int` multiply wraps.
5. `0.1`, `0.2`, and `0.3` are not all exact `double` values, and the sum rounds to a nearby binary value.
6. `long` cents, or `BigDecimal` built from decimal strings.
7. The `int` multiply wraps first, so `product` becomes the widened wrapped value. Write `1_000_000L * 1_000_000L` so the multiply is a `long` multiply.
8. When overflow is an error in the domain, not a wrap you intend. Counters that must stay in range are a typical case.

## 16. Interview Questions

1. **What happens on `int` overflow in Java?**  
   The integer operators wrap using the low bits. They do not throw.

2. **What is `5 / 2` in Java?**  
   `2`, because both operands are integers.

3. **Why is `BigDecimal` used for money?**  
   `double` is binary floating-point and cannot represent every decimal fraction exactly. `BigDecimal` supports decimal arithmetic.

## 17. Chapter Summary

- `int`, `long`, and `double` are the ordinary numeric types. `BigDecimal` is the decimal object type.
- Integer overflow wraps. `Math.addExact` throws instead.
- Integer division truncates toward zero. Integer division by zero throws. Floating division by zero yields `Infinity` or `NaN`.
- `0.1 + 0.2` is not exactly `0.3` in `double`. Build `BigDecimal` from strings when decimal exactness matters.
- The Verified program shows wrap, division, floating-point traps, and a decimal sum. The divide-by-zero program shows the runtime exception.

## 18. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `boolean`, `char`, Unicode | [Chapter 05](05-booleans-chars-and-unicode.md) |
| Strings | [Chapter 06](06-strings-introduction.md) |
| Casts and promotions in depth | [Chapter 07](07-type-conversion-and-casting.md) |
| Operators and precedence | [Chapter 08](08-operators-and-expressions.md) |
| `java.math` APIs | Module 20 |
| Exceptions in depth | Module 14 |

Next chapter: [05-booleans-chars-and-unicode.md](05-booleans-chars-and-unicode.md).

## 19. References and Further Reading

- [JLS Java SE 21, §4.2.2 Integer Operations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.2)
- [JLS §4.2.3 Floating-Point Types, Formats, and Values](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.3)
- [JLS §15.17.2 Division Operator](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.17.2)
- [JDK 21 `BigDecimal`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html)
- [JDK 21 `Math.addExact`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#addExact(int,int))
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

- Performance → `BigDecimal` cost is named; microbenchmarks are out of scope.
- Security → hostile divisors are covered as a correctness check, not a security chapter.
- Language comparisons → appendix later.
- Full `BigDecimal` scale and rounding API → Module 20.
- Bit-level IEEE layouts → later numeric / JVM depth.
