# Boolean Conditions

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 01 — Boolean Conditions  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/01-boolean-conditions/BooleanConditions.java` compiled and ran with no arguments and with argument `Ada`. `BrokenIntCondition.java`, `BrokenStringCondition.java`, and `BrokenCountEqualsTrue.java` produced the recorded `javac` errors. `UnboxNullCondition.java` compiled and then threw the recorded `NullPointerException`. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **condition** as the `boolean` or `Boolean` expression that decides a control-flow choice.
- Write the comparison Java requires when another language would treat a number or a `String` as true: `count != 0`, `name != null`, `text.equals("Ada")`.
- Use a condition in a simple `if` / `else`, and say that later chapters deepen `if` structure.
- Combine conditions with `&&`, `||`, and `!`, and predict short-circuit skips of the right operand.
- Distinguish short-circuit `&&` / `||` from eager boolean `&` / `|`, and use the eager form only when both sides must run.
- Guard an unsafe call with `&&` or `||`, such as `name != null && name.equals("Ada")`.
- Read grouping of `a || b && c`, and add parentheses when grouping matters.
- Predict the assignment trap `if (ready = true)`, and compare string content with `equals`.
- Test `NaN` with `Double.isNaN` rather than `==`.
- Unbox a `Boolean` condition, and recognize `NullPointerException` when that `Boolean` is `null`.
- Rewrite a negated combined condition with De Morgan’s laws.

## 2. Prerequisites

- [02-java-fundamentals/05-booleans-chars-and-unicode.md](../02-java-fundamentals/05-booleans-chars-and-unicode.md) — `boolean`; `&&`, `||`, `!`; short-circuit at first mention
- [02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — `equals` versus `==`; `null`
- [02-java-fundamentals/08-operators-and-expressions.md](../02-java-fundamentals/08-operators-and-expressions.md) — comparisons; precedence; `? :`; eager `&` / `|`
- [02-java-fundamentals/04-numeric-types-and-overflow.md](../02-java-fundamentals/04-numeric-types-and-overflow.md) — `NaN`; `NaN == NaN` is `false`
- [02-java-fundamentals/13-wrapper-types-and-boxing.md](../02-java-fundamentals/13-wrapper-types-and-boxing.md) — `Boolean`; unboxing; `null` wrapper
- [02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — `if` as a statement that contains another statement; stray semicolon after `if`
- [02-java-fundamentals/12-console-input-and-output.md](../02-java-fundamentals/12-console-input-and-output.md) — `args`; `System.out.println`

Refreshers used here:

- A **boolean** holds exactly `true` or `false`. It is not a number.
- A **comparison** such as `score >= 60` produces a `boolean`.
- `=` stores a value. `==` compares. Assignment is itself an expression and yields the stored value.
- `equals` on a `String` compares content. `==` on two `String` references tests identity.
- A **wrapper** such as `Boolean` is an object. A `Boolean` variable may be `null`. Unboxing `null` throws `NullPointerException`.
- `args` is the command-line argument array. `args.length` is the number of arguments.
- An **`if` statement** evaluates a condition. A `true` result runs the body. A `false` result skips the body. Chapter 14 used `if` to show empty statements and reachability. This chapter makes the condition itself the subject.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- **`else`** is the second path of `if`. It runs when the condition is `false`. Chapter 02 teaches `if` / `else` in depth, including dangling `else`.
- A **static method** such as `mark(...)` is a named block of code on a class. Module 04 teaches methods. This chapter uses a small helper so a skipped operand is visible.
- `Double.NaN` is the `double` not-a-number value. `Double.isNaN(x)` returns `true` when `x` is `NaN`.
- `Boolean.TRUE` is a `Boolean` object that wraps the primitive `true`.

`else if` chains, nested decisions, `switch`, and loops are later chapters in this module. `Optional` and broader null-handling design are Module 18. This chapter uses `name != null` only as a condition that protects a later call.

## 3. Why This Concept Exists

A program is useful when it can choose. Pass or fail. Argument present or missing. Text matches or differs. The choice starts with a **condition**: a yes/no expression.

Java is strict about that yes/no. Three failures show up immediately:

1. `if (1)` does not compile. Java will not treat `1` as true.
2. `if (name)` does not compile when `name` is a `String`. Presence is `name != null`, and content is `name.equals(...)`.
3. `name.equals("Ada")` throws `NullPointerException` when `name` is `null`. The safe order is `name != null && name.equals("Ada")`, because `&&` skips the call when the left side is `false`.

Module 02 already taught boolean values and operators. This chapter puts those values where the language actually branches. Later chapters add more statements. Every one of those statements still depends on a condition of this kind.

## 4. Conceptual Explanation

### 4.1 A condition is a yes/no expression

A **condition** is an expression whose value decides what happens next. In Java that expression must have type `boolean` or `Boolean` (JLS §14.9 for `if`; the same type rule applies to `while`, `do`, `for`, `assert`, and the first operand of `? :`).

Useful mental model: a condition is a light switch. The rest of the statement looks at on or off, then runs one path or the other. The switch has two positions. It has no dimmer, and it has no “nonzero means on.”

```java
boolean passing = score >= 60;
if (passing) {
    System.out.println("path=pass");
}
```

`score >= 60` is already a condition. Storing it in `passing` is optional. A named boolean helps when the test is used more than once, or when the comparison is long.

### 4.2 `if` evaluates the condition, then chooses a path

JLS §14.9.1: an `if`-`then` statement evaluates the expression first. If the result is `Boolean`, it is unboxed. If that evaluation or unboxing completes abruptly, the `if` completes abruptly for the same reason. Otherwise:

- `true` runs the contained statement.
- `false` takes no further action, and the `if` completes normally.

JLS §14.9.2 adds the `else` path: `false` runs the statement after `else`.

```java
if (remaining != 0) {
    System.out.println("remaining=nonzero");
} else {
    System.out.println("remaining=zero");
}
```

The parentheses around the condition are required. This chapter writes the body in braces so the controlled statements stay obvious. Module 02 Chapter 14 already showed that `if (ready);` makes the next line independent of the condition, because the semicolon is an empty statement. A single statement without braces is legal; Module 03 Chapter 02 teaches that form and dangling `else`.

This chapter uses `if` and `else` so a condition has a visible effect. Module 03 Chapter 02 returns to the statement forms in depth.

### 4.3 Java conditions are boolean, so write the test you mean

JLS §4.2.5 records the conversions some other languages hide:

- A numeric `x` becomes a boolean with `x != 0`.
- A reference `obj` becomes a boolean with `obj != null`.

Those conversions are things you write. They are not automatic.

| Intent | Java condition |
|--------|----------------|
| `count` is nonzero | `count != 0` |
| `count` is positive | `count > 0` |
| `name` holds a reference | `name != null` |
| `name` is missing | `name == null` |
| `text` has the same content as `"Ada"` | `text.equals("Ada")` |
| `flag` is already a boolean | `flag` |
| `flag` is false | `!flag` |

`if (count == true)` is a compile error: `int` and `boolean` are incomparable. The legal test is `count != 0`, or `count == 1` when the question is specifically “equals one.”

`if (flag == true)` is legal when `flag` is `boolean`. It is redundant. Prefer `if (flag)`. Prefer `if (!flag)` over `if (flag == false)`.

### 4.4 Combining conditions: `&&`, `||`, and `!`

Chapter 05 introduced the three ordinary boolean operators. This chapter uses them as the way to build a larger condition from smaller tests.

| Operator | Condition is true when | Evaluation |
|----------|------------------------|------------|
| `a && b` | both `a` and `b` are true | `b` runs only if `a` is true |
| `a \|\| b` | at least one of `a` and `b` is true | `b` runs only if `a` is false |
| `!a` | `a` is false | `a` always runs |
| `a ^ b` | `a` and `b` differ | both always run |

`!` binds tightly. `!name.equals("Ada")` means “the equals result, flipped.” `(!done) && ready` makes the grouping obvious when several operators share a line.

Exclusive or `^` is the “exactly one is true” operator on booleans. Both operands always run. Use it when the question really is difference, not when you meant `||`.

### 4.5 Short-circuit is a safety tool, not only an optimization

**Short-circuit** means the right operand is skipped when the left operand already decides the result.

JLS §15.23: `&&` evaluates the right-hand operand only if the left-hand operand is `true`.  
JLS §15.24: `||` evaluates the right-hand operand only if the left-hand operand is `false`.

| Expression | Left result | Right operand |
|------------|-------------|---------------|
| `false && anything` | already false | skipped |
| `true && x` | still unknown | `x` is evaluated |
| `true \|\| anything` | already true | skipped |
| `false \|\| x` | still unknown | `x` is evaluated |

The usual safety pattern is a guard on the left and the dependent call on the right:

```java
boolean namedAda = name != null && name.equals("Ada");
```

If `name` is `null`, `name != null` is `false`, so `name.equals("Ada")` never runs. If `name` holds a string, the equals call runs and decides the result.

The matching `||` pattern is “already done, or try the next test”:

```java
boolean stop = finished || workRemains();
```

If `finished` is `true`, `workRemains()` is skipped.

Short-circuit has a cost when the right side was supposed to run. `ready && startWork()` does not call `startWork` when `ready` is `false`. Keep required side effects on their own statements, or use eager `&` / `|` when both sides must run.

### 4.6 Eager `&` and `|` always evaluate both sides

On boolean operands, `&` and `|` compute the same truth values as `&&` and `||`. They always evaluate the right operand (JLS §15.22.2).

| Form | Truth value | Right operand |
|------|-------------|---------------|
| `&&` | and | skipped when the left is `false` |
| `&` | and | always evaluated |
| `\|\|` | or | skipped when the left is `true` |
| `\|` | or | always evaluated |

Prefer `&&` and `||` for ordinary conditions. Reach for `&` or `|` when the right side must run even after the left side has decided the result, for example a counter increment that belongs to the condition itself. That style is rare and easy to misread. Two statements are usually clearer.

On `int` or `long` operands, `&` and `|` are bitwise operators. A condition still needs a boolean. `if (flags & MASK)` does not compile. Write `if ((flags & MASK) != 0)`. Bit tricks remain deferred.

### 4.7 Grouping: `&&` binds tighter than `||`

Module 02 Chapter 08 taught precedence. For conditions, the ranking that matters most, tightest first, is:

1. method calls, including `equals`
2. unary `!`
3. relational comparisons (`<`, `>`, `<=`, `>=`)
4. equality (`==`, `!=`)
5. `&`
6. `^`
7. `|`
8. `&&`
9. `||`

```java
boolean orThenAnd = true || false && false;
```

This groups as `true || (false && false)`, which is `true || false`, which is `true`.

```java
boolean parenFirst = (true || false) && false;
```

This groups as `true && false`, which is `false`.

When a condition mixes `||` and `&&`, add parentheses. The reader should see the grouping without reconstructing the precedence table.

Comparisons already bind tighter than `&&`, so `score >= 60 && score <= 100` is `(score >= 60) && (score <= 100)`. Extra parentheses around each comparison are still a good teaching habit.

### 4.8 String conditions use `equals` for content

A `String` variable is a reference. `==` asks whether two references are the same object, or whether both are `null`. Content equality is `left.equals(right)`.

```java
if (left.equals(right)) {
    System.out.println("textMatch=yes");
}
```

`left.equals(right)` throws if `left` is `null`. When `left` may be missing, write `left != null && left.equals(right)`. `"Ada".equals(left)` is another common order: the literal is never `null`, and `equals` returns `false` when `left` is `null`. Both styles are legal. This chapter uses the explicit null guard so short-circuit stays visible.

`if (left == right)` can be `true` for interned literals and `false` for two `new String("Java")` objects with the same characters. The Verified program creates two `new String("Java")` values so `sameIdentity=false` and `sameText=true` both appear.

### 4.9 Floating-point conditions and `NaN`

Chapter 04 taught that `NaN` is unordered. JLS §15.21.1: if either operand is `NaN`, `==` is `false` and `!=` is `true`. The test `x != x` is `true` if and only if `x` is `NaN`.

```java
if (Double.isNaN(missingNumber)) {
    System.out.println("number=missing");
}
```

`if (missingNumber == missingNumber)` is `false` for `NaN`. Use `Double.isNaN` or `Float.isNaN`. Do not use `==` as a NaN test.

Relational conditions involving `NaN` are also `false`: `NaN < 1.0`, `NaN >= 1.0`, and `NaN > NaN` are all `false` (JLS §15.20.1). `!(x < y)` is therefore not always the same as `x >= y` when NaN is possible.

Positive zero and negative zero compare equal: `-0.0 == 0.0` is `true`. Measured `double` values often need a tolerance rather than exact `==`. That design choice belongs with the numeric problem; this chapter only records that floating `==` is a condition with IEEE rules, not ordinary decimal equality.

### 4.10 `Boolean` conditions unbox, and `null` fails

An `if` expression may have type `Boolean`. Java unboxes it to `boolean` before the branch (JLS §14.9, §5.1.8).

```java
Boolean boxedReady = Boolean.TRUE;
if (boxedReady) {
    System.out.println("boxedReady=yes");
}
```

`Boolean.TRUE` and `Boolean.FALSE` are the two canonical wrapper constants. `boxedReady` may also be `null`. Unboxing `null` throws `NullPointerException`. The Verified `UnboxNullCondition` program compiled, then failed on `if (flag)` with:

```text
Cannot invoke "java.lang.Boolean.booleanValue()" because "<local1>" is null
```

If a `Boolean` may be missing, test the reference first: `flag != null && flag`. That condition is `false` for `null` and unboxes only when a value is present. Broader null design is Module 18. The unboxing failure itself belongs here, because a condition is one of the places Java unboxes.

`&&` and `||` unbox each operand they evaluate. `Boolean left = null; boolean r = left && true;` throws when the left operand is evaluated.

### 4.11 Assignment in a condition is legal and usually a mistake

Assignment is an expression. When the target is `boolean`, the assignment yields a `boolean`, so it is a legal `if` condition.

```java
boolean ready = false;
if (ready = true) {
    System.out.println("assignAlways=yes");
}
```

The condition stores `true` in `ready`, yields `true`, and the body runs. The original `false` is overwritten. The Verified program printed `assignAlways=yes` and `readyAfterAssign=true`.

`if (count = 5)` still fails to compile, because the assignment yields `int`. The boolean case is the dangerous one: it compiles.

Write `if (ready == true)` only when you mean a comparison, and prefer `if (ready)`. Write `ready = true;` on its own statement when you mean a store.

Some code uses assignment-in-condition on purpose with methods that return a value and also update state. That pattern is easy to misread. Prefer a separate assignment, then a condition that only tests.

### 4.12 Named conditions and helper methods

A long condition can hide its question:

```java
if (score >= 0 && score <= 100 && score >= 60) {
    System.out.println("path=pass");
}
```

A named boolean states the question:

```java
boolean inRange = score >= 0 && score <= 100;
boolean passing = inRange && score >= 60;
if (passing) {
    System.out.println("path=pass");
}
```

A helper method can name the same question. The Verified program uses `mark` so operand evaluation is visible. Module 04 teaches method design. Here the method is a readability and demonstration tool: `mark("andLeft", false)` prints `ran=andLeft` and returns `false`.

Positive names help. `isReady` and `hasArgument` read as conditions. `notReady` is also usable. Prefer one style in a file and stay consistent.

### 4.13 De Morgan’s laws

Negating a combined condition has a standard rewrite:

- `!(a && b)` is equivalent to `!a || !b`
- `!(a || b)` is equivalent to `!a && !b`

```java
if (!(inRange && passing)) {
    // fails the combined test
}
if (!inRange || !passing) {
    // same condition, distributed not
}
```

The rewrite is about boolean values after the operands have been evaluated. Short-circuit still follows the new operators. `!(!a)` is `a` for ordinary booleans. Keep parentheses when you distribute `!`.

De Morgan is a revision tool for reading and simplifying conditions. It is not a reason to write the more negative form. Prefer the form that states the success case when that form is clearer.

### 4.14 The same boolean rule appears in other statements

You do not need those later statements to finish this chapter. The type rule is the same:

| Place | Condition type |
|-------|----------------|
| `if (condition)` | `boolean` or `Boolean` |
| `while (condition)` | `boolean` or `Boolean` |
| `do { ... } while (condition);` | `boolean` or `Boolean` |
| `for (...; condition; ...)` | `boolean` or `Boolean` |
| `assert condition;` | `boolean` or `Boolean` |
| `condition ? a : b` | first operand `boolean` or `Boolean` |

`switch` is different: it selects among values of the selector type, including `int`, `String`, and enums. Chapters 04 and 05 teach `switch`. Pattern matching in conditions is Chapter 10 and Module 10.

## 5. Mechanism and Execution Flow

For `if (name != null && name.equals("Ada"))`:

1. Evaluate `name != null`. The comparison yields a primitive `boolean`, so this step needs no unboxing.
2. If that result is `false`, `&&` yields `false`. Skip `name.equals("Ada")`. Skip the `if` body.
3. If that result is `true`, evaluate `name.equals("Ada")`.
4. If either evaluated operand had produced a `Boolean`, unbox that operand before using its value.
5. Run the body when the final boolean is `true`. Skip the body when it is `false`.
6. If an evaluation or unboxing throws, the `if` completes abruptly and the body does not run.

```mermaid
flowchart TD
  start["Evaluate left operand of &&"] --> leftFalse{"Left is false?"}
  leftFalse -->|yes| skip["Skip right operand; && is false"]
  leftFalse -->|no| evalRight["Evaluate right operand"]
  evalRight --> unbox["Unbox Boolean if needed"]
  skip --> branch{"Condition true?"}
  unbox --> branch
  branch -->|yes| body["Run if body"]
  branch -->|no| skipBody["Skip if body"]
```

Read the diagram from top to bottom. The left operand always runs. The right operand runs only when the left operand is true. The `if` then branches on the boolean result. Abrupt completion, such as a `NullPointerException`, leaves this flow at the failing evaluation.

For `true || mark("orRightSkipped", false)`:

1. Evaluate the left operand, which is `true`.
2. `||` yields `true` immediately.
3. The `mark` call on the right does not run, so `ran=orRightSkipped` is absent.

For `false & mark("eagerRight", true)`:

1. Evaluate `false`.
2. Evaluate `mark("eagerRight", true)`, which prints and returns `true`.
3. `&` yields `false`.

The compiler must follow these evaluation rules. Bytecode often uses conditional jumps, but the skipped-operand behavior is a language rule, not a HotSpot accident.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Condition** | `boolean` or `Boolean` expression that decides a control-flow choice |
| **Branch** | One path taken after a condition is evaluated |
| **Short-circuit** | Skipping the right operand of `&&` or `\|\|` when the left operand already decides the result |
| **Eager evaluation** | Evaluating both operands, as boolean `&` and `\|` do |
| **Guard** | A left-hand test that makes a right-hand call safe, such as `name != null && ...` |
| **Unboxing** | Converting a wrapper object to its primitive value |
| **NaN** | Floating-point not-a-number value; unordered in comparisons |
| **De Morgan’s laws** | Rewrites that distribute `!` across `&&` and `\|\|` |

## 7. Syntax and Language Rules

```java
if (condition) {
    // runs when condition is true
} else {
    // runs when condition is false
}
```

Rules that this chapter depends on:

- `condition` must be `boolean` or `Boolean`.
- Parentheses around `condition` are required.
- A `Boolean` condition is unboxed before the branch.
- `&&`, `||`, `!`, `==`, `!=`, and the relational operators produce `boolean`.
- `&&` and `||` may skip the right operand. `&`, `|`, `^`, and `!` do not skip.
- Assignment to a `boolean` variable yields a `boolean` and is therefore a legal, usually accidental, condition.

## 8. Step-by-Step Examples

### 8.1 Verified program: conditions, guards, short-circuit, and traps

File: [`examples/03-control-flow/01-boolean-conditions/BooleanConditions.java`](../examples/03-control-flow/01-boolean-conditions/BooleanConditions.java)

```bash
javac BooleanConditions.java
java BooleanConditions
java BooleanConditions Ada
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
passing=true
path=pass
remaining=zero
namedAda=false
greeting=missing
sameIdentity=false
sameText=true
textMatch=yes
orThenAnd=true
parenFirst=false
onlyOneReady=true
nanEqNan=false
nanIsNaN=true
number=missing
boxedReady=yes
ran=andLeft
andSkip=false
ran=orLeft
orSkip=true
ran=eagerLeft
ran=eagerRight
eagerAnd=false
assignAlways=yes
readyAfterAssign=true
```

**Verified, argument `Ada`:** the same lines, except:

```text
namedAda=true
greeting=Ada
```

Reading the important results:

- `passing=true` and `path=pass` show a comparison stored in a boolean and then used as an `if` condition.
- `remaining=zero` shows the `else` path for `remaining != 0` when `remaining` is `0`.
- With no arguments, `name` stays `null`. `name != null` is `false`, so `equals` is skipped and `namedAda=false`.
- With argument `Ada`, the guard succeeds, `equals` runs, and `greeting=Ada`.
- `sameIdentity=false` and `sameText=true` show why a string condition uses `equals`.
- `orThenAnd=true` and `parenFirst=false` show `&&` binding tighter than `||`.
- `nanEqNan=false` and `nanIsNaN=true` show the NaN equality trap and the working test.
- `ran=andLeft` appears and `ran=andRightSkipped` does not, so `&&` skipped the right `mark`.
- `ran=orLeft` appears and `ran=orRightSkipped` does not, so `||` skipped the right `mark`.
- `ran=eagerLeft` and `ran=eagerRight` both appear, so `&` evaluated both sides.
- `assignAlways=yes` shows that `if (ready = true)` stores and then tests `true`.

The helper `mark` prints before returning. Those `ran=` lines are the evidence of evaluation, not extra decoration.

### 8.2 Verified compile failure: integer condition

File: [`examples/03-control-flow/01-boolean-conditions/BrokenIntCondition.java`](../examples/03-control-flow/01-boolean-conditions/BrokenIntCondition.java)

```text
BrokenIntCondition.java:9: error: incompatible types: int cannot be converted to boolean
        if (1) {
            ^
1 error
```

Java rejects the C-style truthy integer. Write `if (count != 0)`.

### 8.3 Verified compile failure: `String` condition

File: [`examples/03-control-flow/01-boolean-conditions/BrokenStringCondition.java`](../examples/03-control-flow/01-boolean-conditions/BrokenStringCondition.java)

```text
BrokenStringCondition.java:10: error: incompatible types: String cannot be converted to boolean
        if (name) {
            ^
1 error
```

A reference is not a condition. Test `name != null`, and use `equals` when content matters.

### 8.4 Verified compile failure: `int` compared with `boolean`

File: [`examples/03-control-flow/01-boolean-conditions/BrokenCountEqualsTrue.java`](../examples/03-control-flow/01-boolean-conditions/BrokenCountEqualsTrue.java)

```text
BrokenCountEqualsTrue.java:10: error: incomparable types: int and boolean
        if (count == true) {
                  ^
1 error
```

`==` can compare two numbers, two booleans, or two references. It cannot compare `int` with `boolean`.

### 8.5 Verified runtime failure: unboxing a `null` `Boolean` condition

File: [`examples/03-control-flow/01-boolean-conditions/UnboxNullCondition.java`](../examples/03-control-flow/01-boolean-conditions/UnboxNullCondition.java)

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.lang.Boolean.booleanValue()" because "<local1>" is null
	at UnboxNullCondition.main(UnboxNullCondition.java:12)
```

The source compiled. The `if` unboxed `flag`, and `flag` was `null`. The helpful `NullPointerException` message is a JVM diagnostic. The language rule is the unboxing conversion of `null`.

### 8.6 Guard order versus a bare call (Illustrative)

```java
String name = null;
boolean unsafe = name.equals("Ada");                 // throws
boolean safe = name != null && name.equals("Ada");   // false
```

The second line is the Verified program’s pattern. The first line is the failure the guard exists to skip.

### 8.7 `? :` uses the same condition type (Illustrative)

```java
String label = (score >= 60) ? "pass" : "fail";
```

Chapter 08 taught that only one result branch is evaluated. The first operand is still a boolean condition. Prefer `if` / `else` when each path needs statements rather than a single value.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `if (1)` or `if (count)` is a legal Java condition | The condition must be `boolean` or `Boolean`. Write `count != 0` |
| `if (name)` tests whether a `String` is present | `String` is not a condition. Write `name != null` |
| `&&` always evaluates both sides | `&&` skips the right side when the left is `false` |
| `&` is a synonym of `&&` | Both compute and. `&` always evaluates the right operand |
| `a \|\| b && c` groups left to right as `(a \|\| b) && c` | `&&` binds tighter: `a \|\| (b && c)` |
| `left == right` compares `String` content | `==` tests identity. Use `equals` for content |
| `x == x` is always `true` | `NaN == NaN` is `false` |
| `if (ready = true)` compares `ready` with `true` | It assigns `true` and then tests that `true` |
| A `Boolean` condition is always safe | Unboxing `null` throws `NullPointerException` |
| `!(a && b)` is `!a && !b` | De Morgan: `!(a && b)` is `!a \|\| !b` |

## 10. Edge Cases and Limitations

- `if (flag)` requires `flag` to be assigned. A local `boolean` still follows definite assignment from Chapter 11.
- `true && sideEffect()` always runs `sideEffect()`. `false && sideEffect()` never does. Do not hide a required call on the right of `&&` unless the skip is intended.
- `Boolean` unboxing happens for `!`, `&&`, `||`, `&`, `|`, `^`, boolean `==`, `if`, and `? :`. A `null` wrapper can fail in any of those places.
- `name != null && name.equals("Ada")` still throws if `equals` itself throws. Short-circuit skips the call; it does not catch exceptions from a call that runs.
- `Double.isNaN` is the readable NaN test. `x != x` is equivalent for floating `x` and is harder to read.
- `0.1 + 0.2 == 0.3` is `false` for binary `double`. Exact floating equality is a poor condition for measured totals. Chapter 04 recorded the representation issue; `BigDecimal` is the money tool.
- A condition can be arbitrarily long. Length is legal. Named booleans keep the question readable.
- `assert` is disabled unless the JVM is started with assertions enabled. Assertion conditions still must be boolean when `assert` is used. This chapter does not teach assertion workflow.
- This chapter uses `if` only as the place a condition decides a path. Dangling `else`, `else if` chains, and loop conditions as repetition are later chapters.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Ordinary yes/no combination | `&&` / `\|\|` | short-circuit matches usual intent and can skip unsafe calls |
| Both operands must run | eager `&` / `\|`, or two statements | the right side is not skipped |
| Unsafe call after a presence test | guard on the left of `&&` | the call runs only when the reference is usable |
| Mixed `&&` and `\|\|` | parentheses | grouping stays visible |
| String content test | `equals`, with a null guard if needed | `==` tests identity |
| Missing numeric result | `Double.isNaN` | `==` does not detect `NaN` |
| Long condition | named `boolean` or helper | the `if` line states the question |
| Store a flag | assignment statement, then `if (flag)` | `if (flag = true)` hides the store |

Short-circuit is the default for boolean combination. The trade-off is skipped side effects. Eager operators buy guaranteed evaluation and lose the guard pattern.

## 12. Language Comparisons

| Topic | Java | C | Python 3 |
|-------|------|---|----------|
| Condition type | `boolean` or `Boolean` | scalar; `0` is false | truthy / falsy values, including `0`, `""`, `None` |
| `if (count)` | compile error | legal | legal; `0` is falsy |
| `if (name)` for a string | compile error | pointer truthiness | empty string is falsy |
| `&&` / `and` | short-circuit | short-circuit | short-circuit; result may be an operand, not only `True` / `False` |
| Comparison result | `true` / `false` | `1` / `0` | `True` / `False` |

Java’s strict boolean keeps conditions as yes/no. The cost is writing `count != 0` and `name != null` instead of relying on truthiness.

## 13. Real-World Use Cases

- Input checks: `args.length > 0` before reading `args[0]`.
- Range checks: `score >= 0 && score <= 100`.
- Text checks: `command != null && command.equals("stop")`.
- Feature flags: `if (enabled)` where `enabled` is a named boolean.
- Missing measurements: `if (Double.isNaN(sample))` before using a numeric result.
- Combining permissions later: both tests must pass, so `&&`. Module 39 returns to authorization design. The language skill here is writing the boolean correctly.

## 14. Revision and Mastery

Track B recap:

- A condition is typed. `boolean` and `Boolean` are the only legal condition types for `if`.
- Evaluation is left to right. Short-circuit is the documented exception for `&&` and `||`.
- Unboxing is part of evaluating a `Boolean` condition. `null` fails at that conversion.
- `=` in a boolean condition compiles. Read every `if (x = ...)` as a store unless the surrounding code proves otherwise.
- De Morgan rewrites change operators and distribute `!`. They do not change the need to evaluate operands in the new order.
- `switch` does not use this boolean-condition rule. Do not carry `if` habits into `case` labels.

Mastery checks:

1. Predict `true || false && false` and `(true || false) && false`.
2. Say which operand of `name != null && name.equals("Ada")` runs when `name` is `null`.
3. Explain why `if (ready = true)` prints the body even when `ready` started as `false`.

## 15. Exercises

### Beginner

1. Write a condition that is `true` when `age` is at least 18.
2. Rewrite the illegal condition `if (count)` so it means “count is nonzero.”
3. What does `false || true && false` equal? Add parentheses that show the grouping.
4. Run `BooleanConditions` with no arguments and with `Ada`. Which two lines change?

### Intermediate

5. `name` may be `null`. Write a condition that is `true` only when `name` has content `"Ada"`.
6. Why does `false && mark("right", true)` leave `ran=right` unprinted, while `false & mark("right", true)` prints it?
7. Predict the output of `System.out.println(Double.NaN == Double.NaN);` and write a condition that detects that `NaN`.
8. A `Boolean closed = null;` is used as `if (closed)`. What happens at compile time and at run time? Write a null-safe condition.

### Advanced

9. Rewrite `!(ready && open)` with De Morgan’s laws. Then say whether `ready` and `open` are both evaluated in the rewritten form when `ready` is `false`.
10. Explain why `if (ready = false)` compiles, what it stores, and whether the body runs.
11. Give one reason to use `&` instead of `&&` in a condition, and one reason the `&` form is usually worse.

## 16. Interview Questions

1. **Does Java allow `if (1)`?** The condition must be `boolean` or `Boolean`. `1` is an `int`.
2. **What is short-circuit evaluation?** `&&` skips the right operand when the left is `false`. `||` skips the right operand when the left is `true`.
3. **Why write `name != null && name.equals("x")`?** `&&` skips `equals` when `name` is `null`, so the call does not throw.
4. **What is the difference between `&&` and `&` on booleans?** Same truth table. `&&` may skip the right operand. `&` always evaluates both.
5. **What happens if a `Boolean` condition is `null`?** The `if` unboxes it and throws `NullPointerException`.

## 17. Solutions and Discussion

1. `age >= 18`. The comparison already produces a boolean.
2. `if (count != 0)`. Java has no conversion from `int` to `boolean`.
3. `false`. Grouping is `false || (true && false)`, which is `false || false`.
4. `namedAda` and `greeting` change: `false` / `missing` versus `true` / `Ada`. The short-circuit guard is what makes the no-argument run succeed.
5. `name != null && name.equals("Ada")`. The null test must be on the left of `&&`.
6. `&&` skips the right operand after a false left operand. `&` always evaluates the right operand, so `mark` runs and prints.
7. Prints `false`. Use `Double.isNaN(x)` as the condition that is `true` for NaN.
8. Compile succeeds: `Boolean` is a legal condition type. Run time throws `NullPointerException` on unboxing. Null-safe form: `closed != null && closed`.
9. `!ready || !open`. If `ready` is `false`, `!ready` is `true`, so `||` skips `!open`. Short-circuit follows the rewritten operators.
10. It compiles because assignment to `boolean` yields `boolean`. It stores `false` in `ready`. The body does not run, because the yielded value is `false`. The trap is the hidden store, not a skipped assignment.
11. Use `&` when the right operand must run even after a false left operand. The form is usually worse because readers expect `&&`, and a required side effect is clearer as its own statement.

## 18. Chapter Summary

- A condition is a `boolean` or `Boolean` expression. Numbers and strings are not conditions.
- Write the comparison you mean: `count != 0`, `name != null`, `text.equals(...)`.
- `if` evaluates the condition, unboxes a `Boolean`, and runs one path.
- `&&` and `||` short-circuit. Use that skip to guard unsafe calls. Use `&` and `|` only when both sides must run.
- `&&` binds tighter than `||`. Parentheses make mixed conditions readable.
- String content uses `equals`. `NaN` uses `Double.isNaN`. A `null` `Boolean` condition throws.
- `if (ready = true)` assigns. Prefer a separate store and a condition that only tests.
- The Verified program shows passing scores, argument guards, string identity versus content, precedence, NaN, boxed `Boolean`, skipped versus eager `mark` calls, and assignment-in-condition. The broken files record `int`, `String`, and `int == boolean` condition errors. The null-unbox program records the runtime failure.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `if` / `else` statement forms and dangling `else` | [02-if-else.md](02-if-else.md) |
| `else if` chains, nesting, guard clauses as structure | Chapter 03 |
| Classic `switch` | Chapter 04 |
| `switch` expressions | Chapter 05 |
| Loop conditions | Chapters 06–08 |
| `break` and `continue` | Chapter 09 |
| Pattern matching in `switch` | Chapter 10 |
| Methods and return values | Module 04 |
| `Optional` and broader null design | Module 18 |
| Bit masks in depth | later / Module 52 interview material |

Next: [02-if-else.md](02-if-else.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.9 The `if` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9)
- [JLS §15.15.6 Logical Complement Operator `!`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.15.6)
- [JLS §15.20.1 Numerical Comparison Operators](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.20.1)
- [JLS §15.21.1 Numerical Equality](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21.1)
- [JLS §15.21.2 Boolean Equality](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21.2)
- [JLS §15.22.2 Boolean Logical Operators](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.22.2)
- [JLS §15.23 Conditional-And Operator `&&`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.23)
- [JLS §15.24 Conditional-Or Operator `||`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.24)
- [JLS §15.25 Conditional Operator `? :`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.25)
- [JLS §5.1.8 Unboxing Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.8)
- [JLS §4.2.5 The boolean Type](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.5)
- [Module 02 Chapter 05 — booleans](../02-java-fundamentals/05-booleans-chars-and-unicode.md)
- [Module 02 Chapter 08 — operators](../02-java-fundamentals/08-operators-and-expressions.md)
- [Module 03 index](README.md)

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

- Performance → short-circuit is taught as evaluation semantics; branch prediction is a later JVM topic.
- Security → authorization design is Module 39; this chapter teaches the boolean itself.
- Full `if` / `else if` / loop catalog → later chapters in this module.
- `Optional` → Module 18; this chapter uses `!= null` only as a guard.
