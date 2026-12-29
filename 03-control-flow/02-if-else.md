# if / else

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 02 — if / else  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/02-if-else/IfElse.java` compiled and ran with no arguments and with argument `55`. `BrokenElseWithoutIf.java`, `BrokenMissingParen.java`, `BrokenLocalInIfNoBlock.java`, and `BrokenOneBranchUnassigned.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Write an **`if`-`then`** statement and an **`if`-`then`-`else`** statement, and say that the condition must be `boolean` or `Boolean`.
- Predict which path runs, including the rule that `if`-`then`-`else` executes one path and skips the other.
- Use a single statement or a **block** as the body, and explain that indentation does not group statements.
- Keep the condition in parentheses, and recognize `'(' expected` when they are missing.
- Explain why `if (ready);` leaves the next statement outside the `if`.
- Attach an `else` only to an `if`, and recognize `'else' without 'if'`.
- Define **dangling `else`**, and predict that an unbraced `else` belongs to the innermost `if`.
- Brace nested `if` statements so the intended `else` owner is obvious.
- Declare a local in a branch block, and keep that local inside the branch.
- Assign a local on both paths of `if` / `else` so a later read is definitely assigned.
- Distinguish `if` / `else` statements from the `? :` expression that chooses a value.

## 2. Prerequisites

- [01-boolean-conditions.md](01-boolean-conditions.md) — conditions; `&&` / `||`; `equals`; unboxing
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — statements, empty `;`, blocks, `if` as a container
- [../02-java-fundamentals/11-scope-shadowing-and-blocks.md](../02-java-fundamentals/11-scope-shadowing-and-blocks.md) — block scope; definite assignment; `if` / `else` paths
- [../02-java-fundamentals/08-operators-and-expressions.md](../02-java-fundamentals/08-operators-and-expressions.md) — comparisons; `? :`
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — `Integer.parseInt`
- [../02-java-fundamentals/12-console-input-and-output.md](../02-java-fundamentals/12-console-input-and-output.md) — `args`

Refreshers used here:

- A **condition** is a `boolean` or `Boolean` expression. Chapter 01 is the condition chapter. This chapter is the statement chapter.
- A **statement** performs an action. A **block** `{ ... }` is one statement that groups others and is a scope boundary.
- `;` is an **empty statement**. It does nothing.
- A **local** declared in a block is visible through the rest of that block.
- **Definite assignment** requires every later read of a local to follow a store on that path.
- `args` is the command-line argument array. `Integer.parseInt(args[0])` reads a decimal `int` from the first argument.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- **`if`-`then`** is `if (condition) statement`. The then-statement runs when the condition is `true`.
- **`if`-`then`-`else`** is `if (condition) statement else statement`. Exactly one of the two statements runs.
- A **substatement** is the statement immediately controlled by `if` or `else`. It may be one statement or a block.
- **Dangling `else`** is the ambiguity that appears when nested `if` statements are written without braces: which `if` owns the `else`?
- A **static method** such as `showUnbraced(...)` is a named block of code. Module 04 teaches methods. This chapter uses helpers so the same flags can be shown twice.

`else if` chains, nested-decision design, and guard clauses are Chapter 03. `switch` is Chapter 04. This chapter may mention `else if` only as `else` whose substatement is another `if`.

## 3. Why This Concept Exists

Chapter 01 taught how to write a yes/no condition. A condition is useful only when some statements depend on it.

Three failures show up immediately:

1. `if score >= 60` does not compile. The condition needs parentheses.
2. `if (ready);` compiles. The semicolon is the body, so the next line always runs.
3. An unbraced `else` after a nested `if` attaches to the inner `if`, even when the indentation suggests the outer `if`.

**`if`** runs a statement when a condition is true. **`else`** supplies the other path. Together they are the basic two-way choice. Later statements add more paths or repetition. They still rest on this choice.

## 4. Conceptual Explanation

### 4.1 `if` chooses whether a statement runs

JLS §14.9: an `if` statement allows conditional execution of a statement, or a conditional choice of two statements, executing one or the other.

```java
if (score >= 60) {
    System.out.println("then=pass");
}
```

The condition `score >= 60` is evaluated first. If it is `true`, the then-block runs. If it is `false`, the then-block is skipped. When the chosen path completes normally, execution continues with the next statement after the `if`. The Verified program printed `afterThen=always` for both `85` and `55`.

Useful mental model: `if` is a gate. True opens the gate. False leaves the gate closed. The road after the gate is always there.

### 4.2 `else` supplies the other path

```java
if (score >= 60) {
    System.out.println("grade=pass");
} else {
    System.out.println("grade=fail");
}
```

JLS §14.9.2: if the condition is `true`, the statement before `else` runs. If the condition is `false`, the statement after `else` runs. The two paths are exclusive. One score cannot print both `grade=pass` and `grade=fail`.

The Verified program printed `grade=pass` for `85` and `grade=fail` for `55`.

`else` is not a statement that can stand alone. `else { ... }` with no matching `if` is a compile error: `'else' without 'if'`.

### 4.3 The condition still has the Chapter 01 type rule

The expression in parentheses must have type `boolean` or `Boolean` (JLS §14.9). If the result is `Boolean`, Java unboxes it. A `null` `Boolean` throws `NullPointerException` at that unboxing. Chapter 01 recorded that failure.

Parentheses are required. `if score >= 60` is a syntax error. The Verified broken file produced `'(' expected` and `')' expected`.

Write the comparison Java requires. `if (score)` is illegal when `score` is an `int`. Use `if (score != 0)` or `if (score >= 60)`.

### 4.4 The body is one statement, often a block

The grammar is `if (Expression) Statement`. That `Statement` may be:

- a single statement: `System.out.println("band=A");`
- a block: `{ ... }`
- another statement, including another `if`

```java
if (score >= 90)
    System.out.println("band=A");
System.out.println("afterBand=always");
```

Only the `println` immediately after the condition is the body. `afterBand=always` is the next statement in `main`, so it always runs. The Verified program used `score` `85` and `55`, so `band=A` never printed, and `afterBand=always` always printed.

Indentation is for humans. Java does not treat the indented line as “inside” the `if` unless it is the one substatement or it sits in a block.

A block is the usual body because most decisions need more than one statement, and because braces make the body visible:

```java
if (score >= 90) {
    System.out.println("band=A");
    System.out.println("honors=yes");
}
```

This chapter writes bodies in braces except when the point is the single-statement form or the dangling-`else` trap.

### 4.5 A local declaration needs a block

A local variable declaration statement must sit immediately inside a block (Module 02 Chapter 14). This is illegal:

```java
if (ready)
    int bonus = 5;
```

The Verified broken file reported `variable declaration not allowed here`. Put the declaration in a block:

```java
if (score >= 60) {
    int bonus = 5;
    System.out.println("bonus=" + bonus);
}
```

`bonus` is visible through the rest of that block. After the closing `}`, `bonus` is out of scope. The Verified program printed `bonus=5` for score `85` and printed no `bonus` line for score `55`, because that block was skipped.

### 4.6 The empty-statement trap returns

Module 02 Chapter 14 already showed this statement rule. It belongs in an `if` chapter too, because the mistake is usually written on an `if` line.

```java
boolean ready = false;
if (ready)
    ;
System.out.println("emptyIfNext=always");
```

The `if` controls the empty statement. The following `println` always runs. The Verified program printed `emptyIfNext=always` while `ready` was `false`.

Braces after the condition prevent the accidental empty body from swallowing the next line. A semicolon immediately after `)` is still legal; it is just rarely what you meant.

### 4.7 Dangling `else`: `else` binds to the innermost `if`

JLS §14.5 shows the classic misleading layout:

```java
if (outer)
    if (inner)
        System.out.println("unbracedThen=both");
else
    System.out.println("unbracedElse=innerFalse");
```

A reader looking at indentation may think the `else` belongs to `if (outer)`. Java does not use indentation. JLS §14.5: an `else` clause belongs to the innermost `if` to which it might possibly belong.

The unbraced form means:

```java
if (outer) {
    if (inner) {
        System.out.println("unbracedThen=both");
    } else {
        System.out.println("unbracedElse=innerFalse");
    }
}
```

The Verified helper `showUnbraced` printed that binding:

| `outer` | `inner` | Unbraced result |
|---------|---------|-----------------|
| `false` | `true` | neither then nor else printed |
| `true` | `false` | `unbracedElse=innerFalse` |

When `outer` is `false`, the inner `if` is never reached, so its `else` is skipped too. If the `else` had belonged to the outer `if`, `outer=false` would have printed the else line. It did not.

Braces make the outer ownership explicit:

```java
if (outer) {
    if (inner) {
        System.out.println("bracedThen=both");
    }
} else {
    System.out.println("bracedElse=outerFalse");
}
```

The Verified `showBraced(false, true)` call printed `bracedElse=outerFalse`. The same flags with the unbraced form printed no else line.

The JLS also encodes the rule with a **short `if`**: an `if` that has no `else`. Only a statement that cannot end in a short `if` may sit immediately before `else` in an `if`-`then`-`else`. That grammar is why the dangling `else` attaches inward. You do not need to memorize the production names to write correct code. You do need the binding rule, and braces when nesting.

### 4.8 `else if` is `else` plus another `if`

Java has no `elseif` keyword. This spelling is an `else` whose statement is another `if`:

```java
if (score >= 90) {
    System.out.println("letter=A");
} else if (score >= 60) {
    System.out.println("letter=pass");
} else {
    System.out.println("letter=fail");
}
```

That shape is legal here. Chapter 03 teaches chain order, first-match behavior, and when a chain is clearer than nesting. This chapter needs the spelling so `else if` is not mistaken for a third keyword, and so dangling `else` is not confused with a chain.

### 4.9 Definite assignment follows the paths

Module 02 Chapter 11 taught the path rule. This chapter uses it as an `if` / `else` consequence.

```java
String label;
if (score >= 60) {
    label = "ok";
}
System.out.println(label); // illegal
```

`score >= 60` is not a constant expression here, so the compiler does not assume the then-path runs. The Verified broken file reported `variable label might not have been initialized`.

Assigning both paths makes the later read legal:

```java
String label;
if (score >= 60) {
    label = "ok";
} else {
    label = "low";
}
System.out.println("label=" + label);
```

The Verified program printed `label=ok` for `85` and `label=low` for `55`.

`if (true) { label = "ok"; }` can also prove a later read, because `true` is a constant. `if (false) { label = "ok"; }` does not. Those constant-path rules stay in Chapter 11; the everyday habit is to assign every path that can reach the read, or to assign after the `if`.

### 4.10 After the chosen path, execution continues

When the chosen substatement completes normally, the `if` statement completes normally, and the next statement in the enclosing block runs. When the chosen substatement completes abruptly, for example with `return`, the `if` completes abruptly too. Module 02 Chapter 14 taught abrupt completion. Module 04 teaches `return` with values.

`if (false) { ... }` still compiles. The body is reachable for the unreachable-statement analysis, even though a `false` condition skips it at run time. That rule is Chapter 14. This chapter’s job is which path runs when the condition is an ordinary boolean.

### 4.11 `if` / `else` versus `? :`

Chapter 08 taught `condition ? a : b`. That operator produces a value. `if` / `else` is a statement: it runs actions.

```java
String grade = (score >= 60) ? "pass" : "fail";
```

```java
String grade;
if (score >= 60) {
    grade = "pass";
} else {
    grade = "fail";
}
```

Both can set `grade`. Prefer `? :` for a short value choice. Prefer `if` / `else` when a path needs statements, I/O, or more than one assignment. Nested `? :` becomes hard to read quickly.

### 4.12 Inverting a condition

These two statements describe the same two outcomes if the condition cannot complete abruptly:

```java
if (score >= 60) {
    System.out.println("grade=pass");
} else {
    System.out.println("grade=fail");
}
```

```java
if (score < 60) {
    System.out.println("grade=fail");
} else {
    System.out.println("grade=pass");
}
```

Choose the condition that states the interesting case first. For floating-point values, Chapter 01 already warned that `!(x < y)` is not always the same as `x >= y` when `NaN` is possible. Inverting an `if` condition has that same caveat.

## 5. Mechanism and Execution Flow

For `if (score >= 60) { ... } else { ... }`:

1. Evaluate `score >= 60`. The comparison yields a primitive `boolean`.
2. If evaluating the condition, or unboxing a `Boolean` condition, completes abruptly, the whole `if` completes abruptly. Neither path runs.
3. If the result is `true`, execute the then-substatement. Skip the else-substatement.
4. If the result is `false`, skip the then-substatement. Execute the else-substatement when `else` is present. If `else` is absent, do nothing more.
5. If the chosen substatement completes normally, the `if` completes normally. The next statement after the whole `if` / `else` runs.

```mermaid
flowchart TD
  eval["Evaluate condition"] --> abrupt{"Evaluation abrupt?"}
  abrupt -->|yes| stop["if completes abruptly"]
  abrupt -->|no| test{"Condition true?"}
  test -->|yes| thenPath["Run then substatement"]
  test -->|no| hasElse{"else present?"}
  hasElse -->|yes| elsePath["Run else substatement"]
  hasElse -->|no| skip["Do nothing more"]
  thenPath --> next["Continue after the if"]
  elsePath --> next
  skip --> next
```

Read the diagram from top to bottom. Exactly one of the then-path, the else-path, or the no-else skip happens after a successful condition evaluation. Abrupt completion of the condition leaves both paths unexecuted. If the chosen substatement completes abruptly, the `if` completes abruptly and the next statement after the `if` does not run.

For the dangling-`else` parse of `if (outer) if (inner) then else other`:

1. Evaluate `outer`.
2. If `outer` is `false`, skip the entire inner `if`, including `other`.
3. If `outer` is `true`, evaluate `inner` and run `then` or `other`.

The compiler must bind `else` to the inner `if`. Bytecode may use jumps. The binding and the two-path rule are language rules.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`if`-`then`** | Statement that runs its substatement when the condition is true |
| **`if`-`then`-`else`** | Statement that runs one of two substatements |
| **Substatement** | The statement immediately controlled by `if` or `else` |
| **Then-path** | The substatement after the condition |
| **Else-path** | The substatement after `else` |
| **Dangling `else`** | Ambiguity about which nested `if` owns an `else`; Java binds it to the innermost `if` |
| **Short `if`** | JLS name for an `if` with no `else` |
| **Definite assignment** | Compile-time proof that a local already has a value on every path that reads it |

## 7. Syntax and Language Rules

```java
if (condition) {
    // then-path
}

if (condition) {
    // then-path
} else {
    // else-path
}
```

Rules:

- Parentheses around `condition` are required.
- `condition` must be `boolean` or `Boolean`.
- The then-body and else-body are each one statement, often a block.
- `else` must follow an `if`.
- An unbraced `else` belongs to the innermost unmatched `if`.
- A local declaration cannot be the single unbraced body of `if`.
- A local assigned only in the then-path of a non-constant `if` is not definitely assigned after the `if`.

## 8. Step-by-Step Examples

### 8.1 Verified program: paths, braces, dangling `else`, and assignment

File: [`examples/03-control-flow/02-if-else/IfElse.java`](../examples/03-control-flow/02-if-else/IfElse.java)

```bash
javac IfElse.java
java IfElse
java IfElse 55
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments, score 85:**

```text
score=85
then=pass
afterThen=always
grade=pass
afterBand=always
emptyIfNext=always
unbraced outer=false inner=true
unbraced outer=true inner=false
unbracedElse=innerFalse
braced outer=false inner=true
bracedElse=outerFalse
label=ok
bonus=5
```

**Verified, argument `55`:**

```text
score=55
afterThen=always
grade=fail
afterBand=always
emptyIfNext=always
unbraced outer=false inner=true
unbraced outer=true inner=false
unbracedElse=innerFalse
braced outer=false inner=true
bracedElse=outerFalse
label=low
```

Reading the important results:

- Score `85` takes every then-path that tests `score >= 60`. Score `55` skips `then=pass` and prints `grade=fail`.
- `afterThen=always` and `afterBand=always` show that execution continues after the `if`.
- `band=A` is absent because neither score is at least 90. The single-statement `if` still allowed `afterBand=always` to run.
- `emptyIfNext=always` shows the empty-statement trap.
- Unbraced `outer=false inner=true` printed no else line, so the `else` did not belong to the outer `if`.
- Unbraced `outer=true inner=false` printed `unbracedElse=innerFalse`, so the `else` belonged to the inner `if`.
- Braced `outer=false` printed `bracedElse=outerFalse`, because braces attached `else` to the outer `if`.
- `label=ok` / `label=low` shows both-path assignment.
- `bonus=5` appears only when the then-block runs.

### 8.2 Verified compile failure: `else` without `if`

File: [`examples/03-control-flow/02-if-else/BrokenElseWithoutIf.java`](../examples/03-control-flow/02-if-else/BrokenElseWithoutIf.java)

```text
BrokenElseWithoutIf.java:9: error: 'else' without 'if'
        else {
        ^
1 error
```

`else` is part of an `if` statement. It is not an independent statement.

### 8.3 Verified compile failure: missing parentheses

File: [`examples/03-control-flow/02-if-else/BrokenMissingParen.java`](../examples/03-control-flow/02-if-else/BrokenMissingParen.java)

```text
BrokenMissingParen.java:10: error: '(' expected
        if score >= 60 {
          ^
BrokenMissingParen.java:10: error: ')' expected
        if score >= 60 {
                      ^
2 errors
```

The condition must be written `if (score >= 60)`.

### 8.4 Verified compile failure: local declaration as the `if` body

File: [`examples/03-control-flow/02-if-else/BrokenLocalInIfNoBlock.java`](../examples/03-control-flow/02-if-else/BrokenLocalInIfNoBlock.java)

```text
BrokenLocalInIfNoBlock.java:12: error: variable declaration not allowed here
            int bonus = 5;
                ^
1 error
```

A declaration statement needs a block. Write `if (ready) { int bonus = 5; ... }`.

### 8.5 Verified compile failure: one-branch assignment

File: [`examples/03-control-flow/02-if-else/BrokenOneBranchUnassigned.java`](../examples/03-control-flow/02-if-else/BrokenOneBranchUnassigned.java)

```text
BrokenOneBranchUnassigned.java:15: error: variable label might not have been initialized
        System.out.println(label);
                           ^
1 error
```

The then-path assigns `label`. The skipped path does not. The later read is illegal.

### 8.6 Indentation does not group a second statement (Illustrative)

```java
if (score >= 60)
    System.out.println("pass");
    System.out.println("also?");
```

`also?` always prints. The second `println` is not the `if` body. Put both lines in a block when both belong to the then-path.

### 8.7 `else if` spelling (Illustrative)

```java
} else if (score >= 60) {
```

This is `else` followed by `if`. Chapter 03 teaches how to order a chain.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Indentation decides the `if` body | The body is one statement or one block |
| `if (ready);` still controls the next line | `;` is the body; the next line is outside the `if` |
| An unbraced `else` belongs to the `if` that lines up with it | `else` belongs to the innermost unmatched `if` |
| `else` can stand alone | `'else' without 'if'` |
| `if score >= 60` is acceptable without parentheses | Parentheses are required |
| `if (ready) int bonus = 5;` is a legal body | A declaration needs a block |
| Assignment in one branch initializes a local for later reads | A non-constant `if` without `else` may skip the store |
| `if` / `else` and `? :` are interchangeable in every case | `? :` yields a value; `if` / `else` runs statements |
| `elseif` is a Java keyword | The spelling is `else if` |

## 10. Edge Cases and Limitations

- If the condition evaluation throws, neither path runs.
- A `Boolean` condition unboxes. `null` throws before either path runs.
- `if (false) { ... }` compiles. The body is skipped at run time. Definite assignment still ignores that constant-false store.
- `if (true) { label = "ok"; }` can definitely assign `label`. A non-constant true condition does not.
- A then-block may declare locals. Those names cannot be read after the block.
- Nested `if` without braces is legal. It is also the dangling-`else` hazard.
- `else if` chains can grow long. Chapter 03 covers order and readability.
- `return` inside a branch completes the method abruptly. Code after the whole `if` does not run on that path. Module 04 deepens `return`.
- This chapter does not teach `switch`. A boolean two-way choice is `if` / `else`. Discrete multi-way choice among values is later.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Run statements on one condition | `if` with a block | the body is obvious |
| Two exclusive statement paths | `if` / `else` | exactly one path runs |
| Choose one of two values | `? :` when both sides are short | the expression yields the value |
| Nested decisions | braces on every `if` | dangling `else` cannot surprise |
| Initialize a local for later use | assign both paths, or assign after the `if` | definite assignment succeeds |
| One short action | braces still help | a later extra line cannot escape the body by accident |

Braces cost a few characters and buy an unambiguous body. Single-statement bodies remain legal and are easier to break with a later edit.

## 12. Language Comparisons

| Topic | Java | C | Python 3 |
|-------|------|---|----------|
| Condition | `boolean` or `Boolean` | scalar | truthy / falsy |
| Body grouping | braces, or one statement | braces, or one statement | indentation |
| Dangling `else` | binds to innermost `if` | binds to innermost `if` | `else` follows the matching indent |
| `else if` | `else` + `if` | `else` + `if` | `elif` keyword |

Java’s dangling-`else` rule matches C. Python avoids that particular trap with indentation and an `elif` keyword. Java still requires braces or careful single-statement nesting.

## 13. Real-World Use Cases

- Pass/fail on a threshold: `if (score >= 60) ... else ...`
- Argument present or missing: `if (args.length > 0) ... else ...`
- Ready flag: `if (ready) { start(); }`
- Two labels for later printing: assign `label` in both branches
- Nested checks with braces: open the outer path, then test the inner condition

## 14. Revision and Mastery

Track B recap:

- `if` evaluates, optionally unboxes, then runs one substatement or skips.
- `else` is the false path of the `if` it binds to.
- Binding is grammatical, not visual. Innermost unmatched `if` wins.
- Definite assignment sees both paths of `if` / `else` and only the possible paths of `if` without `else`.
- `? :` is the expression form of a two-way value choice.

Mastery checks:

1. For unbraced `if (outer) if (inner) A; else B;`, which flags print `B`?
2. Why does `if (score >= 60) label = "ok";` fail a later read of `label`?
3. After `if (ready); println("x");`, when does `x` print?

## 15. Exercises

### Beginner

1. Write `if` / `else` that prints `adult` when `age >= 18` and `minor` otherwise.
2. Run `IfElse` with no arguments and with `55`. Which lines change?
3. Why does `if (ready); System.out.println("go");` print `go` when `ready` is `false`?
4. Add parentheses to `if score >= 60`.

### Intermediate

5. Predict the unbraced dangling-`else` output for `outer=false, inner=true` and for `outer=true, inner=false`.
6. Rewrite that unbraced form with braces so `else` belongs to the outer `if`.
7. Why does `if (ready) int bonus = 5;` fail to compile?
8. A local `String label;` is assigned only when `score >= 60`. Why is `System.out.println(label);` illegal after that `if`?

### Advanced

9. Explain the dangling-`else` rule in terms of the innermost `if`.
10. Write `if` / `else` that assigns `label` on both paths, then prints it.
11. When is `? :` a better fit than `if` / `else`, and when is it a worse fit?

## 16. Interview Questions

1. **What type must an `if` condition have?** `boolean` or `Boolean`.
2. **Does `if` / `else` run both paths?** No. Exactly one path runs.
3. **What is dangling `else`?** An `else` after nested unbraced `if` statements; Java binds it to the innermost `if`.
4. **Why prefer braces?** They make the body and the `else` owner unambiguous.
5. **Why can a local assigned in only the then-path fail a later read?** The compiler must allow for the condition being false.

## 17. Solutions and Discussion

1. `if (age >= 18) { System.out.println("adult"); } else { System.out.println("minor"); }`
2. Score `85` prints `then=pass`, `grade=pass`, `label=ok`, and `bonus=5`. Score `55` skips `then=pass` and `bonus=5`, and prints `grade=fail` and `label=low`. The dangling-`else` helpers print the same lines in both runs because they use fixed flags.
3. The semicolon is the empty body. The `println` is the next statement, so it always runs.
4. `if (score >= 60)`
5. `outer=false, inner=true`: neither then nor else prints. `outer=true, inner=false`: the else line prints. The `else` belongs to `if (inner)`.
6. `if (outer) { if (inner) { ... } } else { ... }`
7. A local declaration statement needs a block. The single unbraced body cannot be that declaration.
8. If `score >= 60` is false, `label` is never assigned. Definite assignment rejects the read.
9. Java attaches `else` to the nearest preceding `if` that can still take an `else`. Indentation does not change that parse.
10. `if (score >= 60) { label = "ok"; } else { label = "low"; } System.out.println(label);`
11. Use `? :` for a short value choice. Use `if` / `else` when a path needs statements, several assignments, or I/O.

## 18. Chapter Summary

- `if` runs its substatement when the condition is true. `else` runs the other substatement when the condition is false.
- The condition needs parentheses and a `boolean` or `Boolean` type.
- The body is one statement or a block. Indentation does not group statements.
- A stray semicolon after `if` is an empty body.
- `else` binds to the innermost unmatched `if`. Braces show the intended owner.
- Locals declared in a branch stay in that branch. Both paths must assign a local that is read after `if` / `else`.
- The Verified program shows passing and failing scores, continuation after `if`, the empty-body trap, unbraced versus braced `else`, both-path assignment, and a branch local. The broken files record orphan `else`, missing parentheses, a declaration without a block, and a one-branch unassigned read.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `else if` chains, nesting design, guard clauses | [03-nested-and-else-if.md](03-nested-and-else-if.md) |
| `switch` statements and expressions | Chapters 04–05 |
| Loops | Chapters 06–08 |
| Methods and `return` values | Module 04 |
| Exceptions from condition evaluation | Module 14 |

Next: [03-nested-and-else-if.md](03-nested-and-else-if.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.5 Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.5)
- [JLS §14.9 The `if` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9)
- [JLS §14.9.1 The `if`-`then` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9.1)
- [JLS §14.9.2 The `if`-`then`-`else` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9.2)
- [JLS §14.6 The Empty Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.6)
- [JLS Chapter 16 Definite Assignment](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html)
- [Module 03 Chapter 01 — Boolean Conditions](01-boolean-conditions.md)
- [Module 02 Chapter 11 — Scope, Shadowing, and Blocks](../02-java-fundamentals/11-scope-shadowing-and-blocks.md)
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

- Performance → path choice is a language rule; branch prediction is a later JVM topic.
- Security → this chapter teaches `if` / `else` form, not authorization design.
- `else if` chain design, nesting, and guards → Chapter 03.
- Full definite-assignment constant analysis → Module 02 Chapter 11; this chapter uses the everyday `if` / `else` path rule.
