# Solutions: Module 03 — Control Flow

> **Assessment:** [03-control-flow-assessment.md](03-control-flow-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs and debugging traces were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28.

## Part A — Conceptual Questions

1. `boolean` or `Boolean`. A `Boolean` is unboxed, so `null` throws `NullPointerException`.
2. `&&` short-circuits: when `s != null` is `false`, the right side is not evaluated. `&` evaluates both sides, so `s.length()` fails on `null`.
3. The innermost unmatched `if`. Braces make the intended grouping explicit.
4. The first `true` test wins and later tests are skipped. A broad test placed early hides the narrower tests after it.
5. A guard clause handles a special case early, often with `return`, so the remaining code can assume that case is gone and stay at one indentation level.
6. `char`, `byte`, `short`, `int`, their wrappers, `String`, and enums.
7. Fall-through is execution continuing from one colon case group into the next. `break` ends the `switch`, and arrow rules never fall through.
8. An expression must produce a value for every possible selector, so every value needs a path.
9. `yield` supplies the value of the enclosing `switch` expression. `return` leaves the whole method.
10. When the body must run at least once, such as counting the digits of a number that may be `0`.
11. A missing progress step, an update in the wrong direction, a stray semicolon after the condition, a `continue` that skips the update, or a `!=` test that the counter jumps over.
12. Initialization once, then condition, body, and update, repeating until the condition is `false`.
13. The `for` statement itself: its header and body.
14. The loop variable holds a copy of the element. Changing the copy does not write back to the array.
15. In `while`, control goes to the condition. In a classic `for`, the update runs and then the condition is tested.
16. The `switch` statement. The loop continues.
17. Add `case null`, or use `case null, default` as the last label.
18. A label is dominated when an earlier label would always match first. The compiler rejects it.

## Part B — Coding Challenges

### B1

```java
public class GradeReport {
    public static void main(String[] args) {
        int score = args.length > 0 ? Integer.parseInt(args[0]) : 85;
        if (score < 0 || score > 100) {
            System.out.println("invalid");
            return;
        }
        char grade;
        if (score >= 90) {
            grade = 'A';
        } else if (score >= 80) {
            grade = 'B';
        } else if (score >= 70) {
            grade = 'C';
        } else {
            grade = 'F';
        }
        String remark = switch (grade) {
            case 'A' -> "excellent";
            case 'B', 'C' -> "good";
            default -> "retry";
        };
        System.out.println(grade + " " + remark);
    }
}
```

The range checks run from highest to lowest, so each later test only sees scores below the previous bound. Every branch assigns `grade`, so it is definitely assigned before the `switch`.

Verified output for no argument, `95`, `40`, and `120`:

```text
B good
A excellent
F retry
invalid
```

### B2

```java
public class Readings {
    public static void main(String[] args) {
        int[] readings = {12, -1, 7, 30, 0, 18};
        int sum = 0;
        int count = 0;
        for (int reading : readings) {
            if (reading < 0) {
                continue;
            }
            sum += reading;
            count++;
        }
        System.out.println("sum=" + sum);
        System.out.println("count=" + count);

        int firstOver = -1;
        for (int i = 0; i < readings.length; i++) {
            if (readings[i] > 20) {
                firstOver = i;
                break;
            }
        }
        System.out.println("firstOver=" + firstOver);

        int value = sum;
        int digitSum = 0;
        do {
            digitSum += value % 10;
            value /= 10;
        } while (value > 0);
        System.out.println("digitSum=" + digitSum);
    }
}
```

The enhanced `for` fits the read-only pass. The search needs a position, so it uses an index loop. `value % 10` is the last digit and `value /= 10` removes it.

Verified output:

```text
sum=67
count=5
firstOver=3
digitSum=13
```

### B3

```java
public class MixedValues {
    static int weight(Object value) {
        return switch (value) {
            case null -> 0;
            case String s when s.isEmpty() -> 0;
            case String s -> s.length();
            case Integer i -> i;
            default -> -1;
        };
    }

    public static void main(String[] args) {
        Object[] items = {"abc", "", 5, null, 2.5, "hello"};
        int total = 0;
        for (Object item : items) {
            int w = weight(item);
            if (w < 0) {
                System.out.println("skipped");
                continue;
            }
            total += w;
        }
        System.out.println("total=" + total);
    }
}
```

The guarded `String` case comes before the unguarded one. `2.5` is a `Double` and reaches `default`. The total is 3 + 0 + 5 + 0 + 5.

Verified output:

```text
skipped
total=13
```

## Part C — Debugging Exercises

### C1

It prints `one` and `two`. `case 1` falls through into `case 2`. Add `break;` after the first print, or use arrow rules.

### C2

`javac` reports `the switch expression does not cover all possible input values`. Add `default -> "other";`.

### C3

`javac` reports `cannot find symbol` because `i` is scoped to the loop. Declare it first: `int i = 0; for (; i < 3; i++) { } System.out.println(i);`.

### C4

It prints `1`. `v` is a copy. Use `for (int i = 0; i < a.length; i++) { a[i] *= 10; }`.

### C5

It prints `1`, `3`, and `4`. The `break` ends only the inner loop. Label the outer loop `outer:` and write `break outer;`.

### C6

`javac` reports `this case label is dominated by a preceding case label`. Every `String` is a `CharSequence`, so `case String t` must come first.

## Part D — Advanced / Expert Problems

1. `n` is `12`. `i` takes `0`, `3`, `6`, and `9`. The even values `0` and `6` are skipped, and `3 + 9` is `12`.
2. `x` is `7`. The `do-while` body runs once before the condition is tested.
3. A classic `switch` statement need not be exhaustive, and an unmatched non-null value simply does nothing. A statement with an `Object` selector or a pattern is an enhanced `switch` statement and must be exhaustive at compile time. If such a statement ever met an unmatched non-null value at run time, it would throw `MatchException`.
4. `while (true)` with no reachable `break` cannot complete normally, so the next statement is unreachable. A reachable `break` gives the loop a way to complete normally.

## Scoring notes

Award reasoning as well as matching output. A clear explanation of fall-through, the `continue` destination, or dominance is worth more than a memorized printout. Accept equivalent coding solutions that meet the stated behavior.
