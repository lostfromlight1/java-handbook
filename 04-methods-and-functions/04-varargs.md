# Varargs

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 04 — Varargs  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/04-varargs/Varargs.java` compiled with one recorded warning and ran. `BrokenNotLast.java`, `BrokenArrayAndVarargs.java`, `BrokenAmbiguousNull.java`, `BrokenVarargsMismatch.java`, and `BrokenMissingPrefix.java` produced the recorded `javac` errors. `NullVarargs.java` compiled and then threw the recorded `NullPointerException`. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a **varargs** parameter with `Type... name`.
- Call a varargs method with no extra arguments, several arguments, or an array.
- Treat the varargs parameter as an array inside the method.
- Place the varargs parameter last, and explain why a method can have only one.
- Predict when a fixed overload wins over a varargs overload.
- Recognize the `null` cases that warn, fail to compile, or throw at run time.

## 2. Prerequisites

- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — arguments and parameters
- [03-overloading.md](03-overloading.md) — compile-time overload choice
- [../03-control-flow/08-enhanced-for.md](../03-control-flow/08-enhanced-for.md) — arrays and `length`

Refreshers used here:

- An argument is matched to a parameter by position.
- An array is a fixed-length sequence. `values.length` is the number of elements, and indexes start at `0`.
- Overload resolution chooses a method at compile time from the argument types.
- `null` is a reference value. A primitive such as `int` cannot be `null`.

## 3. Why This Concept Exists

Some methods accept a list whose length the caller chooses. A printer may print one label or ten. A sum may add two numbers or twenty.

Without varargs, the caller has to build an array first:

```java
static int sum(int[] values) { ... }

sum(new int[] {4, 5, 6});
```

**Varargs**, short for variable arity, lets the caller write the values directly:

```java
sum(4, 5, 6);
sum();
```

The compiler packages those arguments into an array before the method runs. The method still works with an array, so the call stays short and the body stays ordinary.

You already use this. `String.format("%s=%d", "n", 3)` takes a format string and then any number of values. The Verified program prints `printf=n=3`.

## 4. Conceptual Explanation

### 4.1 Declaring a varargs parameter

JLS §8.4.1: a parameter becomes a variable arity parameter when an ellipsis follows its type.

```java
static int sum(int... values) {
    int total = 0;
    for (int value : values) {
        total += value;
    }
    return total;
}
```

Read `int... values` as "zero or more `int` arguments, received as `values`". The declared type of that parameter is `int[]`.

A method with a varargs parameter is a **variable arity** method. A method without one is a **fixed arity** method.

### 4.2 Three ways to call it

The Verified program calls the same `sum` method three ways:

| Call | Arguments received | Result |
|------|--------------------|--------|
| `sum()` | an empty `int[]` | `empty=0` |
| `sum(4, 5, 6)` | a new `int[]` holding `4`, `5`, and `6` | `three=15` |
| `sum(data)` | the array `data` itself | `array=6` |

The empty call is legal. The method still receives an array, and that array's length is `0`. The loop runs zero times, so the total stays `0`.

Passing an existing array is also legal. The caller does not have to unpack it.

### 4.3 Inside the method, the parameter is an array

The body uses array operations. `values.length` is the count. `values[i]` is one element. An enhanced `for` visits every element.

```java
static int count(String... names) {
    return names.length;
}
```

`count()` returns `0`. `count("Ada", "Lin")` returns `2`.

A varargs method does not receive a special list type. After the call is prepared, the body sees an ordinary array.

### 4.4 A parameter before the varargs list is required

Only the varargs portion may be omitted. Any earlier parameter still needs an argument.

```java
static String join(String separator, String... parts)
```

`join("-", "A", "B")` prints `joinTwo=A-B`. `join("-")` is legal and prints `joinNone=` because `parts` is empty. `join()` fails to compile: the separator is missing.

Put required inputs first. Use varargs for the trailing list whose length may vary.

### 4.5 The varargs parameter must be last

The compiler finds the variable list by position. Everything after the fixed parameters belongs to the varargs array. That works only when the varargs parameter is last, and only when there is one of them (JLS §8.4.1).

```java
static void show(int... values, String label) { } // error
static void show(int... left, int... right) { }    // error
```

Both declarations fail with `varargs parameter must be the last parameter`.

### 4.6 `int...` and `int[]` are the same signature

Because the varargs parameter's type is an array type, `show(int... values)` and `show(int[] values)` declare the same method. The compiler reports `cannot declare both show(int...) and show(int[])`.

Choose one form. Prefer `int...` when callers usually pass separate values. Prefer `int[]` when callers already have an array and never pass separate values.

### 4.7 A new array, or the caller's array

When the call lists separate values, or lists none, Java creates a new array for that call. Changing an element of that array does not change the caller's variables.

```java
int first = 9;
bump(first, 2);
```

The Verified program prints `afterValues=9`. `bump` wrote `99` into the new array, and `first` stayed `9`.

When the call passes an existing array, the parameter refers to that same array. The Verified program passes `data`, `bump` sets `data[0]` to `99`, and the program prints `afterBump=99`.

Chapter 06 explains the general pass-by-value rule. The varargs-specific point is which array the method receives: a fresh one, or the one the caller already had.

### 4.8 Two ways a varargs method can match

A varargs method has two call shapes (JLS §15.12.2):

- The caller passes separate values, or no values. The compiler packs them into a new array. This is variable arity invocation, and it is tried only after fixed matching fails.
- The caller passes one array, or `null`. The varargs method is then treated as an ordinary method whose parameter is that array type.

A class may declare both a fixed method and a varargs method with the same name.

```java
static String kind(int value)
static String kind(int... values)
```

The Verified program shows:

| Call | Chosen method | Output |
|------|---------------|--------|
| `kind(7)` | `kind(int)` | `fixed=fixed:7` |
| `kind()` | `kind(int...)` | `none=varargs:0` |
| `kind(7, 8)` | `kind(int...)` | `two=varargs:2` |
| `kind(data)` | `kind(int...)` | `arrayKind=varargs:3` |

`kind(7)` selects `kind(int)`. In the fixed phases, `kind(int...)` is considered as `kind(int[])`, and an `int` is not an `int[]`. The fixed method matches, so packing is never tried.

`kind()` and `kind(7, 8)` cannot match `kind(int)`. Those calls use variable arity packing.

`kind(data)` passes an `int[]`. That call matches `kind(int...)` in its array form.

When one argument matches both a fixed method and the array form of a varargs method, the most specific parameter wins. `Object[]` is more specific than `Object`, so `text(null)` selects `text(Object...)`. `String` and `String[]` are unrelated, so `words(null)` is ambiguous.

Adding a varargs overload can therefore change a `null` call that used to select a fixed method. A one-argument call such as `kind(7)` stays with the fixed method.

### 4.9 `null` and varargs

`null` needs care, because it can mean "no array" or "one null element".

With only `sum(int... values)`, the call `sum(null)` compiles. The method receives a null array. Reading `values.length` then throws `NullPointerException`. The Verified run of `NullVarargs` shows that failure.

With both `text(Object)` and `text(Object...)`, the unadorned call `text(null)` matches both methods in fixed form: `null` is an `Object` and an `Object[]`. `Object[]` is more specific, so the varargs method runs and receives a null array. The Verified program prints `textNull=objects:null`, and `javac` warns:

```text
non-varargs call of varargs method with inexact argument type for last parameter
```

The warning exists because the call is easy to misread. Casting makes the intent explicit:

- `text((Object) null)` selects `text(Object)`. The Verified program prints `textCast=object`.
- `text((Object[]) null)` selects the varargs method and passes a null array.

With both `words(String)` and `words(String...)`, `words(null)` is ambiguous. `null` can be a `String` or a `String[]`, and neither method is more specific. The call fails to compile.

`words("Ada")` prints `wordsOne=one`. `words()` prints `wordsNone=many:0`.

### 4.10 Each varargs argument must fit the element type

The same conversion rules as ordinary arguments apply to each value in the list. `sum(1.5)` fails because `1.5` is a `double`, and a `double` does not become an `int` in a call. The compiler describes this as a varargs mismatch.

Widening still works. An `int` argument can fill a `long...` parameter, just as it can fill a `long` parameter.

## 5. Mechanism and Execution Flow

For `sum(4, 5, 6)`:

1. The compiler selects `sum(int...)`.
2. It evaluates `4`, then `5`, then `6`.
3. It creates a new `int[]` of length 3 and stores the three values in order.
4. It calls `sum` and initializes `values` with that array.
5. The body reads the array and returns `15`.

For `sum(data)`:

1. The compiler selects the same method.
2. It evaluates `data` and passes that array reference.
3. No new array is created for the call.

For `kind(7)`:

1. The compiler first looks for a fixed match. `kind(int)` matches.
2. `kind(int...)` is considered as `kind(int[])` during that search, and it does not match.
3. Variable arity packing is not used.

For `text(null)` with both `text(Object)` and `text(Object...)`:

1. Both methods match as fixed methods, because `null` can be an `Object` or an `Object[]`.
2. `Object[]` is more specific than `Object`, so `text(Object...)` is chosen.
3. The method receives a null array.

```mermaid
flowchart TD
  call["Call a method that may be varargs"] --> fixed["Search fixed matches, treating Type... as Type[]"]
  fixed --> tie{"More than one fixed match?"}
  tie -->|one most specific method| chosen["Use that method"]
  tie -->|equally specific methods| amb["Compile error: ambiguous"]
  tie -->|no fixed match| pack{"Can the call be packed into Type...?"}
  pack -->|yes| create["Create an array and run the varargs method"]
  pack -->|no| none["Compile error: no suitable method"]
  chosen --> arrayForm{"Was the chosen method the array form of Type...?"}
  arrayForm -->|caller passed an array or null| reuse["Pass that array reference"]
  arrayForm -->|no| run["Run the chosen method"]
  reuse --> run
  create --> run
```

Follow the arrows from the top. The compiler first treats a varargs parameter as an array parameter. If that search finds one winner, that method runs. Packing separate values into a new array happens only when no fixed match works. A `null` argument can be the array reference itself, which is why the body must not assume the array exists.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Varargs** | A parameter that accepts zero or more arguments of one type |
| **Variable arity method** | A method whose last parameter is a varargs parameter |
| **Fixed arity method** | A method with no varargs parameter |
| **Ellipsis** | The `...` token that marks a varargs parameter |
| **Element type** | The type before `...`, such as `int` in `int...` |

## 7. Syntax and Language Rules

- Write a varargs parameter as `Type... name`.
- The declared type of that parameter is `Type[]` (JLS §8.4.1).
- The varargs parameter must be last, and a method may have only one.
- `Type...` and `Type[]` cannot both be declared for the same method signature.
- A call may pass zero or more values of the element type, or one array of that type.
- Parameters before the varargs parameter remain required.
- Fixed-arity matching, which treats `Type...` as `Type[]`, is tried before variable arity packing (JLS §15.12.2).
- If a fixed method and the array form of a varargs method both match, the most specific parameter wins.
- Each separate argument must be compatible with the element type.

## 8. Step-by-Step Examples

### 8.1 Verified program

File: [`examples/04-methods/04-varargs/Varargs.java`](../examples/04-methods/04-varargs/Varargs.java)

```bash
javac Varargs.java
java Varargs
```

**Verified compiler warning:**

```text
Varargs.java:89: warning: non-varargs call of varargs method with inexact argument type for last parameter;
        System.out.println("textNull=" + text(null));
                                              ^
  cast to Object for a varargs call
  cast to Object[] for a non-varargs call and to suppress this warning
1 warning
```

**Verified output:**

```text
empty=0
three=15
array=6
joinNone=
joinTwo=A-B
fixed=fixed:7
none=varargs:0
two=varargs:2
arrayKind=varargs:3
textOne=object
textNone=objects:0
textNull=objects:null
textCast=object
wordsOne=one
wordsNone=many:0
afterBump=99
afterValues=9
printf=n=3
```

Reading the important results:

- `empty`, `three`, and `array` show the three legal call forms.
- `joinNone=` is empty after the equals sign because `join("-")` received no parts.
- `fixed` shows that one `int` selects `kind(int)`.
- `none`, `two`, and `arrayKind` select the varargs overload.
- `textNull` shows that bare `null` selected `text(Object...)`, because `Object[]` is more specific than `Object`, and passed a null array.
- `textCast=object` shows the cast that selects `text(Object)`.
- `afterBump=99` shows that a passed array can be changed by the method.
- `afterValues=9` shows that separate arguments were copied into a new array.

### 8.2 Verified compile failure: varargs is not last

File: [`examples/04-methods/04-varargs/BrokenNotLast.java`](../examples/04-methods/04-varargs/BrokenNotLast.java)

```text
BrokenNotLast.java:9: error: varargs parameter must be the last parameter
    static void show(int... values, String label) {
                            ^
1 error
```

### 8.3 Verified compile failure: array and varargs together

File: [`examples/04-methods/04-varargs/BrokenArrayAndVarargs.java`](../examples/04-methods/04-varargs/BrokenArrayAndVarargs.java)

```text
BrokenArrayAndVarargs.java:12: error: cannot declare both show(int...) and show(int[]) in BrokenArrayAndVarargs
    static void show(int... values) {
                ^
1 error
```

### 8.4 Verified compile failure: ambiguous `null`

File: [`examples/04-methods/04-varargs/BrokenAmbiguousNull.java`](../examples/04-methods/04-varargs/BrokenAmbiguousNull.java)

```text
BrokenAmbiguousNull.java:16: error: reference to words is ambiguous
        words(null);
        ^
  both method words(String) in BrokenAmbiguousNull and method words(String...) in BrokenAmbiguousNull match
1 error
```

### 8.5 Verified compile failure: argument does not fit

File: [`examples/04-methods/04-varargs/BrokenVarargsMismatch.java`](../examples/04-methods/04-varargs/BrokenVarargsMismatch.java)

```text
BrokenVarargsMismatch.java:14: error: method sum in class BrokenVarargsMismatch cannot be applied to given types;
        sum(1.5);
        ^
  required: int[]
  found:    double
  reason: varargs mismatch; possible lossy conversion from double to int
1 error
```

### 8.6 Verified compile failure: missing required prefix

File: [`examples/04-methods/04-varargs/BrokenMissingPrefix.java`](../examples/04-methods/04-varargs/BrokenMissingPrefix.java)

```text
BrokenMissingPrefix.java:13: error: method join in class BrokenMissingPrefix cannot be applied to given types;
        join();
        ^
  required: String,String[]
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```

### 8.7 Verified runtime failure: `null` array

File: [`examples/04-methods/04-varargs/NullVarargs.java`](../examples/04-methods/04-varargs/NullVarargs.java)

```text
Exception in thread "main" java.lang.NullPointerException: Cannot read the array length because "<parameter1>" is null
	at NullVarargs.lengthOf(NullVarargs.java:11)
	at NullVarargs.main(NullVarargs.java:15)
```

### 8.8 Guarding an empty or null array (Illustrative)

```java
static int sum(int... values) {
    if (values == null || values.length == 0) {
        return 0;
    }
    int total = 0;
    for (int value : values) {
        total += value;
    }
    return total;
}
```

The check treats a missing list and an empty list as a zero total. A production method should document whether `null` is accepted.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Putting a parameter after `...` | The declaration does not compile |
| Declaring both `show(int[])` and `show(int...)` | The signatures are the same |
| Expecting `kind(7)` to use `kind(int...)` when `kind(int)` exists | `kind(int)` matches, and an `int` is not an `int[]` |
| Expecting `text(null)` to select `text(Object)` when `text(Object...)` exists | `Object[]` is more specific than `Object` |
| Calling `join()` when the separator is required | The call does not compile |
| Reading `values.length` after `sum(null)` | The call compiles, then throws `NullPointerException` |
| Passing `null` to `words(String)` and `words(String...)` | The call is ambiguous |
| Assuming separate arguments and a passed array behave the same when the method writes an element | Separate arguments use a new array; a passed array is the caller's array |

## 10. Edge Cases and Limitations

- `sum()` and `sum(new int[0])` both pass an empty array. `sum(null)` passes no array.
- A varargs method can be called with an array that the caller continues to use. A later write by the method is visible to the caller.
- `main` may be declared as `main(String[] args)` or `main(String... args)`. Both receive the command-line arguments as a `String[]`.
- Generic varargs, such as a parameter of type `List<String>...`, can produce an unchecked warning because the array element type is not fully reifiable. Module 13 teaches that restriction.
- Constructors can use varargs too. Module 06 teaches constructors.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| `sum(int... values)` | Callers write values directly | The body must handle length `0`, and `null` can still be passed |
| `sum(int[] values)` | The call site shows that an array is required | Every caller with separate values must build the array |
| Fixed overload plus varargs overload | A common one-argument call stays simple | `null` and overload choice become harder to read |
| Required parameter before varargs | The call always has its necessary input | The zero-argument call is no longer legal |

Use varargs when the trailing count really varies. If the method needs at least one value, say so with a required first parameter and a varargs rest: `max(int first, int... rest)`.

## 12. Language Comparisons

| Language | Variable-length arguments |
|----------|---------------------------|
| Java | `Type... name` becomes an array. The parameter must be last. |
| Python | `*args` collects extra positional arguments into a tuple. |
| JavaScript | `...args` collects extra arguments into an array. |
| Go | `...T` is similar to Java and must also be the last parameter. |

Java's form is closest to Go's. Python's `*args` is a tuple, and Python also has keyword arguments, which Java varargs do not provide.

## 13. Real-World Use Cases

- `String.format` and `PrintStream.printf`
- A logger that accepts a message and any number of values
- A math helper that adds or compares a caller-chosen list of numbers
- A path builder that joins a required separator with zero or more parts
- `String.join`, when the pieces are already available as separate strings

## 14. Revision and Mastery

Track B recap:

- `Type... name` is an array parameter that callers may fill with separate arguments.
- The varargs parameter must be last.
- `Type...` and `Type[]` are the same signature.
- A varargs method matches either by packing separate values or by receiving one array.
- If both a fixed method and that array form match, the most specific parameter wins.
- Separate arguments create a new array. A passed array is reused.
- `null` can mean a null array, a single null element, or an ambiguous call.

Mastery checks:

1. What array does `sum()` pass to `sum(int... values)`?
2. Why does `kind(7)` select `kind(int)`, while `text(null)` selects `text(Object...)`?
3. Why can `bump(data)` change `data[0]`, while `bump(first, 2)` leaves `first` unchanged?

## 15. Exercises

### Beginner

1. Write `static int count(String... names)` and print the result of `count()` and `count("Ada", "Lin")`.
2. What is the type of `values` inside `static void show(int... values)`?
3. Why does `static void show(String label, int... values)` compile, while `static void show(int... values, String label)` does not?
4. Which call forms are legal for `sum(int... values)`: `sum()`, `sum(1, 2)`, and `sum(new int[] {1, 2})`?

### Intermediate

5. For `join(String separator, String... parts)`, which calls compile: `join("-")`, `join("-", "A")`, and `join()`?
6. With both `kind(int)` and `kind(int...)`, which method does `kind(4)` select? Which method does `kind(4, 5)` select?
7. Why can a class not declare both `show(int[] values)` and `show(int... values)`?
8. After `int[] data = {1, 2}; bump(data);`, what is `data[0]` if `bump` sets `values[0] = 99`?

### Advanced

9. With `text(Object)` and `text(Object...)`, which method does `text(null)` select, and what does the method receive?
10. Why does `words(null)` fail to compile when both `words(String)` and `words(String...)` exist?
11. Write `max(int first, int... rest)` so that a call must include at least one number.

## 16. Interview Questions

1. **What is a varargs parameter?** A final `Type...` parameter that accepts zero or more arguments and is treated as an array in the method.
2. **Can a method have two varargs parameters?** No. The single varargs parameter must be last.
3. **Is `int...` different from `int[]` in a signature?** No. They declare the same parameter type.
4. **Which overload wins for `kind(7)` if both `kind(int)` and `kind(int...)` exist?** `kind(int)`. During fixed matching, `kind(int...)` is treated as `kind(int[])`, and an `int` does not match `int[]`.
5. **What happens if `null` is passed to an `int...` parameter and the method reads `.length`?** The call compiles, and the read throws `NullPointerException`.

## 17. Solutions and Discussion

1. `static int count(String... names) { return names.length; }` prints `0` and then `2`.
2. `int[]`. The ellipsis changes how callers may invoke the method; the body still sees an array.
3. The varargs parameter must be last. A label before it is a normal required parameter.
4. All three are legal. They pass an empty array, a new two-element array, and the given array.
5. `join("-")` and `join("-", "A")` compile. `join()` does not, because `separator` is required.
6. `kind(4)` selects `kind(int)`. `kind(4, 5)` selects `kind(int...)`.
7. Both parameters have type `int[]`, so the methods have the same signature.
8. `99`. The call passed the existing array, so the write is visible through `data`.
9. `text(Object...)`. The argument `null` is passed as the array reference, so the parameter is `null`.
10. `null` matches both a `String` parameter and a `String[]` parameter, and neither method is more specific.
11. `static int max(int first, int... rest)`. The first number is required. Start from `first`, then consider each value in `rest`.

## 18. Chapter Summary

- Varargs lets a caller pass zero or more arguments without building an array by hand.
- Inside the method, the parameter is an array.
- The varargs parameter must be the last parameter.
- Fixed matching treats `Type...` as `Type[]`. Packing separate values happens only after that search fails.
- When `null` matches both a fixed reference parameter and a varargs array parameter, the more specific parameter wins.
- Separate arguments create a new array. Passing an array reuses that array.
- `null` must be handled deliberately, because it can be a null array or an ambiguous argument.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Recursion | [Chapter 05](05-recursion.md) |
| Pass-by-value | Chapter 06 |
| Constructors | Module 06 |
| Generic varargs and reifiable types | Module 13 |
| Arrays in depth | Module 11 |

Next: [05-recursion.md](05-recursion.md)

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.1 Formal Parameters](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.1)
- [JLS §15.12.2 Determine Method Signature](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2)
- [JLS §15.12.2.4 Variable Arity Invocation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2.4)
- [JLS §15.12.4.2 Evaluate Arguments](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.2)
- [Module 04 Chapter 03 — Overloading](03-overloading.md)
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

- Performance → array creation cost belongs with later JVM and performance chapters.
- Security → validating a variable argument list is covered with contracts in Chapter 09.
