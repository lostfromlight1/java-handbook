# Pass-by-Value

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 06 — Pass-by-Value  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/06-pass-by-value/PassByValue.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- State that Java passes every argument **by value**.
- Explain what value is copied for a primitive and what value is copied for a reference.
- Predict that reassigning a parameter leaves the caller's variable unchanged.
- Predict that changing an element of a shared array is visible to the caller.
- Explain why a swap method cannot exchange two caller variables.
- Return a new value when the caller needs an updated primitive or a different object.

## 2. Prerequisites

- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — parameters are copies
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — references and `String`
- [../03-control-flow/08-enhanced-for.md](../03-control-flow/08-enhanced-for.md) — arrays
- [04-varargs.md](04-varargs.md) — a passed array can be shared with the method

Refreshers used here:

- A parameter is a new variable created for one call.
- A primitive variable holds the value itself, such as the `int` `3`.
- A reference variable holds a reference to an object, or `null`. An array is an object. A `String` is an object.
- `String` is immutable. A method such as concatenation produces a different string.

## 3. Why This Concept Exists

A method receives input from its caller. The language has to say whether the method works on the caller's own variable or on a copy of the value.

Java always copies. The method receives the value of each argument and stores that value in a new parameter. This rule is called **pass-by-value**.

The rule is easy to see with an `int`. It is easier to misread with an array, because the copied value is a reference. The method and the caller can then see the same array. That sharing is still pass-by-value: the reference was copied, and reassigning the parameter does not reassign the caller's variable.

Knowing which changes escape a method is the difference between a safe helper and a surprising side effect.

## 4. Conceptual Explanation

### 4.1 The argument value is copied into the parameter

JLS §8.4.1: when a method is invoked, the values of the argument expressions initialize newly created parameter variables.

```java
static void bump(int count) {
    count = count + 1;
}
```

```java
int n = 1;
bump(n);
```

The call evaluates `n`, copies `1` into `count`, and runs the body. `count = count + 1` stores `2` in the parameter. The caller's `n` is a different variable, so it stays `1`.

The Verified program prints `insideBump=2` and then `afterBump=1`.

### 4.2 Pass-by-value is the only argument rule in Java

Some languages also offer pass-by-reference, where the parameter is another name for the caller's variable. Assigning to that parameter would change the caller's variable.

Java does not have that parameter mode. Every argument, primitive or reference, is passed by value. There is no `&` or `ref` form that makes a parameter an alias of a local variable.

### 4.3 A primitive copy is independent

For `int`, `double`, `boolean`, `char`, and the other primitives, the copied value is the primitive itself. After the call starts, the parameter and the caller's variable can change separately.

```java
n = bumped(n);
```

`bumped` returns `count + 1`. The caller stores that result back into `n`. The Verified program prints `afterReturn=2`. Returning the new value is how a method sends an updated primitive back to the caller.

### 4.4 A reference copy still refers to the same object

An array variable does not hold the elements. It holds a reference to the array object. Passing the array copies that reference into the parameter.

```java
static void fillFirst(int[] values) {
    values[0] = 9;
}
```

```java
int[] data = {1, 2};
fillFirst(data);
```

`values` and `data` are two variables that refer to one array. Writing `values[0]` changes that array. The Verified program prints `afterFill=9`.

This is the same sharing you already saw with two names:

```java
int[] first = {4, 5};
int[] second = first;
second[0] = 6;
```

The Verified program prints `alias=6`. A method parameter is another such name for the duration of the call.

### 4.5 Reassigning a reference parameter does not change the caller

Assignment replaces the reference stored in one variable. It does not rewrite every other variable that used to share that reference.

```java
static void replace(int[] values) {
    values = new int[] {7, 7};
}
```

Inside `replace`, `values` now refers to a new array. The caller's `data` still refers to the original array. The Verified program prints `insideReplace=7` and `afterReplace=9`. The `9` is still there because `fillFirst` changed the original array earlier, and `replace` did not replace `data`.

The same distinction applies to every reference parameter: changing the object can be visible; pointing the parameter at a different object is visible only inside the method.

### 4.6 Strings show reassignment without mutation

`String` is a reference type, and `String` objects are immutable. A method cannot change the characters of the caller's string by assigning to its parameter.

```java
static void rename(String text) {
    text = "Lin";
}
```

`text` starts as a copy of the reference stored in `name`. The assignment makes `text` refer to `"Lin"`. `name` still refers to `"Ada"`. The Verified program prints `insideRename=Lin` and `afterRename=Ada`.

If the caller wants the new text, the method should return it:

```java
static String renamed(String text) {
    return "Lin";
}
```

### 4.7 A swap method cannot exchange caller variables

```java
static void swap(int left, int right) {
    int temp = left;
    left = right;
    right = temp;
}
```

`swap(a, b)` copies `3` and `8` into the parameters, then swaps those copies. The Verified program prints `insideSwap=8,3` and `afterSwap=3,8`.

The same failure happens if the parameters are references. Swapping two array parameters swaps the copies of the references. The caller's variables keep their original references.

To exchange two values, return both results, or swap elements inside a shared array. Returning both values is the clearer choice for two primitives.

### 4.8 Mutation is a choice, not the meaning of pass-by-value

Pass-by-value does not forbid a method from changing an object. It says only that the parameter starts as a copy of the argument value.

A method that writes into a caller's array has a side effect. That can be appropriate for a buffer the caller owns. It is surprising when the method's name suggests it only computes a result. When the caller should keep the original data, copy the array or return a new one.

Aliasing inside collections is a later topic. The array case in this chapter is the same idea: two references, one object.

### 4.9 `null` is copied like any other reference

If the caller passes `null`, the parameter starts as `null`. Reassigning the parameter to a new array still leaves the caller's variable `null`. Reading an element through a `null` parameter throws `NullPointerException`, just as it would through the caller's variable.

## 5. Mechanism and Execution Flow

For `bump(n)` when `n` is `1`:

1. The caller evaluates `n` and obtains `1`.
2. Java creates the parameter `count` and stores `1` in it.
3. The body stores `2` in `count`.
4. The method returns.
5. `n` still holds `1`.

For `fillFirst(data)`:

1. The caller evaluates `data` and obtains a reference to the array.
2. Java creates `values` and stores a copy of that reference.
3. The body writes `9` into element `0` of the shared array.
4. The method returns.
5. `data` still holds the same reference, and element `0` is now `9`.

```mermaid
flowchart TD
  arg["Evaluate the argument"] --> copy["Copy the value into a new parameter"]
  copy --> kind{"Primitive or reference?"}
  kind -->|primitive| prim["Parameter holds its own number or boolean"]
  kind -->|reference| ref["Parameter holds a copy of the reference"]
  prim --> assignP["Assigning to the parameter changes only the parameter"]
  ref --> assignR["Assigning to the parameter changes only the parameter"]
  ref --> mutate["Writing an element changes the shared array"]
```

Follow the arrows from the top. Every call copies a value. The difference is what was copied. A primitive copy is independent. A reference copy can still reach the caller's object, but only until the parameter is pointed somewhere else.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Pass-by-value** | The parameter is initialized with a copy of the argument value |
| **Pass-by-reference** | A parameter mode, absent from Java, in which the parameter names the caller's variable |
| **Reference** | A value that identifies an object, or `null` |
| **Alias** | Two variables that refer to the same object |
| **Mutation** | Changing an object's contents, such as an array element |
| **Reassignment** | Storing a new value in a variable |

## 7. Syntax and Language Rules

- Argument values initialize new parameter variables (JLS §8.4.1).
- Java passes primitives and references by value.
- Assigning to a parameter changes that parameter only.
- If the copied value is a reference, the method can use it to change the shared object.
- Reassigning a reference parameter does not change the caller's variable.
- A method that should give the caller a new primitive or a new object returns that value.

## 8. Step-by-Step Examples

### 8.1 Verified program

File: [`examples/04-methods/06-pass-by-value/PassByValue.java`](../examples/04-methods/06-pass-by-value/PassByValue.java)

```bash
javac PassByValue.java
java PassByValue
```

**Verified output:**

```text
insideBump=2
afterBump=1
afterFill=9
insideReplace=7
afterReplace=9
insideRename=Lin
afterRename=Ada
insideSwap=8,3
afterSwap=3,8
afterReturn=2
alias=6
```

Reading the important results:

- `insideBump` and `afterBump` show that an `int` parameter is a separate copy.
- `afterFill=9` shows that an array element write is visible to the caller.
- `insideReplace=7` and `afterReplace=9` show that reassigning the array parameter left the caller's array in place.
- `afterRename=Ada` shows that reassigning a `String` parameter left the caller's variable unchanged.
- `afterSwap=3,8` shows that swapping parameters does not swap caller variables.
- `afterReturn=2` shows the caller storing a returned value.
- `alias=6` shows two variables referring to one array.

### 8.2 Returning a new array (Illustrative)

```java
static int[] withFirst(int[] values, int first) {
    int[] copy = new int[values.length];
    for (int i = 0; i < values.length; i++) {
        copy[i] = values[i];
    }
    copy[0] = first;
    return copy;
}
```

The caller keeps the original array and receives a different array. The method still receives a copy of the reference; it simply chooses not to write through that reference.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Saying Java passes objects by reference | Java copies the reference. Reassigning the parameter does not change the caller |
| Expecting `bump(n)` to change `n` | The parameter is a separate `int` |
| Expecting `replace(data)` to make `data` refer to the new array | Only the parameter is reassigned |
| Expecting `swap(a, b)` to exchange `a` and `b` | The method swaps its copies |
| Thinking a visible array change means pass-by-reference | The reference was copied, and the shared array was mutated |
| Assigning to a `String` parameter and expecting the caller's text to change | The parameter now refers to a different string |

## 10. Edge Cases and Limitations

- Passing `null` copies `null`. The method cannot make the caller's variable non-null by assigning to the parameter.
- A method can replace elements of a shared array and also leave the caller's variable pointing at that array.
- Immutable objects such as `String` cannot be changed through the copied reference. The method can only reassign its own parameter or return a new value.
- `final` parameters, taught in Chapter 02, prevent reassignment of the parameter. They do not freeze a shared array.
- Classes and their fields arrive in Module 06. The same copy rule will apply: the field can change, and reassigning the parameter cannot.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Return a new value | The caller sees the result in the return | The caller must store it |
| Mutate a shared array | Avoids building a new array | The caller's data changes as a side effect |
| Copy the array, then change the copy | The caller's array stays as it was | Extra memory and a loop |
| Swap by returning both values | Clear result | Java returns one value, so the pair needs an array or a later class |

Prefer returning a result when the method's job is to compute one. Mutate a caller's array only when the method's job is to update that array, and say so in the method name or comment.

## 12. Language Comparisons

| Language | Argument passing |
|----------|------------------|
| Java | Always pass-by-value. References are copied. |
| C++ | Can pass by value or by reference. A reference parameter can change the caller's variable. |
| Python | Names are bound to objects. Rebinding a parameter does not rebind the caller's name; mutating a shared mutable object is visible. |
| C# | Pass-by-value by default, with `ref` and `out` for other modes. |

The common Java interview trap is the phrase "objects are passed by reference." The accurate statement is that Java copies reference values.

## 13. Real-World Use Cases

- A helper that returns an incremented count instead of trying to update the caller's `int`
- A method that fills a caller-owned buffer and documents that side effect
- A method that returns a cleaned `String` because `String` cannot be edited in place
- Defensive copying before a method changes data the caller still needs

## 14. Revision and Mastery

Track B recap:

- Every argument is passed by value.
- A primitive parameter holds a copy of the primitive.
- A reference parameter holds a copy of the reference.
- Reassignment stays inside the method.
- Mutation of a shared object is visible to the caller.

Mastery checks:

1. After `int n = 1; bump(n);`, what is `n` if `bump` adds one to its parameter?
2. Why can `fillFirst(data)` change `data[0]` even though Java is pass-by-value?
3. Why does `replace(data)` leave `data` referring to the original array?

## 15. Exercises

### Beginner

1. What does Java copy when the argument is an `int`?
2. What does Java copy when the argument is an `int[]`?
3. After `int n = 4;` and a method that sets its `int` parameter to `0`, what is `n`?
4. Why does `rename` in this chapter leave `name` equal to `"Ada"`?

### Intermediate

5. `int[] data = {1, 2}; fillFirst(data);` What is `data[0]` after the call in this chapter?
6. Write a method that returns `count + 1` instead of trying to change the caller's variable.
7. Why does `swap(a, b)` fail to exchange two `int` variables?
8. Two variables refer to one array. If one writes `values[0] = 6`, what does the other read from index `0`?

### Advanced

9. A method receives an array, creates a new array, and assigns it to the parameter. What does the caller observe?
10. Why is "Java passes objects by reference" an inaccurate sentence?
11. How can a method give the caller a changed first element without modifying the caller's array?

## 16. Interview Questions

1. **Is Java pass-by-value or pass-by-reference?** Pass-by-value. The parameter receives a copy of the argument value.
2. **What is copied when an array is passed?** The reference to the array, not a copy of the elements.
3. **Can a method change the caller's `int` by assigning to its parameter?** No. The caller must use a returned value.
4. **Can a method change the caller's array contents?** Yes, by writing through the copied reference.
5. **Can a method make the caller's variable refer to a different array by assigning to the parameter?** No.

## 17. Solutions and Discussion

1. The `int` value itself. The parameter and the caller's variable then hold independent copies.
2. The reference to the array. Both variables can reach the same elements.
3. `4`. The assignment changed only the parameter.
4. `rename` assigns a new reference to its parameter. `name` still refers to `"Ada"`.
5. `9`. `fillFirst` writes through the shared reference.
6. `static int bumped(int count) { return count + 1; }` The caller writes `n = bumped(n);`.
7. The parameters are copies. Swapping them swaps the copies.
8. `6`. Both variables refer to the same array.
9. The caller still sees the original array. The new array is reachable only through the parameter, and only until the call ends.
10. Pass-by-reference would let assignment to the parameter change the caller's variable. Java assignment to a reference parameter does not do that.
11. Copy the array, change the copy, and return the copy. The caller's original array stays unchanged.

## 18. Chapter Summary

- Java passes every argument by value.
- Primitive parameters are independent copies.
- Reference parameters copy the reference, so the method can reach the same object.
- Reassigning a parameter never reassigns the caller's variable.
- Changing a shared array element is visible to the caller.
- Return a value when the caller needs an updated primitive or a different object.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Call stack and frames | Chapter 07 (`07-stack-frames-and-call-stack.md`) |
| Classes and fields | Module 06 |
| Aliasing in collections | Module 12 |

Next: Chapter 07 (`07-stack-frames-and-call-stack.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.1 Formal Parameters](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.1)
- [JLS §15.12.4.5 Create Frame, Synchronize, Transfer Control](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.5)
- [JLS §4.3.1 Objects](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.3.1)
- [Module 04 Chapter 02 — Parameters and Return Values](02-parameters-and-return-values.md)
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

- Performance → copying a reference is cheap; array-copy cost belongs with later performance chapters.
- Security → unintended mutation of caller data is noted here and revisited with contracts in Chapter 09.
