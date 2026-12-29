# Assessment: Module 04 — Methods

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Prerequisites:** Rewritten Module 04 chapters 01–10  
> **Estimated time:** 90–120 minutes  
> **Solutions:** [04-methods-and-functions-assessment-solutions.md](04-methods-and-functions-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers method declarations, parameters and returns, overloading, varargs, recursion, pass-by-value, stack frames, static and instance methods, contracts and Javadoc, and command-query design.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Use only tools from Modules 01–04.

## Part A — Conceptual Questions

1. What is a method signature, and why does the return type not distinguish two methods of the same class?
2. Distinguish a parameter from an argument.
3. When two overloads could match, what does "most specific" mean at a high level?
4. Why must a varargs parameter be last?
5. What two parts must a recursive method have?
6. What value is copied when an `int` argument is passed? What value is copied when an `int[]` argument is passed?
7. Why can a method change `values[0]` and have the caller see the change, while `values = new int[] {9}` leaves the caller's array unchanged?
8. Why can a swap method not exchange two caller `int` variables?
9. What does a stack frame hold for one invocation?
10. In what order does `Thread.getStackTrace()` list frames?
11. Why does this handbook refuse to name one maximum recursion depth for every Java program?
12. How do you call a static method, and how do you call an instance method?
13. Why is `this` illegal in a static method?
14. Why is classic `main` declared `static`?
15. What happens when an instance method is called on `null`?
16. What is a precondition, and who owes it?
17. Does `javac` reject a method whose Javadoc contradicts the body?
18. What is the difference between a query and a command?

## Part B — Coding Challenges

### B1. Beginner

Write `Rectangle.java`.

- Write `static int area(int width, int height)` that returns `width * height`.
- Write `static int perimeter(int width, int height)` that returns `2 * (width + height)`.
- In `main`, use width `5` and height `3`.
- Print `area=` and `perimeter=` lines.

### B2. Intermediate

Write `MaxAll.java`.

- Write `static int max(int first, int... rest)`.
- The result is the largest value among `first` and every element of `rest`.
- Print `max=` for `max(3, 9, 4)` and for `max(8)`.

### B3. Advanced

Write `CountDown.java`.

- Write `static int sumTo(int n)` recursively: `sumTo(0)` is `0`, and `sumTo(n)` is `n + sumTo(n - 1)` for `n > 0`.
- Write `static void bumpFirst(int[] values)` that adds `1` to `values[0]`.
- In `main`, print `sum=` for `sumTo(4)`.
- Create `int[] data = {7, 1}`, call `bumpFirst(data)`, and print `first=` followed by `data[0]`.

## Part C — Debugging Exercises

### C1. Duplicate signature

```java
static int twice(int n) { return n * 2; }
static long twice(int n) { return n * 2L; }
```

Why does this fail to compile?

### C2. Varargs position

```java
static void show(int... values, String label) { }
```

Why does this fail to compile?

### C3. Missing recursive return

```java
static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    factorial(n - 1);
}
```

Why does this fail to compile?

### C4. Failed swap

```java
static void swap(int a, int b) {
    int tmp = a;
    a = b;
    b = tmp;
}
```

`x` is `3` and `y` is `8`. After `swap(x, y)`, what are `x` and `y`, and why?

### C5. Instance call from `main`

```java
void greet() {
    System.out.println("hello");
}

public static void main(String[] args) {
    greet();
}
```

Why does this fail to compile? Give one legal fix that keeps `greet` as an instance method.

### C6. Query that writes

```java
static int sumAndClear(int[] values) {
    int total = 0;
    for (int i = 0; i < values.length; i++) {
        total += values[i];
        values[i] = 0;
    }
    return total;
}
```

Why is this a poor query? How would you split the jobs?

## Part D — Advanced / Expert Problems

1. Trace `factorial(3)` with a base case `n <= 1`. List each call's `n` and the value it returns.
2. A class has `static void text(Object value)` and `static void text(Object... values)`. Which method does `text(null)` select, and why?
3. `Counter missing = null;` then `missing.kind()` where `kind` is `static`. Does the call throw `NullPointerException`? What if `kind` is an instance method?
4. A method's Javadoc says it leaves its array argument unchanged. The body writes `values[0] = 0`. What does `javac` do, and what should the author fix?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 04 index](../../04-methods-and-functions/README.md)
- [examples/04-methods/](../../examples/04-methods/)
- [01-method-declarations.md](../../04-methods-and-functions/01-method-declarations.md)
- [10-method-design.md](../../04-methods-and-functions/10-method-design.md)
