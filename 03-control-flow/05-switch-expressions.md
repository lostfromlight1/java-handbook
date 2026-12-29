# Switch Expressions

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 05 — Switch Expressions  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/05-switch-expressions/SwitchExpressions.java` compiled and ran with no arguments and with arguments `6` and `9`. `BrokenNonExhaustiveSwitchExpr.java`, `BrokenMissingYield.java`, `BrokenBlockNoYield.java`, `BrokenYieldOutsideSwitch.java`, and `BrokenMixedSwitchLabels.java` produced the recorded `javac` errors. `NullSwitchExpression.java` compiled and then threw the recorded `NullPointerException`. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **`switch` expression** as a `switch` that produces a value.
- Write **arrow rules** `case L -> expression` and say that arrows do not fall through.
- Use a block rule with **`yield`** when the matching path needs more than one step.
- Distinguish `yield` from `return` and from `break`.
- Require a `switch` expression to be **exhaustive**, usually with `default` for an `int` or `String` selector.
- Use arrow rules in a **`switch` statement** for actions that need no result value.
- Write a colon `switch` expression that `yield`s on every path, and prefer arrows for new code.
- Keep one switch block in one style: arrows or colons, not both.
- Recognize the compile errors for a missing `default`, a block that never yields, `yield` outside a `switch` expression, and mixed label kinds.
- Guard a `null` `String` selector, and recognize `NullPointerException` when that guard is missing.

## 2. Prerequisites

- [04-switch-statements.md](04-switch-statements.md) — selector types; `case` constants; `default`; fall-through; `break`
- [03-nested-and-else-if.md](03-nested-and-else-if.md) — `else if` chains
- [02-if-else.md](02-if-else.md) — `if` / `else`; `? :` as a value choice
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — expressions versus statements; `yield` named
- [../02-java-fundamentals/01-identifiers-keywords-and-comments.md](../02-java-fundamentals/01-identifiers-keywords-and-comments.md) — `yield` is special in `switch`
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — `Integer.parseInt`

Refreshers used here:

- A classic **`switch` statement** jumps to a matching `case` and may fall through unless `break` stops it.
- An **expression** produces a value. A **statement** performs an action.
- `? :` is an expression that chooses one of two values. A `switch` expression chooses among several values.
- `case` constants must be constant expressions. Duplicate constants are illegal.
- `String` cases match with `equals`. A classic `null` selector throws `NullPointerException`.
- Comma-separated constants share one label, as in `case 6, 7`.
- `args` holds command-line arguments. `Integer.parseInt` reads a decimal `int`.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- A **`switch` expression** is written `switch (selector) { ... }` in a place that needs a value, such as the right-hand side of an assignment.
- An **arrow rule** is `case label -> ...`. Only that rule runs.
- **`yield value;`** finishes a `switch` expression and supplies `value` as its result.
- **Exhaustive** means every possible selector value is handled, often by listing constants or by adding `default`.
- **`throw`** leaves by throwing an exception. Module 14 teaches exceptions. This chapter mentions `throw` only as a legal arrow body that produces no ordinary value.

Pattern matching, `case null`, records, and sealed types are later chapters. This chapter stays with classic selectors and constant labels.

## 3. Why This Concept Exists

Chapter 04’s colon `switch` chooses actions. Many programs want a chosen **value**: a day name, a status word, a numeric code. Doing that with colon `switch` usually means a local variable, assignments in every `case`, and a `break` after each assignment. A forgotten `break` then overwrites the value.

Three failures show up immediately:

1. A `switch` expression with only `case 3` does not compile. An `int` has more values than `3`, so the expression is not exhaustive.
2. `case 3 -> { "Wednesday"; }` does not compile. The string is not a statement, and the block never yields.
3. `yield "Wednesday";` outside a `switch` expression does not compile.

**Arrow rules** run one path. **`yield`** supplies the result of a block. **Exhaustiveness** makes the compiler demand a value for every selector.

## 4. Conceptual Explanation

### 4.1 A `switch` expression produces a value

JLS §15.28: a `switch` expression transfers control depending on a selector; all possible values of that selector must be handled, and the chosen path must produce a value.

```java
String dayName = switch (day) {
    case 1 -> "Monday";
    case 3 -> "Wednesday";
    case 6, 7 -> "weekend";
    default -> "other";
};
```

The whole `switch` is an expression. Its value is the matching rule’s result. The Verified program printed `dayName=Wednesday` for day `3`, `dayName=weekend` for `6`, and `dayName=other` for `9`.

Useful mental model: a `switch` expression is a multi-way `? :`. The selector chooses one result. The assignment stores that result.

The selector type rule is the same as for `switch` statements: `char`, `byte`, `short`, `int`, or a reference type. Primitive `long`, `boolean`, `float`, and `double` remain illegal. Classic constant-label selectors remain the focus of this chapter.

### 4.2 Arrow rules do not fall through

JLS §14.11.3: when a switch rule applies, only that rule’s expression, block, or `throw` runs. Later rules are not entered.

```java
case 3 -> "Wednesday";
case 6, 7 -> "weekend";
```

There is no `break` after an arrow expression. The arrow already means “this rule only.” That is the main reason arrows are safer than colon groups for new code.

Comma-separated constants still share one rule: `case 6, 7 -> "weekend"`.

A switch block may use arrows or colons. Mixing them is a compile error. The Verified mixed-label file reported `different case kinds used in the switch`.

### 4.3 Arrow `switch` statements are actions, not values

Arrows are not limited to expressions. A **`switch` statement** may also use arrow rules (JLS §14.11). In a statement, the right-hand side of `->` must be a statement expression, a block, or `throw`. A produced value is discarded.

```java
switch (day) {
    case 3 -> System.out.println("arrowStmt=Wednesday");
    case 6, 7 -> System.out.println("arrowStmt=weekend");
    default -> System.out.println("arrowStmt=other");
}
```

This statement does not yield a `String`. It prints. The Verified program printed `arrowStmt=Wednesday`, `arrowStmt=weekend`, or `arrowStmt=other` according to `day`.

Classic colon statements need not be exhaustive. Arrow `switch` statements on classic selectors also need not be exhaustive in the same way colon statements need not be. A `switch` **expression** must be exhaustive. Prefer `default` whenever a leftover value should do something visible.

`switch` statements that use arrows still cannot write a non-statement expression such as `"Wednesday"` on the right of `->`. That form belongs to a `switch` expression.

### 4.4 Block rules and `yield`

When a path needs several statements, the arrow may introduce a block. In a `switch` expression, that block must produce a value. JLS §14.21: `yield` transfers control by causing the enclosing `switch` expression to produce a specified value.

```java
String kind = switch (day) {
    case 6, 7 -> {
        System.out.println("yieldBlock=weekend");
        yield "rest";
    }
    default -> {
        yield "work";
    }
};
```

The Verified program printed `yieldBlock=weekend` and `kind=rest` for day `6`. For other days it printed `kind=work` and did not print `yieldBlock=weekend`.

`yield` is not `return`. `return` leaves the method. `yield` leaves the `switch` expression and continues with the expression’s value.

`yield` is not `break`. `break` leaves a `switch` statement. A `switch` expression uses `yield` to finish with a value.

A `yield` with no enclosing `switch` expression is illegal. The Verified file reported `yield outside of switch expression`.

A block that can finish without `yield` or `throw` is illegal in a `switch` expression. The Verified `BrokenBlockNoYield` file reported `switch rule completes without providing a value`.

`yield` is a restricted identifier. Module 02 Chapter 01 already warned not to use `yield` as a type name. A method may still be named `yield` in some contexts, but `yield(...)` can be mistaken for a `yield` statement. This chapter’s rule is: use `yield` to produce a `switch` expression value, and avoid `yield` as a name.

### 4.5 Exhaustiveness

JLS §15.28.1: it is a compile-time error if a `switch` expression is not exhaustive.

For an `int` or `String` selector, listing every possible value is impractical. `default` makes the expression exhaustive (JLS §14.11.1.1).

```java
String dayName = switch (day) {
    case 3 -> "Wednesday";
}; // not exhaustive
```

The Verified broken file reported `the switch expression does not cover all possible input values`.

Add `default -> "other";` and the expression covers every leftover `int`.

Enums can be exhaustive by naming every constant. Module 15 teaches enums. If every enum constant is listed, `default` is permitted and not required.

If a `switch` expression still runs and no label applies to a non-`null` selector, evaluation throws `MatchException` (JLS §15.28.2). A classic `int` or `String` `switch` expression is a `switch` expression, so that residual rule applies even though the selector is classic. Compile-time exhaustiveness is meant to keep that residual path out of ordinary programs. Use `default` for leftover `int` values.

A classic `switch` **statement** behaves differently. When a non-`null` selector matches no label, a classic colon statement or a classic arrow statement completes normally and does nothing (JLS §14.11.3). An enhanced `switch` statement throws `MatchException` for that unmatched non-`null` selector. Enhanced statements, including later pattern and `case null` forms, are Chapter 10.

A `null` selector still throws `NullPointerException` unless a later `case null` form handles it. The Verified `NullSwitchExpression` program compiled, then failed. Chapter 10 teaches `case null`. This chapter’s habit remains a null guard before the `switch`.

### 4.6 Colon `switch` expressions use `yield` instead of a result assignment

A `switch` expression may use colon groups. Then each path must `yield` a value. Fall-through still exists until a `yield` or other abrupt completion.

```java
String colonName = switch (day) {
    case 3:
        yield "Wednesday";
    case 6:
    case 7:
        yield "weekend";
    default:
        yield "other";
};
```

The Verified program printed `colonName=Wednesday` for day `3`. Prefer arrows for new expressions. Colon expressions exist so older colon style can still produce a value. Do not mix colon groups with arrows in one block.

JLS §15.28.1 also requires that the last statement in a colon `switch` expression cannot complete normally. Every path must `yield` or otherwise leave abruptly.

### 4.7 Result types must agree

All result expressions of a `switch` expression must be compatible with one result type (JLS §15.28.1). `"Wednesday"` and `"other"` are both `String`. `1` and `"other"` are not a useful pair for a `String` assignment.

This chapter keeps every result a `String`. Mixed numeric results can promote, as other numeric expressions do. When the types disagree, make them agree rather than relying on a surprising common type.

A `switch` expression used as a standalone statement is illegal unless it is written as a `switch` statement. To print a result, assign it or pass it to `println`.

### 4.8 `throw` as an arrow body

An arrow may throw:

```java
default -> throw new IllegalArgumentException("day");
```

`throw` completes abruptly, so it satisfies “this path does not complete normally without a value.” Module 14 teaches exceptions. Use `throw` when a leftover value is a programming error rather than an `"other"` result. This chapter’s Verified program uses `default -> "other"` instead.

### 4.9 When to use an expression, a statement, or `if`

| Need | Prefer |
|------|--------|
| Choose one value from discrete constants | `switch` expression with arrows |
| Perform one action per constant | arrow `switch` statement |
| Existing colon code with `break` | classic `switch` statement from Chapter 04 |
| Ranges | `else if` chain |
| Two values | `? :` or a `switch` expression |
| Boolean choice | `if` / `else` |

A `switch` expression is usually clearer than assigning inside every colon `case`. The compiler’s exhaustiveness check is part of that clarity: a missing leftover path is an error, not a forgotten assignment.

## 5. Mechanism and Execution Flow

For `String dayName = switch (day) { case 3 -> "Wednesday"; default -> "other"; }` with `day = 3`:

1. Evaluate `day`. If that evaluation completes abruptly, the `switch` expression completes abruptly.
2. Find the matching label. `3` matches `case 3`.
3. Evaluate `"Wednesday"`. That value becomes the value of the `switch` expression.
4. Store the value in `dayName`.

If `day` is `9`, no listed constant matches. `default` applies and the value is `"other"`.

```mermaid
flowchart TD
  eval["Evaluate selector"] --> match{"Matching arrow or default?"}
  match -->|expression rule| expr["Evaluate expression; that value is the result"]
  match -->|block rule| block["Run block"]
  block --> yld{"yield value?"}
  yld -->|yes| result["Switch expression value is that yield"]
  yld -->|throw| abrupt["Switch expression completes abruptly"]
  match -->|no label, null selector| npe["NullPointerException"]
  match -->|expression, no label, non-null| matchEx["MatchException residual"]
```

Read the diagram from top to bottom. It describes a `switch` **expression**. A matching arrow runs only that rule. A block rule must `yield` a value or leave abruptly. Exhaustiveness checking rejects many “no label” cases at compile time. A `null` selector still fails at run time unless `null` is handled. If an expression still reaches a non-`null` unmatched value, the residual failure is `MatchException`. A classic `switch` statement that matches no non-`null` value completes and does nothing.

For a block rule:

1. The matching block starts.
2. Statements run in order.
3. `yield "rest"` evaluates `"rest"` and finishes the `switch` expression with that value.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`switch` expression** | `switch` that produces a value |
| **Arrow rule** | `case` or `default` followed by `->` and a body |
| **`yield`** | Statement that supplies the value of the enclosing `switch` expression |
| **Exhaustive** | Every possible selector value is handled |
| **Result expression** | Expression whose value can become the `switch` expression’s value |
| **Switch rule block** | `{ ... }` body of an arrow rule |

## 7. Syntax and Language Rules

```java
String value = switch (selector) {
    case constant -> "match";
    case other -> {
        yield "block-match";
    }
    default -> "leftover";
};
```

Rules:

- A `switch` expression must be exhaustive.
- Arrow rules do not fall through.
- A block rule in a `switch` expression must `yield` or otherwise not complete normally.
- `yield` needs an enclosing `switch` expression.
- One switch block uses arrows or colons, not both.
- Result expressions must be compatible with one result type.
- A `null` classic reference selector throws `NullPointerException` unless `null` is handled.

## 8. Step-by-Step Examples

### 8.1 Verified program: arrows, `yield`, statements, colon `yield`

File: [`examples/03-control-flow/05-switch-expressions/SwitchExpressions.java`](../examples/03-control-flow/05-switch-expressions/SwitchExpressions.java)

```bash
javac SwitchExpressions.java
java SwitchExpressions
java SwitchExpressions 6
java SwitchExpressions 9
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments, day 3:**

```text
day=3
dayName=Wednesday
kind=work
arrowStmt=Wednesday
colonName=Wednesday
```

**Verified, argument `6`:**

```text
day=6
dayName=weekend
yieldBlock=weekend
kind=rest
arrowStmt=weekend
colonName=weekend
```

**Verified, argument `9`:**

```text
day=9
dayName=other
kind=work
arrowStmt=other
colonName=other
```

Reading the important results:

- `dayName=` is the arrow expression result.
- Day `6` enters the weekend block, prints `yieldBlock=weekend`, and yields `rest`.
- Other days yield `work` and skip the weekend print.
- `arrowStmt=` is an arrow `switch` statement, not a value.
- `colonName=` is a colon `switch` expression that yields.

### 8.2 Verified compile failure: non-exhaustive expression

File: [`examples/03-control-flow/05-switch-expressions/BrokenNonExhaustiveSwitchExpr.java`](../examples/03-control-flow/05-switch-expressions/BrokenNonExhaustiveSwitchExpr.java)

```text
BrokenNonExhaustiveSwitchExpr.java:10: error: the switch expression does not cover all possible input values
        String dayName = switch (day) {
                         ^
1 error
```

Add `default`, or cover every value of a finite selector such as an enum.

### 8.3 Verified compile failure: string in a block without `yield`

File: [`examples/03-control-flow/05-switch-expressions/BrokenMissingYield.java`](../examples/03-control-flow/05-switch-expressions/BrokenMissingYield.java)

```text
BrokenMissingYield.java:13: error: not a statement
                "Wednesday";
                ^
1 error
```

A string literal is an expression, not a statement. Write `yield "Wednesday";` or use `case 3 -> "Wednesday";`.

### 8.4 Verified compile failure: block that never yields

File: [`examples/03-control-flow/05-switch-expressions/BrokenBlockNoYield.java`](../examples/03-control-flow/05-switch-expressions/BrokenBlockNoYield.java)

```text
BrokenBlockNoYield.java:13: error: switch rule completes without providing a value
            }
            ^
  (switch rules in switch expressions must either provide a value or throw)
1 error
```

The block printed and then finished. A `switch` expression still needs a value.

### 8.5 Verified compile failure: `yield` outside a `switch` expression

File: [`examples/03-control-flow/05-switch-expressions/BrokenYieldOutsideSwitch.java`](../examples/03-control-flow/05-switch-expressions/BrokenYieldOutsideSwitch.java)

```text
BrokenYieldOutsideSwitch.java:9: error: yield outside of switch expression
        yield "Wednesday";
        ^
1 error
```

### 8.6 Verified compile failure: mixed arrows and colons

File: [`examples/03-control-flow/05-switch-expressions/BrokenMixedSwitchLabels.java`](../examples/03-control-flow/05-switch-expressions/BrokenMixedSwitchLabels.java)

```text
BrokenMixedSwitchLabels.java:12: error: different case kinds used in the switch
            default:
            ^
1 error
```

### 8.7 Verified runtime failure: `null` selector

File: [`examples/03-control-flow/05-switch-expressions/NullSwitchExpression.java`](../examples/03-control-flow/05-switch-expressions/NullSwitchExpression.java)

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.hashCode()" because "<local3>" is null
	at NullSwitchExpression.main(NullSwitchExpression.java:12)
```

That `hashCode` text is a JVM diagnostic. The language rule is the null selector failure: `default` does not match `null`. Guard `null` before the `switch`. Chapter 10 teaches `case null`.

### 8.8 Colon assignment style versus `switch` expression (Illustrative)

```java
String dayName;
switch (day) {
    case 3:
        dayName = "Wednesday";
        break;
    default:
        dayName = "other";
        break;
}
```

This statement form works and can forget a `break` or an assignment. The expression form makes the result the `switch` itself.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| A `switch` expression may omit leftover values | It must be exhaustive |
| Arrow rules need `break` | Arrows do not fall through |
| `yield` returns from the method | `yield` supplies the `switch` expression value |
| A block may end after a `println` | A `switch` expression block must yield or throw |
| `default` matches `null` | `null` throws unless `null` is handled |
| Arrows and colons may mix in one block | One switch block uses one case kind |
| `"Wednesday";` inside a block yields that string | Write `yield "Wednesday";` or an expression rule |
| Arrow `switch` statements produce a stored value by themselves | A statement performs actions; use a `switch` expression for a value |

## 10. Edge Cases and Limitations

- Selector evaluation happens once, as with `switch` statements.
- `yield` cannot jump out of a method or lambda that sits inside the `switch`. There are no non-local yields.
- `return` cannot leave a `switch` expression. Writing one there is a compile-time error (JLS §14.17).
- `throw` is a legal way for a rule to finish without a normal value.
- Classic colon `switch` statements still need `break` to avoid fall-through. Arrow statements do not.
- Exhaustiveness for `int` and `String` is usually `default`. Exhaustiveness for enums can be a full constant list.
- Pattern exhaustiveness is later. This chapter’s exhaustiveness idea is: leftover values need a home.
- If a `switch` expression finds no label for a non-`null` selector, evaluation throws `MatchException` (JLS §15.28.2). Compile-time exhaustiveness is the usual protection. A classic `switch` statement that matches no label for a non-`null` selector completes normally (JLS §14.11.3). An enhanced `switch` statement throws `MatchException`; Chapter 10 teaches that form.
- Unlabeled `break` finishes a `switch` statement. A `switch` expression block finishes with `yield` or `throw`.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| A value from discrete constants | arrow `switch` expression | the result is the expression; no fall-through |
| Several steps before the value | block rule plus `yield` | statements stay in the rule |
| Actions only | arrow `switch` statement | no dummy result |
| Leftover `int` / `String` values | `default` | exhaustiveness and a visible leftover path |
| Invalid leftover values | `throw` | the path is an error, not an `"other"` string |
| Ranges | `else if` | `case` labels are constants |

Arrows remove the forgotten-`break` bug. Exhaustiveness removes the forgotten leftover path. The cost is learning `yield` and writing `default` even when you believe the listed cases are enough for today’s inputs.

## 12. Language Comparisons

| Topic | Java `switch` expression | Java classic `switch` statement | `? :` |
|-------|--------------------------|----------------------------------|-------|
| Result | a value | no value | a value |
| Paths | several | several | two |
| Fall-through | arrows: no; colons: yes until `yield` | yes unless `break` | no |
| Exhaustiveness | required | classic form optional | both branches required |

## 13. Real-World Use Cases

- Map a day number to a name
- Map a command string to an action word
- Choose a status code from a small integer
- Compute a value after a short log line inside a block rule
- Replace a chain of assignments in colon cases

## 14. Revision and Mastery

Track B recap:

- A `switch` expression is a value. It must be exhaustive.
- Arrows run one rule. `yield` is for block rules.
- `yield` is not `return`. `default` is not a `null` handler.
- Arrow statements are for actions. Colon statements remain legal and fall-through-prone.

Mastery checks:

1. Why does a `switch` expression on `int` usually need `default`?
2. What is the difference between `case 3 -> "Wednesday";` and `case 3 -> { yield "Wednesday"; }`?
3. Why does `default` fail to handle a `null` `String` selector?

## 15. Exercises

### Beginner

1. Write a `switch` expression that maps `1` to `"one"`, `2` to `"two"`, and everything else to `"other"`.
2. Run `SwitchExpressions` with no arguments, `6`, and `9`. Which lines change?
3. Why does a `switch` expression with only `case 3` fail to compile?
4. Rewrite `case 3 -> { yield "Wednesday"; }` as an expression rule.

### Intermediate

5. Write a block rule that prints a note and then yields `"rest"`.
6. Why is `"Wednesday";` illegal inside a `switch` expression block?
7. Explain why arrows do not need `break`.
8. Guard a `String` selector before a `switch` expression.

### Advanced

9. Distinguish `yield`, `return`, and `break` in `switch` code.
10. Why may a colon `switch` statement omit `default` while a `switch` expression may not?
11. What compile error appears if one `switch` mixes `->` and `:` labels?

## 16. Interview Questions

1. **What is a `switch` expression?** A `switch` that produces a value and must be exhaustive.
2. **Do arrow cases fall through?** No. Only the matching rule runs.
3. **What does `yield` do?** It supplies the value of the enclosing `switch` expression.
4. **Why add `default` to an `int` `switch` expression?** `int` has more values than a short case list, so `default` makes the expression exhaustive.
5. **Does `default` match `null`?** No. A `null` selector throws `NullPointerException` unless `null` is handled.

## 17. Solutions and Discussion

1. `switch (n) { case 1 -> "one"; case 2 -> "two"; default -> "other"; }`
2. Default: Wednesday / work. Argument `6`: weekend / rest and the yield-block print. Argument `9`: other / work.
3. An `int` selector can be any `int`. Without `default` or a full covering list, the expression is not exhaustive.
4. `case 3 -> "Wednesday";`
5. `case 6, 7 -> { System.out.println("weekend"); yield "rest"; }`
6. A string literal is not a statement. The block needs `yield "Wednesday";`.
7. JLS arrow rules execute only the matching rule. Fall-through is a colon-group rule.
8. `if (command == null) { ... } else { String action = switch (command) { ... }; }`
9. `yield` finishes a `switch` expression with a value. `return` finishes the method. `break` finishes a `switch` statement or loop.
10. A classic statement may do nothing for an unmatched value. An expression must produce a value for every selector, so leftover values need a label.
11. `different case kinds used in the switch`

## 18. Chapter Summary

- A `switch` expression produces a value and must be exhaustive.
- Arrow rules run one path and do not fall through.
- Block rules use `yield` to supply the value. `yield` is not `return`.
- Arrow `switch` statements perform actions. Colon `switch` expressions use `yield` on each path.
- `default` usually makes an `int` or `String` expression exhaustive. `default` does not match `null`.
- The Verified program shows arrow values, a yielding block, an arrow statement, and a colon expression. The broken files record missing exhaustiveness, missing `yield`, `yield` outside a `switch`, mixed labels, and the null-selector failure.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `while` and `do-while` | [06-while-and-do-while.md](06-while-and-do-while.md) |
| Pattern matching and `case null` | Chapter 10 |
| Enums, records, sealed exhaustiveness | Module 15 |
| Exceptions and `throw` | Module 14 |
| `break` / `continue` with loops | Chapter 09 |

Next: [06-while-and-do-while.md](06-while-and-do-while.md)

## 20. References and Further Reading

- [JLS Java SE 21, §15.28 `switch` Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28)
- [JLS §15.28.1 The Switch Block of a `switch` Expression](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.1)
- [JLS §15.28.2 Run-Time Evaluation of `switch` Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.2)
- [JLS §14.17 The `return` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)
- [JLS §14.21 The `yield` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.21)
- [JLS §14.11 The `switch` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11)
- [JLS §14.11.1.1 Exhaustive Switch Blocks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1)
- [JLS §14.11.3 Execution of a `switch` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.3)
- [Module 03 Chapter 04 — Switch Statements](04-switch-statements.md)
- [Module 02 Chapter 14 — Statements, Expressions, and Blocks](../02-java-fundamentals/14-statements-expressions-and-blocks.md)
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

- Performance → exhaustiveness and arrows are language rules; switch bytecode is a later JVM topic.
- Security → command strings remain a control-flow example.
- Pattern matching, `case null`, records, sealed types → Chapter 10 and Module 15.
- Full exception handling → Module 14; `throw` is named only as a legal rule body.
