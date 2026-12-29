# Solutions: Module 04 — Methods

> **Assessment:** [04-methods-and-functions-assessment.md](04-methods-and-functions-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs and debugging traces were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29.

## Part A — Conceptual Questions

1. The signature is the method name plus the parameter types. JLS §8.4.2: two methods of a class must not have the same signature. The return type is not part of that signature.
2. A parameter is the variable declared in the method. An argument is the value supplied at the call.
3. The compiler prefers the overload whose parameter types are more specific, such as a type that is a subtype of another matching type. Chapter 03 and Chapter 04 cover the phases.
4. JLS §8.4.1: the varargs parameter is the last formal parameter. A later parameter would have no reliable place in the argument list.
5. A base case that returns without another recursive call, and a recursive case that moves toward that base case.
6. The `int` value itself is copied. For an `int[]`, the reference is copied. Both copies are pass-by-value.
7. The copied reference still reaches the caller's array, so an element write is visible. Reassigning the parameter stores a new reference in the parameter only.
8. The parameters receive copies of `x` and `y`. Swapping the copies leaves the caller variables unchanged.
9. The invocation's parameters, local variables, return linkage, and space for partial results.
10. Newest invocation first, then its callers.
11. The overflowing depth depends on frame sizes, the available stack, and the run. Java defines no single language maximum.
12. Call a static method through the class name, or by the bare name inside the same class. Call an instance method on a receiver object.
13. A static method has no current object for `this` to name.
14. The launcher calls `main` on the class without constructing an object of that class.
15. The invocation throws `NullPointerException`.
16. A condition that must hold before the call. The caller owes it. The method may still check it.
17. No. `javac` compiles the body. The comment can drift from the code.
18. A query returns information and leaves observable state unchanged. A command changes state.

## Part B — Coding Challenges

### B1

```java
public class Rectangle {
    static int area(int width, int height) {
        return width * height;
    }

    static int perimeter(int width, int height) {
        return 2 * (width + height);
    }

    public static void main(String[] args) {
        int width = 5;
        int height = 3;
        System.out.println("area=" + area(width, height));
        System.out.println("perimeter=" + perimeter(width, height));
    }
}
```

**Verified output:**

```text
area=15
perimeter=16
```

### B2

```java
public class MaxAll {
    static int max(int first, int... rest) {
        int best = first;
        for (int value : rest) {
            if (value > best) {
                best = value;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println("max=" + max(3, 9, 4));
        System.out.println("max=" + max(8));
    }
}
```

**Verified output:**

```text
max=9
max=8
```

`max(8)` passes an empty `rest` array. The first argument is required, so the method still has a value to return.

### B3

```java
public class CountDown {
    static int sumTo(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumTo(n - 1);
    }

    static void bumpFirst(int[] values) {
        values[0] = values[0] + 1;
    }

    public static void main(String[] args) {
        System.out.println("sum=" + sumTo(4));
        int[] data = {7, 1};
        bumpFirst(data);
        System.out.println("first=" + data[0]);
    }
}
```

**Verified output:**

```text
sum=10
first=8
```

`sumTo(4)` is `4 + 3 + 2 + 1 + 0`. `bumpFirst` writes through the copied reference, so `data[0]` becomes `8`.

## Part C — Debugging Exercises

### C1

**Verified `javac` result:**

```text
error: method twice(int) is already defined in class BrokenTwice
```

Both methods have signature `twice(int)`. The return type does not distinguish them.

### C2

**Verified `javac` result:**

```text
error: varargs parameter must be the last parameter
```

Move `String label` before `int... values`.

### C3

**Verified `javac` result:**

```text
error: missing return statement
```

The recursive path calls `factorial(n - 1)` and then reaches the end of a non-`void` method. Return that call's result: `return n * factorial(n - 1);`.

### C4

**Verified output:**

```text
x=3 y=8
```

`swap` exchanged the parameter copies. The caller variables stayed `3` and `8`.

### C5

**Verified `javac` result:**

```text
error: non-static method greet() cannot be referenced from a static context
```

`main` is static, so it has no current object. Keep `greet` as an instance method and call it on an object: `new BrokenGreet().greet();`.

### C6

`sumAndClear` returns a total and also writes zeros into the array. A caller who expected a query would lose the original values, and a second call would return `0`. Split the jobs: `sum` reads and returns the total; `clear` writes the zeros.

## Part D — Advanced / Expert Problems

1. `factorial(3)` calls `factorial(2)`, which calls `factorial(1)`. `factorial(1)` returns `1`. `factorial(2)` returns `2`. `factorial(3)` returns `6`.
2. `text(null)` selects `text(Object...)`. In the applicable fixed-arity view, `Object[]` is more specific than `Object`. The Verified probe printed `varargs`. `javac` also warned that the call is ambiguous between a varargs call and a fixed `Object` call unless the argument is cast.
3. If `kind` is static, the qualifier is evaluated and discarded, so `null` does not throw. The Verified static probe printed `Counter`. If `kind` is an instance method, the call throws `NullPointerException`. The Verified instance probe printed `NullPointerException`.
4. `javac` accepts the method. The author should either stop writing the array or change the Javadoc so the contract matches the body.

## Scoring notes

Award reasoning as well as matching output. A clear explanation of pass-by-value, the static-context error, or the query write is worth more than a memorized printout. Accept equivalent coding solutions that meet the stated behavior.
