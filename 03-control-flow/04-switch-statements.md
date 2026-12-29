# Switch Statements

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 04 — Switch Statements  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/04-switch-statements/SwitchStatements.java` compiled and ran with no arguments and with arguments `6` and `stop`. `BrokenLongSwitch.java`, `BrokenBooleanSwitch.java`, `BrokenDuplicateCase.java`, and `BrokenNonConstantCase.java` produced the recorded `javac` errors. `NullSwitchSelector.java` compiled and then threw the recorded `NullPointerException`. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Write a classic **`switch` statement** with a selector, `case` labels, and `default`.
- Name the classic selector types: `char`, `byte`, `short`, `int`, their wrappers, and `String`, and reject the primitive selectors `long`, `boolean`, `float`, and `double`.
- Require every `case` constant to be a **constant expression**, and reject a non-`final` local in a `case` label.
- Predict that duplicate `case` constants are a compile error.
- Use **`break`** to leave a `switch`, and predict **fall-through** when `break` is omitted.
- Share one statement group with stacked labels or comma-separated constants.
- Match `String` cases with `equals`, and recognize `NullPointerException` when a classic `String` selector is `null`.
- Choose `switch` for discrete values and an `else if` chain for ranges.
- Say that a classic `switch` statement need not be exhaustive: an unmatched non-`null` selector does nothing.

## 2. Prerequisites

- [03-nested-and-else-if.md](03-nested-and-else-if.md) — `else if` chains; first match; ranges
- [01-boolean-conditions.md](01-boolean-conditions.md) — conditions; `equals`
- [02-if-else.md](02-if-else.md) — `if` / `else` paths
- [../02-java-fundamentals/10-final-and-constants.md](../02-java-fundamentals/10-final-and-constants.md) — constant variables; constant expressions
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — `equals`; `null`
- [../02-java-fundamentals/13-wrapper-types-and-boxing.md](../02-java-fundamentals/13-wrapper-types-and-boxing.md) — `Integer` unboxing
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — `break` as abrupt completion; `switch` named
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — `Integer.parseInt`

Refreshers used here:

- An **`else if` chain** tests boolean conditions in order. First match wins.
- A **constant variable** is a `final` primitive or `String` initialized with a constant expression. `static final int WEDNESDAY = 3;` is a constant variable. A `parseInt` result is not.
- `equals` compares `String` content. `==` on references tests identity.
- A wrapper such as `Integer` unboxes to its primitive. Unboxing `null` throws `NullPointerException`.
- `break` transfers control. Module 02 named it. This chapter uses unlabeled `break` to leave a `switch`.
- `args` holds command-line arguments.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- The **selector** is the expression in `switch (selector)`.
- A **`case` label** names one or more constant values of the selector.
- **`default`** is the label used when no `case` matches, for a non-`null` selector.
- A **statement group** is the statements after a colon label, up to the next label or the end of the `switch`.
- **Fall-through** means execution continues into the next group because the current group did not `break`.
- A **classic `switch` statement** in this chapter uses colon labels and the classic selector types. Java 21 also has enhanced `switch` forms. Those wait for later chapters.

Arrow cases, `yield`, and `switch` expressions are Chapter 05. Pattern matching and `case null` are Chapter 10. Enums in depth are Module 15. This chapter mentions enum selectors only as a later discrete type.

## 3. Why This Concept Exists

Chapter 03 used `else if` chains for ordered ranges. Many decisions are not ranges. They are discrete values: day `3`, command `"stop"`, grade `'B'`.

Three failures show up immediately:

1. `switch (day)` does not compile when `day` is a primitive `long` or a primitive `boolean`.
2. `case match:` does not compile when `match` is an ordinary local. The label needs a constant.
3. A `case` without `break` keeps running into the next `case`. The program compiles and prints extra lines.

**`switch`** transfers control to a matching constant. **`break`** leaves the `switch`. Together they make a multi-way choice on one value readable, as long as fall-through is intentional.

## 4. Conceptual Explanation

### 4.1 `switch` transfers control by selector value

JLS §14.11: a `switch` statement transfers control to one of several statements or expressions, depending on the value of an expression. That expression is the **selector**.

```java
switch (day) {
    case 1:
        System.out.println("dayName=Monday");
        break;
    case WEDNESDAY:
        System.out.println("dayName=Wednesday");
        break;
    default:
        System.out.println("dayName=other");
        break;
}
```

The selector is evaluated once. Then Java looks for a matching `case`. If none matches and `default` is present, `default` applies. The Verified program printed `dayName=Wednesday` when `day` was `3`, and `dayName=weekend` when the argument was `6`.

Useful mental model: `switch` is a labeled jump table. The selector chooses a label. Execution starts there. Colon groups keep running downward until `break`, `return`, or the end of the `switch`.

### 4.2 Classic selector types

JLS §14.11: the selector type must be `char`, `byte`, `short`, `int`, or a reference type, or a compile-time error occurs.

For a **classic** `switch` that uses only constant `case` labels, the practical selector types are:

| Selector type | Matching |
|---------------|----------|
| `char`, `byte`, `short`, `int` | `==` with the case constant |
| `Character`, `Byte`, `Short`, `Integer` | unbox, then `==` |
| `String` | `equals` with the case constant |
| enum type | enum constant identity |

Java 21 also allows other reference selectors with patterns. That enhanced form is Chapter 10. This chapter stays with the classic constant-label form.

These **primitive** types are not selector types:

| Type | Why it is rejected | Alternative |
|------|--------------------|-------------|
| `long` | primitive `long` is not a switch selector | `if` / `else`, or narrow only when the value is known to fit |
| `boolean` | primitive `boolean` is not a switch selector | `if` / `else` |
| `float`, `double` | not switch selectors | `if` / `else` with care for `NaN` |

The Verified broken files recorded `selector type long is not allowed` and `selector type boolean is not allowed`.

JLS §14.11.1: switch blocks are not designed to work with `boolean`, `long`, `float`, and `double`. The selector of a `switch` cannot have one of those primitive types.

Java 21 does allow a reference selector such as `Boolean`, `Long`, or `Object`. That is an enhanced `switch`. It must be exhaustive, and Chapter 10 teaches that form. A classic `case true:` label is not compatible with a `Boolean` selector. Use `if` / `else` for `boolean` and `Boolean` choices in this chapter.

### 4.3 `case` constants must be constant expressions

JLS §14.11.1: every `case` constant must be a constant expression, or the name of an enum constant.

```java
case 3:
case 'B':
case "stop":
case WEDNESDAY:
```

`WEDNESDAY` works because it is a constant variable. This does not compile:

```java
int match = 3;
switch (day) {
    case match:  // constant expression required
```

The Verified broken file reported `constant expression required`. A non-`final` local can change, so it cannot be a compile-time `case` label. Use `if (day == match)` when the compared value is computed at run time.

Duplicate case values are also illegal. The Verified duplicate-case file reported `duplicate case label`.

### 4.4 Colon groups, `break`, and fall-through

A classic `case` uses a colon. The statements after that colon are a statement group. JLS §14.11.3: when a colon label applies, all the statements that follow it in the switch block are executed, including those after subsequent labels. That continuation is **fall-through**.

```java
switch (k) {
    case 1:
        System.out.print("one ");
    case 2:
        System.out.print("too ");
    case 3:
        System.out.println("many");
}
```

The Verified `howMany(2)` call started at `case 2` and printed `too many`. `case 1` was skipped. `case 2` did not `break`, so execution continued into `case 3`.

Unlabeled **`break`** completes the `switch` normally (JLS §14.11.3). After `break`, the next statement after the whole `switch` runs.

```java
case WEDNESDAY:
    System.out.println("dayName=Wednesday");
    break;
```

Most everyday colon switches `break` at the end of each group. Fall-through is legal. It is also a common accidental bug when a `break` is forgotten. If fall-through is intended, a comment such as `// fall through` helps the next reader.

`return` also leaves the `switch`, because it leaves the method. That is a different transfer. Do not use `return` only to imitate `break` unless leaving the method is what you mean.

Chapter 09 teaches `break` and `continue` with loops and labels. This chapter needs unlabeled `break` as the way to finish a colon group.

### 4.5 Sharing a group: stacked labels and commas

Two labels can share one group.

Stacked labels:

```java
case 6:
case 7:
    System.out.println("dayName=weekend");
    break;
```

Comma-separated constants, available in modern Java:

```java
case 6, 7:
    System.out.println("commaWeekend=yes");
    break;
```

Both forms mean “6 or 7.” The Verified program printed `dayName=weekend` and `commaWeekend=yes` for argument `6`. For the default day `3`, it printed `commaWeekend=no`.

Stacked labels without statements between them are intentional fall-through: the first label falls into the second, then into the shared statements.

### 4.6 `default` and unmatched classic switches

`default` applies when no `case` matches, for a non-`null` selector (JLS §14.11.1.2). At most one `default` is allowed.

A classic `switch` statement is **not** required to be exhaustive (JLS §14.11.2). If no label applies and the selector is not `null`, the `switch` completes normally and does nothing. That silent skip is a common bug. A `default` group makes the leftover case visible.

`default` may appear before other `case` labels. If it does, fall-through can still continue into later groups unless `default` breaks. Prefer `default` last.

Enhanced `switch` statements in Java 21 must be exhaustive. This chapter’s classic colon switches are the compatibility form that may omit `default`.

### 4.7 `String` cases use `equals`

JLS §14.11.1.2: for a `String` selector, case equality is defined by `String.equals`, not by `==`.

```java
switch (command) {
    case "stop":
        System.out.println("action=halt");
        break;
    case "go":
        System.out.println("action=start");
        break;
    default:
        System.out.println("action=unknown");
        break;
}
```

The Verified program printed `action=start` for `"go"` and `action=halt` for argument `stop`. `"Stop"` would not match `"stop"`. `equals` is case-sensitive.

A `null` `String` selector does not match a string constant. For a classic `switch` with no `case null` label, Java throws `NullPointerException` (JLS §14.11.3). The Verified `NullSwitchSelector` program compiled, then failed with:

```text
Cannot invoke "String.hashCode()" because "<local2>" is null
```

That text is a JVM diagnostic. The language rule is the null selector failure. Guard `command != null` before the `switch`, or use Chapter 10’s `case null` when that chapter is reached. This chapter’s habit is the null guard.

### 4.8 Wrapper selectors unbox

An `Integer` selector is unboxed, then matched like `int` (JLS §14.11.1.2). The Verified program assigned `Integer boxedDay = day` and printed `boxed=Wednesday` when `day` was `3`.

A `null` `Integer` selector is the same class of failure as a `null` `String` selector: the classic `switch` cannot unbox `null`. Guard the wrapper, or handle `null` before the `switch`.

### 4.9 Locals inside a `switch` block

The `switch` body is one block. A local declared in one colon group is visible in later groups of the same `switch`, because fall-through can reach those groups. Two groups cannot both declare the same local name.

```java
switch (day) {
    case 3: {
        int bonus = 5;
        System.out.println("bonus=" + bonus);
        break;
    }
    default:
        break;
}
```

Braces around a group make that group a nested block and keep its locals inside. This chapter’s Verified program uses braces only on the `switch` itself. Nested braces are the safe habit when a case needs a local.

### 4.10 `switch` versus `else if`

| Question | Prefer |
|----------|--------|
| One value equals one of several constants | `switch` |
| Ranges such as `score >= 90` | `else if` chain |
| Boolean yes/no | `if` / `else` |
| Combined requirements | `&&` / `if` |

`switch` cannot write `case score >= 90`. Range tests stay in Chapter 03. A chain of `command.equals("stop")` tests also works. `switch` is usually clearer when every branch is an equality test on the same selector.

Arrow `switch` statements do not fall through. Chapter 05 teaches arrow form with `switch` expressions. This chapter’s job is the classic colon statement, including the fall-through rule that arrows later remove.

## 5. Mechanism and Execution Flow

For `switch (day)` with `day = 3` and a `WEDNESDAY` case:

1. Evaluate `day`. If that evaluation completes abruptly, the `switch` completes abruptly.
2. Compare the value with each case constant. `3` matches `WEDNESDAY`.
3. Start executing the matching statement group.
4. `println` runs. `break` completes the `switch` normally.
5. The next statement after the `switch` runs.

If `day` is `2` and only cases `1`, `3`, `6`, `7`, and `default` exist, no `case` matches. `default` applies.

```mermaid
flowchart TD
  eval["Evaluate selector"] --> match{"Matching case?"}
  match -->|yes| group["Run that colon group"]
  match -->|no| hasDefault{"default present?"}
  hasDefault -->|yes| defGroup["Run default group"]
  hasDefault -->|no| skip["Classic switch does nothing"]
  group --> brk{"break, return, or end?"}
  defGroup --> brk
  brk -->|break or end| next["Continue after the switch"]
  brk -->|no break, more groups| fall["Fall through to the next group"]
  fall --> brk
```

Read the diagram from top to bottom. A matching label or `default` chooses the starting group. Colon execution continues downward until `break`, another abrupt completion, or the end of the `switch`. A classic unmatched non-`null` selector with no `default` skips every group.

For `howMany(2)`:

1. Selector `2` matches `case 2`.
2. Print `too `.
3. No `break`. Fall through to `case 3`.
4. Print `many` and a newline.
5. The `switch` ends.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Selector** | Expression in `switch (selector)` whose value chooses a label |
| **`case` label** | Label naming one or more constant values |
| **`default`** | Label used when no `case` matches a non-`null` selector |
| **Statement group** | Statements after a colon label |
| **Fall-through** | Continuing into the next group because the current group did not stop |
| **Constant expression** | Compile-time constant usable as a `case` label |
| **Classic `switch` statement** | Colon-label `switch` on a classic selector type |

## 7. Syntax and Language Rules

```java
switch (selector) {
    case constant:
        // statements
        break;
    case other1, other2:
        // shared group
        break;
    default:
        // leftover
        break;
}
```

Rules:

- Parentheses around the selector are required.
- Classic constant-label selectors: `char`, `byte`, `short`, `int`, their wrappers, `String`, and enums.
- `case` constants must be constant expressions or enum constant names.
- No two case constants in one switch block may have the same value.
- Colon groups fall through unless `break`, `return`, or another abrupt completion stops them.
- A classic unmatched non-`null` selector with no `default` does nothing.
- A `null` classic reference selector throws `NullPointerException` unless a later `case null` form handles it.

## 8. Step-by-Step Examples

### 8.1 Verified program: cases, `break`, fall-through, `String`, wrappers

File: [`examples/03-control-flow/04-switch-statements/SwitchStatements.java`](../examples/03-control-flow/04-switch-statements/SwitchStatements.java)

```bash
javac SwitchStatements.java
java SwitchStatements
java SwitchStatements 6
java SwitchStatements stop
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
day=3
command=go
dayName=Wednesday
commaWeekend=no
action=start
gradeBand=pass
howMany k=2
too many
boxed=Wednesday
```

**Verified, argument `6`:**

```text
day=6
command=go
dayName=weekend
commaWeekend=yes
action=start
gradeBand=pass
howMany k=2
too many
boxed=weekend
```

**Verified, argument `stop`:**

```text
day=3
command=stop
dayName=Wednesday
commaWeekend=no
action=halt
gradeBand=pass
howMany k=2
too many
boxed=Wednesday
```

Reading the important results:

- Day `3` matches the constant variable `WEDNESDAY`.
- Argument `6` matches both the stacked `case 6:` / `case 7:` group and `case 6, 7`.
- `command=go` prints `action=start`. Argument `stop` prints `action=halt`.
- `gradeBand=pass` shows a `char` selector with comma constants `'A', 'B'`.
- `too many` shows fall-through from `case 2` into `case 3`.
- `boxed=` shows an `Integer` selector after unboxing.

### 8.2 Verified compile failure: `long` selector

File: [`examples/03-control-flow/04-switch-statements/BrokenLongSwitch.java`](../examples/03-control-flow/04-switch-statements/BrokenLongSwitch.java)

```text
BrokenLongSwitch.java:10: error: selector type long is not allowed
        switch (day) {
               ^
1 error
```

### 8.3 Verified compile failure: `boolean` selector

File: [`examples/03-control-flow/04-switch-statements/BrokenBooleanSwitch.java`](../examples/03-control-flow/04-switch-statements/BrokenBooleanSwitch.java)

```text
BrokenBooleanSwitch.java:10: error: selector type boolean is not allowed
        switch (ready) {
               ^
1 error
```

Use `if (ready)` for a boolean choice.

### 8.4 Verified compile failure: duplicate `case`

File: [`examples/03-control-flow/04-switch-statements/BrokenDuplicateCase.java`](../examples/03-control-flow/04-switch-statements/BrokenDuplicateCase.java)

```text
BrokenDuplicateCase.java:14: error: duplicate case label
            case 3:
            ^
1 error
```

### 8.5 Verified compile failure: non-constant `case`

File: [`examples/03-control-flow/04-switch-statements/BrokenNonConstantCase.java`](../examples/03-control-flow/04-switch-statements/BrokenNonConstantCase.java)

```text
BrokenNonConstantCase.java:12: error: constant expression required
            case match:
                 ^
1 error
```

### 8.6 Verified runtime failure: `null` `String` selector

File: [`examples/03-control-flow/04-switch-statements/NullSwitchSelector.java`](../examples/03-control-flow/04-switch-statements/NullSwitchSelector.java)

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.hashCode()" because "<local2>" is null
	at NullSwitchSelector.main(NullSwitchSelector.java:12)
```

The source compiled. The selector was `null`. Guard `null` before a classic `String` switch.

### 8.7 Range tests stay in `else if` (Illustrative)

```java
if (score >= 90) {
    letter = "A";
} else if (score >= 80) {
    letter = "B";
}
```

`case >= 90:` is not classic `switch` syntax. Use a chain for bands.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Any type can be a classic `switch` selector | Classic constant-label selectors are a fixed set; primitive `long` and `boolean` are rejected |
| `case match:` may use a local | The label needs a constant expression |
| Colon `case` stops at the next label | Without `break`, execution falls through |
| `default` is required | Classic `switch` statements may omit it and then skip unmatched values |
| `String` cases use `==` | Matching uses `equals` |
| A `null` `String` selector matches `default` | A classic `switch` throws `NullPointerException` |
| `switch` can replace every `else if` chain | Range tests are not constant `case` labels |
| Duplicate `case 3` is only a warning | `javac` reports `duplicate case label` |

## 10. Edge Cases and Limitations

- Selector evaluation happens once. A later change to `day` inside a group does not re-choose the label.
- Fall-through can run a later `default` group if that group sits below the starting label and no `break` intervenes.
- `break` with a label is Chapter 09. Unlabeled `break` leaves the innermost `switch` or loop.
- A `switch` inside a loop: unlabeled `break` leaves the `switch`, not the loop.
- For `byte` and `short` selectors, an `int` case constant must fit the selector type.
- Classic `switch` does not handle `case null`. Chapter 10 teaches that label.
- Enums are a natural `switch` selector. Module 15 teaches enums. The matching idea is the same: one constant, one label.
- Arrow rules in a `switch` statement do not fall through. Chapter 05 teaches arrows.
- Java 21 enhanced `switch` on other reference types must be exhaustive. This chapter’s classic form need not be.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Equality on one discrete value | `switch` | labels show the constants |
| Numeric bands | `else if` chain | `switch` cases are constants, not ranges |
| Boolean choice | `if` / `else` | `boolean` is not a selector |
| Shared action for two constants | stacked or comma `case` | one group, two labels |
| Stop after a group | `break` | prevents accidental fall-through |
| Leftover values | `default` | unmatched classic selectors otherwise do nothing |
| Possibly missing `String` | null guard before `switch` | classic `null` selector throws |

Colon `switch` is familiar and fall-through-prone. Arrow form, taught next, removes fall-through. This chapter still needs colon form because existing code uses it and because fall-through must be understood to read that code.

## 12. Language Comparisons

| Topic | Java classic `switch` | C `switch` | Python 3.10+ `match` |
|-------|------------------------|------------|----------------------|
| Selector | restricted types | integer-like | structural patterns |
| Fall-through | yes, unless `break` | yes, unless `break` | no |
| `String` cases | yes, `equals` | no | yes, as a pattern |
| Missing match | do nothing if no `default` | do nothing if no `default` | no match continues if no catch-all |

Java’s classic fall-through matches C. Forgetting `break` is a shared hazard.

## 13. Real-World Use Cases

- Command strings: `"stop"`, `"go"`, `"help"`
- Day numbers or menu choices
- Character codes such as grade letters
- Protocol state values that are small integers
- Wrapper `Integer` values from APIs that box `int`

## 14. Revision and Mastery

Track B recap:

- Classic `switch` jumps to a constant label, then colon groups fall through.
- `break` is the usual end of a group.
- Case labels are compile-time constants.
- `String` matching is `equals`. `null` fails a classic switch.
- Ranges stay in `else if`. Exhaustiveness and arrows come next.

Mastery checks:

1. What does `howMany(2)` print, and why?
2. Why does `case match:` fail when `match` is `int match = 3`?
3. What happens if a classic `String` switch receives `null`?

## 15. Exercises

### Beginner

1. Write a `switch` that prints `one`, `two`, or `other` for an `int` `n`.
2. Run `SwitchStatements` with no arguments, `6`, and `stop`. Which lines change?
3. Why is `switch (ready)` illegal when `ready` is `boolean`?
4. Add `break` so each day-name group stops.

### Intermediate

5. Predict `howMany(1)`, `howMany(2)`, and `howMany(3)`.
6. Share one group for days `6` and `7` with stacked labels, then with commas.
7. Why must `case WEDNESDAY` use a constant variable rather than `int wednesday = 3`?
8. Write a null guard before `switch (command)` when `command` is a `String`.

### Advanced

9. Explain fall-through with the JLS rule that all following statements in the switch block run.
10. Give one reason to omit `default` and one reason that omission is risky.
11. Why does `"Stop"` fail to match `case "stop"`?

## 16. Interview Questions

1. **Which types can a classic constant-label `switch` selector have?** `char`, `byte`, `short`, `int`, their wrappers, `String`, and enums. Primitive `long` and `boolean` are illegal. Java 21 enhanced switches on other reference types are Chapter 10.
2. **What is fall-through?** Colon execution continues into later groups when `break` is missing.
3. **Must `case` labels be constants?** Yes: constant expressions or enum constant names.
4. **How does `switch` compare `String` values?** With `equals`.
5. **What does a classic `switch` do with a `null` selector?** It throws `NullPointerException` unless a `case null` form handles it.

## 17. Solutions and Discussion

1. `switch (n) { case 1: print one; break; case 2: print two; break; default: print other; break; }`
2. Default: `dayName=Wednesday`, `action=start`. Argument `6`: weekend lines. Argument `stop`: `action=halt`. Fall-through `too many` is independent of those arguments.
3. `boolean` is not a switch selector type. Use `if (ready)`.
4. Put `break;` at the end of each group that should not continue.
5. `howMany(1)` prints `one too many`. `howMany(2)` prints `too many`. `howMany(3)` prints `many`.
6. `case 6: case 7:` or `case 6, 7:` then the shared statements and `break`.
7. `int wednesday = 3` is not a constant expression. `static final int WEDNESDAY = 3` is.
8. `if (command == null) { ... } else { switch (command) { ... } }`
9. After the matching colon label, Java executes following statements in the switch block, including later groups, until `break` or the end.
10. Omitting `default` is legal for classic switches. It is risky because an unexpected value silently does nothing.
11. `String` cases use `equals`, which is case-sensitive. `"Stop"` is not equal to `"stop"`.

## 18. Chapter Summary

- A classic `switch` statement evaluates a selector and jumps to a matching constant `case` or to `default`.
- Classic selectors include `int`, `char`, `String`, and the small integral wrappers. Primitive `long` and `boolean` are illegal.
- `case` labels need constants. Duplicates are errors.
- Colon groups fall through unless `break` or another transfer stops them.
- `String` cases use `equals`. A classic `null` selector throws.
- Classic switches need not be exhaustive; unmatched non-`null` values do nothing without `default`.
- The Verified program shows day, weekend, command, grade, fall-through, and boxed selectors. The broken files record illegal selectors, a duplicate case, a non-constant case, and the null-selector failure.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Arrow cases, `yield`, `switch` expressions, exhaustiveness idea | [Chapter 05](05-switch-expressions.md) |
| Pattern matching and `case null` | Chapter 10 |
| `break` / `continue` with loops and labels | Chapter 09 |
| Enums in depth | Module 15 |
| Sealed types and record patterns | Module 15 |

Next: [05-switch-expressions.md](05-switch-expressions.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.11 The `switch` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11)
- [JLS §14.11.1 Switch Blocks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1)
- [JLS §14.11.1.2 Determining which Switch Label Applies](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.2)
- [JLS §14.11.2 The Switch Block of a `switch` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.2)
- [JLS §14.11.3 Execution of a `switch` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.3)
- [JLS §15.29 Constant Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.29)
- [Module 03 Chapter 03 — Nested and Else If](03-nested-and-else-if.md)
- [Module 02 Chapter 10 — final and Constants](../02-java-fundamentals/10-final-and-constants.md)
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

- Performance → label matching is taught as a language rule; tableswitch/lookupswitch bytecode is a later JVM topic.
- Security → command strings are a control-flow example, not an authorization design.
- Arrow `switch`, `yield`, and exhaustiveness of expressions → Chapter 05.
- Pattern matching and `case null` → Chapter 10.
- Enum design → Module 15.
