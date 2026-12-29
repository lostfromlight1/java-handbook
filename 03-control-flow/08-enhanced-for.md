# Enhanced for

> **Status:** Completed  
> **Module:** 03 — Control Flow  
> **Chapter:** 08 — Enhanced for  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/03-control-flow/08-enhanced-for/EnhancedFor.java` compiled and ran with no arguments and with arguments `Ada Grace`. `BrokenForEachString.java`, `BrokenForEachType.java`, and `BrokenFinalForEach.java` produced the recorded `javac` errors. `NullForEachArray.java` compiled and then threw the recorded `NullPointerException`. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Create a small array and read its elements by index.
- Write an **enhanced `for`** loop that visits every element of an array.
- Explain what the loop variable holds on each iteration.
- Explain why reassigning the loop variable leaves the array unchanged.
- Use `var` and `final` on the loop variable.
- Walk an array of arrays with nested enhanced `for` loops.
- Recognize that collections can be walked the same way.
- Decide when an index loop is the better tool.

## 2. Prerequisites

- [07-for-loops.md](07-for-loops.md) — the classic `for` loop and loop variable scope
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — assignment conversion
- [../02-java-fundamentals/09-var-and-type-inference.md](../02-java-fundamentals/09-var-and-type-inference.md) — `var`
- [../02-java-fundamentals/13-wrapper-types-and-boxing.md](../02-java-fundamentals/13-wrapper-types-and-boxing.md) — unboxing

Refreshers used here:

- A classic `for` loop counts with an index: `for (int i = 0; i < n; i++)`.
- An `int` value can be assigned to a `long`. A `String` cannot be assigned to an `int`.
- Assigning an `Integer` to an `int` unboxes it. A `null` `Integer` fails with `NullPointerException`.
- `main` receives `String[] args`, the command-line arguments.

## 3. Why This Concept Exists

Many loops do one simple thing: look at every element of a sequence. With an index loop, that intent is buried in bookkeeping:

```java
for (int i = 0; i < scores.length; i++) {
    System.out.println(scores[i]);
}
```

The index `i` exists only to reach each element. It can start at the wrong place, stop one too late, or be confused with another index in a nested loop.

The enhanced `for` statement says the intent directly:

```java
for (int score : scores) {
    System.out.println(score);
}
```

There is no index to get wrong. The trade-off is that the loop gives up access to the position.

## 4. Conceptual Explanation

### 4.1 Arrays in brief

An **array** is a fixed-length sequence of elements of one type. Module 11 covers arrays in depth. This chapter needs the basics:

```java
int[] scores = {70, 85, 90};
int first = scores[0];      // 70
int count = scores.length;  // 3
scores[1] = 88;             // replace the second element
```

- `int[]` is the type “array of `int`”.
- Indexes run from `0` to `length - 1`.
- `length` is a field on arrays, written without parentheses. `String` uses the method `length()`.
- An index outside the valid range fails at run time with `ArrayIndexOutOfBoundsException`.

### 4.2 The enhanced `for` statement

JLS §14.14.2 defines the enhanced `for` statement. Programmers often call it a **for-each** loop.

```java
for (int score : scores) {
    System.out.println("score=" + score);
}
```

Read the colon as “in”: for each `int score` in `scores`. On each iteration, Java assigns the next element to `score` and runs the body. Elements of an array are visited from index `0` upward.

The Verified program prints `score=70`, `score=85`, and `score=90` and accumulates `total=245`.

### 4.3 What can be walked

The expression after the colon must be an array or an `Iterable`. An **`Iterable`** is an object that can hand out its elements one at a time. Collections such as lists are `Iterable`.

A `String` is neither, so `for (char c : "abc")` does not compile. Convert it to an array first:

```java
for (char letter : "abc".toCharArray()) {
    System.out.println("letter=" + letter);
}
```

`toCharArray()` returns a new `char[]` holding the string's characters.

### 4.4 The loop variable is a copy

On each iteration the loop variable receives the value of the current element. Assigning a new value to that variable changes only the variable:

```java
for (int score : scores) {
    score = 0;
}
```

The Verified program shows `afterReassign=70`. The array is untouched. To replace elements, use an index loop:

```java
for (int i = 0; i < scores.length; i++) {
    scores[i] += 5;
}
```

After that loop, `scores[0]` is `75`.

For reference elements, the copy is a copy of the reference. The loop variable and the array element point to the same object. Changing that object's contents is visible through the array. Section 4.7 shows this with an array of arrays.

### 4.5 Choosing the loop variable type

Each element must be assignable to the loop variable.

| Source | Loop variable | Result |
|--------|---------------|--------|
| `int[]` | `int` | works |
| `int[]` | `long` | works; each value widens |
| `Integer[]` | `int` | works; each value unboxes |
| `String[]` | `int` | compile error |
| `long[]` | `int` | compile error; narrowing needs a cast |

The Verified program sums the updated scores into a `long` and prints `wide=260`. It also unboxes an `Integer[]` into `boxedSum=9`.

### 4.6 `var` and `final`

`var` infers the element type:

```java
int max = scores[0];
for (var score : scores) { // score is int
    if (score > max) {
        max = score;
    }
}
```

`final` prevents reassigning the loop variable inside the body. Each iteration still receives a fresh value, because each iteration has its own variable:

```java
for (final char letter : "abc".toCharArray()) {
    System.out.println("letter=" + letter);
}
```

This differs from the classic `for` loop, where a `final` counter cannot be incremented.

### 4.7 Arrays of arrays

`int[][]` is an array whose elements are `int[]` arrays. Nest two loops to visit every cell:

```java
int[][] grid = {{1, 2}, {3, 4}};
for (int[] row : grid) {
    row[0] *= 10;
    for (int cell : row) {
        System.out.println("cell=" + cell);
    }
}
```

`row` refers to the same row array stored in `grid`, so `row[0] *= 10` changes `grid` itself. The Verified program prints `cell=10`, `cell=2`, `cell=30`, and `cell=4`. Reassigning `row` itself would not replace the row in `grid`.

### 4.8 Empty and `null` sources

An empty array runs the body zero times. The Verified program reports `emptyVisits=0`.

A `null` array fails with `NullPointerException` before the first iteration. Prefer an empty array to represent “no elements”.

### 4.9 The source is evaluated once

The expression after the colon is evaluated a single time, before the loop starts. In the Verified program, `for (int value : source())` prints `source=called` once and then visits both elements.

If the body reassigns the variable that named the array, the loop keeps walking the original array:

```java
int[] values = {1, 2, 3};
for (int v : values) {
    values = new int[] {9};
    System.out.println(v); // 1, 2, 3
}
```

### 4.10 Collections

The same syntax walks collections:

```java
List<String> names = List.of("Linus", "Margaret");
for (String name : names) {
    System.out.println("name=" + name);
}
```

`List<String>` is a list whose elements are `String` values. `List.of` creates a small list that cannot be changed. The `import java.util.List;` line at the top of the example file makes the short name `List` available. Module 12 teaches collections.

For an `Iterable`, the enhanced `for` asks the object for an **iterator**, a helper that steps through the elements. Adding or removing elements of many collections while walking them this way can fail with `ConcurrentModificationException`. Module 12 covers that rule.

### 4.11 When to use an index loop

Use a classic `for` loop when you need to:

- replace array elements
- know the current position
- walk backward or skip elements
- walk two arrays in step
- visit only part of an array

Otherwise, the enhanced `for` is usually the clearer choice.

## 5. Mechanism and Execution Flow

JLS §14.14.2 gives the meaning of an enhanced `for` over an array by translating it into a classic `for` loop. For `for (int score : scores) { body }`, the translation is approximately:

```java
int[] hidden = scores;
for (int index = 0; index < hidden.length; index++) {
    int score = hidden[index];
    // body
}
```

1. Evaluate `scores` once and keep that array.
2. Check whether `index` is below the array's length.
3. Copy `hidden[index]` into a new `score` variable.
4. Run the body.
5. Advance `index` and repeat.

```mermaid
flowchart TD
  src["Evaluate source once"] --> more{"More elements?"}
  more -->|yes| copy["Assign next element to loop variable"]
  copy --> body["Run body"]
  body --> more
  more -->|no| done["Continue after loop"]
```

The diagram shows why the source is evaluated once and why the loop variable is a separate copy. The assignment into the loop variable happens at the start of every iteration.

For an `Iterable`, the translation uses an iterator instead of an index:

```java
for (Iterator<String> it = names.iterator(); it.hasNext(); ) {
    String name = it.next();
    // body
}
```

`hasNext()` asks whether another element exists, and `next()` returns it.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Array** | A fixed-length indexed sequence of elements of one type |
| **Element** | One value stored in an array or collection |
| **Enhanced `for`** | The `for (Type x : source)` loop, also called for-each |
| **Loop variable** | The local that receives each element in turn |
| **Source** | The expression after the colon |
| **`Iterable`** | An object that can supply its elements one at a time |
| **Iterator** | A helper object that steps through an `Iterable` |

## 7. Syntax and Language Rules

```java
for (Type element : source) {
    // body
}
```

- `source` must be an array or an `Iterable`.
- The header declares exactly one variable and gives it no initializer.
- The element type must be assignable to the loop variable's type.
- `var` infers the element type. `final` is allowed.
- The loop variable is scoped to the loop body.
- A `null` source throws `NullPointerException`.
- An enhanced `for` can always complete normally for reachability purposes, so code after it is reachable (JLS §14.22).
- An assignment inside the body is not definite after the loop, because the source might be empty.

## 8. Step-by-Step Examples

### 8.1 Verified program: walking arrays and a list

File: [`examples/03-control-flow/08-enhanced-for/EnhancedFor.java`](../examples/03-control-flow/08-enhanced-for/EnhancedFor.java)

```bash
javac EnhancedFor.java
java EnhancedFor
java EnhancedFor Ada Grace
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
score=70
score=85
score=90
total=245
afterReassign=70
afterIndexUpdate=75
max=95
letter=a
letter=b
letter=c
wide=260
emptyVisits=0
source=called
fromSource=1
fromSource=2
cell=10
cell=2
cell=30
cell=4
name=Linus
name=Margaret
boxedSum=9
```

**Verified, arguments `Ada Grace`:**

```text
score=70
score=85
score=90
total=245
afterReassign=70
afterIndexUpdate=75
max=95
letter=a
letter=b
letter=c
wide=260
emptyVisits=0
source=called
fromSource=1
fromSource=2
arg=Ada
arg=Grace
cell=10
cell=2
cell=30
cell=4
name=Linus
name=Margaret
boxedSum=9
```

Reading the important results:

- `afterReassign=70` proves the loop variable is a copy.
- `max=95` is the largest score after each was raised by 5.
- `wide=260` is 75 + 90 + 95.
- With no arguments, `args` is empty and no `arg=` line appears.
- `cell=10` and `cell=30` show that changing a row's contents changes `grid`.

### 8.2 Verified compile failure: walking a `String`

File: [`examples/03-control-flow/08-enhanced-for/BrokenForEachString.java`](../examples/03-control-flow/08-enhanced-for/BrokenForEachString.java)

```text
BrokenForEachString.java:10: error: for-each not applicable to expression type
        for (char c : "abc") {
                      ^
  required: array or java.lang.Iterable
  found:    String
1 error
```

### 8.3 Verified compile failure: incompatible loop variable

File: [`examples/03-control-flow/08-enhanced-for/BrokenForEachType.java`](../examples/03-control-flow/08-enhanced-for/BrokenForEachType.java)

```text
BrokenForEachType.java:11: error: incompatible types: String cannot be converted to int
        for (int name : names) {
                        ^
1 error
```

### 8.4 Verified compile failure: reassigning a `final` loop variable

File: [`examples/03-control-flow/08-enhanced-for/BrokenFinalForEach.java`](../examples/03-control-flow/08-enhanced-for/BrokenFinalForEach.java)

```text
BrokenFinalForEach.java:11: error: variable value might already have been assigned
            value = 0;
            ^
1 error
```

The loop has already given `value` its element, so a second assignment to the `final` variable is rejected.

### 8.5 Verified runtime failure: `null` array

File: [`examples/03-control-flow/08-enhanced-for/NullForEachArray.java`](../examples/03-control-flow/08-enhanced-for/NullForEachArray.java)

```text
Exception in thread "main" java.lang.NullPointerException: Cannot read the array length because "<local2>" is null
	at NullForEachArray.main(NullForEachArray.java:12)
```

The message is a HotSpot diagnostic. It reflects the translated loop reading the array's length.

### 8.6 Counting matches (Illustrative)

```java
int passing = 0;
for (int score : scores) {
    if (score >= 80) {
        passing++;
    }
}
```

This loop only reads elements, so the enhanced `for` fits well.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Assigning to the loop variable updates the array | The loop variable is a separate copy |
| For-each can walk a `String` directly | Use `toCharArray()` or an index loop |
| A `null` array is treated as empty | A `null` array throws `NullPointerException` |
| `final` cannot be used on a for-each variable | It can; each iteration has its own variable |
| The source expression runs on every iteration | It runs once |
| For-each gives access to the index | Use a classic `for` loop for positions |
| Objects in an array are copied deeply | Only the reference is copied |

## 10. Edge Cases and Limitations

- Unboxing a `null` element from an `Integer[]` into an `int` loop variable throws `NullPointerException` on that iteration.
- If the body changes a later array element through an index, a later iteration sees the changed value, because each element is read when its turn comes.
- `toCharArray()` allocates a new array. For a single pass over a very long string, an index loop with `charAt` avoids that copy.
- The enhanced `for` visits elements in order and, unless stopped early with `break` or `return`, visits all of them.
- Java 21 does not allow an unnamed `_` loop variable without preview features enabled.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Read every element | enhanced `for` | Short and free of index errors |
| Replace elements | classic `for` | Needs the index to write back |
| Report a position | classic `for` | The index is the answer |
| Reverse or partial traversal | classic `for` | Controls start, end, and step |
| Walk an `Iterable` collection | enhanced `for` | Works for any `Iterable` |

Keeping a manual counter inside an enhanced `for` to recover the index usually signals that a classic `for` loop would be clearer.

## 12. Language Comparisons

| Topic | Java | C# | Go | Python |
|-------|------|----|----|--------|
| Syntax | `for (T x : xs)` | `foreach (var x in xs)` | `for _, x := range xs` | `for x in xs` |
| Index available | no | no | yes | with `enumerate` |
| Walk a string directly | no | yes | yes, by rune | yes |

See [Java vs C#](../appendix/java-vs-csharp.md) and [Java vs Go](../appendix/java-vs-go.md).

## 13. Real-World Use Cases

- Summing or averaging measurements
- Printing every command-line argument
- Validating each item in a batch
- Finding the largest value in a data set
- Visiting every cell of a grid

## 14. Revision and Mastery

Track B recap:

- Enhanced `for` works on arrays and `Iterable` objects.
- The source is evaluated once. Each iteration assigns the next element to the loop variable.
- Reassigning the loop variable does not change the source.
- Arrays translate to an index loop. `Iterable` sources translate to an iterator loop.
- Use a classic `for` when position or replacement matters.

Mastery checks:

1. Why does `for (int x : xs) { x++; }` leave `xs` unchanged?
2. Why does `for (int[] row : grid) { row[0] = 0; }` change `grid`?
3. What happens when the source is `null`?

## 15. Exercises

### Beginner

1. Write an enhanced `for` loop that prints each element of `String[] colors`.
2. Compute the sum of an `int[]` with an enhanced `for`.
3. Why does `for (char c : word)` fail when `word` is a `String`?
4. What type does `var x` have in `for (var x : new double[] {1.5})`?

### Intermediate

5. Rewrite this so the array is doubled: `for (int v : values) { v *= 2; }`
6. Count how many elements of a `String[]` are longer than 3 characters.
7. Explain why `for (int v : boxed)` can fail when `boxed` is an `Integer[]`.
8. Print every element of an `int[][]` grid.

### Advanced

9. Write the classic `for` translation of `for (String s : names)` where `names` is a `String[]`.
10. What does this print? `int[] a = {1, 2}; for (int x : a) { a[1] = 5; System.out.println(x); }`
11. Give two tasks where an enhanced `for` is the wrong choice and explain why.

## 16. Interview Questions

1. **What can an enhanced `for` iterate over?** Arrays and `Iterable` objects.
2. **Can you modify an array through the for-each variable?** Reassigning the variable does not modify the array. Mutating an object it refers to does affect that object.
3. **How is an enhanced `for` over an array implemented in the language rules?** As a translation to an indexed `for` loop.
4. **What is the main limitation of for-each?** It provides no index and always traverses forward.
5. **What happens with a `null` source?** A `NullPointerException` is thrown.

## 17. Solutions and Discussion

1. `for (String color : colors) { System.out.println(color); }` Each element is bound to `color` in order.
2. `int sum = 0; for (int v : values) { sum += v; }` The accumulator stays outside the loop.
3. `String` is not an array or an `Iterable`. Use `word.toCharArray()`.
4. `double`, the array's element type.
5. `for (int i = 0; i < values.length; i++) { values[i] *= 2; }` Writing through the index changes the stored element.
6. `int count = 0; for (String s : words) { if (s.length() > 3) { count++; } }` The loop only reads elements, so no index is needed.
7. A `null` element cannot be unboxed into an `int`.
8. `for (int[] row : grid) { for (int cell : row) { System.out.println(cell); } }` The outer loop yields rows and the inner loop yields cells.
9. `String[] hidden = names; for (int i = 0; i < hidden.length; i++) { String s = hidden[i]; /* body */ }` `hidden` keeps the array evaluated once.
10. `1` then `5`. The second element is read after the first iteration changed it.
11. Reversing traversal needs control of direction. Comparing two arrays position by position needs a shared index.

## 18. Chapter Summary

- The enhanced `for` visits each element of an array or `Iterable` in order.
- The loop variable holds a copy of the current element.
- Use an index loop to replace elements or to know positions.
- `var` and `final` both work on the loop variable.
- An empty source runs zero times. A `null` source throws.
- Collections use the same syntax through an iterator.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `break`, `continue`, and labels | [09-break-continue-and-labels.md](09-break-continue-and-labels.md) |
| Arrays in depth | Module 11 |
| Collections and iterators | Module 12 |
| Generic types such as `List<String>` | Module 13 |

Next: [09-break-continue-and-labels.md](09-break-continue-and-labels.md)

## 20. References and Further Reading

- [JLS Java SE 21, §14.14.2 The enhanced `for` statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.14.2)
- [JLS §10 Arrays](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html)
- [JLS §14.22 Unreachable Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.22)
- [Java SE 21 API: `Iterable`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Iterable.html)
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

- Performance → the translation shows the cost is that of an ordinary loop; JVM details come later.
- Security → no security-specific behavior in this construct.
- Iterator details and collection modification → Module 12.
