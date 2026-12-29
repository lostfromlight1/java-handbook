# Operators and Expressions

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 08 — Operators and Expressions  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/08-operators-expressions/OperatorsExpressions.java` compiled and ran, and the two broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define an **expression**, an **operator**, and an **operand**, and say that an expression produces a value.
- Use arithmetic operators `+`, `-`, `*`, `/`, and `%`, including integer division and remainder sign.
- Use comparison operators `<`, `>`, `<=`, `>=`, `==`, and `!=`, and remember that they produce `boolean` values.
- Use logical `&&`, `||`, and `!`, and distinguish short-circuit `&&` / `||` from eager boolean `&` / `|`.
- Use assignment `=` and compound assignment such as `+=`, and explain that assignment is itself an expression.
- Predict prefix `++n` versus postfix `n++`.
- Read the conditional operator `condition ? a : b`.
- Apply **precedence** and parentheses, and distinguish precedence from left-to-right **evaluation order**.

## 2. Prerequisites

- [04-numeric-types-and-overflow.md](04-numeric-types-and-overflow.md) — integer division, remainder, wrap
- [05-booleans-chars-and-unicode.md](05-booleans-chars-and-unicode.md) — `&&`, `||`, `!`, short-circuit
- [06-strings-introduction.md](06-strings-introduction.md) — `+` concatenation, `equals` versus `==`
- [07-type-conversion-and-casting.md](07-type-conversion-and-casting.md) — numeric promotion, `+=` hidden cast

Refreshers used here:

- A **type** decides which operations are legal.
- `=` stores a value. It is not mathematical equality.
- Integer `/` truncates toward zero. Integer `/` or `%` by zero throws.
- `String` content is compared with `equals`. `==` on references tests identity.
- `byte` arithmetic promotes to `int`. `+=` includes a hidden cast back to the variable type.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- `++` and `--` increment and decrement a numeric variable by 1.
- `condition ? a : b` is the **conditional operator**. It yields `a` or `b`.
- Parentheses group part of an expression.

Control-flow statements such as `if` and `while` are Module 03. This chapter evaluates boolean expressions without those statements. Shift operators and bit tricks are deferred.

## 3. Why This Concept Exists

Values sit in variables. Work happens in **expressions**: `2 + 3 * 4`, `count > 5`, `ready && done`, `count += 1`.

Three failures show up immediately:

1. `2 + 3 * 4` is `14`, not `20`, because `*` binds tighter than `+`.
2. `boolean same = count = 5;` does not compile. `=` stores an `int`. `==` asks whether two values are equal.
3. `false && (rightRan = true)` leaves `rightRan` false, because `&&` skips the right operand.

Operators are the verbs of expressions. Precedence decides grouping. Evaluation order decides which operand runs first. Mixing those ideas produces wrong numbers and skipped side effects.

## 4. Conceptual Explanation

### 4.1 Expressions produce values

An **expression** is code that produces a value. `42`, `count`, `count + 1`, and `count > 5` are expressions.

An **operator** is a symbol that computes a new value from one or more **operands**. In `count + 1`, `+` is the operator and `count` and `1` are operands.

A **statement** performs an action, often ending with `;`. Chapter 14 deepens statements versus expressions. This chapter needs the usable split: `count + 1` is an expression; `count = count + 1;` is a statement whose right-hand side is an expression.

Useful mental model: an expression is a question Java can answer with a typed value. `2 + 3 * 4` answers `14`. `count > 5` answers `true` or `false`.

### 4.2 Arithmetic operators

| Operator | Meaning | Example | Result |
|----------|---------|---------|--------|
| `+` | add, or concatenate if a `String` is present | `2 + 3` | `5` |
| `-` | subtract, or unary minus | `5 - 2`, `-5` | `3`, `-5` |
| `*` | multiply | `3 * 4` | `12` |
| `/` | divide | `5 / 2` | `2` for integers |
| `%` | remainder | `5 % 2` | `1` |

Chapter 04 taught integer division, wrap, and division by zero. This chapter adds the remainder identity and sign rule.

JLS §15.17.3: for integers, `(a / b) * b + (a % b)` equals `a`. The remainder can be negative only if the dividend is negative. The Verified program prints `negRem=-1` for `-5 % 2`.

`%` also works on floating-point values. That floating remainder is **not** the IEEE 754 remainder. `Math.IEEEremainder` is the library form. Ordinary code uses `%` mainly on integers.

Unary `+` and `-` apply to one operand. `-count` negates. Unary `+` is rare.

### 4.3 Comparison operators

| Operator | Meaning |
|----------|---------|
| `<` | less than |
| `>` | greater than |
| `<=` | less than or equal |
| `>=` | greater than or equal |
| `==` | equal |
| `!=` | not equal |

Comparisons produce `boolean`. `1 < 2` is `true`. It is not `1`. `int less = 1 < 2;` is a compile error.

For primitives, `==` compares values. For references, `==` compares identity. Chapter 06 taught that `String` content uses `equals`.

`char` values compare by their UTF-16 codes. `'A' < 'B'` is `true` because 65 is less than 66.

Floating-point `==` is a poor test for rounded decimals. Chapter 04 showed `(0.1 + 0.2) == 0.3` is false. `NaN == NaN` is also false.

JLS §15.7.3: `!(x < y)` is not always the same as `x >= y` when `x` or `y` is `NaN`. Both comparisons involving `NaN` are false, so the rewritten form can change the result.

`instanceof` is also a comparison-family operator. Module 10 teaches it with types.

### 4.4 Logical operators

Chapter 05 taught `&&`, `||`, and `!`.

| Operator | Meaning | Evaluation |
|----------|---------|------------|
| `&&` | conditional and | skips the right operand if the left is `false` |
| `\|\|` | conditional or | skips the right operand if the left is `true` |
| `!` | not | always evaluates its operand |
| `&` | eager and, or bitwise and | always evaluates both operands |
| `\|` | eager or, or bitwise or | always evaluates both operands |
| `^` | exclusive or | `true` when the boolean operands differ |

On `boolean` operands, `&` and `|` compute the same truth values as `&&` and `||`, except they never skip the right side. The Verified program uses that difference:

- `false && (rightRan = true)` leaves `rightRan` false
- `false & (rightRan = true)` sets `rightRan` true

Prefer `&&` and `||` for ordinary boolean logic. Use `&` or `|` only when both sides must run.

On integer operands, `&`, `|`, and `^` are bitwise operators. Bit tricks are deferred. This chapter needs the distinction so `&` is not mistaken for `&&`.

### 4.5 Assignment operators

`=` stores the right-hand value in the left-hand variable. Chapter 03 taught declaration, initialization, and assignment.

Assignment is also an **expression**. `stored = 9` yields `9`. That is why `int yielded = stored = 9;` stores `9` in both variables.

Do not write `count = 5` when you mean `count == 5`. The first stores. The second compares.

Compound assignment operators include `+=`, `-=`, `*=`, `/=`, and `%=`. Chapter 07 taught that `E1 op= E2` is equivalent to `E1 = (T) ((E1) op (E2))`, except `E1` is evaluated only once.

```java
count += 3; // count = count + 3, with a cast back to count's type
```

`+=` also concatenates when the left side is a `String`.

Assignment operators group right to left: `a = b = 1` stores `1` in `b`, then in `a`.

### 4.6 Increment and decrement

`++` adds 1. `--` subtracts 1. The operand must be a variable, not a literal. `5++` is illegal.

| Form | Name | Value of the expression | Variable afterwards |
|------|------|-------------------------|---------------------|
| `++n` | prefix increment | new value | incremented |
| `n++` | postfix increment | old value | incremented |
| `--n` | prefix decrement | new value | decremented |
| `n--` | postfix decrement | old value | decremented |

The Verified program starts `n` at `1`:

- `++n` prints `2`, then `n` is `2`
- `n++` prints `2`, then `n` is `3`

Prefer a lone `n++;` statement when you only need the variable updated. Mixing postfix increment into a larger expression is a common source of off-by-one confusion.

`++` on a `byte` still includes the narrowing store from Chapter 07. The increment promotes, adds, then narrows back.

### 4.7 Conditional operator

JLS §15.25: `condition ? a : b` evaluates `condition`. If it is `true`, only `a` is evaluated. If it is `false`, only `b` is evaluated. The unused branch is skipped.

```java
String label = (count > 5) ? "big" : "small";
```

The first operand must be `boolean` or `Boolean`. The two result expressions must be compatible enough to produce one result type.

The operator is right-associative: `a ? b : c ? d : e` means `a ? b : (c ? d : e)`. Nested conditionals become hard to read quickly. Module 03’s `if` / `else` is usually clearer for multi-way choices.

### 4.8 Precedence

**Precedence** decides grouping when parentheses are absent. Higher precedence binds first.

| Higher to lower | Operators |
|-----------------|-----------|
| postfix | `n++`, `n--` |
| unary | `++n`, `--n`, `+n`, `-n`, `!`, `~` (`~` flips integer bits; bit operations are deferred) |
| multiplicative | `*`, `/`, `%` |
| additive | `+`, `-` |
| shift | `<<`, `>>`, `>>>` |
| relational | `<`, `>`, `<=`, `>=` |
| equality | `==`, `!=` |
| bitwise / eager and | `&` |
| exclusive or | `^` |
| bitwise / eager or | `\|` |
| conditional and | `&&` |
| conditional or | `\|\|` |
| conditional | `? :` |
| assignment | `=`, `+=`, `-=`, and the other compound forms |

`2 + 3 * 4` groups as `2 + (3 * 4)` and equals `14`. `(2 + 3) * 4` equals `20`.

`count > 5 && done` groups as `(count > 5) && done` because comparison binds tighter than `&&`.

Parentheses are the reliable way to show intent. When an expression needs a precedence puzzle to be understood, add parentheses.

Shift operators appear in the table so the ranking is complete. Their bit-level meaning and interview tricks are deferred.

### 4.9 Evaluation order is not precedence

JLS §15.7: operands appear to be evaluated **from left to right**. Precedence decides which operator is applied to which operands. It does not reverse left-to-right evaluation.

```java
int i = 2;
int j = (i = 3) * i; // 9, because the left operand stores 3 before the right i is read
```

The JLS recommends not depending on subtle side-effect order. Keep expressions simple. One side effect per expression is a good habit.

`&&`, `||`, and `? :` are the exceptions that may skip an operand. All other operators evaluate both operands.

### 4.10 False friends

| Idea | Habit from some other languages | Java |
|------|----------------------------------|------|
| `=` versus `==` | sometimes confused | `=` stores; `==` compares |
| `2 + 3 * 4` | same in most languages | `14`; `*` before `+` |
| `%` of a negative | language-specific | sign follows the dividend: `-5 % 2` is `-1` |
| `&` versus `&&` | sometimes interchangeable | `&&` short-circuits; `&` does not |
| comparison result | sometimes `1` / `0` | `true` / `false` |
| `n++` in a large expression | common in some styles | legal, but hard to read |

## 5. Mechanism and Execution Flow

For `2 + 3 * 4`:

1. Precedence groups the expression as `2 + (3 * 4)`.
2. The left operand `2` is evaluated.
3. The right operand `3 * 4` is evaluated and yields `12`.
4. Addition yields `14`.

For `false && (rightRan = true)`:

1. The left operand `false` is evaluated.
2. The result of `&&` is already `false`.
3. The right operand is not evaluated. `rightRan` stays unchanged.

For `false & (rightRan = true)`:

1. The left operand is evaluated.
2. The right operand is evaluated, so `rightRan` becomes `true`.
3. Eager and yields `false`.

For `int yielded = stored = 9;`:

1. `stored = 9` stores `9` and yields `9`.
2. That yielded value is stored in `yielded`.

For `n++` when `n` is `2`:

1. The current value `2` is saved as the expression result.
2. `n` is incremented to `3`.
3. The expression yields `2`.

For `condition ? a : b`:

1. Evaluate `condition`.
2. Evaluate only the chosen result expression.
3. That chosen value is the result of the whole operator.

```mermaid
flowchart TD
  expr[Expression]
  parens{Parentheses?}
  groupP[Group by parentheses]
  groupO[Group by precedence]
  eval[Evaluate operands left to right]
  skip{"short-circuit or conditional skip?"}
  apply[Apply the operator]
  expr --> parens
  parens -->|yes| groupP --> eval
  parens -->|no| groupO --> eval
  eval --> skip
  skip -->|no| apply
  skip -->|yes| apply
```

Read the diagram from top to bottom. Parentheses or precedence decide grouping. Operands then run left to right, except when `&&`, `||`, or `? :` skips a part. After the needed operands exist, the operator produces the value.

### 5.1 Internal note (JLS, labeled)

Left-to-right evaluation, precedence, remainder sign, prefix versus postfix increment, and short-circuit are language rules. They are not HotSpot accidents.

The compiler may rearrange only when the replacement is equivalent in value and observable side effects. Floating-point expressions must not be naively treated as associative.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Expression** | Code that produces a value |
| **Operator** | Symbol that computes a value from operands |
| **Operand** | Input value of an operator |
| **Precedence** | Ranking that decides grouping without parentheses |
| **Associativity** | Grouping direction for operators of equal precedence |
| **Evaluation order** | Left-to-right order in which operands are evaluated |
| **Short-circuit** | Skipping the right operand of `&&` or `\|\|` |
| **Compound assignment** | Operator such as `+=` that computes and stores |
| **Prefix / postfix** | Increment or decrement written before / after the variable |
| **Conditional operator** | `condition ? a : b` |

## 7. Syntax and Language Rules

```java
int grouped = 2 + 3 * 4;
int remainder = -5 % 2;
boolean ready = count > 5;
boolean both = ready && done;
int yielded = stored = 9;
count += 3;
int prefix = ++n;
int postfix = n++;
String label = (count > 5) ? "big" : "small";
```

- `*`, `/`, and `%` bind tighter than `+` and `-`.
- Comparisons produce `boolean`.
- `=` stores. `==` compares.
- `&&` and `||` short-circuit. Boolean `&` and `|` do not.
- Assignment groups right to left and yields the stored value.
- Prefix `++` yields the new value. Postfix `++` yields the old value.
- `? :` evaluates only the chosen branch.
- Parentheses override precedence.

## 8. Step-by-Step Examples

### 8.1 Arithmetic, comparison, logic, assignment, and precedence (Verified)

File: `examples/02-fundamentals/08-operators-expressions/OperatorsExpressions.java`

```powershell
cd examples\fundamentals\operators-expressions
javac OperatorsExpressions.java
java OperatorsExpressions
```

**Verified** output on Oracle JDK 21.0.9:

```text
plusTimes=14
parens=20
intDiv=2
intRem=1
negRem=-1
countGt5=true
countEq7=true
countNe7=false
and=false
or=true
notReady=false
shortCircuitAnd=false
rightRanAfterAnd=false
eagerAnd=false
rightRanAfterEager=true
stored=9
yielded=9
afterPlusEquals=10
prefix=2
afterPrefix=2
postfix=2
afterPostfix=3
label=big
mixedPlus=3 items
```

How to read the important lines:

- `plusTimes=14` is `2 + (3 * 4)`. `parens=20` is `(2 + 3) * 4`.
- `negRem=-1` shows the remainder sign follows the dividend.
- `rightRanAfterAnd=false` shows `&&` skipped the assignment.
- `rightRanAfterEager=true` shows boolean `&` evaluated the assignment.
- `stored=9` and `yielded=9` show that assignment yields the stored value.
- `prefix=2` is the value after `++n`. `postfix=2` is the value before `n++`, after which `n` becomes `3`.
- `label=big` is the true branch of `? :`.
- `mixedPlus=3 items` adds `1 + 2` first, then concatenates.

### 8.2 Assignment used where a boolean is required (Compile-verified error)

`BrokenAssignAsBoolean.java` writes `boolean same = count = 5;`.

**Compile-verified** `javac` output:

```text
BrokenAssignAsBoolean.java:12: error: incompatible types: int cannot be converted to boolean
        boolean same = count = 5;
                             ^
1 error
```

`count = 5` is an `int` assignment. Use `count == 5` for a comparison.

### 8.3 Comparison stored in an `int` (Compile-verified error)

`BrokenCompareToInt.java` writes `int less = 1 < 2;`.

**Compile-verified** `javac` output:

```text
BrokenCompareToInt.java:9: error: incompatible types: boolean cannot be converted to int
        int less = 1 < 2;
                     ^
1 error
```

A comparison is a `boolean`, not `1` or `0`.

### 8.4 Parentheses for mixed `+` and comparison (Illustrative)

```java
boolean inRange = (count >= 1) && (count <= 10);
```

The parentheses are optional because comparison binds tighter than `&&`. They still make the two bounds obvious.

### 8.5 Side-effect order (Illustrative)

```java
int i = 2;
int j = (i = 3) * i; // 9
```

The left operand runs first and stores `3`. The right `i` then reads `3`. Avoid expressions that both update and reread the same variable.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| `2 + 3 * 4` expecting `20` | Result is `14` |
| `count = 5` when equality is meant | Assignment stores `5` |
| Storing `1 < 2` in an `int` | Comparison is `boolean` |
| `-5 % 2` expecting `1` | Result is `-1` |
| Treating `&` as a synonym of `&&` | `&` always evaluates both sides |
| Using `==` for `String` content | `==` tests identity; use `equals` |
| `int j = n++ + n;` | Hard to read; the postfix yields the old `n` |
| Nested `? :` without need | `if` / `else` is clearer; Module 03 |
| Assuming precedence changes left-to-right evaluation | Precedence groups; evaluation still runs left to right |

## 10. Edge Cases and Limitations

- **Integer `/` or `%` by zero throws.** Chapter 04 recorded that runtime failure.
- **`Integer.MIN_VALUE % -1` is `0`.** The remainder identity still holds.
- **`NaN` comparisons are all false**, including `NaN == NaN`. `!(x < y)` is not a rewrite of `x >= y` for `NaN`.
- **`++` cannot be applied to a literal or to a `final` variable.** [Chapter 10](10-final-and-constants.md) teaches `final`.
- **`? :` cannot appear where a `void` method call could be a statement.** Use `if` for statement-only work.
- **Shift operators exist.** `<<`, `>>`, and `>>>` move bits. This chapter ranks them and defers bit tricks.
- **Operator overloading does not exist** except for `+` as concatenation. You cannot redefine `*` for a class.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Precedence without required parentheses | Compact arithmetic | Easy to misread mixed operators |
| Short-circuit `&&` / `\|\|` | Skip work and some failures | Right-hand side effects may not run |
| Eager boolean `&` / `\|` | Both sides always run | Surprises readers who expected short-circuit |
| Assignment as an expression | Compact forms such as `a = b = 1` | Easy to write `=` instead of `==` |
| Postfix increment | Familiar `n++` | Value-before versus value-after bugs |
| Conditional operator | Expression-level choice | Nested forms become unreadable |
| Integer `%` sign follows dividend | Matches the remainder identity | Differs from some mathematical “always nonnegative” remainders |

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | C | Python 3 | Java |
|-------|---|----------|------|
| Comparison result | often `0` / `1` | `True` / `False` | `boolean` |
| `&&` / `and` | short-circuit | short-circuit | short-circuit |
| `%` of negatives | implementation-defined historically in C | sign follows the divisor | sign follows the dividend |
| `++` | present | absent | present |
| Conditional expression | `? :` | `a if cond else b` | `cond ? a : b` |

Java’s remainder sign matches the identity `(a / b) * b + (a % b) == a` with toward-zero division. Python’s `%` follows a different convention.

## 13. Real-World Use Cases

- A price formula uses parentheses so tax and discount apply in the intended order.
- A loop counter uses `n++` or `n += 1` as a statement. Module 03 writes the loops.
- Input validation combines bounds with `&&`: count is at least 1 and at most 10.
- A display label uses `ready ? "Go" : "Wait"` when both results are simple values.
- Remainder tests even and odd: `n % 2 == 0`. For negative `n`, remember the remainder can be negative.

## 14. Revision and Mastery

Track B:

1. Why is `2 + 3 * 4` equal to `14`?
2. Why is `-5 % 2` equal to `-1`?
3. Why does `false && (rightRan = true)` leave `rightRan` unchanged, while `false & (rightRan = true)` does not?
4. Why is assignment an expression?
5. What is the difference between `++n` and `n++` as expression values?
6. Why is precedence not the same thing as evaluation order?
7. Why is `!(x < y)` not always `x >= y`?

## 15. Exercises

### Beginner

1. What does `2 + 3 * 4` evaluate to? What does `(2 + 3) * 4` evaluate to?
2. Compile and run `OperatorsExpressions`. What do `negRem` and `rightRanAfterAnd` print?
3. Why does `boolean same = count = 5;` fail to compile?

### Intermediate

4. What does `n++` yield if `n` starts at `2`, and what is `n` afterwards?
5. Why is `1 < 2` not a legal `int` value?
6. When does `&&` skip its right operand?

### Advanced

7. Why can `false & (rightRan = true)` change `rightRan` even though the whole expression is `false`?
8. A remainder test uses `n % 2 == 1` to mean “odd.” Why can that test fail for a negative `n`?

## 16. Solutions and Discussion

1. `14` and `20`. `*` binds tighter than `+`. Parentheses force addition first.
2. `negRem=-1` and `rightRanAfterAnd=false`. The remainder sign follows the dividend. `&&` skipped the assignment.
3. `count = 5` is an `int` assignment. A `boolean` cannot store an `int`. Equality is `count == 5`.
4. It yields `2`, and `n` becomes `3`. Postfix yields the old value.
5. Comparisons produce `boolean`. Java does not treat `true` as `1`.
6. When the left operand is `false`.
7. Boolean `&` always evaluates both operands. The assignment runs, then eager and yields `false`.
8. In Java, `-5 % 2` is `-1`, not `1`. A negative odd value fails `n % 2 == 1`. Test `n % 2 != 0` instead.

## 17. Interview Questions

1. **What is operator precedence?**  
   The ranking that decides grouping when parentheses are absent. `*` binds tighter than `+`.

2. **What is the difference between `&&` and `&` on booleans?**  
   Both compute logical and. `&&` skips the right operand when the left is `false`. `&` always evaluates both.

3. **What does `n++` return?**  
   The value of `n` before the increment. `++n` returns the value after the increment.

4. **What is `-5 % 2` in Java?**  
   `-1`. The remainder sign follows the dividend.

## 18. Chapter Summary

- Expressions produce values. Operators combine operands.
- Arithmetic, comparison, logical, assignment, increment, and conditional operators each have a result type and evaluation rule.
- Precedence and parentheses decide grouping. Evaluation still runs left to right, except when `&&`, `||`, or `? :` skips an operand.
- `=` stores. `==` compares. Comparisons yield `boolean`.
- The Verified program shows precedence, remainder sign, short-circuit versus eager and, assignment as a value, prefix versus postfix, and `? :`. The broken files show `=` versus `==` and comparison-to-`int` errors.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `var` | [Chapter 09](09-var-and-type-inference.md) |
| `if`, loops, and conditions in statements | Module 03 |
| Statements versus expressions | [Chapter 14](14-statements-expressions-and-blocks.md) |
| `instanceof` | Module 10 |
| Shift operators and bit tricks | Later bit chapters / Module 52 interviews |
| Floating-point remainder details | This chapter names the IEEE difference; numeric depth later |

Next: [09-var-and-type-inference.md](09-var-and-type-inference.md).

## 20. References and Further Reading

- [JLS Java SE 21, Chapter 15 Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html)
- [JLS §15.7 Evaluation Order](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.7)
- [JLS §15.14.2 Postfix Increment Operator `++`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.14.2)
- [JLS §15.17.3 Remainder Operator `%`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.17.3)
- [JLS §15.23 Conditional-And Operator `&&`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.23)
- [JLS §15.25 Conditional Operator `? :`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.25)
- [JLS §15.26 Assignment Operators](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.26)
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

- Performance → operator cost is not a benchmark topic.
- Security → remainder and comparison traps are correctness issues.
- Bitwise operations and shifts in depth → deferred by the roadmap.
- `if` / loops → Module 03.
- Full statement versus expression rules → Chapter 14.
