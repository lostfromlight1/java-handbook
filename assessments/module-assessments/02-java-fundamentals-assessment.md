# Assessment: Module 02 — Java Fundamentals

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Prerequisites:** Rewritten Module 02 chapters 01–14  
> **Estimated time:** 90–120 minutes  
> **Solutions:** [02-java-fundamentals-assessment-solutions.md](02-java-fundamentals-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers names, types, literals, numbers, text, conversions, operators, `var`, `final`, scope, console I/O, wrappers, and statements.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Loops, methods in depth, collections, and full exception handling are later modules. Use only Module 01–02 tools.

## Part A — Conceptual Questions

1. What makes a Java identifier legal, and why can `class` not be a variable name?
2. Name the eight primitive types. Which ordinary defaults does this module recommend for whole numbers, fractions, and flags?
3. What is the difference between initialization and assignment?
4. Why must a local be assigned before it is read, while a field with no initializer still has a value?
5. What is `5 / 2` in Java, and what happens to `Integer.MAX_VALUE + 1`?
6. Why is `0.1 + 0.2` a poor money calculation in `double`?
7. Is `boolean` a numeric type? What does `false && expensive()` do to `expensive()`?
8. What does a Java `char` store, and why can `String.length()` disagree with the number of emoji on screen?
9. What is the difference between `==` and `equals` for `String` values?
10. Why is `int n = "42";` illegal, and what does `Integer.parseInt("42")` return?
11. What is the value of `2 + 3 * 4`, and why?
12. When is `var` legal, and why is `var flags = 0;` an `int` rather than a `byte`?
13. What does `final` freeze, and why can a `final int[]` still change an array slot?
14. When may a local shadow a field, and when is redeclaring a local illegal?
15. Why is `nextInt()` followed immediately by `nextLine()` often an empty string?
16. What is the difference between `int` and `Integer`, and why is wrapper `==` a poor value test?
17. Why is `count + 1;` illegal as a statement, while `count = count + 1;` is legal?
18. Why does `if (false) { ... }` compile, while `while (false) { ... }` does not?

## Part B — Coding Challenges

### B1. Beginner

Write `TypesShow.java` that prints exactly these lines:

```text
intMax=2147483647
fiveDivTwo=2
concat=n=12
sameText=true
```

Use `Integer.MAX_VALUE`, integer division, string concatenation, and `equals`. Compile and run it.

### B2. Intermediate

Write `NameAge.java`.

- If a command-line argument exists, print `name=` and that argument.
- If no argument exists, print `name=missing`.
- Read one `int` age from standard input with `Scanner`.
- Print `agePlusOne=` and the age plus one.

Run it twice: once with argument `Ada` and piped input `21`, and once with no argument and the same piped age. Guard `args[0]`.

### B3. Wrappers and parsing

Write `WrapperCheck.java` that:

- boxes `127` into two `Integer` locals and prints `cacheSame=` with `==`
- boxes `128` into two `Integer` locals and prints `farEquals=` with `equals`
- prints `parsed=` from `Integer.parseInt("42")`
- prints `boxedPlusOne=` from `Integer.valueOf("42")` plus `1`

Compile and run it. Record the output from your JDK 21 run.

## Part C — Debugging Exercises

### C1. Bare expression

```java
int count = 1;
count + 1;
```

Predict the `javac` message shape, then confirm.

### C2. Narrowing assignment

```java
int n = 100;
byte b = n;
```

Predict why this fails, then confirm. How would you make a legal `byte` store of `100`?

### C3. Unboxing `null`

```java
Integer missing = null;
int value = missing;
```

This compiles. What happens at run time, and why?

### C4. Empty `if`

```java
boolean ready = false;
if (ready);
System.out.println("ran=always");
```

What prints, and why?

### C5. Constant-false loop

```java
while (false) {
    System.out.println("x");
}
```

Predict the `javac` result. Contrast it with `if (false) { System.out.println("x"); }`.

## Part D — Advanced / Expert Problems

1. `final int max = 100; byte small = max;` compiles. `int n = 100; byte small = n;` does not. Explain both results.
2. A program boxes two `Integer` values of `128` and compares them with `==`. One JDK prints `false`. May another JDK 21 implementation print `true`? What comparison should production code use for the numeric values?
3. Input is:

```text
21
Hello Java
```

A program calls `nextInt()`, then `nextLine()`, then `nextLine()`. What do the two `nextLine()` calls return, and why?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 02 index](../../02-java-fundamentals/README.md)
- [examples/02-fundamentals/](../../examples/02-fundamentals/)
- [01-identifiers-keywords-and-comments.md](../../02-java-fundamentals/01-identifiers-keywords-and-comments.md)
- [14-statements-expressions-and-blocks.md](../../02-java-fundamentals/14-statements-expressions-and-blocks.md)
