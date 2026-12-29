# Break, Continue, and Labels

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 09 — Break, Continue, and Labels  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/09-break-continue-labels/BreakContinueLabels.java` compiled and ran with no arguments and with argument `99`. `BrokenBreakOutside.java`, `BrokenContinueInSwitch.java`, `BrokenUndefinedLabel.java`, `BrokenContinueBlockLabel.java`, and `BrokenAfterBreak.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Use `break` to end a loop early.
- Use `continue` to skip the rest of the current iteration.
- Say where control goes after `continue` in `while`, `do-while`, and `for` loops.
- Explain why an unlabeled `break` leaves only the innermost loop or `switch`.
- Write a labeled `break` and a labeled `continue`.
- Replace a label with a helper method or a flag when that reads better.
- Recognize the compile errors for misplaced `break` and `continue` statements.

## 2. Prerequisites

- [04-switch-statements.md](04-switch-statements.md) — `break` ends a colon `switch`
- [06-while-and-do-while.md](06-while-and-do-while.md) — `while` and `do-while`
- [07-for-loops.md](07-for-loops.md) — classic `for` and nested loops
- [08-enhanced-for.md](08-enhanced-for.md) — arrays and enhanced `for`

Refreshers used here:

- A `for` loop runs its update after each body and then tests the condition again.
- In nested loops, the inner loop runs fully for each outer iteration.
- `int[][]` is an array of `int[]` rows. `grid[r][c]` reads one cell.
- `k % 2` is the remainder after dividing by 2. It is `0` for even numbers.
- `return` leaves the current method. A helper such as `static int findInGrid(...)` returns an `int` to its caller. Module 04 teaches methods fully.

## 3. Why This Concept Exists

A loop's condition decides at the boundary between iterations. Real tasks often decide in the middle of an iteration:

- A search should stop as soon as it finds the target.
- A filter should skip invalid items and move on to the next one.

`break` handles the first case and `continue` handles the second. Both keep the decision next to the code that discovers it.

Nested loops add a third need: leaving more than one loop at once. Java has no `goto`. Labeled `break` and `continue` provide a limited, structured way to target an outer loop.

## 4. Conceptual Explanation

### 4.1 `break` ends the loop

JLS §14.15: a `break` statement transfers control out of an enclosing statement. An unlabeled `break` targets the innermost enclosing `switch`, `while`, `do`, or `for` statement. That target completes normally, and execution continues after it.

```java
int target = 5;
int[] values = {3, 5, 7, 5};
int found = -1;
for (int i = 0; i < values.length; i++) {
    if (values[i] == target) {
        found = i;
        break;
    }
}
```

With `target=5`, the Verified program checks indexes `0` and `1` and reports `found=1`. The later `5` at index `3` is never examined. With `target=99`, every index is checked and `found` stays `-1`.

`break` is almost always inside an `if`. An unconditional `break` would end the loop on the first iteration, and any statement directly after it in the same block is unreachable.

### 4.2 `continue` skips to the next iteration

JLS §14.16: a `continue` statement may occur only in a `while`, `do`, or `for` statement. It ends the current iteration and begins the next one.

```java
int positiveSum = 0;
int[] readings = {4, -2, 6, 0, 3};
for (int i = 0; i < readings.length; i++) {
    if (readings[i] <= 0) {
        continue;
    }
    positiveSum += readings[i];
}
```

The Verified program prints `positiveSum=13`, the sum of `4`, `6`, and `3`.

This is the loop version of a guard clause. Rejecting unwanted items at the top keeps the main work unindented.

### 4.3 Where `continue` goes

| Loop | After `continue` |
|------|------------------|
| `while` | Re-evaluate the condition |
| `do-while` | Evaluate the condition at the bottom |
| Classic `for` | Run the update, then re-evaluate the condition |
| Enhanced `for` | Move to the next element |

The `while` row is the dangerous one. If the progress step comes after `continue`, it is skipped:

```java
int k = 0;
while (k < 6) {
    if (k % 2 == 0) {
        continue; // k never changes
    }
    k++;
}
```

This loop never ends. Update the counter before any `continue`, or use a `for` loop:

```java
int k = 0;
int oddCount = 0;
while (k < 6) {
    k++;
    if (k % 2 == 0) {
        continue;
    }
    oddCount++;
}
```

The Verified program prints `oddCount=3` for `1`, `3`, and `5`.

### 4.4 `break` leaves only the innermost loop

```java
for (int outer = 1; outer <= 2; outer++) {
    for (int inner = 1; inner <= 3; inner++) {
        if (inner == 2) {
            break;
        }
        System.out.println("innerOnly=" + outer + "," + inner);
    }
}
```

The Verified program prints `innerOnly=1,1` and `innerOnly=2,1`. Each `break` ends the inner loop, and the outer loop carries on.

### 4.5 `break` inside a `switch` inside a loop

A `switch` statement is also a `break` target. Inside a colon `switch`, `break` ends the `switch` and leaves the surrounding loop running:

```java
for (int code = 0; code < 3; code++) {
    switch (code) {
        case 1:
            System.out.println("switch=one");
            break;
        default:
            System.out.println("switch=other " + code);
            break;
    }
}
```

All three iterations run. To leave the loop from inside the `switch`, use a labeled `break` or move the decision outside the `switch`.

`continue` is different. A `switch` is not a `continue` target, so `continue` inside a `switch` that sits in a loop continues that loop.

### 4.6 Labels

A **label** is an identifier followed by a colon placed before a statement (JLS §14.7). The label names that statement so a `break` or `continue` inside it can refer to it.

```java
int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
int rowFound = -1;
search:
for (int r = 0; r < grid.length; r++) {
    for (int c = 0; c < grid[r].length; c++) {
        if (grid[r][c] == target) {
            rowFound = r;
            break search;
        }
    }
}
```

`break search` ends the outer loop immediately. With `target=5`, the Verified program reports `rowFound=1`.

A labeled `continue` moves to the next iteration of the labeled loop:

```java
rows:
for (int[] row : grid) {
    for (int cell : row) {
        if (cell == 5) {
            continue rows;
        }
    }
    System.out.println("cleanRow=" + row[0]);
}
```

The row containing `5` is abandoned, so only `cleanRow=1` and `cleanRow=7` appear.

Rules for labels:

- A label is visible only inside the statement it labels.
- A labeled `break` may target any enclosing labeled statement, including a plain block.
- A labeled `continue` must target an enclosing loop.
- The same label name cannot be reused inside its own scope.
- The label must be attached directly to the loop for `continue` to target that loop.

### 4.7 Labels as a last resort

Labels make control jump across several levels, which readers can miss. Two alternatives are often clearer.

A helper method with `return`:

```java
static int findInGrid(int[][] grid, int target) {
    for (int[] row : grid) {
        for (int cell : row) {
            if (cell == target) {
                return cell;
            }
        }
    }
    return -1;
}
```

`return` leaves every loop and the method together. The method name also documents what the search does. This demo returns the matched value or `-1`. A real search usually returns a position or a `boolean`, so that a legitimate `-1` cell is not confused with “not found”.

A flag checked by the outer loop:

```java
boolean done = false;
for (int r = 0; r < grid.length && !done; r++) {
    for (int c = 0; c < grid[r].length; c++) {
        if (grid[r][c] == target) {
            done = true;
            break;
        }
    }
}
```

The flag works, but it adds state that both loops must respect. Prefer a helper method for searches. Keep a label for short, self-contained nested loops where extracting a method would add more clutter than it removes.

### 4.8 `break`, `continue`, and `return` compared

| Statement | Effect | Where execution goes next |
|-----------|--------|---------------------------|
| `break` | Ends the innermost loop or `switch` | After that statement |
| `continue` | Ends the current iteration | The loop's next test or update |
| `break label` | Ends the labeled statement | After that statement |
| `continue label` | Ends the current iteration of the labeled loop | That loop's next test or update |
| `return` | Ends the method | The caller |

## 5. Mechanism and Execution Flow

For the search loop with `target=5`:

1. `i` is `0`. `values[0]` is `3`, so the `if` is skipped.
2. The update sets `i` to `1`, and `i < values.length` is `true`.
3. `values[1]` is `5`. `found` becomes `1`.
4. `break` completes the body abruptly. The `for` statement handles that by completing normally, without running the update.
5. Execution continues after the loop.

```mermaid
flowchart TD
  test{"Loop condition"} -->|true| body["Run body"]
  test -->|false| after["After loop"]
  body -->|normal end| update["Update step in a for loop"]
  body -->|continue| update
  body -->|break| after
  update --> test
```

The diagram shows a classic `for` loop. `continue` rejoins the normal path at the update step. `break` leaves the loop entirely. In a `while` loop there is no separate update step, so `continue` goes straight back to the condition.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`break`** | Ends an enclosing loop or `switch` statement, or a labeled enclosing statement |
| **`continue`** | Ends the current iteration of a loop |
| **Label** | A name attached to a statement with `name:` |
| **Break target** | The statement that a `break` ends |
| **Continue target** | The loop whose iteration a `continue` ends |
| **Iteration statement** | A `while`, `do`, or `for` statement |
| **Flag** | A boolean variable that records whether something has happened |

## 7. Syntax and Language Rules

```java
break;
break label;
continue;
continue label;

label:
for (...) {
    ...
}
```

- An unlabeled `break` needs an enclosing loop or `switch` statement.
- An unlabeled `continue` needs an enclosing loop.
- A labeled `break` needs an enclosing statement with that label.
- A labeled `continue` needs an enclosing loop with that label.
- `break` and `continue` cannot jump out of a `switch` expression or a method to a target outside it.
- A statement directly after `break` or `continue` in the same block is unreachable.
- Java reserves the keyword `goto` but has no `goto` statement.

## 8. Step-by-Step Examples

### 8.1 Verified program: searching, skipping, and labels

File: [`examples/03-control-flow/09-break-continue-labels/BreakContinueLabels.java`](../examples/03-control-flow/09-break-continue-labels/BreakContinueLabels.java)

```bash
javac BreakContinueLabels.java
java BreakContinueLabels
java BreakContinueLabels 99
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
target=5
check=0
check=1
found=1
positiveSum=13
oddCount=3
innerOnly=1,1
innerOnly=2,1
switch=other 0
switch=one
switch=other 2
rowFound=1
cleanRow=1
cleanRow=7
methodFound=5
flagDone=true
```

**Verified, argument `99`:**

```text
target=99
check=0
check=1
check=2
check=3
found=-1
positiveSum=13
oddCount=3
innerOnly=1,1
innerOnly=2,1
switch=other 0
switch=one
switch=other 2
rowFound=-1
cleanRow=1
cleanRow=7
methodFound=-1
flagDone=false
```

Reading the important results:

- With `99`, no `break` fires, so all four indexes are checked.
- `innerOnly` appears once for each outer iteration.
- `rowFound`, `methodFound`, and `flagDone` search the same grid in three ways and each report a different kind of result.

### 8.2 Verified compile failure: `break` outside a loop or `switch`

File: [`examples/03-control-flow/09-break-continue-labels/BrokenBreakOutside.java`](../examples/03-control-flow/09-break-continue-labels/BrokenBreakOutside.java)

```text
BrokenBreakOutside.java:11: error: break outside switch or loop
            break;
            ^
1 error
```

An `if` statement is not a target for an unlabeled `break`.

### 8.3 Verified compile failure: `continue` in a `switch` with no loop

File: [`examples/03-control-flow/09-break-continue-labels/BrokenContinueInSwitch.java`](../examples/03-control-flow/09-break-continue-labels/BrokenContinueInSwitch.java)

```text
BrokenContinueInSwitch.java:11: error: continue outside of loop
                continue;
                ^
1 error
```

### 8.4 Verified compile failure: undefined label

File: [`examples/03-control-flow/09-break-continue-labels/BrokenUndefinedLabel.java`](../examples/03-control-flow/09-break-continue-labels/BrokenUndefinedLabel.java)

```text
BrokenUndefinedLabel.java:12: error: undefined label: outr
            break outr;
            ^
1 error
```

### 8.5 Verified compile failure: `continue` to a block label

File: [`examples/03-control-flow/09-break-continue-labels/BrokenContinueBlockLabel.java`](../examples/03-control-flow/09-break-continue-labels/BrokenContinueBlockLabel.java)

```text
BrokenContinueBlockLabel.java:12: error: not a loop label: block
                continue block;
                ^
1 error
```

### 8.6 Verified compile failure: code after `break`

File: [`examples/03-control-flow/09-break-continue-labels/BrokenAfterBreak.java`](../examples/03-control-flow/09-break-continue-labels/BrokenAfterBreak.java)

```text
BrokenAfterBreak.java:12: error: unreachable statement
            System.out.println(i);
            ^
1 error
```

### 8.7 Leaving a loop from inside a `switch` (Illustrative)

```java
commands:
for (String command : input) {
    switch (command) {
        case "quit":
            break commands;
        default:
            System.out.println(command);
            break;
    }
}
```

`break commands` ends the loop. The plain `break` ends only the `switch`.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `break` exits all nested loops | It exits only the innermost loop or `switch` |
| `break` inside a `switch` ends the surrounding loop | It ends the `switch` |
| `continue` skips the `for` update | The `for` update still runs |
| `continue` in a `while` loop runs the rest of the body | The rest of the body is skipped |
| An unlabeled `break` can exit an `if` | `if` is not a target for an unlabeled `break` |
| A label is a `goto` destination | A label only names an enclosing statement |
| `continue label` works on any labeled statement | The target must be a loop |

## 10. Edge Cases and Limitations

- A `break` inside a `try` block with a `finally` clause runs that `finally` clause before leaving. Module 14 teaches `try` and `finally`.
- A label may share a name with a variable, because labels live in their own namespace. Avoid doing so for readability.
- If a blank statement or another statement sits between a label and a loop, the label belongs to that other statement.
- An unlabeled `break` inside an arrow `switch` statement's block ends that `switch` statement.
- `break` cannot be used to leave a `switch` expression. Use `yield` to produce its value.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Stop one loop early | `break` | Direct and familiar |
| Skip an item | `continue` or an `if` around the work | `continue` reduces nesting; `if` is simpler for one line |
| Leave nested loops with a result | helper method and `return` | Names the task and avoids labels |
| Leave short nested loops in place | labeled `break` | Compact when the loops are small |
| Stop nested loops without a label or method | flag | Explicit, but adds bookkeeping |

One or two exits in a loop are easy to follow. Many scattered `break` and `continue` statements usually mean the loop body should be split up.

## 12. Language Comparisons

| Topic | Java | C# | Go | Python |
|-------|------|----|----|--------|
| `break` / `continue` | yes | yes | yes | yes |
| Labeled `break` | yes | no; `goto` exists | yes | no |
| `break` in `switch` inside a loop | ends the `switch` | ends the `switch` | ends the `switch` | `break` in a `match` case leaves the loop |

See [Java vs Go](../appendix/java-vs-go.md) and [Java vs C#](../appendix/java-vs-csharp.md).

## 13. Real-World Use Cases

- Stopping a search at the first match
- Skipping blank or invalid input lines
- Ending a command loop when the user quits
- Abandoning a row of data that fails validation
- Finding a position in a grid

## 14. Revision and Mastery

Track B recap:

- `break` ends the innermost loop or `switch`. `continue` ends the current iteration.
- `continue` in a `for` loop still runs the update. In a `while` loop it goes to the condition.
- Labeled forms target an enclosing labeled statement.
- Prefer a helper method for nested searches.

Mastery checks:

1. Why can `continue` cause an infinite `while` loop but rarely an infinite `for` loop?
2. What does `break` do inside a colon `switch` that is inside a loop?
3. Why is `continue label` rejected when `label` names a plain block?

## 15. Exercises

### Beginner

1. Write a loop that prints numbers from 1 upward and stops at 5 using `break`.
2. Write a loop that prints the numbers 1 through 10 except 4.
3. What does this print? `for (int i = 0; i < 5; i++) { if (i == 2) continue; if (i == 4) break; System.out.println(i); }`
4. Why does `if (ready) { break; }` fail when it is not inside a loop or `switch`?

### Intermediate

5. Fix this loop: `int i = 0; while (i < 5) { if (i == 2) { continue; } System.out.println(i); i++; }`
6. Find the first negative number in an `int[]` and stop searching.
7. Explain why a `break` inside a `switch` does not end the enclosing loop.
8. Rewrite a `continue` that skips negative values as an `if` without `continue`.

### Advanced

9. Use a labeled `break` to find the first pair `(a, b)` with `a * b == 12` for `a` and `b` from 1 to 9.
10. Rewrite exercise 9 as a helper method and compare readability.
11. What happens if `continue` appears inside a `switch` that is inside a `for` loop?

## 16. Interview Questions

1. **What is the difference between `break` and `continue`?** `break` ends the loop. `continue` ends only the current iteration.
2. **Does `continue` run the update of a `for` loop?** Yes.
3. **How do you break out of nested loops?** Use a labeled `break`, return from a helper method, or check a flag.
4. **Does Java have `goto`?** `goto` is a reserved keyword, but Java has no `goto` statement.
5. **Can `continue` be used in a `switch`?** Only if that `switch` is inside a loop, in which case it continues the loop.

## 17. Solutions and Discussion

1. `for (int i = 1; ; i++) { System.out.println(i); if (i == 5) { break; } }` A plain `i <= 5` condition is simpler here; `break` earns its place when the stop depends on data.
2. `for (int i = 1; i <= 10; i++) { if (i == 4) { continue; } System.out.println(i); }` `continue` skips the print for 4 and the update still advances `i`.
3. `0`, `1`, and `3`. `2` is skipped and `4` ends the loop.
4. An unlabeled `break` needs an enclosing loop or `switch` statement.
5. Use a `for` loop so the update always runs: `for (int i = 0; i < 5; i++) { if (i == 2) { continue; } System.out.println(i); }`
6. `for (int v : values) { if (v < 0) { System.out.println(v); break; } }` `break` stops after the first match.
7. The `switch` statement is the innermost `break` target.
8. `if (v >= 0) { /* work */ }` Both forms are equivalent for a short body.
9. `outer: for (int a = 1; a <= 9; a++) { for (int b = 1; b <= 9; b++) { if (a * b == 12) { System.out.println(a + "," + b); break outer; } } }` This prints `2,6`.
10. `static void printPair() { for (int a = 1; a <= 9; a++) { for (int b = 1; b <= 9; b++) { if (a * b == 12) { System.out.println(a + "," + b); return; } } } }` The method removes the label and gives the search a name.
11. The rest of the `switch` and of the loop body is skipped, the `for` update runs, and the next iteration begins.

## 18. Chapter Summary

- `break` ends the innermost loop or `switch` statement.
- `continue` skips the rest of the current iteration.
- In a `while` loop, update the counter before `continue`.
- Labels let `break` and `continue` target an outer statement.
- Prefer helper methods to labels for nested searches.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Pattern matching in `switch` | [10-pattern-matching-in-switch-intro.md](10-pattern-matching-in-switch-intro.md) |
| Methods and `return` | Module 04 |
| `try` and `finally` | Module 14 |

Next: [10-pattern-matching-in-switch-intro.md](10-pattern-matching-in-switch-intro.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.7 Labeled Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.7)
- [JLS §14.15 The `break` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.15)
- [JLS §14.16 The `continue` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.16)
- [JLS §14.12.1 Abrupt Completion of `while` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.12.1)
- [JLS §14.14.1.3 Abrupt Completion of `for` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.14.1.3)
- [JLS §3.9 Keywords](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.9)
- [Module 03 Chapter 07 — For Loops](07-for-loops.md)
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

- Performance → `break` and `continue` are ordinary control transfers with no separate cost model to teach here.
- Security → no security-specific behavior in these constructs.
