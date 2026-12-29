# while and do-while

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 06 — while and do-while  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/06-while-do-while/WhileDoWhile.java` compiled and ran with no arguments and with arguments `0` and `12`. `BrokenIntWhileCondition.java`, `BrokenDoWhileScope.java`, `BrokenDoWhileSemicolon.java`, `BrokenAfterInfiniteLoop.java`, and `BrokenUnassignedAfterWhile.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **loop**, its **body**, and one **iteration**.
- Write a `while` loop whose condition is tested before each iteration.
- Write a `do-while` loop whose body runs before the first test.
- Name the three parts that keep a loop finite: starting state, condition, and progress step.
- Choose between `<` and `<=` to avoid **off-by-one** errors.
- Recognize the common causes of an accidental **infinite loop**.
- Use a deliberate `while (true)` loop with an exit inside the body.
- Explain why a local declared inside a `do` block is invisible to its condition.
- Explain why an assignment inside a `while` body does not definitely assign a local after the loop.

## 2. Prerequisites

- [01-boolean-conditions.md](01-boolean-conditions.md) — conditions are `boolean` or `Boolean`; `&&` and `||` short-circuit
- [02-if-else.md](02-if-else.md) — a condition chooses whether a body runs
- [04-switch-statements.md](04-switch-statements.md) — `break` leaves an enclosing construct
- [../02-java-fundamentals/11-scope-shadowing-and-blocks.md](../02-java-fundamentals/11-scope-shadowing-and-blocks.md) — block scope and definite assignment
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — empty statements and unreachable statements

Refreshers used here:

- A **condition** is a `boolean` or `Boolean` expression. A `null` `Boolean` fails with `NullPointerException` when it is unboxed.
- `i++` adds one to `i`. `i--` subtracts one. `total += i` means `total = total + i`.
- Integer division drops the fraction: `12 / 10` is `1`.
- A local declared inside `{ ... }` exists only inside that block.
- A local must be **definitely assigned** before it is read.
- `word.length()` is the number of `char` values in a `String`. `word.charAt(i)` reads the one at index `i`, starting at `0`.
- `Math.abs(n)` returns the non-negative magnitude of `n`. The one exception for `int` is `Integer.MIN_VALUE`, whose magnitude does not fit in an `int`.

## 3. Why This Concept Exists

`if` and `switch` choose a path once. Many tasks need the same steps again and again: count down from 10, add every number in a range, retry a failed connection, or read input until the user types `quit`.

Copying the steps by hand fails for two reasons. The copy grows with the number of repetitions, and the program often does not know that number until it runs. A **loop** writes the steps once and repeats them while a condition holds.

Java offers two condition-driven loops:

- `while` asks first and then acts. Use it when zero repetitions is a valid outcome.
- `do-while` acts first and then asks. Use it when at least one repetition must happen.

The cost of repetition is that the program must also know when to stop. Most loop bugs are about that stopping point: one repetition too many, one too few, or no stop at all.

## 4. Conceptual Explanation

### 4.1 Loops, bodies, and iterations

A **loop** is a statement that repeats another statement. The repeated statement is the **loop body**. One execution of the body is an **iteration**.

```java
int remaining = 3;
while (remaining > 0) {
    System.out.println("countdown=" + remaining);
    remaining--;
}
```

This loop runs three iterations and prints `countdown=3`, `countdown=2`, and `countdown=1`. The Verified program shows exactly that for `n=3`.

### 4.2 `while` tests before it acts

JLS §14.12: the `while` statement executes an expression and a statement repeatedly until the value of the expression is `false`.

The condition is evaluated before the first iteration and again after every iteration that finishes normally. If the condition is `false` the first time, the body never runs. With argument `0`, the Verified program prints no `countdown=` line at all.

Useful mental model: `while` is a gate. You check the gate before entering. After leaving the body, you walk back to the gate and check again.

The condition is checked only at the gate. If a statement in the middle of the body makes the condition `false`, the rest of that iteration still runs:

```java
int k = 1;
while (k > 0) {
    k = 0;
    System.out.println("still in this iteration");
}
```

That prints once. Java re-evaluates `k > 0` only after the body ends.

### 4.3 The three parts of a finite loop

A loop that is meant to stop usually has three parts:

| Part | Role | In the countdown |
|------|------|------------------|
| Starting state | Sets the value before the first test | `int remaining = 3;` |
| Condition | Decides whether another iteration runs | `remaining > 0` |
| Progress step | Moves the state toward making the condition `false` | `remaining--` |

When you read a loop, find all three. If you cannot find a progress step, ask how the loop ever ends.

### 4.4 `do-while` acts before it tests

JLS §14.13: the `do` statement executes a statement and an expression repeatedly until the value of the expression is `false`. Executing a `do` statement always executes the contained statement at least once.

```java
int attempt = 0;
do {
    attempt++;
    System.out.println("attempt=" + attempt);
} while (attempt < n && attempt < 2);
```

With `n=0`, the Verified program still prints `attempt=1`. The body ran before the condition was ever tested. With `n=3`, it prints `attempt=1` and `attempt=2`, because `attempt < 2` becomes `false` after the second pass.

The semicolon after the condition belongs to the `do` statement. Leaving it out is a compile error.

A natural use is counting the decimal digits of a number. The number `0` has one digit, so the count must happen at least once:

```java
int value = Math.abs(n);
int digits = 0;
do {
    digits++;
    value = value / 10;
} while (value > 0);
```

The Verified program reports `digits=1` for `0` and `3`, and `digits=2` for `12`. A plain `while (value > 0)` would report `0` digits for the input `0`.

### 4.5 Scope and the `do-while` condition

The condition of a `do-while` sits outside the body's block. A variable declared inside that block is out of scope when the condition is written:

```java
do {
    int count = 1;
    System.out.println(count);
} while (count < 3); // cannot find symbol
```

Declare the variable before `do`:

```java
int count;
do {
    count = readCount();
} while (count < 3);
```

`readCount()` here stands for any method that returns an `int`. Because the body runs before the condition and always assigns `count`, the compiler accepts the read in the condition.

### 4.6 Accumulators live outside the loop

An **accumulator** is a variable that collects a result across iterations. It must be declared before the loop. A variable declared inside the body is created again on every iteration and disappears when the body ends.

```java
int total = 0;
int i = 1;
while (i <= n) {
    total += i;
    i++;
}
```

For `n=3`, `total` becomes `1`, then `3`, then `6`. After the loop, `i` is `4`, the first value for which `i <= n` is `false`.

### 4.7 Off-by-one errors

An **off-by-one** error is a boundary mistake that makes a loop run one time too many or one time too few.

| Loop | Values visited when `n` is 3 | Iterations |
|------|------------------------------|------------|
| `i = 1; while (i <= n)` | 1, 2, 3 | 3 |
| `i = 1; while (i < n)` | 1, 2 | 2 |
| `i = 0; while (i < n)` | 0, 1, 2 | 3 |
| `i = 0; while (i <= n)` | 0, 1, 2, 3 | 4 |

The Verified program compares the first two rows. For `n=3`, the inclusive loop gives `total=6` and the exclusive loop gives `exclusiveTotal=3`. For `n=12`, the results are `78` and `66`.

Index-based loops are the classic trap. A `String` of length 4 has valid indexes `0` through `3`:

```java
int index = 0;
while (index < word.length()) {
    // word.charAt(index) is valid here
    index++;
}
```

Writing `index <= word.length()` would eventually call `charAt(word.length())`, which fails at run time with an `IndexOutOfBoundsException`. The JDK throws its subclass `StringIndexOutOfBoundsException`.

A reliable check is to trace the first and last iterations on paper. Ask which value the counter holds on the first pass, which value it holds on the last pass, and which value it holds after the loop.

### 4.8 Accidental infinite loops

An **infinite loop** is a loop whose condition never becomes `false` and whose body never exits. Accidental ones usually come from one of these mistakes:

| Cause | Broken shape | Fix |
|-------|--------------|-----|
| Missing progress step | `while (i < 10) { print(i); }` | add `i++` |
| Wrong direction | `while (i > 0) { i++; }` runs until overflow | use `i--` |
| Progress on only one path | `if (ready) { i++; }` inside the body | update on every path |
| Stray semicolon | `while (i < 10); { i++; }` | remove the semicolon |
| Skipped target with `!=` | `i = 0; while (i != 9) { i += 2; }` | use `<` or `<=` |

The stray semicolon is especially hard to see. The semicolon is an empty statement, so the loop body does nothing and the following block is outside the loop.

The `!=` case also deserves care. Starting at `0` and adding `2`, `i` visits `8` and then `10`. It never equals `9`. Eventually `int` overflow wraps the value around, but the loop still does not reach the intended stop. A relational comparison such as `i < 9` stops as soon as the counter passes the limit.

Floating-point counters have a related problem. Adding `0.1` repeatedly does not land exactly on `1.0`, so `while (x != 1.0)` can run past its target. Count with an `int` and compute the `double` from it.

### 4.9 Deliberate `while (true)` loops

Sometimes the stopping decision is clearest in the middle of the body. A `while (true)` loop with a `break` expresses that:

```java
int ticks = 0;
while (true) {
    ticks++;
    if (ticks == 2) {
        break;
    }
}
```

`break` leaves the innermost enclosing loop or `switch` statement immediately. Execution continues after the loop. The Verified program prints `ticks=2`. Chapter 09 covers `break` and `continue` in depth.

The compiler treats a constant `true` condition specially (JLS §14.22). If no reachable `break` can exit `while (true)`, the statement after the loop is unreachable and the program does not compile. The reverse case is `while (false)`, whose body is unreachable.

Long-running programs such as servers often use an endless loop on purpose. Even then, production code usually has a shutdown path and waits for work instead of spinning at full speed.

### 4.10 Bounded retries

A retry loop should have a limit. Without one, a service that never recovers keeps the program waiting forever.

```java
int tries = 0;
boolean connected = false;
while (!connected && tries < 5) {
    tries++;
    connected = tries == 3;
}
```

The Verified program simulates success on the third try and prints `try=3 connected=true`. The `tries < 5` part is the safety bound. After a real retry loop, check `connected` to learn whether the loop ended by success or by running out of attempts.

### 4.11 Definite assignment after a loop

The compiler assumes an ordinary `while` body may run zero times. An assignment made only inside that body does not count as a definite assignment after the loop (JLS §16.2.10):

```java
int result;
int n = args.length;
while (n > 0) {
    result = n;
    n--;
}
System.out.println(result); // might not have been initialized
```

Give `result` a starting value, or use a `do-while` if the body really must run once. A `do-while` body always runs, so an unconditional assignment there does definitely assign the local (JLS §16.2.11).

## 5. Mechanism and Execution Flow

For `int remaining = 2; while (remaining > 0) { print(remaining); remaining--; }`:

1. Evaluate `remaining > 0`. It is `true`.
2. Run the body: print `2`, then set `remaining` to `1`.
3. Evaluate `remaining > 0` again. It is `true`.
4. Run the body: print `1`, then set `remaining` to `0`.
5. Evaluate `remaining > 0` again. It is `false`. The `while` statement completes normally.

The condition was evaluated three times for two iterations. In general, a `while` loop that ends through its condition evaluates that condition one more time than it runs the body.

```mermaid
flowchart TD
  wStart["while starts"] --> wTest{"Condition true?"}
  wTest -->|yes| wBody["Run body"]
  wBody --> wTest
  wTest -->|no| wEnd["Continue after loop"]
  dStart["do-while starts"] --> dBody["Run body"]
  dBody --> dTest{"Condition true?"}
  dTest -->|yes| dBody
  dTest -->|no| dEnd["Continue after loop"]
```

The path that begins at “while starts” tests first, so the body can be skipped. The path that begins at “do-while starts” runs the body first, so it runs at least once. Both repeat while the condition is `true`.

If evaluating the condition throws, or a `Boolean` condition is `null`, the loop completes abruptly with that exception. If the body ends with `break`, the loop completes normally without another test.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Loop** | A statement that repeats a body |
| **Loop body** | The statement or block that is repeated |
| **Iteration** | One execution of the loop body |
| **Loop condition** | The `boolean` or `Boolean` expression that decides whether to repeat |
| **Progress step** | A change that moves the loop toward its end |
| **Accumulator** | A variable outside the loop that collects a result across iterations |
| **Off-by-one** | A boundary error that adds or drops one iteration |
| **Infinite loop** | A loop that never ends |
| **Pre-test loop** | A loop that tests before the body, such as `while` |
| **Post-test loop** | A loop that tests after the body, such as `do-while` |

## 7. Syntax and Language Rules

```java
while (condition) {
    // body
}

do {
    // body
} while (condition);
```

- The condition must be `boolean` or `Boolean`. A `Boolean` is unboxed.
- The body is one statement. Use a block for more than one statement, and prefer a block even for one.
- A `do` statement ends with a semicolon after the condition.
- A semicolon directly after `while (condition)` makes the body an empty statement.
- Locals declared in the body block are not in scope after the loop or in a `do-while` condition.
- `while (false)` makes its body unreachable. `do { ... } while (false);` is legal because the body runs once.
- Code after `while (true)` is unreachable unless a reachable `break` can exit the loop.

## 8. Step-by-Step Examples

### 8.1 Verified program: countdown, digits, totals, and retries

File: [`examples/03-control-flow/06-while-do-while/WhileDoWhile.java`](../examples/03-control-flow/06-while-do-while/WhileDoWhile.java)

```bash
javac WhileDoWhile.java
java WhileDoWhile
java WhileDoWhile 0
java WhileDoWhile 12
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
n=3
countdown=3
countdown=2
countdown=1
afterCountdown=0
attempt=1
attempt=2
digits=1
total=6
iAfter=4
exclusiveTotal=3
oCount=2
try=1 connected=false
try=2 connected=false
try=3 connected=true
ticks=2
```

**Verified, argument `0`:**

```text
n=0
afterCountdown=0
attempt=1
digits=1
total=0
iAfter=1
exclusiveTotal=0
oCount=2
try=1 connected=false
try=2 connected=false
try=3 connected=true
ticks=2
```

**Verified, argument `12`:**

```text
n=12
countdown=12
countdown=11
countdown=10
countdown=9
countdown=8
countdown=7
countdown=6
countdown=5
countdown=4
countdown=3
countdown=2
countdown=1
afterCountdown=0
attempt=1
attempt=2
digits=2
total=78
iAfter=13
exclusiveTotal=66
oCount=2
try=1 connected=false
try=2 connected=false
try=3 connected=true
ticks=2
```

Reading the important results:

- `n=0` skips the countdown entirely, yet the `do-while` still prints `attempt=1`.
- `digits=1` for `0` shows why digit counting fits `do-while`.
- `iAfter` is one past `n` whenever the loop ran, because that is the value that failed the test.
- `exclusiveTotal` is smaller than `total` by exactly `n` when `n > 0`.
- `oCount=2` counts the two `o` characters in `"loop"` using indexes `0` through `3`.
- The retry loop stops at success on try 3, before its limit of 5.
- `ticks=2` shows that `break` ends a `while (true)` loop.

### 8.2 Verified compile failure: `int` condition

File: [`examples/03-control-flow/06-while-do-while/BrokenIntWhileCondition.java`](../examples/03-control-flow/06-while-do-while/BrokenIntWhileCondition.java)

```text
BrokenIntWhileCondition.java:11: error: incompatible types: int cannot be converted to boolean
        while (n) {
               ^
1 error
```

Write an explicit comparison such as `while (n > 0)`.

### 8.3 Verified compile failure: `do-while` scope

File: [`examples/03-control-flow/06-while-do-while/BrokenDoWhileScope.java`](../examples/03-control-flow/06-while-do-while/BrokenDoWhileScope.java)

```text
BrokenDoWhileScope.java:13: error: cannot find symbol
        } while (count < 3);
                 ^
  symbol:   variable count
  location: class BrokenDoWhileScope
1 error
```

Declare `count` before `do`.

### 8.4 Verified compile failure: missing semicolon

File: [`examples/03-control-flow/06-while-do-while/BrokenDoWhileSemicolon.java`](../examples/03-control-flow/06-while-do-while/BrokenDoWhileSemicolon.java)

```text
BrokenDoWhileSemicolon.java:12: error: ';' expected
        } while (count < 3) // missing ;
                           ^
1 error
```

### 8.5 Verified compile failure: code after an endless loop

File: [`examples/03-control-flow/06-while-do-while/BrokenAfterInfiniteLoop.java`](../examples/03-control-flow/06-while-do-while/BrokenAfterInfiniteLoop.java)

```text
BrokenAfterInfiniteLoop.java:15: error: unreachable statement
        System.out.println(count);
        ^
1 error
```

### 8.6 Verified compile failure: unassigned after `while`

File: [`examples/03-control-flow/06-while-do-while/BrokenUnassignedAfterWhile.java`](../examples/03-control-flow/06-while-do-while/BrokenUnassignedAfterWhile.java)

```text
BrokenUnassignedAfterWhile.java:17: error: variable result might not have been initialized
        System.out.println(result);
                           ^
1 error
```

### 8.7 Sentinel-controlled input (Illustrative)

A **sentinel** is a special value that marks the end of input.

```java
String line = scanner.nextLine();
while (!line.equals("quit")) {
    System.out.println("you typed " + line);
    line = scanner.nextLine();
}
```

The first read before the loop is called a **priming read**. The second read inside the body is the progress step. Forgetting that second read repeats the same line forever. This sketch assumes `scanner` is a `Scanner` and that input keeps arriving.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| The loop stops the instant its condition becomes `false` | The condition is checked only between iterations |
| `do-while` checks whether to run the first time | The first iteration always runs |
| `while (n)` works if `n` is nonzero | Java requires a `boolean` or `Boolean` condition |
| A variable declared in the `do` block can be used in its condition | Declare it before `do` |
| `<=` and `<` are interchangeable | They differ by one iteration |
| `!=` is a safe way to stop a counter | A step larger than one can skip the target |
| An accumulator can be declared inside the body | It would reset on every iteration |
| `while (true)` is always a bug | It is acceptable when a clear exit sits inside the body |

## 10. Edge Cases and Limitations

- A `null` `Boolean` condition throws `NullPointerException` when the condition is evaluated.
- A `final` constant variable holding `true` or `false` is a constant expression, so `while (DEBUG)` follows the same reachability rules as `while (true)` or `while (false)`.
- A non-constant condition that happens to be always `true`, such as `while (i < 10)` with no update, compiles. The compiler does not detect that kind of infinite loop.
- An `int` counter that keeps growing past `Integer.MAX_VALUE` wraps to a negative value. A loop that relies on the counter reaching a limit can then behave unexpectedly.
- Side effects inside a condition, such as `while (i++ < 3)`, run on every test, including the final failing test. Keep updates in the body while learning.
- A loop body without braces contains only the next statement, whatever the indentation suggests.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Zero or more repetitions | `while` | The test comes first |
| At least one repetition | `do-while` | The body comes first |
| Exit decided in the middle | `while (true)` with `break` | Avoids duplicating work before the loop |
| Retrying an unreliable operation | `while` with an attempt limit | Bounds the waiting |
| A known number of repetitions | `for` (Chapter 07) | Keeps start, test, and update in one header |

`do-while` is less common in everyday Java. Many readers expect the test at the top, so use `do-while` when the at-least-once behavior is the point of the code. `while (true)` with `break` is readable when the exit is near the top of the body and hard to follow when exits are scattered.

## 12. Language Comparisons

| Topic | Java | Python | Go |
|-------|------|--------|----|
| Pre-test loop | `while` | `while` | `for condition` |
| Post-test loop | `do-while` | none; use `while True` and `break` | none |
| Condition type | `boolean` or `Boolean` | truthiness | `bool` |

Python has no `do-while`. Go uses `for` for every loop. See [Java vs Python](../appendix/java-vs-python.md) and [Java vs Go](../appendix/java-vs-go.md).

## 13. Real-World Use Cases

- Reading lines from a file or console until the input ends
- Retrying a network call a limited number of times
- Processing digits of a number
- Waiting for a game or simulation to reach an end state
- Showing a menu at least once and repeating until the user exits

## 14. Revision and Mastery

Track B recap:

- `while` is pre-test and may run zero times. `do-while` is post-test and runs at least once.
- A finite loop needs a starting state, a condition, and a progress step.
- Trace the first and last iterations to catch off-by-one errors.
- Only constant conditions affect compile-time reachability.
- An assignment inside an ordinary `while` body is not definite after the loop.

Mastery checks:

1. How many times is the condition of a `while` loop evaluated if the body runs four times and the loop ends through its condition?
2. Why does `while (i != 9) { i += 2; }` fail to stop when `i` starts at `0`?
3. Why can a `do-while` condition read a local that was assigned only inside the body?

## 15. Exercises

### Beginner

1. Write a `while` loop that prints the numbers 1 through 5.
2. Run `WhileDoWhile` with `0`. Why is there no `countdown=` line but an `attempt=1` line?
3. Fix `while (count) { count--; }` where `count` is an `int`.
4. What does `i` hold after `int i = 0; while (i < 4) { i++; }`?

### Intermediate

5. Write a loop that computes the product of the numbers 1 through 5.
6. Find the bug: `int i = 0; while (i <= text.length()) { System.out.println(text.charAt(i)); i++; }`
7. Rewrite the digit counter as a `while` loop that still reports one digit for `0`.
8. Explain why `while (i < 5); { i++; }` never finishes when `i` starts at `0`.

### Advanced

9. Write a retry loop that tries at most 4 times and afterward reports whether it succeeded.
10. Why does `final boolean ON = true; while (ON) { } System.out.println("done");` fail to compile, while the same code without `final` compiles?
11. Convert a priming-read input loop into a `while (true)` loop and explain the trade-off.

## 16. Interview Questions

1. **What is the difference between `while` and `do-while`?** `while` tests before the body and may run zero times. `do-while` tests after the body and runs at least once.
2. **What causes an infinite loop?** A condition that never becomes `false` and no exit inside the body, often from a missing or wrong progress step.
3. **What is an off-by-one error?** A boundary mistake that makes a loop run one iteration too many or too few.
4. **Can code follow `while (true) { }`?** Only if a reachable `break` can exit the loop. Otherwise the following code is unreachable.
5. **Why is a variable assigned only inside `while (x)` not definitely assigned afterward?** The compiler assumes the body might not run.

## 17. Solutions and Discussion

1. `int i = 1; while (i <= 5) { System.out.println(i); i++; }` The inclusive bound includes 5.
2. The countdown's `while` test `remaining > 0` is `false` at the start. The `do-while` runs its body before testing.
3. `while (count > 0) { count--; }` The condition must be boolean.
4. `4`. The loop stops at the first value for which `i < 4` is `false`.
5. `int product = 1; int i = 1; while (i <= 5) { product *= i; i++; }` Start at `1`, because starting at `0` would keep the product at `0`.
6. `<=` allows `i == text.length()`, which is past the last index. Use `<`.
7. Starting from `int value = Math.abs(n);`: `int digits = 1; value = value / 10; while (value > 0) { digits++; value = value / 10; }` This works, but it duplicates the step. `do-while` states the at-least-once intent directly.
8. The semicolon is the loop body, an empty statement. `i++` is in a separate block after the loop, so `i` never changes.
9. `int tries = 0; boolean ok = false; while (!ok && tries < 4) { tries++; ok = attempt(); } System.out.println(ok ? "success" : "gave up");` Here `attempt()` stands for the operation. Checking `ok` afterward separates success from exhaustion.
10. `final boolean ON = true` is a constant variable, so `ON` is a constant `true` and the next statement is unreachable. Without `final`, the compiler treats the condition as possibly `false`.
11. `while (true) { String line = scanner.nextLine(); if (line.equals("quit")) { break; } System.out.println(line); }` The read appears once. The cost is that the exit is inside the body instead of in the header.

## 18. Chapter Summary

- A loop repeats a body. Each repetition is an iteration.
- `while` tests first and may run zero times. `do-while` runs first and tests afterward.
- Finite loops need a starting state, a condition, and a progress step.
- Off-by-one errors come from the wrong bound. Trace the first and last iterations.
- Accidental infinite loops usually lack a working progress step.
- `while (true)` with a clear `break` is a valid shape when the exit is in the middle.
- Variables used in a `do-while` condition or after a loop belong outside the body.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Classic `for` loops | [07-for-loops.md](07-for-loops.md) |
| Enhanced `for` | Chapter 08 |
| `break`, `continue`, and labels | Chapter 09 |
| Exceptions from failed input | Module 14 |

Next: [07-for-loops.md](07-for-loops.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.12 The `while` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.12)
- [JLS §14.13 The `do` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.13)
- [JLS §14.22 Unreachable Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.22)
- [JLS §16.2.10 `while` Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html#jls-16.2.10)
- [JLS §16.2.11 `do` Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html#jls-16.2.11)
- [Module 03 Chapter 01 — Boolean Conditions](01-boolean-conditions.md)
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

- Performance → loop bytecode and JIT optimization belong to the JVM modules.
- Security → bounded retries are mentioned as a reliability habit; resource limits are a later topic.
- `for` and `continue` → Chapters 07 and 09.
