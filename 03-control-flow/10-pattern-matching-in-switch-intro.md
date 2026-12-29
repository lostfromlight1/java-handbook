# Pattern Matching in Switch Intro

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 10 — Pattern Matching in Switch Intro  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/10-pattern-matching-switch/PatternMatchingSwitch.java` compiled and ran with no arguments and with argument `hello`. `BrokenDominatedPattern.java`, `BrokenNonExhaustivePattern.java`, `BrokenPatternScope.java`, `BrokenNullOnInt.java`, and `BrokenGuardOrder.java` produced the recorded `javac` errors. `NullPatternSelector.java` compiled and then threw the recorded `NullPointerException`. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain what a **type pattern** tests and what a **pattern variable** holds.
- Write a `switch` on an `Object` selector with `case String s` style labels.
- Handle a `null` selector with `case null` or `case null, default`.
- Add a `when` guard to a pattern.
- Order labels so that no label is **dominated** by an earlier one.
- Explain why an enhanced `switch` statement must be exhaustive.
- Decide when a pattern `switch` is clearer than a chain of `instanceof` tests.

## 2. Prerequisites

- [04-switch-statements.md](04-switch-statements.md) — selectors, `case` labels, and `default`
- [05-switch-expressions.md](05-switch-expressions.md) — arrow rules and exhaustiveness
- [08-enhanced-for.md](08-enhanced-for.md) — arrays and enhanced `for`
- [../02-java-fundamentals/13-wrapper-types-and-boxing.md](../02-java-fundamentals/13-wrapper-types-and-boxing.md) — `Integer` and other wrappers

Refreshers used here:

- A classic `switch` compares a selector with constant `case` labels. Classic selector types are `char`, `byte`, `short`, `int`, their wrappers, `String`, and enums.
- Fall-through is a colon `switch` continuing into the next case group.
- `static String describe(Object value)` is a helper method that takes an `Object` and returns a `String`. Module 04 teaches methods fully.
- `s.equals("stop")` compares the contents of two strings.
- A `switch` expression produces a value and must be exhaustive.
- A `null` selector in a classic `switch` throws `NullPointerException`.
- Assigning `41` to an `Object` boxes it into an `Integer`. Assigning `2.5` boxes it into a `Double`.
- `s.isEmpty()` is `true` when a `String` has length `0`. `s.toUpperCase()` returns the text in uppercase.

## 3. Why This Concept Exists

Sometimes a program receives a value whose exact type is known only at run time: a parsed setting, a message payload, or an element of a mixed array. The code must ask “what kind of thing is this?” and then use it as that type.

Before patterns, that took a test and a separate cast:

```java
if (value instanceof String) {
    String s = (String) value;
    System.out.println(s.length());
} else if (value instanceof Integer) {
    Integer i = (Integer) value;
    System.out.println(i + 1);
}
```

`instanceof` checks whether `value` refers to an object of the given type. The cast `(String) value` then views it as that type. Repeating the type name is noisy, and a mismatched cast fails at run time.

Pattern matching combines the test and the typed variable. Java 16 added this for `instanceof`. Java 21 made it a standard feature of `switch`, so several type tests can be written as one readable choice.

## 4. Conceptual Explanation

### 4.1 `Object` and run-time types

`Object` is the root type of every reference type in Java. An `Object` variable can refer to a `String`, an `Integer`, an array, or `null`:

```java
Object value = "Java";
```

The variable's declared type is `Object`. The object it refers to is a `String` at run time. Because the compiler only knows `Object`, you cannot call `value.length()` directly. You first need to establish that the value is a `String`.

### 4.2 Type patterns and pattern variables

A **pattern** describes a test on a value (JLS §14.30). A **type pattern** such as `String s` tests whether the value is an instance of `String`. When the test succeeds, the **pattern variable** `s` refers to that value with type `String`.

The simplest place to see this is `instanceof`:

```java
Object value = "Ada";
if (value instanceof String s) {
    System.out.println("instanceof=" + s.toUpperCase());
}
```

The Verified program prints `instanceof=ADA`. Module 10 covers `instanceof` patterns in full. Here it is the one-type version of what `switch` does for many types.

### 4.3 Type patterns in `switch`

```java
static String describe(Object value) {
    return switch (value) {
        case null -> "nothing";
        case String s when s.isEmpty() -> "empty text";
        case String s -> "text of length " + s.length();
        case Integer i -> "integer plus one is " + (i + 1);
        case int[] numbers -> "int array of length " + numbers.length;
        default -> "something else";
    };
}
```

Java tries the labels from top to bottom and uses the first one that applies (JLS §14.11.1.2). The Verified program passes six samples to `describe`:

| Sample | Matching label | Result |
|--------|----------------|--------|
| `"Java"` | `String s` | `text of length 4` |
| `""` | `String s when s.isEmpty()` | `empty text` |
| `41` | `Integer i` | `integer plus one is 42` |
| `new int[] {1, 2, 3}` | `int[] numbers` | `int array of length 3` |
| `2.5` | `default` | `something else` |
| `null` | `null` | `nothing` |

Useful mental model: a pattern `switch` is an ordered list of type questions. The first “yes” wins and hands you a correctly typed variable.

### 4.4 Pattern variable scope

A pattern variable is in scope only where its pattern has matched: in its guard and in its own case body. Using `s` after the `switch` fails with `cannot find symbol`.

Different cases may reuse the same name, as the two `String s` cases do, because their scopes do not overlap.

### 4.5 `case null`

A type pattern written directly after `case`, called a top-level pattern, never matches `null`, and `default` does not match `null` either. Without a `null` label, a `null` selector throws `NullPointerException`.

```java
case null -> "nothing";
```

To treat `null` the same as every other leftover value, use the combined label:

```java
String kind = switch (missing) {
    case Integer i -> "integer";
    case null, default -> "other or null";
};
```

With `missing` set to `null`, the Verified program prints `kind=other or null`.

Rules for `null` labels:

- The selector must be a reference type. `case null` on an `int` selector is rejected.
- At most one `null` label is allowed.
- `case null, default` must be the last label. JLS §14.11.1 makes it a compile-time error for any other switch label to follow it.
- `default` may not appear before `case null`.

### 4.6 Guards with `when`

A **guard** is a `when` condition after a pattern. The label applies only if the pattern matches and the guard is `true`:

```java
case String s when s.isEmpty() -> "empty text";
case String s -> "text of length " + s.length();
```

If the guard is `false`, Java continues with the next label. The guard must be `boolean` or `Boolean`. Any outer local variable used in a guard must be `final` or effectively final, meaning it is never reassigned.

### 4.7 Dominance and label order

Because labels are tried in order, a broad label placed early can hide a narrower one. The compiler rejects a label that is **dominated**, meaning an earlier label would always match first (JLS §14.11.1).

```java
case Object o -> "object";
case String s -> "text"; // dominated
```

`Object o` matches every non-null value, so `String s` could never run. The same applies to guards:

```java
case String s -> "text";
case String s when s.isEmpty() -> "empty"; // dominated
```

Order labels from most specific to most general:

1. constants
2. guarded patterns
3. specific type patterns
4. general type patterns or `default`

`Number` is a shared parent type of `Integer` and `Double`. Listing the specific types first works:

```java
Number number = 3.5;
String family = switch (number) {
    case Integer i -> "whole";
    case Double d -> "decimal";
    case Number n -> "other number";
};
```

The Verified program prints `family=decimal`. `Number n` matches every non-null `Number`, so this `switch` needs no `default`.

### 4.8 Mixing constants and patterns

A selector of a classic type such as `String` or `Integer` can use both constants and patterns. Put constants first:

```java
String command = "stop";
String action = switch (command) {
    case null -> "no command";
    case "stop" -> "halt";
    case String other -> "run " + other;
};
```

The Verified program prints `action=halt`. On an `Object` selector, ordinary constant labels such as `case "stop"` are not allowed. Use a guarded pattern there: `case String s when s.equals("stop")`.

### 4.9 Enhanced `switch` statements must be exhaustive

A `switch` statement is **enhanced** when its selector is outside the classic types or when it contains a pattern or a `null` label (JLS §14.11.2). An enhanced `switch` statement must be exhaustive.

```java
switch (item) {
    case Integer i -> System.out.println("statement=integer " + i);
    default -> { }
}
```

The empty `default` block says explicitly that other values need no action. Leaving it out is a compile error.

### 4.10 Prefer arrow rules

Patterns also work with colon labels, but fall-through into a case that declares a pattern variable is forbidden. Arrow rules avoid that problem and are the usual style.

## 5. Mechanism and Execution Flow

For `describe("")`:

1. Evaluate the selector `value`. It is the empty string.
2. `case null` does not apply.
3. `String s` matches. The guard `s.isEmpty()` is `true`, so this label applies.
4. The result is `"empty text"`.

For `describe("Java")`, the guard is `false`, so Java moves on to the unguarded `String s` label.

```mermaid
flowchart TD
  sel["Evaluate selector"] --> isNull{"Selector null?"}
  isNull -->|yes| nullLabel{"null label present?"}
  nullLabel -->|yes| useNull["Run the null label"]
  nullLabel -->|no| npe["NullPointerException"]
  isNull -->|no| next{"Next case label applies?"}
  next -->|yes| run["Run that case, using any pattern variable"]
  next -->|no, more labels| next
  next -->|no labels left| def["Run default, or throw MatchException if none exists"]
```

The diagram separates the `null` path from the ordinary path. A non-null selector is tested against labels in source order. When a pattern matches, its variable is bound before any guard runs, and a guarded label applies only if the guard is also `true`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Pattern** | A test on a value that may bind variables |
| **Type pattern** | A pattern such as `String s` that tests a value's type |
| **Pattern variable** | The variable a pattern declares when it matches |
| **Guard** | A `when` condition attached to a pattern label |
| **Dominance** | An earlier label always matches before a later one could |
| **`case null`** | The label that matches a `null` selector |
| **Enhanced `switch` statement** | A `switch` statement with a non-classic selector, a pattern, or a `null` label |

## 7. Syntax and Language Rules

```java
String result = switch (value) {
    case null -> "none";
    case String s when s.length() > 3 -> "long text";
    case String s -> "short text";
    default -> "other";
};
```

- The selector of a pattern `switch` is a reference type.
- A top-level type pattern names a reference type. `case int i` and `case var v` are not allowed in Java 21.
- Each pattern label has one pattern. Comma-separated patterns are not allowed.
- A dominated label is a compile error.
- `default` may not precede a pattern label or a `null` label.
- Enhanced `switch` statements and all `switch` expressions must be exhaustive.
- A pattern variable is in scope only where its pattern matched.

## 8. Step-by-Step Examples

### 8.1 Verified program: describing mixed values

File: [`examples/03-control-flow/10-pattern-matching-switch/PatternMatchingSwitch.java`](../examples/03-control-flow/10-pattern-matching-switch/PatternMatchingSwitch.java)

```bash
javac PatternMatchingSwitch.java
java PatternMatchingSwitch
java PatternMatchingSwitch hello
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
describe=text of length 4
describe=empty text
describe=integer plus one is 42
describe=int array of length 3
describe=something else
describe=nothing
instanceof=ADA
action=halt
kind=other or null
statement=integer 7
family=decimal
```

**Verified, argument `hello`:**

```text
describe=text of length 4
describe=empty text
describe=integer plus one is 42
describe=int array of length 3
describe=something else
describe=nothing
arg=text of length 5
instanceof=ADA
action=halt
kind=other or null
statement=integer 7
family=decimal
```

Reading the important results:

- `2.5` is a `Double`, which no pattern lists, so `default` applies.
- `arg=text of length 5` shows the command-line argument matched as a `String`.
- `statement=integer 7` comes from an enhanced `switch` statement with an empty `default`.

### 8.2 Verified compile failure: dominated pattern

File: [`examples/03-control-flow/10-pattern-matching-switch/BrokenDominatedPattern.java`](../examples/03-control-flow/10-pattern-matching-switch/BrokenDominatedPattern.java)

```text
BrokenDominatedPattern.java:13: error: this case label is dominated by a preceding case label
            case String s -> "text";
                 ^
1 error
```

### 8.3 Verified compile failure: guarded pattern after an unguarded one

File: [`examples/03-control-flow/10-pattern-matching-switch/BrokenGuardOrder.java`](../examples/03-control-flow/10-pattern-matching-switch/BrokenGuardOrder.java)

```text
BrokenGuardOrder.java:13: error: this case label is dominated by a preceding case label
            case String s when s.isEmpty() -> "empty";
                 ^
1 error
```

### 8.4 Verified compile failure: non-exhaustive enhanced statement

File: [`examples/03-control-flow/10-pattern-matching-switch/BrokenNonExhaustivePattern.java`](../examples/03-control-flow/10-pattern-matching-switch/BrokenNonExhaustivePattern.java)

```text
BrokenNonExhaustivePattern.java:11: error: the switch statement does not cover all possible input values
        switch (value) {
        ^
1 error
```

### 8.5 Verified compile failure: pattern variable out of scope

File: [`examples/03-control-flow/10-pattern-matching-switch/BrokenPatternScope.java`](../examples/03-control-flow/10-pattern-matching-switch/BrokenPatternScope.java)

```text
BrokenPatternScope.java:15: error: cannot find symbol
        System.out.println(s);
                           ^
  symbol:   variable s
  location: class BrokenPatternScope
1 error
```

### 8.6 Verified compile failure: `case null` on an `int`

File: [`examples/03-control-flow/10-pattern-matching-switch/BrokenNullOnInt.java`](../examples/03-control-flow/10-pattern-matching-switch/BrokenNullOnInt.java)

```text
BrokenNullOnInt.java:11: error: incompatible types: <null> cannot be converted to int
            case null -> "none";
                 ^
1 error
```

### 8.7 Verified runtime failure: `null` without `case null`

File: [`examples/03-control-flow/10-pattern-matching-switch/NullPatternSelector.java`](../examples/03-control-flow/10-pattern-matching-switch/NullPatternSelector.java)

```text
Exception in thread "main" java.lang.NullPointerException
	at java.base/java.util.Objects.requireNonNull(Objects.java:233)
	at NullPatternSelector.main(NullPatternSelector.java:12)
```

The `Objects.requireNonNull` frame is how this JDK's compiler implements the null check. The language rule is the `NullPointerException`.

### 8.8 Measuring length of different inputs (Illustrative)

```java
int size = switch (input) {
    case null -> 0;
    case String s -> s.length();
    case int[] a -> a.length;
    default -> -1;
};
```

Each branch uses its own typed variable, and the result is one `int`.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `case Object o` matches `null` | Only a `null` label matches `null` |
| `default` catches `null` | `default` handles only non-null leftovers |
| Label order does not matter | Labels are tried in order, and dominated labels are errors |
| A pattern `switch` statement may leave values uncovered | Enhanced statements must be exhaustive |
| `case int i` matches an `Integer` | Use `case Integer i` in Java 21 |
| The pattern variable is usable after the `switch` | Its scope is limited to its case |
| `case "x"` works on an `Object` selector | Use a guarded `String` pattern |

## 10. Edge Cases and Limitations

- A guard that is the constant `true` counts as unguarded. A guard that is the constant `false` is a compile error.
- Two guarded patterns of the same type are allowed in either order. The compiler does not compare guard conditions.
- If a guard throws an exception, the `switch` completes abruptly with that exception.
- A pattern type that the selector could never be, such as `Integer i` on a `String` selector, is a compile error.
- An unguarded unconditional pattern, one that matches every non-null value of the selector type such as `Object o` on an `Object` selector, acts like `default`, so the same `switch` cannot also have a `default`.
- If an enhanced `switch` statement ever meets a non-null value with no matching label at run time, it throws `MatchException` (JLS §14.11.3).

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Test one type | `instanceof` pattern | Shortest form |
| Choose among several types | pattern `switch` | One readable, exhaustive choice |
| Handle `null` alongside other cases | `case null` | Keeps the handling in one place |
| Behavior that belongs to your own classes | polymorphism (Module 07) | Each class supplies its own behavior |

Switching on `Object` is useful at boundaries where data arrives untyped. Inside a well-typed design, giving each value a precise type is usually better than inspecting `Object` values.

## 12. Compatibility and Version Notes

| Feature | Version |
|---------|---------|
| `instanceof` type patterns | Java 16 |
| Pattern matching for `switch` and `case null` | Java 21 (JEP 441) |
| Record patterns | Java 21 (JEP 440) |

Code that must run on Java 17 cannot use pattern `switch` as a standard feature.

## 13. Real-World Use Cases

- Interpreting configuration values that may be text or numbers
- Formatting values from a loosely typed API
- Handling messages of several known kinds
- Writing a debug description for arbitrary objects

## 14. Revision and Mastery

Track B recap:

- A type pattern tests a type and binds a typed variable.
- Labels are tried in order. Put specific labels before general ones.
- `null` needs `case null` or `case null, default`.
- Guards use `when` and come before the unguarded pattern.
- Enhanced `switch` statements must be exhaustive.

Mastery checks:

1. Why does `case Object o` before `case String s` fail to compile?
2. What happens to a `null` selector when only `default` is present?
3. When is a `switch` statement enhanced?

## 15. Exercises

### Beginner

1. Write a `switch` expression on an `Object` that returns `"text"` for a `String` and `"other"` otherwise.
2. Add handling for `null` to exercise 1.
3. What does `describe(10)` return?
4. Why is `s` unavailable after the `switch`?

### Intermediate

5. Fix the order: `case Number n -> 1; case Integer i -> 2;`
6. Write a guarded case that matches negative `Integer` values.
7. Explain the difference between `default` and `case null, default`.
8. Rewrite an `if`/`else if` chain of two `instanceof` tests as a `switch`.

### Advanced

9. Why does adding `case null` to a `String` `switch` statement make it require exhaustiveness?
10. How would you match the exact string `"quit"` when the selector is an `Object`?
11. Give one situation where a pattern `switch` is a good fit and one where it is a sign of weak design.

## 16. Interview Questions

1. **What is a type pattern?** A pattern that tests whether a value has a given type and binds it to a typed variable.
2. **How do you handle `null` in a pattern `switch`?** With `case null` or `case null, default`.
3. **What is dominance?** A later label is dominated when an earlier label would always match first. It is a compile error.
4. **What does `when` do?** It adds a boolean guard to a pattern label.
5. **Which Java version standardized pattern matching for `switch`?** Java 21.

## 17. Solutions and Discussion

1. `String r = switch (o) { case String s -> "text"; default -> "other"; };` `default` makes the expression exhaustive.
2. Add `case null -> "none";` before `default`. Neither the pattern nor `default` matches `null`.
3. `integer plus one is 11`. `10` is boxed to an `Integer`.
4. A pattern variable exists only where its pattern matched.
5. `case Integer i -> 2; case Number n -> 1;` The specific type goes first. If the selector is an `Object`, also add `default`.
6. `case Integer i when i < 0 -> "negative";` followed by `case Integer i -> "non-negative";`.
7. `default` matches leftover non-null values. `case null, default` also matches `null`.
8. `switch (o) { case String s -> System.out.println(s.length()); case Integer i -> System.out.println(i + 1); default -> { } }` Each case binds its own typed variable, and `default` keeps the statement exhaustive.
9. A `null` label makes the statement an enhanced `switch` statement, and enhanced statements must be exhaustive.
10. `case String s when s.equals("quit") -> "exit"` Ordinary string and numeric constant labels are not allowed on an `Object` selector.
11. Good fit: interpreting untyped input at a boundary. Weak design: repeatedly switching on `Object` inside code that could use precise types.

## 18. Chapter Summary

- Java 21 `switch` can match type patterns on reference selectors.
- A matching pattern binds a typed pattern variable for that case.
- `case null` handles `null`. Patterns and `default` do not.
- Guards refine a pattern with `when`.
- Order labels from specific to general to avoid dominance.
- Enhanced `switch` statements must be exhaustive.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Methods | [Module 04](../04-methods-and-functions/README.md) |
| Polymorphism | Module 07 |
| `instanceof` patterns in full | Module 10 |
| Records, sealed types, and record patterns | Module 15 |

Next: the [Module 03 assessment](../assessments/module-assessments/03-control-flow-assessment.md), then [Module 04](../04-methods-and-functions/README.md).

## 20. References and Further Reading

- [JLS Java SE 21, §14.11.1 Switch Blocks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1)
- [JLS §14.11.1.1 Exhaustive Switch Blocks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1)
- [JLS §14.11.1.2 Determining which Switch Label Applies at Run Time](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.2)
- [JLS §14.11.2 The Switch Block of a `switch` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.2)
- [JLS §14.30 Patterns](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.30)
- [JEP 441: Pattern Matching for switch](https://openjdk.org/jeps/441)
- [JEP 440: Record Patterns](https://openjdk.org/jeps/440)
- [Module 03 Chapter 05 — Switch Expressions](05-switch-expressions.md)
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

- Performance → pattern dispatch internals are beyond this introduction.
- Security → no security-specific behavior in this construct.
- Language comparisons → version notes are more useful here.
- Record patterns and sealed exhaustiveness → Module 15.
