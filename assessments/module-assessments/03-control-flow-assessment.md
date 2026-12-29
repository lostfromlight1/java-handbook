# Assessment: Module 03 — Control Flow

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Prerequisites:** Rewritten Module 03 chapters 01–10  
> **Estimated time:** 90–120 minutes  
> **Solutions:** [03-control-flow-assessment-solutions.md](03-control-flow-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers conditions, `if`/`else`, chains, `switch` statements and expressions, loops, `break` and `continue`, and pattern matching in `switch`.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Use only tools from Modules 01–03. A small `static` helper method is acceptable where a problem asks for one.

## Part A — Conceptual Questions

1. Which types may a condition have in Java? What happens when a `Boolean` condition is `null`?
2. Why is `s != null && s.length() > 0` safe when `s` is `null`, while the same test with `&` is not?
3. Which `if` owns an `else` when nested `if` statements have no braces?
4. Why does the order of tests in an `else if` chain matter?
5. What is a guard clause, and how does it reduce nesting?
6. Which types can a classic constant-label `switch` use as its selector?
7. What is fall-through, and how do you prevent it?
8. Why must a `switch` expression be exhaustive?
9. What does `yield` do, and how does it differ from `return`?
10. When would you choose `do-while` over `while`?
11. Name three common causes of an accidental infinite loop.
12. In what order do the parts of a classic `for` loop run?
13. What is the scope of a variable declared in a `for` header?
14. Why does assigning to an enhanced `for` variable leave an `int[]` unchanged?
15. Where does control go after `continue` in a `while` loop and in a classic `for` loop?
16. What does an unlabeled `break` end when it appears inside a colon `switch` that is inside a loop?
17. How do you handle a `null` selector in a Java 21 pattern `switch`?
18. What is dominance in a pattern `switch`?

## Part B — Coding Challenges

### B1. Beginner

Write `GradeReport.java`.

- Read a score from the first command-line argument, or use `85` when there is none.
- If the score is below `0` or above `100`, print `invalid` and stop.
- Map the score to a `char` grade: `90` and above is `'A'`, `80`–`89` is `'B'`, `70`–`79` is `'C'`, and anything lower is `'F'`.
- Use a `switch` expression to choose a remark: `'A'` gives `excellent`, `'B'` or `'C'` gives `good`, and anything else gives `retry`.
- Print the grade and the remark separated by a space.

Run it with no argument and with `95`, `40`, and `120`.

### B2. Intermediate

Write `Readings.java` using `int[] readings = {12, -1, 7, 30, 0, 18};`.

- With an enhanced `for`, sum and count the readings that are zero or greater. Skip negative readings with `continue`.
- With a classic `for`, find the index of the first reading greater than `20` and stop with `break`. Use `-1` if none exists.
- With a `do-while`, compute the sum of the decimal digits of the total.
- Print `sum=`, `count=`, `firstOver=`, and `digitSum=` lines.

### B3. Advanced

Write `MixedValues.java`.

- Write `static int weight(Object value)` using a pattern `switch` expression:
  - `null` gives `0`
  - an empty `String` gives `0`
  - any other `String` gives its length
  - an `Integer` gives its value
  - anything else gives `-1`
- Walk `Object[] items = {"abc", "", 5, null, 2.5, "hello"};`.
- For a negative weight, print `skipped` and move on. Otherwise add the weight to a total.
- Print `total=` followed by the total.

## Part C — Debugging Exercises

### C1. Missing `break`

```java
int level = 1;
switch (level) {
    case 1:
        System.out.println("one");
    case 2:
        System.out.println("two");
        break;
    default:
        System.out.println("other");
}
```

What prints, and how would you fix it?

### C2. Incomplete `switch` expression

```java
String s = switch (d) {
    case 1 -> "one";
    case 2 -> "two";
};
```

`d` is an `int`. Predict the `javac` result and fix the code.

### C3. Loop variable after the loop

```java
for (int i = 0; i < 3; i++) {
}
System.out.println(i);
```

Why does this fail? Change it so that it prints `3`.

### C4. Updating an array

```java
int[] a = {1, 2, 3};
for (int v : a) {
    v *= 10;
}
System.out.println(a[0]);
```

What prints? Rewrite the loop so every element is multiplied by 10.

### C5. Escaping nested loops

```java
int[][] g = {{1, 2}, {3, 4}};
for (int r = 0; r < g.length; r++) {
    for (int c = 0; c < g[r].length; c++) {
        if (g[r][c] == 2) break;
        System.out.println(g[r][c]);
    }
}
```

What prints? Change the code so that finding `2` stops both loops.

### C6. Pattern order

```java
String s = switch (o) {
    case CharSequence c -> "seq";
    case String t -> "str";
    default -> "x";
};
```

`o` is an `Object`, and `String` is a kind of `CharSequence`. Why does this fail, and how do you fix it?

## Part D — Advanced / Expert Problems

1. What is `n` after this loop? Trace each iteration.

```java
int n = 0;
for (int i = 0; i < 10; i += 3) {
    if (i % 2 == 0) continue;
    n += i;
}
```

2. What is `x` after this code, and why?

```java
int x = 5;
do {
    x += 2;
} while (x < 5);
```

3. A classic `switch` statement on an `int` may omit `default`. A `switch` statement on an `Object` with one `case String s` label may not. Explain the difference and what each does at run time when no label matches a non-null value.
4. Explain why `while (true) { }` followed by `System.out.println("done");` fails to compile, and why adding `if (ready) break;` inside the loop fixes it.

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 03 index](../../03-control-flow/README.md)
- [examples/03-control-flow/](../../examples/03-control-flow/)
- [01-boolean-conditions.md](../../03-control-flow/01-boolean-conditions.md)
- [10-pattern-matching-in-switch-intro.md](../../03-control-flow/10-pattern-matching-in-switch-intro.md)
