# Nested and Else If

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 03 — Nested and Else If  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/03-nested-else-if/NestedElseIf.java` compiled and ran with no arguments and with arguments `95`, `55`, and `101`. `BrokenElseifKeyword.java` and `BrokenElseIfMissingParen.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Write an **`else if` chain** as `else` whose substatement is another `if`, and reject the spelling `elseif`.
- Predict **first-match** behavior: the first true condition in a chain runs, and later tests are skipped.
- Order a range chain from the highest threshold to the lowest, and explain the wrong-order failure.
- Distinguish a chain from **independent `if` statements**, where more than one body may run.
- Write a **nested `if`**, and say that the inner test runs only when the outer path reaches it.
- Replace some nested tests with `&&` when the question is “both must hold.”
- Write a **guard clause** that handles an invalid or uninteresting case first, often with early `return`.
- Keep chains and nests readable with braces, named conditions, and a final `else` when every remaining case should be handled.
- Choose among a chain, nesting, `&&`, and a guard for a given decision.

## 2. Prerequisites

- [01-boolean-conditions.md](01-boolean-conditions.md) — conditions; `&&`; combining tests
- [02-if-else.md](02-if-else.md) — `if` / `else`; braces; dangling `else`; `else if` spelling
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — `return;` as abrupt completion
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — `Integer.parseInt`
- [../02-java-fundamentals/12-console-input-and-output.md](../02-java-fundamentals/12-console-input-and-output.md) — `args`

Refreshers used here:

- A **condition** is a `boolean` or `Boolean` expression.
- **`if` / `else`** runs exactly one of two paths when `else` is present.
- **`else if`** is `else` followed by another `if`. Java has no `elseif` keyword.
- An unbraced `else` binds to the innermost unmatched `if`. Braces keep nesting unambiguous.
- `&&` is true only when both operands are true, and it skips the right operand when the left is false.
- `||` is true when at least one operand is true, and it skips the right operand when the left is true.
- `args` holds command-line arguments. `Integer.parseInt` reads a decimal `int`.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- A **chain** is a sequence `if` / `else if` / `else if` / `else`. First match wins.
- A **nested `if`** is an `if` statement inside the body of another `if` or `else`.
- A **guard clause** is an early decision that rejects or finishes a special case, then lets the remaining code assume that case is gone.
- **`return;`** finishes `main` or another `void` method. **`return value;`** finishes a method and yields `value` to the caller. Module 02 Chapter 14 used `return;` to leave `main`. Module 04 teaches methods in depth. This chapter uses small helpers so a chain and a guard have names.
- **Independent `if` statements** are separate `if` statements one after another. Each one tests its own condition.

Classic `switch` is Chapter 04. Discrete value matching is a later tool. This chapter stays with boolean conditions. Clean-code essays are Module 42. This chapter teaches the readability habits that `if` chains need now.

## 3. Why This Concept Exists

Two-way `if` / `else` is enough for pass or fail. Real decisions often have more than two outcomes, or one outcome that depends on a second question.

Three failures show up immediately:

1. `elseif` does not compile. The language spelling is `else if`.
2. A range chain that tests `score >= 60` before `score >= 90` labels `95` as a pass-band and never reaches `A`.
3. Two independent `if` statements can both run. A chain runs one branch. Mixing those shapes silently changes the result.

**Chains** choose one outcome from ordered tests. **Nesting** asks a second question only on a chosen path. **Guards** clear invalid cases first so the remaining path stays readable.

## 4. Conceptual Explanation

### 4.1 `else if` continues a choice

Chapter 02 already recorded the spelling. This chapter uses the chain as the main multi-way boolean decision:

```java
if (score >= 90) {
    return "A";
} else if (score >= 80) {
    return "B";
} else if (score >= 70) {
    return "C";
} else if (score >= 60) {
    return "D";
} else {
    return "F";
}
```

The first `if` tests `score >= 90`. If that is false, the `else if` tests `score >= 80`. The process continues until one condition is true or the final `else` runs.

`elseif` is not a keyword. The Verified broken file wrote `elseif` and `javac` reported `';' expected`. Each `else if` still needs parentheses around its condition. The second broken file omitted them and `javac` reported `'(' expected` and `')' expected`.

Useful mental model: a chain is a line of gates. Walk from the first gate. The first open gate is the path you take. Later gates stay closed for that walk.

### 4.2 First match wins; later conditions may not run

JLS §14.9 already says `if`-`then`-`else` runs one path. A chain is nested `if`-`then`-`else` in the `else` branch. Therefore:

1. Evaluate the first condition.
2. If it is true, run that branch and leave the whole chain.
3. If it is false, try the next `else if`.
4. If every condition is false, run `else` when it is present.

A later condition is not evaluated after an earlier match. That matters when a later test has a side effect or could fail.

The Verified `letter` helper printed `B` for `85`, `A` for `95`, and `F` for `55`. Score `85` fails `>= 90`, matches `>= 80`, and skips `>= 70`, `>= 60`, and `F`.

### 4.3 Range order: highest threshold first

The grade thresholds in the Verified program are:

| Letter | Condition |
|--------|-----------|
| A | `score >= 90` |
| B | `score >= 80` |
| C | `score >= 70` |
| D | `score >= 60` |
| F | otherwise |

These ranges overlap if you ignore the chain. `95` satisfies `>= 90`, `>= 80`, `>= 70`, and `>= 60`. First-match order is what makes the letter unique. Highest threshold first is the usual order for “at least this high” bands.

The wrong-order helper tests `>= 60` first:

```java
if (score >= 60) {
    return "pass-band";
} else if (score >= 90) {
    return "A";
} else {
    return "F";
}
```

For `95`, `score >= 60` is already true, so the helper returns `pass-band`. The `A` test never runs. The Verified program printed `wrongOrder=pass-band` for both `85` and `95`, and `wrongOrder=F` for `55`.

Inclusive bounds need a conscious choice. `score >= 90` includes `90`. `score > 90` does not. Write the bound the problem statement uses.

### 4.4 Independent `if` statements are not a chain

```java
if (score >= 60) {
    System.out.println("independentPass=yes");
}
if (score >= 90) {
    System.out.println("independentHonors=yes");
} else {
    System.out.println("independentHonors=no");
}
```

Each `if` is a separate statement. After the first finishes, the second still runs.

| Score | `independentPass` | `independentHonors` |
|-------|-------------------|---------------------|
| 95 | `yes` | `yes` |
| 85 | `yes` | `no` |
| 55 | line absent | `no` |

Score `95` printed both `independentPass=yes` and `independentHonors=yes`. A chain with the same two tests would have printed only the first matching branch.

Use independent `if` statements when the questions are separate: “is the score passing?” and “is the score honors?” Use a chain when the outcomes are alternatives: one letter grade.

### 4.5 Nested `if` asks a second question on one path

```java
if (score >= 60) {
    if (score >= 90) {
        System.out.println("nested=honors");
    } else {
        System.out.println("nested=pass");
    }
} else {
    System.out.println("nested=fail");
}
```

The inner `if` is the then-body of the outer `if`. It runs only when `score >= 60`. The Verified program printed `nested=honors` for `95`, `nested=pass` for `85`, and `nested=fail` for `55`.

Nesting is the right shape when the second question makes sense only after the first: after a score is passing, ask whether it is honors. Braces on every nested `if` keep the Chapter 02 dangling-`else` rule from attaching an inner `else` to the wrong `if`.

Deep nesting is legal. Each extra level makes the reader track “which `if` am I inside?” Prefer a chain, `&&`, or a guard when those shapes say the same thing with less nesting.

### 4.6 `&&` can flatten a “both must hold” nest

```java
boolean honors = score >= 60 && score >= 90;
```

For ordinary scores, `score >= 90` already implies `score >= 60`. The Verified program still writes both tests so the `&&` form is visible. It printed `andHonors=true` for `95` and `andHonors=false` for `85` and `55`.

Use `&&` when the result is one boolean: both requirements hold. Use nested `if` when the outer path and the inner path need different statements, not only a combined yes/no.

Chapter 01 already taught that `&&` can skip the right operand. Put a cheap or protective test on the left when the right test is unsafe.

### 4.7 Guard clauses handle the special case first

A **guard clause** decides a precondition or a reject case before the main path.

```java
if (score < 0 || score > 100) {
    System.out.println("range=invalid");
    return;
}
System.out.println("range=ok");
```

`return;` leaves `main`. The Verified run with argument `101` printed `score=101` and `range=invalid`, then stopped. It did not print `letter=`. Scores `85`, `95`, and `55` printed `range=ok` and continued.

The same idea inside a helper uses `return "invalid";` to finish and yield a value. The Verified `letter` helper assumes the caller already applied the range guard.

Guards also flatten nested presence checks:

```java
if (name == null) {
    return "missing";
}
if (name.equals("Ada")) {
    return "hello-Ada";
}
return "hello";
```

The nested form asks `name != null` and then `equals` inside that path. The guard form handles `null` first. Chapter 01 already used `name != null && name.equals("Ada")` as a condition. This chapter uses the same idea as a control-flow structure.

`return` is the usual guard in a method. In `main`, `return;` is enough for this teaching program. Later methods can return a message instead of printing and leaving.

### 4.8 Readability: braces, names, and a final `else`

These habits keep chains and nests readable:

- Brace every branch, even a one-line `return`.
- Name a long condition: `boolean inRange = score >= 0 && score <= 100;`
- Test reject cases first when that makes the remaining path the normal case.
- End a chain with `else` when every leftover value needs a result. A missing final `else` means “do nothing” for unmatched values.
- Keep one chain to one question. A letter grade is one question. “Passing” and “honors” may be two independent questions.
- Prefer a chain over nested `if` / `else` when the tests are alternatives on the same value.

A long chain is still better than a deep nest of the same alternatives. When the alternatives are exact values such as `"A"`, `"B"`, and `"C"`, Chapter 04’s `switch` is often clearer. That comparison waits until `switch` is taught. This chapter only notes that a boolean chain is not the only multi-way tool.

### 4.9 Overlapping tests versus exclusive tests

A well-ordered range chain uses overlapping comparisons and first-match to create exclusive outcomes.

Exclusive tests can also be written directly:

```java
if (score >= 90) {
    return "A";
} else if (score >= 80 && score <= 89) {
    return "B";
}
```

The extra `&& score <= 89` is redundant after `>= 90` has already failed, as long as `score` is an `int` and the chain order stays intact. Direct exclusive bounds can still help a reader who is looking at one branch in isolation. If someone later reorders the chain, redundant bounds can prevent a wrong letter. The cost is noisier conditions.

This chapter’s Verified `letter` helper uses the shorter ordered form. The important rule is: know whether first-match or independent tests decide the outcome.

### 4.10 When to nest, chain, combine, or guard

| Shape | Use when | Example |
|-------|----------|---------|
| `else if` chain | one value, several alternative outcomes | letter grade |
| Independent `if` statements | several questions, several actions | print pass and print honors |
| Nested `if` | a second decision belongs only on one path | if passing, then honors or ordinary pass |
| `&&` | one yes/no needs several requirements | in range and passing |
| Guard clause | reject or finish a special case first | score outside 0..100 |

These shapes combine. The Verified program guards the range, then uses a chain for the letter, then uses independent tests, nesting, and `&&` to show the other shapes on the same score.

## 5. Mechanism and Execution Flow

For the `letter` chain with `score = 85`:

1. Evaluate `score >= 90`. Result `false`. Skip the `A` branch.
2. Evaluate `score >= 80`. Result `true`. Run the `B` branch. Leave the chain.
3. Do not evaluate `score >= 70` or later tests.

```mermaid
flowchart TD
  t90{"score >= 90?"}
  t90 -->|yes| a["letter A"]
  t90 -->|no| t80{"score >= 80?"}
  t80 -->|yes| b["letter B"]
  t80 -->|no| t70{"score >= 70?"}
  t70 -->|yes| c["letter C"]
  t70 -->|no| t60{"score >= 60?"}
  t60 -->|yes| d["letter D"]
  t60 -->|no| f["letter F"]
```

Read the diagram from top to bottom. Each diamond is the next `else if` test. A yes arrow leaves the chain. A no arrow continues downward. The final `F` path is the `else`.

For the range guard:

1. Evaluate `score < 0 || score > 100`.
2. If true, print `range=invalid` and `return;` from `main`. Later statements in `main` do not run.
3. If false, print `range=ok` and continue with the chain.

For a nested `if`:

1. Evaluate the outer condition.
2. If false, run the outer `else` when present. Skip the inner `if`.
3. If true, evaluate the inner condition and run one inner path.

Later chain tests after a match are skipped because `if`-`then`-`else` runs one path. That skip is a language rule, not an optional optimization.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`else if` chain** | Ordered `if` / `else if` / `else` choice; first true condition wins |
| **First match** | The earliest true condition in a chain; later tests are skipped |
| **Independent `if` statements** | Separate `if` statements; each condition is tested |
| **Nested `if`** | An `if` inside another `if` or `else` body |
| **Guard clause** | Early handling of a special case, often with `return` |
| **Range chain** | A chain that classifies a number into ordered bands |
| **Final `else`** | The leftover path when every chain condition is false |

## 7. Syntax and Language Rules

```java
if (condition1) {
    // first match
} else if (condition2) {
    // second match
} else {
    // no earlier match
}
```

Rules:

- The spelling is `else if`, two keywords. `elseif` is not Java.
- Every condition needs parentheses and a `boolean` or `Boolean` type.
- At most one branch of a chain runs.
- Independent `if` statements may each run.
- An inner `if` runs only when control reaches it.
- `return;` leaves a `void` method. `return value;` yields a value from a non-`void` method.

## 8. Step-by-Step Examples

### 8.1 Verified program: chain, wrong order, nesting, guards

File: [`examples/03-control-flow/03-nested-else-if/NestedElseIf.java`](../examples/03-control-flow/03-nested-else-if/NestedElseIf.java)

```bash
javac NestedElseIf.java
java NestedElseIf
java NestedElseIf 95
java NestedElseIf 55
java NestedElseIf 101
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments, score 85:**

```text
score=85
range=ok
letter=B
wrongOrder=pass-band
independentPass=yes
independentHonors=no
nested=pass
andHonors=false
```

**Verified, argument `95`:**

```text
score=95
range=ok
letter=A
wrongOrder=pass-band
independentPass=yes
independentHonors=yes
nested=honors
andHonors=true
```

**Verified, argument `55`:**

```text
score=55
range=ok
letter=F
wrongOrder=F
independentHonors=no
nested=fail
andHonors=false
```

**Verified, argument `101`:**

```text
score=101
range=invalid
```

Reading the important results:

- `letter=B` for `85` shows first match on `>= 80` after `>= 90` fails.
- `letter=A` for `95` shows highest-threshold-first.
- `wrongOrder=pass-band` for `85` and `95` shows `>= 60` swallowing those scores.
- Score `95` prints both independent pass and honors. Score `55` omits `independentPass=yes` because that `if` has no `else`.
- `nested=` follows the outer pass test, then the honors test.
- `andHonors` matches the combined `&&` question.
- Score `101` hits the guard and returns before grading.

### 8.2 Verified compile failure: `elseif`

File: [`examples/03-control-flow/03-nested-else-if/BrokenElseifKeyword.java`](../examples/03-control-flow/03-nested-else-if/BrokenElseifKeyword.java)

```text
BrokenElseifKeyword.java:12: error: ';' expected
        } elseif (score >= 60) {
                              ^
1 error
```

`elseif` is not a keyword. Write `else if`.

### 8.3 Verified compile failure: `else if` without parentheses

File: [`examples/03-control-flow/03-nested-else-if/BrokenElseIfMissingParen.java`](../examples/03-control-flow/03-nested-else-if/BrokenElseIfMissingParen.java)

```text
BrokenElseIfMissingParen.java:12: error: '(' expected
        } else if score >= 60 {
                 ^
BrokenElseIfMissingParen.java:12: error: ')' expected
        } else if score >= 60 {
                             ^
2 errors
```

The second `if` still needs `(condition)`.

### 8.4 Nested presence check versus guard (Illustrative)

```java
if (name != null) {
    if (name.equals("Ada")) {
        return "hello-Ada";
    }
}
return "other";
```

```java
if (name == null) {
    return "other";
}
if (name.equals("Ada")) {
    return "hello-Ada";
}
return "other";
```

Both can implement the same decision. The guard returns early on `null`, so the `equals` call sits on the remaining path.

### 8.5 Exclusive bounds in one branch (Illustrative)

```java
} else if (score >= 80 && score <= 89) {
    return "B";
}
```

This branch states its own range. In an ordered chain after `>= 90` has failed, `score >= 80` is enough for an `int` score.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `elseif` is Java | Write `else if` |
| A chain runs every true condition | First match wins; later tests are skipped |
| Range tests may be written in any order | Highest “at least” threshold first, or exclusive bounds |
| Two `if` statements behave like `if` / `else if` | Independent `if` statements may both run |
| Nesting is required for a second question | `&&` or a chain may say the same thing more flatly |
| A missing final `else` still assigns a leftover result | Unmatched values skip the chain |
| Indentation makes `else if` | The keywords and braces decide the parse |
| Guard clauses are only a style essay | Early `return` changes which later statements run |

## 10. Edge Cases and Limitations

- If a chain condition throws or unboxes `null`, later tests and branches do not run. The chain completes abruptly.
- `else if` without a final `else` is legal. Unmatched values do nothing.
- Equal scores on an inclusive bound follow `>=`, not `>`. `90` is `A` in the Verified chain.
- A wrong-order chain still compiles. The bug is the result, not a `javac` error.
- `score >= 90 && score >= 60` is redundant for ordinary integers. It is still a legal combined condition.
- Deep nesting compiles. Readability is the limit that matters here.
- `return` inside a chain leaves the method. Code after the chain does not run on that path.
- `switch` can replace some value-matching chains. Chapter 04 teaches that statement.
- This chapter does not teach loops. A chain chooses once. Repetition is later.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| One outcome from ordered bands | `else if` chain, highest first | first match makes the band unique |
| Several separate actions | independent `if` statements | each question stays visible |
| Second decision only on one path | nested `if` with braces | the inner test cannot run on the other path |
| One combined yes/no | `&&` | one condition, short-circuit available |
| Invalid input | guard with `return` | the remaining path assumes valid data |
| Exact discrete values | later `switch` | Chapter 04; boolean chains still work |

Ordered chains are compact and easy to mis-order. Exclusive bounds are noisier and more robust to reordering. Choose the form the next reader can check.

## 12. Language Comparisons

| Topic | Java | Python 3 | C |
|-------|------|----------|---|
| Multi-way keyword | `else if` | `elif` | `else if` |
| Body grouping | braces | indentation | braces |
| First-match chain | yes | yes | yes |
| Early exit | `return` | `return` | `return` |

Python’s `elif` is one keyword. Java’s `else if` is two. The first-match idea is the same.

## 13. Real-World Use Cases

- Letter grades or shipping bands from numeric thresholds
- Input validation guards before the main calculation
- Menu choices that are alternatives: one command runs
- Nested checks: if the file exists, then if it is readable
- Independent flags: log a warning and still continue with a second check

## 14. Revision and Mastery

Track B recap:

- A chain is nested `if` in each `else`. First match leaves the chain.
- Range order is part of correctness, not decoration.
- Independent `if` statements are a different tool from `else if`.
- Guards change the remaining path by leaving early.
- `&&` flattens “both,” not “one of several outcomes.”

Mastery checks:

1. For the Verified `letter` chain, which tests run when `score` is `85`?
2. Why does the wrong-order helper return `pass-band` for `95`?
3. Why does score `95` print two independent lines, while `letter` prints one?

## 15. Exercises

### Beginner

1. Write an `else if` chain that prints `hot` when `temp >= 30`, `warm` when `temp >= 20`, and `cold` otherwise.
2. Run `NestedElseIf` with `95` and `55`. What `letter` values appear?
3. Why does `elseif` fail to compile?
4. For score `85`, which `letter` tests run?

### Intermediate

5. Explain why testing `>= 60` before `>= 90` mis-grades `95`.
6. Write two independent `if` statements that can both print for a score of `95`.
7. Rewrite a nested “passing, then honors” test as one `&&` condition.
8. Write a guard that returns from `main` when `score` is outside `0..100`.

### Advanced

9. When is a nested `if` clearer than `&&`?
10. Give one reason to write `score >= 80 && score <= 89` in a chain, and one reason the shorter `score >= 80` is enough in an ordered chain.
11. Score `101` printed only two lines. Which statements were skipped, and why?

## 16. Interview Questions

1. **What is `else if`?** `else` whose statement is another `if`. First match wins.
2. **Why test grade thresholds from high to low?** Overlapping `>=` tests need first-match order so a high score does not take a lower band.
3. **How do independent `if` statements differ from a chain?** Each independent `if` is tested. A chain runs one branch.
4. **What is a guard clause?** Early handling of a special case, often with `return`, so later code can assume that case is gone.
5. **Does Java have `elseif`?** No. The spelling is `else if`.

## 17. Solutions and Discussion

1. `if (temp >= 30) { ... } else if (temp >= 20) { ... } else { ... }` Highest threshold first.
2. `95` prints `letter=A`. `55` prints `letter=F`.
3. `elseif` is not a keyword. `javac` reported `';' expected`.
4. `>= 90` runs and fails. `>= 80` runs and matches. Later tests are skipped.
5. `95 >= 60` is true, so the first branch wins and the `A` test never runs.
6. `if (score >= 60) print pass;` and `if (score >= 90) print honors;` Both conditions are true for `95`.
7. `score >= 60 && score >= 90`. For ordinary scores the second test is the honors test.
8. `if (score < 0 || score > 100) { System.out.println("range=invalid"); return; }`
9. Nest when the inner path needs different statements, or when the second question is meaningless unless the outer path was taken. Use `&&` for one combined boolean.
10. Exclusive bounds make one branch readable alone and survive some reordering. In a stable ordered chain after `>= 90` failed, `>= 80` already means `80..89` for the next letter, assuming integer scores and the usual descending order.
11. After `range=invalid`, `return;` left `main`. The chain, independent tests, nest, and `&&` print never ran.

## 18. Chapter Summary

- `else if` is `else` plus `if`. A chain runs the first true branch and skips later tests.
- Range chains test the highest threshold first. Wrong order still compiles and can assign the wrong band.
- Independent `if` statements may all run. Nested `if` statements run an inner test only on the outer path.
- `&&` combines requirements. Guards handle invalid cases first, often with `return`.
- The Verified program shows letters for `85`, `95`, and `55`, the wrong-order trap, independent versus nested tests, and the `101` guard. The broken files record `elseif` and missing parentheses.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Classic `switch`, fall-through, `break` | [04-switch-statements.md](04-switch-statements.md) |
| `switch` expressions | Chapter 05 |
| Loops | Chapters 06–08 |
| Methods, parameters, and return values in depth | Module 04 |
| Clean-code essays | Module 42 |

Next: [04-switch-statements.md](04-switch-statements.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.9 The `if` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9)
- [JLS §14.9.2 The `if`-`then`-`else` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9.2)
- [JLS §14.17 The `return` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)
- [JLS §15.23 Conditional-And Operator `&&`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.23)
- [JLS §15.24 Conditional-Or Operator `||`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.24)
- [Module 03 Chapter 01 — Boolean Conditions](01-boolean-conditions.md)
- [Module 03 Chapter 02 — if / else](02-if-else.md)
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

- Performance → chain order is a correctness rule; branch prediction is a later JVM topic.
- Security → validation guards are shown as control flow, not as an authorization design.
- `switch` replacement of chains → Chapter 04, after `switch` is taught.
- Module 42 clean-code essays → this chapter already teaches the local readability habits chains need.
