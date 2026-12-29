# Recursion

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 05 — Recursion  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/05-recursion/Recursion.java` compiled and ran. `BrokenMissingRecursiveReturn.java` produced the recorded `javac` error. `MissingProgress.java` compiled and then threw the recorded `StackOverflowError`; the chapter shows the start of that stack trace. `DeepTailCall.java` compiled and printed the recorded overflow line. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain **recursion**: a method that calls itself to solve a smaller version of the same problem.
- Write a **base case** that stops the calls and a **recursive case** that moves toward it.
- Trace a short recursive call and say what each call returns.
- Recognize **direct** and **indirect** recursion.
- Explain why unfinished calls use stack space, and why a missing or unreachable base case throws `StackOverflowError`.
- Choose a loop when the problem is a simple repetition or the depth can grow large.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — calling a method
- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — parameters, `return`, early return
- [../03-control-flow/07-for-loops.md](../03-control-flow/07-for-loops.md) — repeating with a loop
- [../03-control-flow/08-enhanced-for.md](../03-control-flow/08-enhanced-for.md) — arrays and indexes

Refreshers used here:

- A call runs a method and then continues in the caller.
- `return` ends the current call and, for a non-`void` method, hands a value back.
- A parameter belongs to one call. A later call of the same method has its own parameter.
- A `for` loop repeats a body without calling the enclosing method again.

## 3. Why This Concept Exists

Some problems are defined in terms of a smaller copy of themselves. The factorial of `5` is `5` times the factorial of `4`. The sum of an array is the first element plus the sum of the rest.

A loop can solve many of those problems. Recursion is useful when the smaller problem has the same shape as the original one, and the stopping point is easy to name.

```java
static long factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * factorial(n - 1);
}
```

The method does not need a separate counter variable for the shrinking input. Each call receives the next smaller `n`.

Recursion is a tool, not a goal. A counted loop is often clearer for a simple total, and it does not build a long chain of unfinished calls.

## 4. Conceptual Explanation

### 4.1 A method may call itself

**Recursion** means a method calls itself, directly or through another method. Each call is a new invocation with its own arguments.

```java
factorial(5)
```

That call does not finish until `factorial(4)` returns. `factorial(4)` waits for `factorial(3)`, and so on. The calls form a chain.

### 4.2 Every recursive method needs a base case

The **base case** is the input that returns without another recursive call.

```java
if (n <= 1) {
    return 1;
}
```

For factorial, `0` and `1` are base cases. Without a reachable base case, the chain never ends.

The **recursive case** handles every other input. It must call the method with a value closer to the base case.

```java
return n * factorial(n - 1);
```

`n - 1` is progress. Calling `factorial(n)` again would not be progress.

### 4.3 Trace a short call

`factorial(5)` unfolds like this:

| Call | What it waits for | Value returned |
|------|-------------------|----------------|
| `factorial(5)` | `5 * factorial(4)` | `120` |
| `factorial(4)` | `4 * factorial(3)` | `24` |
| `factorial(3)` | `3 * factorial(2)` | `6` |
| `factorial(2)` | `2 * factorial(1)` | `2` |
| `factorial(1)` | base case | `1` |

The base case returns first. Then each waiting call multiplies and returns. The Verified program prints `fact5=120` and `fact0=1`.

The same result comes from a loop. The Verified program prints `loop5=120`.

### 4.4 Each call has its own parameters

When `factorial(5)` calls `factorial(4)`, the new call has its own `n`, equal to `4`. The waiting call still has `n` equal to `5`. After `factorial(4)` returns `24`, the waiting call computes `5 * 24`.

This is why a recursive method can look as if it has many copies of the same variable. Each unfinished call keeps the values it needs until it returns.

Chapter 07 explains the call stack in more detail. The rule needed here is simpler: a call that is waiting for another call has not finished, so its parameters are still alive.

### 4.5 Summing toward zero

```java
static int sumTo(int n) {
    if (n <= 0) {
        return 0;
    }
    return n + sumTo(n - 1);
}
```

`sumTo(5)` returns `5 + 4 + 3 + 2 + 1 + 0`. The Verified program prints `sumTo5=15`.

The base case `n <= 0` also covers a negative input by returning `0`. A method should document which inputs it accepts. This example treats `0` and negative values as an empty sum.

### 4.6 Recursion over an array

An index can mark progress through an array:

```java
static int sum(int[] values, int index) {
    if (index == values.length) {
        return 0;
    }
    return values[index] + sum(values, index + 1);
}
```

The base case is the end of the array. Each recursive call moves the index forward by one. The Verified program prints `sumArr=15` for `{4, 5, 6}`.

A loop is usually the better fit for this walk. The recursive form is here to show that the shrinking part can be "the rest of the array", not only a smaller number.

### 4.7 A `void` recursive method

A recursive method can be `void`. It still needs a base case that returns.

```java
static void countdown(int n) {
    if (n <= 0) {
        System.out.println("go");
        return;
    }
    System.out.println(n);
    countdown(n - 1);
}
```

The Verified program prints `3`, `2`, `1`, and `go`. The print happens before the recursive call, so the numbers appear from large to small. A print after the recursive call would appear in the opposite order, because the waiting calls resume only after the deeper call returns.

### 4.8 Indirect recursion

**Direct recursion** is a method calling itself. **Indirect recursion** is a cycle: method A calls method B, and method B calls method A.

```java
static int even(int n) {
    if (n == 0) {
        return 1;
    }
    return odd(n - 1);
}

static int odd(int n) {
    if (n == 0) {
        return 0;
    }
    return even(n - 1);
}
```

The Verified program prints `even4=1` and `odd4=0`. Both methods move `n` toward `0`. A cycle with no progress overflows in the same way as a single method that never reaches its base case.

### 4.9 Stack growth and `StackOverflowError`

JLS §15.12.4.5: each invocation creates an activation frame for that call. If there is not enough memory for a new frame, the invocation throws `StackOverflowError`.

A recursive chain keeps one frame for every call that has not yet returned. A long chain can exhaust the stack.

Two common causes:

- The recursive call does not move toward the base case.
- The base case exists, but the depth is still too large for the stack.

`MissingProgress` has a base case for `n == 0`, but `sumTo(3)` calls `sumTo(3)` again. The Verified run throws `StackOverflowError`.

The exact depth that overflows depends on the stack available to that run. This chapter records that the overflow happened. It does not treat one depth number as a language limit.

### 4.10 Java does not promise tail-call elimination

A call is in **tail position** when it is the last action of the method, and the caller returns that call's result directly.

```java
static int count(int n) {
    if (n == 0) {
        return 0;
    }
    return count(n - 1);
}
```

Some languages replace a tail call with a jump, so the chain does not grow. Java does not guarantee that replacement. On the Verified run, `count(100000)` threw `StackOverflowError`, and the program printed `tailOverflow=StackOverflowError`.

Write a loop when the repetition may be deep. Do not rely on the runtime to turn recursion into a loop. Module 26 covers JVM stacks in more depth. The practical rule for this chapter is already enough: unbounded or very deep recursion is unsafe.

### 4.11 When a loop is better

Prefer a loop when:

- The work is a simple count, total, or search.
- The input length can be large.
- A reader would need to trace many calls to see the result.

Prefer recursion when:

- The data is naturally nested, such as a tree. Trees arrive in later modules.
- The recursive definition is the clearest statement of the problem, and the depth stays small.

Factorial of a modest `n` can be written either way. The loop uses constant extra space. The recursive form uses one unfinished call per step. For ordinary teaching inputs both are fine. For a large count, use the loop.

Naive recursive Fibonacci is a further warning: `fib(n - 1) + fib(n - 2)` recomputes the same values many times. A loop computes each value once. This chapter does not use Fibonacci as a model to copy.

### 4.12 The recursive path must return a value

A non-`void` method must return on every path. Calling the method again does not replace `return`.

```java
static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    factorial(n - 1); // missing return
}
```

The recorded compile reports `missing return statement`. The recursive call's result has to be returned, usually as `return n * factorial(n - 1);`.

## 5. Mechanism and Execution Flow

For `factorial(3)`:

1. The call creates a frame with `n` equal to `3`.
2. `3` is not a base case, so the method calls `factorial(2)`. The first call waits.
3. `factorial(2)` calls `factorial(1)`.
4. `factorial(1)` hits the base case and returns `1`. Its frame ends.
5. `factorial(2)` resumes, returns `2 * 1`, and its frame ends.
6. `factorial(3)` resumes, returns `3 * 2`, and its frame ends.
7. The original caller receives `6`.

```mermaid
flowchart TD
  start["Call factorial(3)"] --> check3{"n <= 1?"}
  check3 -->|no| call2["Call factorial(2) and wait"]
  call2 --> check2{"n <= 1?"}
  check2 -->|no| call1["Call factorial(1) and wait"]
  call1 --> check1{"n <= 1?"}
  check1 -->|yes| base["Return 1"]
  base --> resume2["factorial(2) returns 2"]
  resume2 --> resume3["factorial(3) returns 6"]
```

Follow the arrows from the top. Each downward call waits. The base case is the first return. The waiting calls then finish from the deepest call back to the original caller. If the `n <= 1` test never succeeds, the downward calls continue until the stack cannot accept another frame.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Recursion** | A method calling itself, directly or indirectly |
| **Base case** | The input that returns without another recursive call |
| **Recursive case** | The input that calls the method again with a smaller problem |
| **Direct recursion** | A method that calls itself |
| **Indirect recursion** | Two or more methods that call each other in a cycle |
| **Activation frame** | The storage created for one invocation, including its parameters |
| **Tail call** | A call that is the last action of a method, with its result returned directly |
| **`StackOverflowError`** | The error thrown when a new call frame cannot be created |

## 7. Syntax and Language Rules

- A method may call itself. Java has no special recursive syntax.
- The base case must be reachable for every accepted input.
- The recursive call must move toward the base case.
- Each call has its own parameters and local variables.
- A non-`void` recursive method must return the result of the recursive case.
- If a new frame cannot be created, the call throws `StackOverflowError` (JLS §15.12.4.5).
- Java does not guarantee that a tail call reuses the current frame.

## 8. Step-by-Step Examples

### 8.1 Verified program

File: [`examples/04-methods/05-recursion/Recursion.java`](../examples/04-methods/05-recursion/Recursion.java)

```bash
javac Recursion.java
java Recursion
```

**Verified output:**

```text
fact5=120
fact0=1
loop5=120
sumTo5=15
sumArr=15
3
2
1
go
even4=1
odd4=0
```

Reading the important results:

- `fact5` and `fact0` show the recursive factorial on a normal input and a base case.
- `loop5` shows the loop form of the same factorial.
- `sumTo5` and `sumArr` show recursion over a count and over an array.
- `3`, `2`, `1`, and `go` show a `void` countdown.
- `even4` and `odd4` show indirect recursion.

### 8.2 Verified compile failure: recursive result not returned

File: [`examples/04-methods/05-recursion/BrokenMissingRecursiveReturn.java`](../examples/04-methods/05-recursion/BrokenMissingRecursiveReturn.java)

```text
BrokenMissingRecursiveReturn.java:14: error: missing return statement
    }
    ^
1 error
```

### 8.3 Verified runtime failure: no progress toward the base case

File: [`examples/04-methods/05-recursion/MissingProgress.java`](../examples/04-methods/05-recursion/MissingProgress.java)

The run printed `StackOverflowError` and then repeated the same frame. The first lines were:

```text
Exception in thread "main" java.lang.StackOverflowError
	at MissingProgress.sumTo(MissingProgress.java:14)
	at MissingProgress.sumTo(MissingProgress.java:14)
	at MissingProgress.sumTo(MissingProgress.java:14)
	at MissingProgress.sumTo(MissingProgress.java:14)
	at MissingProgress.sumTo(MissingProgress.java:14)
```

The remaining lines repeat `MissingProgress.sumTo`. Line 14 is the call `sumTo(n)`, which passes the same `n` again.

### 8.4 Verified runtime failure: a deep tail call

File: [`examples/04-methods/05-recursion/DeepTailCall.java`](../examples/04-methods/05-recursion/DeepTailCall.java)

```bash
javac DeepTailCall.java
java DeepTailCall
```

**Verified output:**

```text
tailOverflow=StackOverflowError
```

The program catches the error only so the teaching output stays one line. The call `count(100000)` still overflowed on this run.

### 8.5 Printing on the way back (Illustrative)

```java
static void countdownUp(int n) {
    if (n <= 0) {
        return;
    }
    countdownUp(n - 1);
    System.out.println(n);
}
```

`countdownUp(3)` prints `1`, then `2`, then `3`. The print runs after the deeper call returns.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| No base case | The calls continue until `StackOverflowError` |
| A base case that the recursive call never approaches | The same overflow, as in `sumTo(n)` calling `sumTo(n)` |
| Calling the method again without `return` | A non-`void` method fails to compile |
| Expecting a tail call to run in constant stack space | Java does not guarantee that |
| Using recursion for a huge linear count | A loop is safer and usually clearer |
| Assuming each call shares one `n` | Each call has its own parameter |

## 10. Edge Cases and Limitations

- `factorial` as written treats every `n <= 1` as the base case, so a negative input returns `1` immediately. That result is not a factorial. Document that callers pass `n >= 0`, or reject a negative input before the base-case test. A base case written only as `n == 0` would be different: a negative input would keep decreasing and overflow.
- `long` factorial overflows for moderately large `n`, whether the method uses recursion or a loop. Stack depth and numeric range are separate limits.
- Mutual recursion can be correct, but it is harder to trace than one method. Prefer one method unless two roles are genuinely clearer.
- Catching `StackOverflowError` is shown only in the teaching program. The useful fix is a base case, progress, or a loop.
- Chapter 07 covers frames and the call stack in more detail.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Recursion | Matches a self-similar definition | Stack growth; harder tracing |
| Loop | Constant extra space; familiar control flow | Nested problems can become more awkward |
| Tail-shaped recursion | Looks tidy | Still grows the stack in Java |
| One recursive method | Easier to follow | Indirect recursion may fit two alternating roles |

Use recursion when it makes the solution easier to read and the depth stays bounded and small. Use a loop for ordinary repetition.

## 12. Language Comparisons

| Language | Recursion notes |
|----------|-----------------|
| Java | Recursion is allowed. Tail calls are not guaranteed to be optimized. Deep recursion can throw `StackOverflowError`. |
| Python | Recursion is allowed. CPython has a recursion limit and raises `RecursionError`. |
| Scheme and some functional languages | Tail calls are often required to run in constant space. |

A reader coming from a language with guaranteed tail calls should not assume the same of Java.

## 13. Real-World Use Cases

- Walking a nested structure, once trees or nested data appear
- A divide-and-conquer step that solves two smaller inputs
- A parser or expression evaluator, later in a course
- Teaching the call chain before the dedicated stack-frame chapter

For a list, a string scan, or a numeric total, a loop is the usual production choice.

## 14. Revision and Mastery

Track B recap:

- Recursion needs a base case and progress toward it.
- Each unfinished call keeps its own parameters.
- A long or endless chain can throw `StackOverflowError`.
- Java does not guarantee tail-call elimination.
- A loop is the better default for simple repetition.

Mastery checks:

1. What does `factorial(3)` return, and which call returns first?
2. Why does `sumTo(3)` overflow if the recursive call is `sumTo(n)`?
3. Why can `count(100000)` overflow even though the recursive call is the last action?

## 15. Exercises

### Beginner

1. What are the base case and the recursive case of `factorial` in this chapter?
2. What does `sumTo(3)` return?
3. Write a base case for `countdown` that returns when `n` is `0` or less.
4. Why must the recursive call change `n`?

### Intermediate

5. Trace `factorial(4)` and give the returned value.
6. Write a loop that computes the same value as `sumTo(5)`.
7. Fix `static int factorial(int n) { if (n <= 1) return 1; factorial(n - 1); }`.
8. In `countdown`, why do the numbers print before `go`?

### Advanced

9. What happens if `even` and `odd` call each other without decreasing `n`?
10. Why is a loop safer than recursion for summing one million numbers?
11. Write `power(int base, int exp)` recursively for `exp >= 0`, with `power(base, 0)` equal to `1`.

## 16. Interview Questions

1. **What is recursion?** A method that calls itself to solve a smaller instance of the same problem.
2. **What must every recursive method have?** A reachable base case, and recursive calls that move toward it.
3. **What happens if recursion never stops?** Each call needs a frame. When a new frame cannot be created, the call throws `StackOverflowError`.
4. **Does Java optimize tail recursion?** No guarantee. A deep tail call can still overflow.
5. **When is a loop better?** When the work is simple repetition or the depth can grow large.

## 17. Solutions and Discussion

1. The base case is `n <= 1`, which returns `1`. The recursive case returns `n * factorial(n - 1)`.
2. `6`. The calls add `3 + 2 + 1 + 0`.
3. `if (n <= 0) { return; }` A `void` method uses a bare `return` to stop.
4. If `n` stays the same, the base case is never reached.
5. `24`. The calls return `1`, then `2`, then `6`, then `24`.
6. `int total = 0; for (int i = 1; i <= 5; i++) { total += i; }` The loop adds the same numbers without recursive calls.
7. Return the recursive result: `return n * factorial(n - 1);`.
8. The print runs before the recursive call, so larger values print while deeper calls are still waiting.
9. The cycle never reaches `0`, so the calls continue until `StackOverflowError`.
10. A loop keeps one index and one total. Recursion would need about one million unfinished calls.
11. `static int power(int base, int exp) { if (exp == 0) return 1; return base * power(base, exp - 1); }` Each call reduces `exp` by one. This version assumes the result fits in `int`.

## 18. Chapter Summary

- Recursion solves a problem by calling the same method on a smaller input.
- The base case stops the chain. The recursive case must make progress.
- Each waiting call keeps its own parameters until it returns.
- A missing base case or missing progress can throw `StackOverflowError`.
- Java does not guarantee tail-call elimination.
- Use a loop when the task is simple repetition or the depth can be large.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Pass-by-value | [Chapter 06](06-pass-by-value.md) |
| Call stack and frames | Chapter 07 |
| JVM stacks | Module 26 |
| Trees | Later modules |

Next: [06-pass-by-value.md](06-pass-by-value.md)

## 20. References and Further Reading

- [JLS Java SE 21, §15.12.4.5 Create Frame, Synchronize, Transfer Control](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.5)
- [JLS §8.4 Method Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4)
- [JLS §14.17 The `return` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)
- [Module 04 Chapter 02 — Parameters and Return Values](02-parameters-and-return-values.md)
- [Module 04 index](README.md)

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

- Performance → a full cost model of recursion versus loops belongs with later performance chapters; this chapter states the stack-growth trade-off.
- Security → untrusted recursive depth is an input-validation concern covered with contracts in Chapter 09.
