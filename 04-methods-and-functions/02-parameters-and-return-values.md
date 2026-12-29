# Parameters and Return Values

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 02 — Parameters and Return Values  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/02-parameters-return-values/ParametersAndReturns.java` compiled and ran with no arguments and with argument `15`. `BrokenMissingReturn.java`, `BrokenWrongReturnType.java`, `BrokenVoidReturnValue.java`, `BrokenArgumentCount.java`, `BrokenArgumentType.java`, and `BrokenFinalParameter.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Distinguish **parameters** from **arguments**.
- Explain how arguments are matched to parameters and in what order they are evaluated.
- Predict which argument and return types the compiler accepts.
- Write a `return` statement that hands a value back to the caller.
- Make sure no path through a non-`void` method reaches the end of its body.
- Use an **early return** to handle special cases.
- Use a returned value in assignments, conditions, and other calls.
- Decide how to report more than one result.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — declaring and calling methods
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — widening and narrowing
- [../03-control-flow/03-nested-and-else-if.md](../03-control-flow/03-nested-and-else-if.md) — guard clauses
- [../03-control-flow/08-enhanced-for.md](../03-control-flow/08-enhanced-for.md) — arrays

Refreshers used here:

- A method declaration has a return type or `void`, a name, a parameter list, and a body.
- A call runs the body, and the caller continues afterward.
- Widening, such as `int` to `double`, happens automatically. Narrowing, such as `double` to `int`, needs a cast.
- A guard clause handles a special case at the start of a block of code.
- `new int[] {1, 2}` creates an array holding `1` and `2`.

## 3. Why This Concept Exists

A method that always works on the same data and only prints its result is hard to reuse. Parameters and return values turn a method into a general tool:

- **Parameters** let the caller choose the input for each call.
- **Return values** let the caller decide what to do with the output.

`Math.max(3, 9)` is useful because the caller supplies the numbers and receives the answer. The same method serves every caller.

## 4. Conceptual Explanation

### 4.1 Parameters and arguments

A **parameter** is a variable declared in a method header. An **argument** is an expression written in a call.

```java
static int subtract(int left, int right) { // parameters
    return left - right;
}

int result = subtract(10, 3); // arguments
```

When the call runs, Java creates new parameter variables and initializes them with the argument values (JLS §8.4.1). The JLS calls parameters **formal parameters** and arguments **actual arguments**.

| | Parameter | Argument |
|---|-----------|----------|
| Where | Method declaration | Method call |
| Form | A type and a name | Any expression of a compatible type |
| Lifetime | One call | Evaluated once per call |

### 4.2 Arguments match by position

The first argument fills the first parameter, the second fills the second, and so on. Names in the caller do not matter.

The Verified program shows `subtract(10, 3)` giving `7` and `subtract(3, 10)` giving `-7`. Swapping two arguments of the same type compiles and silently changes the result.

Java has no named arguments and no default parameter values. Every parameter needs an argument on every call. `add(1)` for a two-parameter `add` fails to compile.

### 4.3 Arguments are evaluated left to right

Argument expressions are evaluated from left to right before the method body starts (JLS §15.12.4.2).

```java
int traced = subtract(trace("left", 8), trace("right", 2));
```

The Verified program prints `eval=left` and then `eval=right`. If evaluating an argument fails, the arguments to its right are not evaluated and the method is not called.

### 4.4 Compatible argument types

Each argument must be compatible with its parameter type:

| Parameter | Argument | Result |
|-----------|----------|--------|
| `double` | `int` | works; widens |
| `long` | `int` | works; widens |
| `Integer` | `int` | works; boxes |
| `int` | `double` | compile error |
| `byte` | `5` | compile error |

`half(5)` passes an `int` to a `double` parameter, and the Verified program prints `half=2.5`. `twice(2.5)` for an `int` parameter fails with `possible lossy conversion from double to int`.

The last row surprises many readers. `byte b = 5;` is legal because assignment allows a constant `int` to narrow. Method arguments do not get that allowance (JLS §5.3), so pass `(byte) 5`.

### 4.5 Parameters are copies

A parameter holds a copy of the argument's value. Reassigning the parameter does not change the caller's variable:

```java
static void bump(int count) {
    count++;
    System.out.println("insideBump=" + count);
}
```

The Verified program prints `insideBump=2` and then `afterBump=1`. Chapter 06 explains this pass-by-value rule, including what it means for arrays and objects.

A `final` parameter cannot be reassigned in the body. That documents that the input stays as given.

A parameter is in scope throughout the method body. A local variable in the body cannot reuse a parameter's name.

### 4.6 Returning a value

JLS §14.17: a `return` statement returns control to the invoker of a method. With an expression, the value of that expression becomes the value of the call.

```java
static boolean isEven(int n) {
    return n % 2 == 0;
}
```

The caller can use the result anywhere a value of that type fits:

```java
int area = subtract(10, 3);
if (isEven(age)) { ... }
System.out.println(subtract(clamp(50, 0, 40), 5));
```

In the nested call, `clamp` runs first and its result becomes an argument of `subtract`. The Verified program prints `nested=35`.

### 4.7 The returned value must fit the return type

The returned expression must be assignable to the declared return type (JLS §14.17).

- `static long widen(int value) { return value; }` works because `int` widens to `long`.
- `static int answer() { return "42"; }` fails because a `String` is not an `int`.
- A `void` method cannot return a value.
- A non-`void` method cannot use a bare `return;`.

Unlike arguments, `return` follows assignment rules, so `static byte small() { return 5; }` is legal.

### 4.8 Every path must return

A method with a return type cannot be able to reach the end of its body normally (JLS §8.4.7).

```java
static String sign(int n) {
    if (n > 0) {
        return "positive";
    }
} // missing return statement
```

Add a final return for the remaining path:

```java
static String sign(int n) {
    if (n > 0) {
        return "positive";
    }
    return "not positive";
}
```

The compiler checks the structure of the code. Two separate `if` statements that together cover every case are still not enough:

```java
static int pick(boolean x) {
    if (x) return 1;
    if (!x) return 2;
} // missing return statement
```

Use `if`/`else` or a final `return`. A path that ends by throwing an exception also satisfies the rule, because that path cannot reach the end of the body.

### 4.9 Early return

An **early return** leaves a method before its last line. It is the usual way to write a guard clause:

```java
static String ticket(int age) {
    if (age < 0) {
        return "invalid";
    }
    if (age < 18) {
        return "child";
    }
    return "adult";
}
```

Each `return` ends the method immediately, so no `else` is needed. The Verified program prints `ticket=adult` for `30`, `ticket=child` for `15`, and `badTicket=invalid` for `-1`.

A `void` method uses a bare `return;` to stop early:

```java
static void announce(String message) {
    if (message.isEmpty()) {
        return;
    }
    System.out.println("announce=" + message);
}
```

`announce("")` prints nothing.

### 4.10 Returning from inside a loop

`return` inside a loop ends the whole method:

```java
static int indexOf(int[] values, int target) {
    for (int i = 0; i < values.length; i++) {
        if (values[i] == target) {
            return i;
        }
    }
    return -1;
}
```

The final `return -1` runs only when the loop found nothing. This is clearer than setting a flag and using `break`.

### 4.11 One return value

A method returns exactly one value. To report several results, return one value that holds them. An array works for a quick demo:

```java
int[] range = minMax(scores);
System.out.println("range=" + range[0] + ".." + range[1]);
```

The Verified program prints `range=40..90`. Array positions are easy to mix up, so real code usually returns a small class or a record with named fields. Module 15 covers records.

## 5. Mechanism and Execution Flow

For `int traced = subtract(trace("left", 8), trace("right", 2));`:

1. Evaluate `trace("left", 8)`. It prints `eval=left` and returns `8`.
2. Evaluate `trace("right", 2)`. It prints `eval=right` and returns `2`.
3. Create `left` with `8` and `right` with `2`.
4. Run the body of `subtract` and evaluate `left - right`.
5. `return` ends `subtract` and makes `6` the value of the call.
6. Store `6` in `traced`.

```mermaid
flowchart TD
  args["Evaluate arguments left to right"] --> params["Initialize parameters"]
  params --> body["Run method body"]
  body --> ret["Evaluate return expression"]
  ret --> caller["Caller receives the value"]
```

Follow the arrows from the top. All arguments are ready before the body starts. The value computed at `return` replaces the call expression in the caller.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Parameter** | A variable declared in a method header to receive input |
| **Argument** | An expression passed in a call |
| **Formal parameter** | The JLS name for a parameter |
| **Actual argument** | The JLS name for an argument |
| **Return value** | The value a call produces |
| **Early return** | A `return` before the end of the method body |
| **`final` parameter** | A parameter that cannot be reassigned |

## 7. Syntax and Language Rules

```java
static ReturnType name(Type1 a, Type2 b) {
    if (specialCase) {
        return earlyValue;
    }
    return value;
}
```

- Each parameter has its own type and a distinct name.
- A fixed-arity call passes exactly one argument per parameter.
- Arguments are evaluated left to right.
- Arguments must be compatible with the parameter types.
- A non-`void` method returns a value assignable to its return type.
- A `void` method may use only a bare `return;`.
- A non-`void` body must not be able to complete normally.
- Code directly after `return` in the same block is unreachable.

## 8. Step-by-Step Examples

### 8.1 Verified program: inputs and outputs of methods

File: [`examples/04-methods/02-parameters-return-values/ParametersAndReturns.java`](../examples/04-methods/02-parameters-return-values/ParametersAndReturns.java)

```bash
javac ParametersAndReturns.java
java ParametersAndReturns
java ParametersAndReturns 15
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
subtract=7
swapped=-7
eval=left
eval=right
traced=6
half=2.5
widen=7
ticket=adult
badTicket=invalid
announce=ready
indexOf=1
missing=-1
age=even
insideBump=2
afterBump=1
clamp=100
nested=35
range=40..90
```

**Verified, argument `15`:**

```text
subtract=7
swapped=-7
eval=left
eval=right
traced=6
half=2.5
widen=7
ticket=child
badTicket=invalid
announce=ready
indexOf=1
missing=-1
age=odd
insideBump=2
afterBump=1
clamp=100
nested=35
range=40..90
```

Reading the important results:

- `ticket=` and `age=` change with the input.
- `clamp(120, 0, 100)` returns the upper limit `100`.
- `missing=-1` comes from the return after the loop.

### 8.2 Verified compile failure: missing return

File: [`examples/04-methods/02-parameters-return-values/BrokenMissingReturn.java`](../examples/04-methods/02-parameters-return-values/BrokenMissingReturn.java)

```text
BrokenMissingReturn.java:13: error: missing return statement
    }
    ^
1 error
```

### 8.3 Verified compile failure: wrong return type

File: [`examples/04-methods/02-parameters-return-values/BrokenWrongReturnType.java`](../examples/04-methods/02-parameters-return-values/BrokenWrongReturnType.java)

```text
BrokenWrongReturnType.java:10: error: incompatible types: String cannot be converted to int
        return "42";
               ^
1 error
```

### 8.4 Verified compile failure: value returned from `void`

File: [`examples/04-methods/02-parameters-return-values/BrokenVoidReturnValue.java`](../examples/04-methods/02-parameters-return-values/BrokenVoidReturnValue.java)

```text
BrokenVoidReturnValue.java:9: error: incompatible types: unexpected return value
        return 5;
               ^
1 error
```

### 8.5 Verified compile failure: wrong number of arguments

File: [`examples/04-methods/02-parameters-return-values/BrokenArgumentCount.java`](../examples/04-methods/02-parameters-return-values/BrokenArgumentCount.java)

```text
BrokenArgumentCount.java:13: error: method add in class BrokenArgumentCount cannot be applied to given types;
        System.out.println(add(1));
                           ^
  required: int,int
  found:    int
  reason: actual and formal argument lists differ in length
1 error
```

### 8.6 Verified compile failure: incompatible argument

File: [`examples/04-methods/02-parameters-return-values/BrokenArgumentType.java`](../examples/04-methods/02-parameters-return-values/BrokenArgumentType.java)

```text
BrokenArgumentType.java:14: error: incompatible types: possible lossy conversion from double to int
        System.out.println(twice(2.5));
                                 ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```

### 8.7 Verified compile failure: reassigning a `final` parameter

File: [`examples/04-methods/02-parameters-return-values/BrokenFinalParameter.java`](../examples/04-methods/02-parameters-return-values/BrokenFinalParameter.java)

```text
BrokenFinalParameter.java:9: error: final parameter n may not be assigned
        n = n + 1;
        ^
1 error
```

### 8.8 Returning a boolean directly (Illustrative)

```java
static boolean isAdult(int age) {
    if (age >= 18) {
        return true;
    } else {
        return false;
    }
}
```

The shorter form says the same thing:

```java
static boolean isAdult(int age) {
    return age >= 18;
}
```

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Parameters and arguments are the same thing | Parameters are declared; arguments are passed |
| Arguments match parameters by name | They match by position |
| Printing a value returns it | Only `return` gives a value to the caller |
| Changing a parameter changes the caller's variable | The parameter is a copy |
| A method can return two values with `return a, b;` | A method returns one value |
| Two covering `if` statements satisfy the compiler | Use `else` or a final `return` |
| `return` inside a loop only ends the loop | `return` ends the method |

## 10. Edge Cases and Limitations

- Returning a `null` `Integer` from a method declared to return `int` throws `NullPointerException` during unboxing.
- A `finally` clause runs before a `return` inside its `try` completes. Module 14 covers this.
- `return` cannot leave a `switch` expression (JLS §14.17).
- The JVM limits a method to 255 parameter units, with `long` and `double` counting as two and an instance method's `this` counting as one (JVMS §4.3.3). Good designs stay far below that.
- `minMax` in the example assumes a non-empty array. An empty array fails at `values[0]`.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Compute a result | return the value | Callers can reuse it |
| Reject invalid input | early return | Keeps the main path flat |
| One result built in steps | single final return | One exit to inspect |
| Several related results | a small class or record | Named fields are clearer than array slots |
| Many inputs | group related inputs | Long parameter lists invite swapped arguments |

Early returns work best for short guard clauses near the top. Many returns scattered through a long method make its exits hard to follow.

## 12. Language Comparisons

| Topic | Java | Python | Go | C# |
|-------|------|--------|----|----|
| Named arguments | no | yes | no | yes |
| Default parameter values | no | yes | no | yes |
| Multiple return values | no | tuples | yes | tuples |

Java commonly uses overloading, taught next, where other languages use default values. See [Java vs Python](../appendix/java-vs-python.md).

## 13. Real-World Use Cases

- Converting units or currencies
- Checking whether input is valid
- Searching a collection and returning a position
- Formatting a value for display
- Computing a price from quantity and rate

## 14. Revision and Mastery

Track B recap:

- Parameters are declared in the header. Arguments are passed at the call.
- Arguments match by position and are evaluated left to right.
- No path in a non-`void` method may reach the end of its body.
- Early returns express guard clauses.
- A method returns one value.

Mastery checks:

1. Why does `byte b = 5;` compile while `f(5)` fails for `static void f(byte b)`?
2. Why does the compiler reject two separate `if` statements that each return?
3. What happens to the second argument if evaluating the first one throws?

## 15. Exercises

### Beginner

1. Write `static int add(int a, int b)` and print the sum of `4` and `6`.
2. In `greet("Ada")` and `static void greet(String name)`, which is the parameter and which is the argument?
3. Write `static boolean isPositive(int n)`.
4. What is wrong with `static void f() { return 1; }`?

### Intermediate

5. Fix `static int abs(int n) { if (n < 0) { return -n; } }`.
6. Write a method that returns the larger of two `int` values.
7. Write `static String grade(int score)` using early returns for invalid scores.
8. Explain the output of `int x = 5; bump(x); System.out.println(x);` using this chapter's `bump`.

### Advanced

9. What does `subtract(subtract(10, 2), subtract(5, 1))` return?
10. Why might a method with six `int` parameters be risky to call?
11. How would you return both a quotient and a remainder from one method?

## 16. Interview Questions

1. **What is the difference between a parameter and an argument?** A parameter is declared by the method. An argument is the value supplied by the caller.
2. **In what order are arguments evaluated?** Left to right.
3. **Can a Java method return multiple values?** It returns one value, which can be an object or array holding several.
4. **Why does the compiler report `missing return statement`?** Some path through a non-`void` method can reach the end without returning.
5. **Does Java support default parameter values?** No. Overloading is the usual substitute.

## 17. Solutions and Discussion

1. `static int add(int a, int b) { return a + b; }` and `System.out.println(add(4, 6));`. The call's value is printed.
2. `name` is the parameter. `"Ada"` is the argument.
3. `static boolean isPositive(int n) { return n > 0; }` The comparison is already a boolean.
4. A `void` method cannot return a value. Declare an `int` return type or remove the value.
5. Add `return n;` after the `if` so every path returns.
6. `static int max(int a, int b) { return a > b ? a : b; }`
7. `static String grade(int score) { if (score < 0 || score > 100) { return "invalid"; } return score >= 50 ? "pass" : "fail"; }` The guard handles bad input first.
8. `insideBump=6` then `5`. `bump` increments its own copy, so `x` stays `5`.
9. `4`. The inner calls produce `8` and `4`, and `8 - 4` is `4`.
10. Arguments match only by position, so swapping two of them compiles and gives a wrong result.
11. Return an `int[]` with both values for a demo, or a small class with named fields in real code.

## 18. Chapter Summary

- Parameters receive input. Arguments supply it.
- Arguments match by position and are evaluated left to right.
- `return` ends the method and hands back one value.
- Every path in a non-`void` method must end before the end of its body, usually with a `return`.
- Early returns keep special cases out of the main path.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Overloading | [Chapter 03](03-overloading.md) |
| Varargs | Chapter 04 |
| Pass-by-value | Chapter 06 |
| Records | Module 15 |

Next: [03-overloading.md](03-overloading.md)

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.1 Formal Parameters](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.1)
- [JLS §8.4.7 Method Body](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.7)
- [JLS §14.17 The `return` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)
- [JLS §15.12.4.2 Evaluate Arguments](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.2)
- [JLS §5.3 Invocation Contexts](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.3)
- [JVMS §4.3.3 Method Descriptors](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.3.3)
- [Module 04 Chapter 01 — Method Declarations](01-method-declarations.md)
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

- Performance → argument passing cost is a JVM topic.
- Security → validating parameters is covered with contracts in Chapter 09.
