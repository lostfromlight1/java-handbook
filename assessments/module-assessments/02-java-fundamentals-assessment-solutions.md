# Solutions: Module 02 — Java Fundamentals

> **Assessment:** [02-java-fundamentals-assessment.md](02-java-fundamentals-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28.

## Part A — Conceptual Questions

1. An identifier starts with a Java letter and continues with Java letters or digits. `class` is a reserved keyword, so it cannot be a name.
2. `byte`, `short`, `int`, `long`, `char`, `float`, `double`, `boolean`. Ordinary defaults: `int` or `long` for whole numbers, `double` for fractions, `boolean` for flags.
3. Initialization writes the first value in the declaration. Assignment stores a value after the variable already exists.
4. Locals have no default. The compiler requires a store before a read. A field with no initializer receives a default such as `0`, `false`, or `null`.
5. `5 / 2` is `2`. Integer overflow wraps, so `Integer.MAX_VALUE + 1` becomes `Integer.MIN_VALUE`.
6. `double` is binary floating-point. Many decimal fractions are not exact. Money-like decimals belong in `BigDecimal` built from strings.
7. No. `boolean` is `true` or `false`. `&&` short-circuits, so `expensive()` is not evaluated when the left side is `false`.
8. A `char` is one UTF-16 code unit. `length()` counts code units. A supplementary character uses two code units, and a displayed emoji can use still more.
9. `==` tests identity. `equals` tests character content. Interned literals can make `==` true without making `==` a safe content test.
10. `"42"` is a `String`. A primitive assignment or cast cannot convert it. `Integer.parseInt("42")` returns the `int` `42`.
11. `14`, because `*` binds tighter than `+`.
12. `var` is legal for a local with an initializer. `0` is an `int` literal, so `var flags = 0;` infers `int`.
13. `final` freezes the variable. A `final` array variable cannot be reassigned to another array. The array object’s slots can still change.
14. A local may shadow a field. A nested local may not redeclare an enclosing local or parameter name.
15. `nextInt()` consumes the number token and leaves the line separator. The next `nextLine()` consumes that leftover line and often returns `""`.
16. `int` is a primitive. `Integer` is a wrapper object. Wrapper `==` tests identity. Use `equals` to compare wrapped values.
17. `count + 1` is an additive expression, which is not a statement expression. Assignment is a statement expression, so `count = count + 1;` is legal.
18. JLS reachability allows an `if` body whenever the `if` is reachable, including `if (false)`. A `while` body is unreachable when the condition is the constant `false`.

## Part B — Coding Challenges

### B1

```java
public class TypesShow {
    public static void main(String[] args) {
        System.out.println("intMax=" + Integer.MAX_VALUE);
        System.out.println("fiveDivTwo=" + (5 / 2));
        System.out.println("concat=" + ("n=" + 1 + 2));
        System.out.println("sameText=" + "Java".equals(new String("Java")));
    }
}
```

Verified output:

```text
intMax=2147483647
fiveDivTwo=2
concat=n=12
sameText=true
```

`5 / 2` truncates. `"n=" + 1 + 2` groups left to right. `equals` compares content, so the `new String("Java")` still matches.

### B2

```java
import java.util.Scanner;

public class NameAge {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("name=" + args[0]);
        } else {
            System.out.println("name=missing");
        }
        Scanner input = new Scanner(System.in);
        int age = input.nextInt();
        System.out.println("agePlusOne=" + (age + 1));
    }
}
```

With argument `Ada` and piped `21`:

```text
name=Ada
agePlusOne=22
```

With no argument and the same piped age:

```text
name=missing
agePlusOne=22
```

The length check keeps `args[0]` from throwing. `nextInt()` returns a real `int`, so `+ 1` adds.

### B3

```java
public class WrapperCheck {
    public static void main(String[] args) {
        Integer left = 127;
        Integer right = 127;
        System.out.println("cacheSame=" + (left == right));
        Integer farLeft = 128;
        Integer farRight = 128;
        System.out.println("farEquals=" + farLeft.equals(farRight));
        System.out.println("parsed=" + Integer.parseInt("42"));
        Integer boxed = Integer.valueOf("42");
        System.out.println("boxedPlusOne=" + (boxed + 1));
    }
}
```

Verified output:

```text
cacheSame=true
farEquals=true
parsed=42
boxedPlusOne=43
```

Constant boxing of `127` shares identity. `equals` compares the wrapped `128` values. `parseInt` returns `int`. `valueOf` returns `Integer`, which unboxes for `+ 1`.

A correct `cacheSame=true` is required by the JLS for constant `127`. Do not require a particular `==` result for boxed `128`.

## Part C — Debugging Exercises

### C1

`javac` reports `not a statement`. `count + 1` produces a value and is not a statement expression. Write `count = count + 1;` or `count++;`.

### C2

`javac` reports `incompatible types: possible lossy conversion from int to byte`. `n` is a variable, so the assignment needs a cast: `byte b = (byte) n;`. A constant `byte b = 100;` is legal because `100` fits.

### C3

The assignment unboxes `missing`. Unboxing `null` throws `NullPointerException`. On the verified JDK the message included `Cannot invoke "java.lang.Integer.intValue()" because "<local1>" is null`. Test `missing == null` before unboxing, or keep the value as `int`.

### C4

The program prints `ran=always`. The semicolon is an empty statement, so `if` does not control the `println`.

### C5

`while (false)` fails with `unreachable statement`. `if (false) { System.out.println("x"); }` compiles. The `if` body is allowed for conditional compilation. At run time that `if` body is skipped.

## Part D — Advanced / Expert Problems

1. `max` is a constant variable: `final int` initialized with a constant expression. A constant that fits in `byte` may narrow without a cast. `n` is an ordinary `int` variable, so the assignment needs a cast.
2. Yes. The JLS requires identity only for boxing constant integers in `-128`..`127`. Outside that range, identity is unspecified. Compare wrapped values with `equals`.
3. The first `nextLine()` returns `""`, because `nextInt()` left the newline after `21`. The second `nextLine()` returns `Hello Java`.

A repaired sequence is `nextInt()`, then one `nextLine()` to consume the leftover, then `nextLine()` for the slogan. Another repair is to read every value with `nextLine()` and parse the age line.

## Scoring notes

Award reasoning, not only matching output. A correct explanation of leftover `nextLine`, wrapper `equals`, or `if (false)` versus `while (false)` is worth more than a memorized printout. `cacheSame=true` for constant `127` is required. `==` on boxed `128` is not a scored identity expectation.
