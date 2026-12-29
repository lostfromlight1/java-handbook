# Statements, Expressions, and Blocks

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 14 — Statements, Expressions, and Blocks  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/14-statements-expressions-blocks/StatementsExpressionsBlocks.java` compiled and ran with no arguments and with argument `stop`. `IfFalseCompiles.java` compiled and ran. Seven broken files produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define an **expression** as code that produces a value, and a **statement** as code that performs an action.
- List the expression forms that may stand as statements: assignment, increment and decrement, method invocation, and class instance creation.
- Predict the `not a statement` error for a bare expression such as `count + 1;` and for a parenthesized expression such as `(count = 2);`.
- Write an **empty statement** `;` and say that it does nothing.
- Explain why a stray semicolon after `if` makes the following statement run anyway.
- Write a **block** `{ ... }` and say that locals declared in the block stay inside it.
- Distinguish **normal completion** from **abrupt completion**, including `return`.
- Predict `unreachable statement` after `return` and in a `while (false)` body.
- Explain why `if (false) { ... }` still compiles, and why definite assignment can still reject a later read.

## 2. Prerequisites

- [08-operators-and-expressions.md](08-operators-and-expressions.md) — expressions, assignment, increment
- [11-scope-shadowing-and-blocks.md](11-scope-shadowing-and-blocks.md) — blocks as scope boundaries; definite assignment; `if`
- [06-strings-introduction.md](06-strings-introduction.md) — `equals` for `String` content
- [12-console-input-and-output.md](12-console-input-and-output.md) — `args`; `System.out.println`

Refreshers used here:

- An **expression** produces a typed value. `count + 1` produces an `int`.
- `=` stores a value. Assignment is itself an expression: `count = 2` yields the stored value.
- `count++` adds 1 and yields a value. Used alone, that value is discarded.
- A **block** is a group inside `{` and `}`. A local declared in a block is visible through the rest of that block.
- `if (condition)` runs its body when the condition is `true`. Module 03 teaches control flow. This chapter uses `if` to show empty statements and reachability.
- `equals` compares string content. `args[0].equals("stop")` is `true` when the first argument is the text `stop`.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- A **statement** is executed for its effect. Most statements end with `;` or are blocks.
- A **local variable declaration statement** declares a local and ends with `;`, such as `int count = 1;`.
- `return;` leaves a `void` method such as `main`. Module 04 teaches methods and return values. This chapter uses `return;` only to show abrupt completion and unreachable code.
- A `while` statement repeats its body while a boolean condition stays `true`. Module 03 teaches loops. This chapter uses `while (false)` only as an unreachable-code contrast with `if (false)`.
- **Reachable** means the compiler can find a possible path from the start of the method to that statement, using the rules in JLS §14.22.

`if`, `while`, `switch`, `break`, and labeled statements in depth are Module 03. Exceptions and `throw` are Module 14.

## 3. Why This Concept Exists

A program is a sequence of actions. Java needs a name for “do this,” and a separate name for “compute this value.”

Three mistakes show up immediately:

1. `count + 1;` looks like work, but it is only a value. Java rejects it as `not a statement`.
2. `if (ready);` compiles. The semicolon is an empty statement, so the next line is not controlled by `if`.
3. `return;` followed by another statement in the same block cannot run. Java rejects that later statement as unreachable.

**Expressions** answer questions with values. **Statements** carry out actions. **Blocks** group those actions and limit where locals are visible.

Chapter 08 taught expressions and operators. Chapter 11 taught block scope. This chapter puts those pieces into the statement rules that the compiler actually checks.

## 4. Conceptual Explanation

### 4.1 Expressions produce values; statements perform actions

JLS Chapter 14: statements are executed for their effect and do not have values.

JLS Chapter 15: an expression denotes a value, a variable, or nothing when the invocation is `void`.

| Code | Kind | What happens |
|------|------|----------------|
| `count + 1` | expression | produces an `int` |
| `count = count + 1` | expression | stores and produces the new `int` |
| `count = count + 1;` | statement | performs the assignment and discards the value |
| `System.out.println("ok");` | statement | performs the call |
| `{ ... }` | block, also a statement | runs the grouped statements |

Useful mental model: an expression can sit inside a larger expression. A statement is a complete step. `count + 1` can be the right-hand side of an assignment. It cannot be a step by itself.

A **local variable declaration statement** is a statement. `int count = 1;` declares `count` and, if an initializer is present, stores that first value. Chapter 03 taught declaration and initialization. This chapter adds the statement category.

### 4.2 Only some expressions may be statements

JLS §14.8: certain expressions may be used as statements by following them with a semicolon. Those **statement expressions** are:

- assignment, such as `count = 2`
- pre-increment and pre-decrement, such as `++count` and `--count`
- post-increment and post-decrement, such as `count++` and `count--`
- method invocation, such as `System.out.println("ok")`
- class instance creation, such as `new Scanner(System.in)`

Array creation also uses `new`, as in `new int[4]`. Array creation is not a class instance creation expression, so `new int[4];` is `not a statement`. Chapter 09 introduced array creation. This chapter needs that contrast so `new` is not treated as always legal as a statement.

An expression statement evaluates the expression. If the expression has a value, the value is discarded.

```java
count = count + 1;
count++;
System.out.println("printed=ok");
```

Each of those lines is a legal statement. The assignment and the increment produce values that nobody stores. The call is still a statement if the method returns a value.

Java allows fewer statement expressions than C. A parenthesized expression is not a statement expression:

```java
(System.out.println("Hello"));  // not a statement
(count = 2);                    // not a statement
```

The Verified compile traps recorded `not a statement` for both forms. The parentheses turn the call or assignment into an ordinary expression. An ordinary expression cannot stand alone as a statement.

`count + 1;` is also `not a statement`. The `+` expression is useful inside a larger expression. It is not one of the statement-expression forms.

Java has no cast to `void`. The C habit `(void) expression;` is illegal here. If a value must be discarded, use a statement expression, or assign the value to a local.

### 4.3 The empty statement

JLS §14.6: an empty statement is a lone `;`. It does nothing. Execution always completes normally.

```java
;
System.out.println("afterEmpty=ok");
```

The empty statement is legal. It is also easy to write by accident.

```java
if (ready)
    ;
System.out.println("afterEmptyIf=always");
```

The `if` controls only the empty statement. The `println` is the next statement in the block, so it always runs. The Verified program set `ready` to `false` and still printed `afterEmptyIf=always`.

A block after `if` makes the controlled statements obvious:

```java
if (ready) {
    System.out.println("ready=true");
}
```

Module 03 returns to `if` style. This chapter needs the empty-statement trap now, because the semicolon is a statement rule.

### 4.4 Blocks group statements and limit locals

JLS §14.2: a block is a sequence of statements, local variable declaration statements, and local class or interface declarations inside braces.

```java
{
    int inner = 7;
    System.out.println("inner=" + inner);
}
```

The block runs its contents from first to last. If every contained statement completes normally, the block completes normally.

A block is a statement, and it is also a scope boundary. Chapter 11 taught that `inner` cannot be read after the closing `}`. This chapter needs the same fact as a statement rule: a local declaration statement must sit immediately inside a block. You cannot write `if (ready) int inner = 7;` as a declaration statement. A declaration needs a block.

The method body of `main` is itself a block. The statements of a program run inside that block.

### 4.5 `if` as a statement that contains another statement

An `if` statement contains a condition and a substatement. The substatement may be one statement or a block.

```java
if (false) {
    System.out.println("ifFalseBody=ran");
}
```

At run time, a `false` condition skips the body. The Verified `IfFalseCompiles` program printed only `after=ok`.

The `if` statement still compiled. JLS §14.22 treats the body of `if` as reachable whenever the `if` itself is reachable, even when the condition is the constant `false`. The JLS keeps that rule so a flag such as `static final boolean DEBUG = false;` can turn debugging statements off without making those statements a compile error.

That compile rule is separate from definite assignment. Chapter 11 taught that `if (false) { chosen = 7; }` does not prove `chosen` was assigned. The Verified broken file `BrokenIfFalseUnassigned.java` compiled the `if` and then failed on the later read: `variable chosen might not have been initialized`.

Two analyses, two questions:

| Analysis | Question | `if (false) { chosen = 7; }` |
|----------|----------|------------------------------|
| Unreachable statements | Can this statement sit here? | yes, the body is allowed |
| Definite assignment | Is `chosen` assigned on every later reading path? | no, the false body does not count as a store |

### 4.6 Normal completion, abrupt completion, and `return`

JLS §14.1: a statement **completes normally** when all of its steps run with no transfer of control. A statement **completes abruptly** when `return`, `break`, `continue`, `throw`, or `yield` transfers control, or when an expression throws.

`return;` in `main` completes abruptly with a return and no value. Control leaves `main`. The Verified program printed `early=stop` and skipped `finished=ok` when the argument was `stop`.

`return` always completes abruptly. A statement after `return` in the same block cannot be reached. That is a compile-time error.

`break` and `continue` belong with loops in Module 03. `throw` belongs with exceptions in Module 14. This chapter needs `return` because unreachable code after `return` is the ordinary first example.

### 4.7 Unreachable statements

JLS §14.22: it is a compile-time error if a statement cannot be executed because it is unreachable. The idea is that some possible execution path must exist from the start of the method to the statement.

The analysis follows statement structure. Ordinary expression values are ignored, except for a few constant-condition loop rules:

- An `if` body is reachable whenever the `if` is reachable, including `if (false)`.
- A `while` or basic `for` body is unreachable when the condition is a constant expression whose value is `false`.
- A `while`, `do`, or `for` can complete normally when its condition is not a constant `true`, or when a reachable `break` exits it. That rule decides whether a statement after the loop is reachable.
- A `do` body is reachable whenever the `do` is reachable, even in `do { ... } while (false);`.

`break` leaves the enclosing loop or `switch`. Module 03 teaches it. This chapter needs the word only for the “statement after the loop” rule.

`for` and `do` wait for Module 03. This chapter uses `while` as the loop example.

That is why this compiles:

```java
int n = 5;
while (n > 7) {
    System.out.println("never");
}
```

`n > 7` is not a constant expression, even though this local currently holds `5`. The loop body is reachable.

`while (false)` is different. The condition is a constant expression with value `false`, so the contained statement is not reachable. The Verified broken file recorded `unreachable statement` on the `while (false)` body.

After `return`, the next statement in the same block is unreachable, because `return` cannot complete normally.

```java
return;
System.out.println("after=never");  // unreachable statement
```

`while (true)` can complete normally only if a reachable `break` exits it. A statement after `while (true)` with no such `break` is unreachable. Module 03 writes real loops. This chapter needs the constant-condition rule so `while (false)` is not a mystery.

### 4.8 False friends

| Idea | Habit from some other languages | Java in this chapter |
|------|----------------------------------|----------------------|
| Any expression can be a statement | C allows `count + 1;` | Java requires a statement expression |
| Extra semicolon after `if` | sometimes ignored | the semicolon is an empty statement |
| `if (false)` body | some compilers treat it as dead and illegal | Java allows it for conditional compilation |
| `while (false)` body | sometimes allowed as dead code | Java reports `unreachable statement` |
| Code after `return` | sometimes a warning | Java compile error: `unreachable statement` |

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  start["main block starts"]
  decl["local declaration statement"]
  assign["assignment statement"]
  call["method invocation statement"]
  empty["empty statement does nothing"]
  block["nested block runs inner statements"]
  iff["if statement evaluates condition"]
  skip["false condition skips body"]
  ret["return completes abruptly"]
  after["later statement in same block is unreachable"]

  start --> decl --> assign --> call --> empty --> block --> iff --> skip
  skip --> ret
  ret --> after
```

The diagram is a reading order for statement kinds, then the two `return` facts. Most statements complete normally and the next statement runs. `return` completes abruptly. A following statement in the same block has no path, so the compiler rejects it.

For `count = count + 1;`:

1. The compiler sees an assignment followed by `;`. That is an expression statement.
2. At run time, `count + 1` is evaluated, the result is stored in `count`, and the produced value is discarded.

For `count + 1;`:

1. The compiler sees an additive expression followed by `;`.
2. That form is not a statement expression, so compilation fails with `not a statement`.

For `if (ready);`:

1. The `if` substatement is the empty statement.
2. After the `if` completes, the next statement in the block runs, regardless of `ready`.

For `return;` then another statement:

1. Reachability analysis sees that `return` cannot complete normally.
2. The next statement in the block is unreachable, so compilation fails.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Expression** | Code that produces a value, names a variable, or is a `void` invocation |
| **Statement** | Code executed for its effect |
| **Statement expression** | Expression form that may be followed by `;` and used as a statement |
| **Empty statement** | A lone `;` that does nothing |
| **Block** | Statements and local declarations grouped in braces |
| **Normal completion** | The statement finished its steps with no transfer of control |
| **Abrupt completion** | Control left early because of `return`, `break`, `continue`, `throw`, `yield`, or an exception |
| **Reachable** | A possible execution path exists from the start of the method to the statement |

## 7. Syntax and Language Rules

- An expression produces a value. A statement performs an action.
- Legal statement expressions are assignment, `++` / `--`, method invocation, and class instance creation. Array creation such as `new int[4]` is not a statement expression.
- `count + 1;` and `(count = 2);` are `not a statement`.
- `;` is an empty statement. It does nothing.
- A local declaration statement must be immediately contained by a block.
- A block runs its statements in order.
- `if (false)` bodies are allowed. Definite assignment still ignores a store that the constant-false path never performs.
- `return;` completes `void` `main` abruptly. A later statement in the same block is unreachable.
- `while (false)` makes its body unreachable. `while (n > 7)` with a non-constant condition does not.

## 8. Step-by-Step Examples

### 8.1 Verified program: `StatementsExpressionsBlocks`

File: [`examples/02-fundamentals/14-statements-expressions-blocks/StatementsExpressionsBlocks.java`](../examples/02-fundamentals/14-statements-expressions-blocks/StatementsExpressionsBlocks.java)

```powershell
javac StatementsExpressionsBlocks.java
java StatementsExpressionsBlocks
```

```text
afterAssign=2
afterIncrement=3
printed=ok
afterEmpty=ok
inner=7
afterIfFalse=ok
afterEmptyIf=always
finished=ok
```

The same program with argument `stop`:

```powershell
java StatementsExpressionsBlocks stop
```

```text
afterAssign=2
afterIncrement=3
printed=ok
afterEmpty=ok
inner=7
afterIfFalse=ok
afterEmptyIf=always
early=stop
```

How to read the output:

- `afterAssign=2` is the assignment statement. `afterIncrement=3` is the increment statement.
- `printed=ok` is a method-invocation statement.
- `afterEmpty=ok` shows that `;` did nothing harmful.
- `inner=7` ran inside a nested block.
- The `if (false)` body did not print. `afterIfFalse=ok` still ran.
- `afterEmptyIf=always` ran even though `ready` was `false`, because the `if` controlled only `;`.
- With no argument, `finished=ok` ran. With `stop`, `return;` skipped that line and printed `early=stop`.

### 8.2 Verified compile-and-run contrast: `if (false)`

File: [`examples/02-fundamentals/14-statements-expressions-blocks/IfFalseCompiles.java`](../examples/02-fundamentals/14-statements-expressions-blocks/IfFalseCompiles.java)

```powershell
javac IfFalseCompiles.java
java IfFalseCompiles
```

```text
after=ok
```

The `if (false)` body compiled and was skipped.

### 8.3 Verified compile failure: bare expression

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenBareExpression.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenBareExpression.java)

```text
BrokenBareExpression.java:10: error: not a statement
        count + 1;
              ^
1 error
```

`count + 1` produces a value. It is not a statement expression.

### 8.4 Verified compile failure: parenthesized call

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenParenthesizedCall.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenParenthesizedCall.java)

```text
BrokenParenthesizedCall.java:9: error: not a statement
        (System.out.println("Hello"));
        ^
1 error
```

The unparenthesized call is a statement. The extra parentheses make it an ordinary expression.

### 8.5 Verified compile failure: parenthesized assignment

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenParenAssign.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenParenAssign.java)

```text
BrokenParenAssign.java:11: error: not a statement
        (count = 2);
        ^
1 error
```

`count = 2;` is a statement. `(count = 2);` is not.

### 8.6 Verified compile failure: unreachable after `return`

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenUnreachableAfterReturn.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenUnreachableAfterReturn.java)

```text
BrokenUnreachableAfterReturn.java:11: error: unreachable statement
        System.out.println("after=never");
        ^
1 error
```

`return;` cannot complete normally, so the next statement in that block has no path.

### 8.7 Verified compile failure: `while (false)`

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenWhileFalse.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenWhileFalse.java)

```text
BrokenWhileFalse.java:9: error: unreachable statement
        while (false) {
                      ^
1 error
```

The constant `false` condition makes the body unreachable. The caret points at the body.

### 8.8 Verified compile failure: array creation as a statement

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenArrayCreationStatement.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenArrayCreationStatement.java)

```text
BrokenArrayCreationStatement.java:10: error: not a statement
        new int[4];
        ^
1 error
```

`new Scanner(System.in);` is class instance creation. `new int[4];` is array creation, which is not a statement expression.

### 8.9 Verified compile failure: `if (false)` and definite assignment

File: [`examples/02-fundamentals/14-statements-expressions-blocks/BrokenIfFalseUnassigned.java`](../examples/02-fundamentals/14-statements-expressions-blocks/BrokenIfFalseUnassigned.java)

```text
BrokenIfFalseUnassigned.java:14: error: variable chosen might not have been initialized
        System.out.println(chosen);
                           ^
1 error
```

The `if (false)` body is allowed. The later read still fails, because that body does not assign `chosen` on a path the compiler counts.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Every expression can end with `;` and become a statement | Only assignment, increment, decrement, invocation, and class instance creation may |
| Extra parentheses keep a call as a statement | `(System.out.println("x"));` is `not a statement` |
| A semicolon after `if` is harmless | It is an empty statement, so the next line is outside the `if` |
| `if (false)` and `while (false)` have the same reachability rule | `if (false)` bodies are allowed. `while (false)` bodies are unreachable |
| `if (false) { chosen = 7; }` assigns `chosen` for later reads | Definite assignment ignores that constant-false store |
| Code after `return` is only a warning | Java reports `unreachable statement` |
| An empty statement is a compile error | `;` is legal and does nothing |

## 10. Edge Cases and Limitations

- `System.out.println(...)` is a legal statement even though the discussion often focuses on `void` methods. The language allows invocation statement expressions that return a value. The value is discarded.
- `new Scanner(System.in);` is a legal statement. The created object is discarded unless it is stored.
- `new int[4];` is not a legal statement. Array creation is not class instance creation.
- `while (n > 7)` with `n` currently `5` still has a reachable body, because `n > 7` is not a constant expression.
- A statement after `while (true)` is unreachable unless a reachable `break` can exit the loop. Module 03 writes that pattern.
- `if (ready) int inner = 7;` is illegal. A local declaration statement needs a block.
- Reachability analysis ignores most runtime values. It is a compile-time path check, not a proof that every allowed statement will run.
- `throw` and exceptions also complete abruptly. Module 14 teaches that path.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Compute a value and use it | expression inside a larger statement | the value is not discarded |
| Perform an action | statement | the step is complete |
| Guard more than one statement | block after `if` | a stray semicolon cannot steal the body |
| Temporary local | nested block | the name stays in that block |
| Debug statements that may be compiled out | `if (DEBUG)` with a constant flag | `if` bodies stay legal when the flag is `false` |
| A loop that must never run | omit the loop, or use a non-constant condition | `while (false)` is an unreachable-statement error |

Java’s statement-expression list is smaller than C’s. The restriction catches some “computed a value and threw it away” mistakes, and it rejects some parenthesized forms that C would allow.

## 12. Language Comparisons

| Topic | Java | C | Python 3 |
|-------|------|---|----------|
| Bare `count + 1;` | compile error | legal, value discarded | expression statement; value discarded |
| Empty statement | `;` | `;` | no equivalent lone semicolon statement |
| `if` body | one statement or a block | one statement or a block | indented suite |
| Unreachable after `return` | compile error | often a warning | later lines in the function are simply unused |

Python treats many expressions as statements. Java requires a statement-expression form.

## 13. Real-World Use Cases

- A parser assigns `count = count + 1;` as a statement and uses `count + 1` only inside a larger expression.
- A review catches `if (ready);` because the next line always runs.
- A method returns early with `return;` after printing an error, and no cleanup statement is left after that `return` in the same block without a `finally`. `finally` waits for Module 14.
- A debug print sits in `if (DEBUG)` so turning the flag off still compiles.
- A nested block holds a temporary `inner` that later statements cannot see.

## 14. Revision and Mastery

Track B:

1. Why is `count + 1` legal in `count = count + 1` and illegal as `count + 1;`?
2. Why is `count = 2;` legal and `(count = 2);` illegal?
3. What does a lone `;` do?
4. Why does `if (ready); println(...)` print even when `ready` is `false`?
5. Why must a local declaration statement sit in a block?
6. Why does `if (false) { ... }` compile, while `while (false) { ... }` does not?
7. Why can `if (false) { chosen = 7; }` compile and still leave `chosen` unassigned for a later read?
8. Why is a statement after `return;` unreachable?

## 15. Exercises

### Beginner

1. Is `count + 1` an expression, a statement, or both when it appears as `count + 1;`?
2. Compile and run `StatementsExpressionsBlocks` with no arguments. What do `afterEmptyIf` and `finished` print?
3. What does a lone `;` do when it is executed?

### Intermediate

4. Why does `BrokenBareExpression.java` fail with `not a statement`?
5. `ready` is `false`. Why does the line after `if (ready);` still run?
6. Run `StatementsExpressionsBlocks stop`. Which line is skipped, and why?

### Advanced

7. Why does `IfFalseCompiles.java` compile, while `BrokenWhileFalse.java` does not?
8. `BrokenIfFalseUnassigned.java` contains a legal `if (false)` assignment. Why does the later `println` still fail?
9. Why is `(System.out.println("Hello"));` illegal when `System.out.println("Hello");` is legal?

## 16. Solutions and Discussion

1. `count + 1` is an expression. `count + 1;` is not a legal statement, so the line is neither a successful statement nor a usable value.
2. `afterEmptyIf=always` and `finished=ok`. The empty `if` body does not control the next print. With no `stop` argument, `return` is skipped.
3. It does nothing and completes normally.
4. `count + 1` is not one of the statement-expression forms. Adding `;` does not turn an additive expression into a statement.
5. The `if` controls only the empty statement. The following print is a separate statement in the block.
6. `finished=ok` is skipped. `args[0].equals("stop")` is `true`, so `return;` leaves `main` before that print.
7. JLS §14.22 allows an `if` body whenever the `if` is reachable, including `if (false)`. A `while` body is reachable only when the condition is not the constant `false`.
8. Unreachable-statement analysis allows the `if` body. Definite assignment still treats the constant-false path as a path that does not store `chosen`.
9. Parentheses make a parenthesized expression. A parenthesized expression is not a statement expression. The unparenthesized invocation is.

## 17. Interview Questions

1. **What is the difference between an expression and a statement?**  
   An expression produces a value. A statement performs an action and has no value of its own.

2. **Which expressions may be used as statements?**  
   Assignment, pre/post increment and decrement, method invocation, and class instance creation. Array creation is not on that list.

3. **Why is `while (false) { ... }` a compile error while `if (false) { ... }` is not?**  
   JLS reachability treats a constant-false `while` body as unreachable. An `if` body is reachable whenever the `if` is reachable, so conditional compilation with a constant flag still works.

4. **What is an empty statement?**  
   A lone `;`. It does nothing and completes normally.

## 18. Chapter Summary

- Expressions produce values. Statements perform actions. Only certain expressions may stand as statements.
- `;` is an empty statement. A stray semicolon after `if` leaves the next statement uncontrolled by the `if`.
- A block groups statements and is a scope boundary. A local declaration statement belongs in a block.
- `return` completes abruptly. A later statement in the same block is unreachable.
- `if (false)` bodies are allowed. `while (false)` bodies are unreachable. Definite assignment still ignores a store on a constant-false `if` path.
- The Verified programs show statement expressions, empty statements, blocks, skipped `if (false)`, the empty-`if` trap, and early `return`. The broken files record `not a statement`, including array creation, `unreachable statement`, and the unassigned read after `if (false)`.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `if`, `else`, loops, `break`, `continue` | Module 03 |
| `switch` statements and expressions | Module 03 |
| Methods, return values, overloading | Module 04 |
| Classes and instance members | Module 06 |
| Exceptions, `throw`, `try` / `catch` / `finally` | Module 14 |
| Labeled `break` and `continue` | Module 03 |

Next module: [03-control-flow](../03-control-flow/README.md). After this chapter is `Completed`, Module 02’s assessment is written.

## 20. References and Further Reading

- [JLS Java SE 21, Chapter 14 Blocks, Statements, and Patterns](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html)
- [JLS §14.1 Normal and Abrupt Completion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.1)
- [JLS §14.2 Blocks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.2)
- [JLS §14.5 Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.5)
- [JLS §14.6 The Empty Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.6)
- [JLS §14.8 Expression Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.8)
- [JLS §14.17 The `return` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)
- [JLS §14.22 Unreachable Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.22)
- [JLS Chapter 16 Definite Assignment](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html)
- [Module 02 Chapter 08 — expressions](08-operators-and-expressions.md)
- [Module 02 Chapter 11 — blocks and definite assignment](11-scope-shadowing-and-blocks.md)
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

- Performance → statement-form choices are not a benchmark topic.
- Security → empty-statement and unreachable-code mistakes are correctness issues.
- Full `if` / loop / `switch` catalog → Module 03; this chapter uses `if` and `while (false)` only as statement and reachability examples.
- `throw` and exception completion → Module 14.
- Labeled statements → Module 03.
