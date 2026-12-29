# For Loops

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 07 — For Loops  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/07-for-loops/ForLoops.java` compiled and ran with no arguments and with arguments `0` and `5`. `BrokenLoopVarScope.java`, `BrokenRedeclaredLoopVar.java`, `BrokenVarPair.java`, `BrokenUpdateExpression.java`, and `BrokenAfterForever.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Write a classic `for` loop and name its initialization, condition, and update parts.
- Trace the exact order in which those parts and the body run.
- Count up, count down, and step by values other than one.
- Predict how many iterations a counting loop performs.
- Explain the scope of a variable declared in the `for` header.
- Keep a counter available after the loop when that is needed.
- Use several counters in one header and know the limits of that form.
- Write nested loops and estimate their total work.
- Choose between `for` and `while`.

## 2. Prerequisites

- [06-while-and-do-while.md](06-while-and-do-while.md) — loops, iterations, progress steps, off-by-one errors
- [../02-java-fundamentals/11-scope-shadowing-and-blocks.md](../02-java-fundamentals/11-scope-shadowing-and-blocks.md) — local scope
- [../02-java-fundamentals/09-var-and-type-inference.md](../02-java-fundamentals/09-var-and-type-inference.md) — `var`
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — statement expressions

Refreshers used here:

- A finite loop has a starting state, a condition, and a progress step.
- A local variable is visible only inside the region where it is declared. Java does not allow a new local with the same name as a local already in scope.
- A **statement expression** is an expression that can stand as a statement: an assignment, `++`, `--`, a method call, or object creation.
- `var i = 0;` declares an `int` local named `i`.
- `break` leaves the innermost loop immediately.
- `static` helper methods such as `static int start()` are named pieces of code that `main` can call. Module 04 teaches methods fully.

## 3. Why This Concept Exists

A counting `while` loop spreads its three parts across three places:

```java
int i = 0;
while (i < 3) {
    System.out.println(i);
    i++;
}
```

As the body grows, the update can drift out of sight or be forgotten. The counter also stays in scope after the loop, where later code can reuse it by accident.

The `for` statement puts all three parts in one header and can confine the counter to the loop:

```java
for (int i = 0; i < 3; i++) {
    System.out.println(i);
}
```

A reader sees the whole counting plan on one line. The body then holds only the work being repeated.

## 4. Conceptual Explanation

### 4.1 The three header parts

JLS §14.14.1: the basic `for` statement executes some initialization code, then executes an expression, a statement, and some update code repeatedly until the value of the expression is `false`.

```java
for (initialization; condition; update) {
    body
}
```

| Part | When it runs | Example |
|------|--------------|---------|
| Initialization | Once, before anything else | `int i = 0` |
| Condition | Before each iteration | `i < n` |
| Update | After each body that finishes normally | `i++` |

The two semicolons are always present. Each of the three parts may be omitted.

Useful mental model: read `for (int i = 0; i < n; i++)` as “start at 0, keep going while below `n`, and add one after every pass.”

### 4.2 Counting up, down, and by steps

```java
for (int i = 0; i < n; i++) { ... }        // 0 .. n-1
for (int i = n; i >= 1; i--) { ... }       // n .. 1
for (int even = 0; even <= 6; even += 2) { ... } // 0, 2, 4, 6
```

The Verified program with `n=3` prints `i=0` through `i=2`, then `down=3` through `down=1`, then the four even values.

Iteration counts for a step of one:

| Header | Iterations |
|--------|------------|
| `int i = 0; i < n; i++` | `n` when `n >= 0` |
| `int i = 1; i <= n; i++` | `n` when `n >= 0` |
| `int i = 0; i <= n; i++` | `n + 1` when `n >= 0` |
| `int i = n - 1; i >= 0; i--` | `n` when `n >= 0` |

The zero-based form `i < n` is the usual choice for indexes, because indexes start at `0` and end at `length - 1`.

### 4.3 Loop variable scope

A variable declared in the initialization part is in scope for the rest of the `for` statement: the condition, the update, and the body (JLS §6.3). After the loop it is gone.

```java
for (int i = 0; i < 3; i++) {
    System.out.println(i);
}
System.out.println(i); // cannot find symbol
```

This confinement has two benefits. Consecutive loops can reuse the name `i`, and a counter from one loop cannot leak into another. The Verified program declares `int i` in two separate loops.

Because Java forbids redeclaring a local that is already in scope, a `for` header cannot declare `int i` while an outer `i` exists. Either assign to the existing variable with `for (i = 0; ...)` or choose another name.

### 4.4 Keeping the counter after the loop

Sometimes the final counter value is the result, for example the index where a search stopped. Declare the counter before the loop and leave the initialization part empty:

```java
String word = "banana";
int index = 0;
for (; index < word.length(); index++) {
    if (word.charAt(index) == 'n') {
        break;
    }
}
System.out.println("firstN=" + index);
```

The Verified program prints `firstN=2`. `break` leaves before the update runs, so `index` still holds the matching position. If no `n` were found, `index` would equal `word.length()`.

### 4.5 Several counters in one header

The initialization part may declare several variables of the same type. The update part may list several statement expressions separated by commas:

```java
for (int left = 0, right = 4; left < right; left++, right--) {
    System.out.println("pair=" + left + "," + right);
}
```

The Verified program prints `pair=0,4` and `pair=1,3`. This shape is useful for walking inward from both ends, as in a palindrome check.

Limits:

- All variables declared in the initialization part share one type. For mixed types, declare at least one before the loop.
- `var` can declare a single loop variable. `var left = 0, right = 4` is rejected.
- The initialization part is either one declaration or a list of statement expressions. It cannot mix the two.
- The condition is a single boolean expression. Combine tests with `&&` or `||`.

### 4.6 The update must be a statement expression

`for (int i = 0; i < 3; i + 1)` does not compile. `i + 1` computes a value and stores nothing. Write `i++` or `i += 1`.

`i++` and `++i` behave the same in the update part, because the update's value is discarded. `i++` is the common Java style.

### 4.7 Omitted parts and `for (;;)`

Any header part may be empty:

- An empty initialization does nothing.
- An empty condition behaves like `true`.
- An empty update does nothing.

`for (;;)` is therefore an endless loop. The only way it completes normally is through `break`. The Verified program uses `break` after three spins. Without a reachable `break`, code after `for (;;)` is unreachable (JLS §14.22).

### 4.8 Nested loops

A loop inside another loop is a **nested loop**. The inner loop runs to completion for every pass of the outer loop.

```java
for (int row = 1; row <= 2; row++) {
    String line = "";
    for (int col = 1; col <= 3; col++) {
        line += (row * col) + " ";
    }
    System.out.println("row" + row + "=" + line.trim());
}
```

The inner body runs 2 × 3 = 6 times. `line` is declared inside the outer body, so each row starts with an empty string. `trim()` removes the trailing space.

Nested loops multiply work. Two loops of 1,000 iterations each run the inner body a million times. That is fine for small tables and worth noticing for large inputs.

### 4.9 Changing the counter inside the body

Java allows the body to change the loop variable, but doing so hides part of the counting plan:

```java
for (int i = 0; i < 10; i++) {
    if (i == 3) {
        i += 2;
    }
}
```

When the step depends on decisions inside the body, a `while` loop often states that more honestly. In a `for` loop, let the header own the counter.

### 4.10 `for` compared with `while`

A `for` loop can be rewritten as a `while` loop with a surrounding block:

```java
{
    int i = 0;
    while (i < n) {
        // body
        i++;
    }
}
```

The surrounding block reproduces the scope of `i`. One difference appears with `continue`, which Chapter 09 teaches: in a `for` loop, skipping the rest of the body still runs the update. In this `while` rewrite, skipping the rest of the body would also skip `i++`.

## 5. Mechanism and Execution Flow

The Verified program traces a loop whose header parts print as they run:

```java
for (int t = start(); test(t); t = next(t)) {
    System.out.println("trace=body " + t);
}
```

1. `start()` runs once and `t` becomes `0`.
2. `test(0)` returns `true`.
3. The body runs with `t` equal to `0`.
4. The update sets `t` to `1`.
5. `test(1)` returns `true`.
6. The body runs with `t` equal to `1`.
7. The update sets `t` to `2`.
8. `test(2)` returns `false`, and the loop ends.

```mermaid
flowchart TD
  init["Initialization, once"] --> test{"Condition true or absent?"}
  test -->|yes| body["Run body"]
  body --> update["Run update"]
  update --> test
  test -->|no| done["Continue after loop"]
```

Follow the arrows from initialization. The update sits between the body and the next test, even though it is written before the body in the source. If the first test is `false`, neither the body nor the update runs.

If any part throws an exception, the loop completes abruptly with that exception. `break` in the body ends the loop without running the update.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Basic `for` statement** | The three-part `for (init; condition; update)` loop |
| **Loop header** | The parenthesized part after `for` |
| **Initialization** | The first header part, run once |
| **Update** | The third header part, run after each body |
| **Loop variable** | The counter declared or used by the loop |
| **Step** | The amount the counter changes per iteration |
| **Nested loop** | A loop inside the body of another loop |

## 7. Syntax and Language Rules

```java
for (int i = 0; i < limit; i++) {
    // body
}
```

- Both semicolons in the header are required. Each part is optional.
- Initialization is one local variable declaration or a comma-separated list of statement expressions.
- The condition must be `boolean` or `Boolean`. A missing condition behaves like `true`.
- The update is a comma-separated list of statement expressions, evaluated left to right.
- A variable declared in the header is scoped to the `for` statement.
- `for (...; false; ...)` makes the body unreachable.
- Code after `for (;;)` or a constant `true` condition is unreachable unless a reachable `break` exits the loop.
- An assignment inside an ordinary `for` body is not definite after the loop, because the body may run zero times (JLS §16.2.12).

## 8. Step-by-Step Examples

### 8.1 Verified program: counting, tracing, and nesting

File: [`examples/03-control-flow/07-for-loops/ForLoops.java`](../examples/03-control-flow/07-for-loops/ForLoops.java)

```bash
javac ForLoops.java
java ForLoops
java ForLoops 0
java ForLoops 5
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
n=3
i=0
i=1
i=2
down=3
down=2
down=1
even=0
even=2
even=4
even=6
sum=6
trace=init
trace=test 0
trace=body 0
trace=update 0
trace=test 1
trace=body 1
trace=update 1
trace=test 2
pair=0,4
pair=1,3
firstN=2
row1=1 2 3
row2=2 4 6
varCount=4
spins=3
```

**Verified, argument `0`:**

```text
n=0
even=0
even=2
even=4
even=6
sum=0
trace=init
trace=test 0
trace=body 0
trace=update 0
trace=test 1
trace=body 1
trace=update 1
trace=test 2
pair=0,4
pair=1,3
firstN=2
row1=1 2 3
row2=2 4 6
varCount=4
spins=3
```

**Verified, argument `5`:**

```text
n=5
i=0
i=1
i=2
i=3
i=4
down=5
down=4
down=3
down=2
down=1
even=0
even=2
even=4
even=6
sum=15
trace=init
trace=test 0
trace=body 0
trace=update 0
trace=test 1
trace=body 1
trace=update 1
trace=test 2
pair=0,4
pair=1,3
firstN=2
row1=1 2 3
row2=2 4 6
varCount=4
spins=3
```

Reading the important results:

- `n=0` produces no `i=` or `down=` lines, because the first test fails.
- `sum=15` for `n=5` is 1 + 2 + 3 + 4 + 5.
- The trace shows one initialization and three tests for two bodies.
- `firstN=2` is the index of the first `n` in `"banana"`.
- `varCount=4` shows that a `var` loop variable works like an `int` one.

### 8.2 Verified compile failure: loop variable used after the loop

File: [`examples/03-control-flow/07-for-loops/BrokenLoopVarScope.java`](../examples/03-control-flow/07-for-loops/BrokenLoopVarScope.java)

```text
BrokenLoopVarScope.java:13: error: cannot find symbol
        System.out.println(i);
                           ^
  symbol:   variable i
  location: class BrokenLoopVarScope
1 error
```

### 8.3 Verified compile failure: redeclared loop variable

File: [`examples/03-control-flow/07-for-loops/BrokenRedeclaredLoopVar.java`](../examples/03-control-flow/07-for-loops/BrokenRedeclaredLoopVar.java)

```text
BrokenRedeclaredLoopVar.java:11: error: variable i is already defined in method main(String[])
        for (int i = 0; i < 3; i++) {
                 ^
1 error
```

### 8.4 Verified compile failure: `var` with two variables

File: [`examples/03-control-flow/07-for-loops/BrokenVarPair.java`](../examples/03-control-flow/07-for-loops/BrokenVarPair.java)

```text
BrokenVarPair.java:10: error: 'var' is not allowed in a compound declaration
        for (var left = 0, right = 4; left < right; left++, right--) {
             ^
1 error
```

### 8.5 Verified compile failure: update that is not a statement

File: [`examples/03-control-flow/07-for-loops/BrokenUpdateExpression.java`](../examples/03-control-flow/07-for-loops/BrokenUpdateExpression.java)

```text
BrokenUpdateExpression.java:10: error: not a statement
        for (int i = 0; i < 3; i + 1) {
                                 ^
1 error
```

### 8.6 Verified compile failure: code after `for (;;)`

File: [`examples/03-control-flow/07-for-loops/BrokenAfterForever.java`](../examples/03-control-flow/07-for-loops/BrokenAfterForever.java)

```text
BrokenAfterForever.java:13: error: unreachable statement
        System.out.println("done");
        ^
1 error
```

### 8.7 Palindrome check with two counters (Illustrative)

```java
boolean palindrome = true;
for (int left = 0, right = text.length() - 1; left < right; left++, right--) {
    if (text.charAt(left) != text.charAt(right)) {
        palindrome = false;
        break;
    }
}
```

The two counters move toward each other. One mismatch is enough to decide, so the loop stops early.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| The update runs before the body | The update runs after the body |
| `for (int i = 0; i <= n; i++)` runs `n` times | It runs `n + 1` times |
| `i` is available after the loop | A header-declared `i` ends with the loop |
| A semicolon after the header is harmless | `for (...);` gives the loop an empty body |
| `++i` is faster than `i++` in the update | Both have the same effect there |
| Any expression can be the update | It must be a statement expression |
| `for (;;)` is a syntax error | It is a legal endless loop |
| The inner loop runs once per outer loop overall | The inner loop runs fully on every outer iteration |

## 10. Edge Cases and Limitations

- `for (int i = 0; i <= Integer.MAX_VALUE; i++)` never ends through its condition. After `Integer.MAX_VALUE`, `i++` wraps to `Integer.MIN_VALUE`.
- A `double` counter such as `for (double x = 0; x < 1; x += 0.1)` can run an unexpected number of times because of rounding. Count with an `int`.
- The condition is re-evaluated on every iteration. An expensive method call there is repeated each time. Store a fixed limit in a local before the loop if the call is costly.
- A `final` loop variable cannot be updated, so `for (final int i = 0; i < 3; i++)` is rejected.
- An inner loop cannot redeclare the outer loop's variable name.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| A known count or index range | `for` | Start, test, and step are together |
| Repetition until some state changes | `while` | The condition is the main idea |
| A step that depends on body logic | `while` | The update is visible where it is decided |
| Visiting every element of an array | enhanced `for` (Chapter 08) | No index bookkeeping |
| Needing the final counter | declare before `for` | Keeps the value in scope |

Keep the header about counting. Putting unrelated work into the update part makes the loop harder to read.

## 12. Language Comparisons

| Topic | Java | C# | Go | Python |
|-------|------|----|----|--------|
| Three-part `for` | yes | yes | yes, without parentheses | no; `for i in range(n)` |
| Header variable scope | the loop | the loop | the loop | loop variable remains after the loop |

Python's `for` is closer to Java's enhanced `for`. See [Java vs Python](../appendix/java-vs-python.md).

## 13. Real-World Use Cases

- Processing each position of a string or array
- Repeating a task a fixed number of times
- Printing tables and grids with nested loops
- Searching for the index of a matching character
- Comparing values from both ends of a sequence

## 14. Revision and Mastery

Track B recap:

- Order: initialization once, then condition, body, update, condition.
- A header-declared variable is scoped to the loop.
- `i < n` from `0` gives `n` iterations.
- `break` skips the update. `continue` still runs it.
- `for (;;)` is endless unless exited.

Mastery checks:

1. How many times does the condition run in `for (int i = 0; i < 4; i++)`?
2. Why can two consecutive loops both declare `int i`, while nested loops cannot?
3. What value does a search index hold after a `break` inside a `for` loop?

## 15. Exercises

### Beginner

1. Write a `for` loop that prints 10 down to 1.
2. How many times does `for (int i = 2; i < 8; i++)` run?
3. Write a loop that prints the multiples of 5 from 5 through 25.
4. Why does `for (int i = 0; i < 3; i + 1)` fail to compile?

### Intermediate

5. Rewrite `int i = 0; while (i < 5) { System.out.println(i); i++; }` as a `for` loop.
6. Find the bug: `for (int i = 0; i < 3; i++); { System.out.println("hi"); }`
7. Write a loop that finds the index of the first space in a `String` and reports `-1` if there is none.
8. How many times does the inner body run for `for (int a = 0; a < 4; a++) for (int b = 0; b < a; b++) { ... }`?

### Advanced

9. Explain why `for (int i = 0; i <= Integer.MAX_VALUE; i++)` does not terminate.
10. Write a loop with two counters that prints pairs `(0, 9)`, `(1, 8)`, and so on until they cross.
11. When would you move a `for` loop's update into the body and switch to `while`?

## 16. Interview Questions

1. **In what order do the parts of a `for` loop run?** Initialization once, then condition, body, and update repeatedly until the condition is `false`.
2. **What is the scope of a variable declared in the `for` header?** The `for` statement itself.
3. **What does `for (;;)` do?** It loops forever unless the body exits with `break`, `return`, or an exception.
4. **Is `i++` different from `++i` in the update?** No. The update's result is discarded.
5. **When is `for` better than `while`?** When the loop is driven by a counter with a clear start, limit, and step.

## 17. Solutions and Discussion

1. `for (int i = 10; i >= 1; i--) { System.out.println(i); }` The bound `>= 1` includes 1.
2. Six times: 2, 3, 4, 5, 6, 7.
3. `for (int m = 5; m <= 25; m += 5) { System.out.println(m); }` The step of 5 visits only multiples, and `<=` includes 25.
4. `i + 1` is not a statement expression. Use `i++`.
5. `for (int i = 0; i < 5; i++) { System.out.println(i); }` This also confines `i` to the loop.
6. The semicolon is an empty loop body. The block after it runs once, after the loop.
7. `int found = -1; for (int i = 0; i < s.length(); i++) { if (s.charAt(i) == ' ') { found = i; break; } }` `found` lives outside the loop and keeps its default when no space exists.
8. Six times: 0 + 1 + 2 + 3. The inner limit depends on the outer counter.
9. `i <= Integer.MAX_VALUE` is true for every `int`. After the maximum, `i++` wraps to the minimum.
10. `for (int a = 0, b = 9; a < b; a++, b--) { System.out.println("(" + a + ", " + b + ")"); }` Both counters share the `int` type, and the loop stops once they meet or cross.
11. When the next value depends on work done in the body, such as reading the next input. A `while` loop then shows the update where it happens.

## 18. Chapter Summary

- A classic `for` loop gathers initialization, condition, and update in one header.
- Initialization runs once. The update runs after each body.
- A variable declared in the header exists only inside the loop.
- Declare the counter before the loop when its final value is needed.
- Nested loops multiply the amount of work.
- Use `for` for counting and `while` for condition-driven repetition.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Enhanced `for` over arrays | [08-enhanced-for.md](08-enhanced-for.md) |
| `break` and `continue` | Chapter 09 |
| Arrays in depth | Module 11 |

Next: [08-enhanced-for.md](08-enhanced-for.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.14.1 The basic `for` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.14.1)
- [JLS §6.3 Scope of a Declaration](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.3)
- [JLS §14.8 Expression Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.8)
- [JLS §14.22 Unreachable Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.22)
- [JLS §16.2.12 `for` Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html#jls-16.2.12)
- [Module 03 Chapter 06 — while and do-while](06-while-and-do-while.md)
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

- Performance → nested-loop cost is covered in the concept section; JIT loop optimization belongs to the JVM modules.
- Security → no security-specific behavior in this construct.
