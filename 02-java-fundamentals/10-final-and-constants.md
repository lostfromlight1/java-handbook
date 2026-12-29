# final and Constants

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 10 — final and Constants  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/10-final-and-constants/FinalAndConstants.java` compiled and ran, and the eight broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. A supporting probe confirmed that a non-`final` `int` local holding `100` cannot be assigned to `byte`. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **`final` variable** and say that it may be assigned only once.
- Write `final` locals, including a **blank final** that is assigned later on every path before it is read.
- Declare **`final` fields**, including `static final` class constants and instance `final` fields assigned in a constructor.
- Name constants with the **`UPPER_SNAKE_CASE`** convention, and separate that convention from compiler rules.
- Distinguish a **constant variable** from an ordinary `final` variable, and predict when a `final int` may narrow to `byte`.
- Explain that `final` freezes the variable: a `final` reference still points at one object or array, and that object or array may still change.
- Read the `javac` messages for reassignment, `++`, unassigned blank finals, and a second assignment.

## 2. Prerequisites

- [01-identifiers-keywords-and-comments.md](01-identifiers-keywords-and-comments.md) — `final` is a reserved keyword; `UPPER_SNAKE` is a convention
- [02-primitive-types.md](02-primitive-types.md) — eight primitives; a fitting `int` constant may be assigned to `byte`
- [03-literals-and-variables.md](03-literals-and-variables.md) — locals versus fields; definite assignment of locals; field defaults
- [06-strings-introduction.md](06-strings-introduction.md) — `String` immutability
- [07-type-conversion-and-casting.md](07-type-conversion-and-casting.md) — constant narrowing versus variable narrowing
- [08-operators-and-expressions.md](08-operators-and-expressions.md) — assignment and `++`
- [09-var-and-type-inference.md](09-var-and-type-inference.md) — `final var`

Refreshers used here:

- A **variable** is named storage of a given type. A **local** lives in a method or block. A **field** lives on a class.
- `=` stores a value. After the first store, a later store is **assignment**.
- A local must be assigned before it is read. A field without an initializer receives a default value.
- `String` objects do not change their characters after construction.
- `++` adds 1 and stores the new value back in the variable.
- `byte small = 100;` compiles because `100` is a constant that fits. `byte small = max;` fails when `max` is an ordinary `int` variable.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- `final` is the modifier that means “assign this variable once.”
- A **static initializer** is a `static { ... }` block that runs when the class is initialized. Module 06 deepens class initialization. This chapter uses the block to assign a blank `final` static field.
- A **constructor** initializes a new object. It has the class name and no return type. `new Limit(10)` runs it. `this.max` means the current object’s `max` field. Module 06 teaches constructors in depth.
- An **array** is a fixed-length sequence. `scores[0] = 9` stores `9` in the first slot. Module 11 teaches arrays. Chapter 09 already used `new int[4]`.
- `new StringBuilder("Ja")` constructs a growable text object. `append` adds characters to that object. `System.out.println(builder)` prints the current text. Module 11 teaches `StringBuilder`.
- A **nested class** is a class declared inside another class. `static class Limit` is a nested class that `main` can construct without an outer object. Module 06 teaches nested classes.
- `args` is the command-line argument array from `main`. `args.length` is the number of arguments. Module 01 used that check. Section 8.10 uses it only as an Illustrative condition.

Immutability design, `final` classes, and `final` methods wait for later modules. This chapter freezes variables.

## 3. Why This Concept Exists

Many values should be chosen once and then trusted:

- a retry limit of `3`
- a language label `"Java"`
- a timeout computed during class startup
- an object’s identifier, stored when the object is constructed

Without a language rule, any later line can overwrite that value. The bug is often far from the original assignment, so the reader cannot see that the “limit” changed.

`final` is Java’s assign-once rule. JLS §4.12.4: a `final` variable may only be assigned to once. After that assignment, the variable always contains the same value.

That rule gives three practical benefits:

1. The compiler rejects a second assignment, including `++`.
2. A reader can treat the name as stable for the rest of its lifetime.
3. Some `final` primitives and `String`s become **constant variables**, which the compiler can treat as compile-time values.

`final` is a variable rule. It does not, by itself, freeze every object the variable can reach. Section 4.6 separates those two ideas.

## 4. Conceptual Explanation

### 4.1 A `final` variable may be assigned once

```java
final int max = 10;
```

`final` is a reserved keyword. It appears before the type, or before `var`. After `max` receives `10`, a later `max = 11;` is a compile-time error.

JLS §4.12.4 also says: it is a compile-time error if a `final` variable is assigned to unless it is definitely unassigned immediately prior to the assignment. The first assignment is legal when the variable does not yet have its once-only value. Every later assignment is illegal.

`++` and `--` assign a new value. They are illegal on a `final` variable. Chapter 08 already recorded that restriction; this chapter is the dedicated rule.

### 4.2 Blank finals assign later, still once

A **blank final** is a `final` variable whose declaration lacks an initializer:

```java
final int chosen;
chosen = 7;
```

The first assignment may happen after the declaration. The variable must still be assigned before it is read, and it may be assigned only once.

Blank finals are useful when the value depends on a decision:

```java
final int chosen;
if (args.length == 0) {
    chosen = 7;
} else {
    chosen = 8;
}
```

An `if` / `else` statement runs one block when the condition is `true` and the other block when it is `false`. Module 03 teaches `if`. The rule you need now: every path that reads `chosen` must assign it once, and no path may assign it twice.

[Chapter 11](11-scope-shadowing-and-blocks.md) deepens definite assignment. The local rule is already usable: a blank final is still a local, so an unassigned read fails to compile.

### 4.3 `final` locals, `final` fields, and `final var`

`final` applies to locals and to fields.

| Kind | Typical spelling | When the once-only value is stored |
|------|------------------|-------------------------------------|
| Local with initializer | `final int max = 10;` | in the declaration |
| Blank final local | `final int chosen; chosen = 7;` | later, before any read |
| Static field with initializer | `static final int MAX_ATTEMPTS = 3;` | when the class is initialized |
| Blank final static field | `static final int TIMEOUT_SECONDS;` plus a static initializer | in a static initializer of that class |
| Instance field with initializer | `final int max = 10;` | when the object is constructed |
| Blank final instance field | `final int max;` assigned in a constructor | by the end of every constructor |

`final var limit = 100;` is legal. Chapter 09 taught that `var` infers `int` from `100`. `final` still means the local cannot be assigned again.

A method parameter may also be declared `final`. Module 04 teaches methods. The meaning is the same local rule: the parameter name cannot be reassigned inside the method.

### 4.4 Fields: `static final` constants and instance `final` fields

Chapter 03 introduced fields and used `static` fields so `main` could read them without constructing an object. This chapter uses the same pattern.

A **class constant** is usually a `static final` field initialized with a stable value:

```java
static final int MAX_ATTEMPTS = 3;
static final String LANGUAGE = "Java";
```

`static` means there is one field for the class. `final` means that field is assigned once.

An **instance `final` field** belongs to one object. Two `Limit` objects can store two different `max` values, and each object’s `max` stays fixed after construction:

```java
Limit first = new Limit(10);
Limit second = new Limit(20);
```

JLS §8.3.1.2:

- A blank `final` class variable must be definitely assigned by a static initializer of the class that declares it.
- A blank `final` instance variable must be definitely assigned, and not definitely unassigned, at the end of every constructor of that class.

A non-`final` field may be left with a default and assigned later. A `final` field may not rely on that later assignment from an ordinary method. The once-only store has to happen during initialization.

### 4.5 Constants, constant variables, and naming

People use **constant** for a named value that is meant to stay fixed. Java has a stricter JLS term.

JLS §4.12.4: a **constant variable** is a `final` variable of primitive type or type `String` that is initialized with a **constant expression**.

JLS §15.29: a constant expression is built from literals, certain operators, casts to primitives or `String`, and names of other constant variables. `3`, `"Java"`, `MAX_ATTEMPTS * 2`, and `Integer.MAX_VALUE` are the kinds of expressions this chapter uses. A method call such as `Integer.parseInt("100")` is computed at run time, so it is not a constant expression.

| Declaration | Constant variable? | Why |
|-------------|--------------------|-----|
| `final int max = 10;` | yes | `final` `int` with a constant expression |
| `static final String LANGUAGE = "Java";` | yes | `final` `String` with a string literal |
| `static final int DOUBLE_MAX = MAX_ATTEMPTS * 2;` | yes | uses another constant variable |
| `final int max = Integer.parseInt("100");` | no | `parseInt` is not a constant expression |
| `final int[] scores = new int[2];` | no | an array is neither a primitive nor `String` |
| `int max = 10;` | no | the variable is not `final` |

Constant variables matter in this module because of narrowing. Chapter 07 taught that `byte small = 100;` compiles. The same narrowing works when the right-hand side is a constant variable whose value fits:

```java
final int max = 10;
byte small = max; // legal: max is a constant variable, and 10 fits in a byte
```

If `max` is an ordinary `int`, or a `final int` initialized by `parseInt`, the assignment needs a cast.

Chapter 01 already said `UPPER_SNAKE_CASE` is a convention. `static final int MAX_ATTEMPTS = 3;` follows that convention. `static final int maxAttempts = 3;` still compiles. Shared Java code uses `UPPER_SNAKE_CASE` for named constants so readers can spot them.

A blank `static final` assigned in a static initializer, such as `TIMEOUT_SECONDS`, is `final` and still not a constant variable: the initializer is a statement, not a constant expression in the declaration.

Interface fields are implicitly `static` and `final`. Module 05 teaches interfaces. `try`-with-resources variables are also implicitly `final`. Module 14 teaches that form.

### 4.6 `final` freezes the variable. The object may still change.

JLS §4.12.4: if a `final` variable holds a reference to an object, the state of the object may be changed by operations on the object, but the variable will always refer to the same object. Arrays are objects, so a `final` array variable may still have its slots changed.

```java
final int[] scores = new int[2];
scores[0] = 9;          // legal: the slot changes
scores = new int[3];    // illegal: the variable would point at a different array
```

The same split applies to a `final StringBuilder`. `append` changes the builder object. The local still refers to that same builder.

A `final String` looks more frozen because `String` itself is immutable. The `final` rule still only freezes the variable. A non-`final` `String` local can be pointed at a different `String`. A `final String` local cannot.

Immutability design, including types whose objects cannot change, is Modules 06 and 09. This chapter needs the variable rule and the reference-versus-object split.

### 4.7 Effectively final is a related later rule

A local that is never reassigned is **effectively final**, even without the `final` keyword. JLS §4.12.4 defines that term for capture by local classes and lambdas. Modules 06 and 16 teach capture. This chapter only needs the definition so the later term is not a surprise: if adding `final` would still compile, the local is effectively final.

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  declare["Declare a final variable"]
  hasInit{"Does the declaration include an initializer?"}
  firstStore["Store the once-only value"]
  blank["Blank final: wait for the first assignment"]
  readCheck{"Is the variable definitely assigned before a read?"}
  rejectRead["Compile error: might not have been initialized"]
  laterAssign{"Does later code assign the variable again?"}
  rejectAssign["Compile error: cannot assign a value to final variable"]
  stable["Later reads see the same variable value"]
  declare --> hasInit
  hasInit -->|yes| firstStore --> readCheck
  hasInit -->|no| blank --> readCheck
  readCheck -->|no| rejectRead
  readCheck -->|yes| laterAssign
  laterAssign -->|yes| rejectAssign
  laterAssign -->|no| stable
```

Read the diagram from top to bottom.

1. The compiler sees `final` on a local or field.
2. If the declaration has an initializer, that initializer is the first store.
3. If the declaration is blank, the first assignment must still happen once, on every path that reads the variable.
4. A read before that assignment fails, just as an unassigned local fails.
5. A second assignment fails, including `++`.
6. After the once-only store, later reads see that same variable value. For a reference, “same value” means the same object or array.

For fields, the first store happens during class initialization or construction. The Verified program’s static initializer assigns `TIMEOUT_SECONDS` before `main` runs. Each `new Limit(...)` assigns that object’s `max`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`final` variable** | Variable that may be assigned only once |
| **Blank final** | `final` variable whose declaration has no initializer |
| **Constant variable** | `final` primitive or `String` initialized with a constant expression |
| **Constant expression** | Expression whose primitive or `String` value can be determined at compile time |
| **Class constant** | Named `static final` value, usually written in `UPPER_SNAKE_CASE` |
| **Static initializer** | `static { ... }` block that runs when the class is initialized |
| **Constructor** | Initializer that runs when `new` creates an object |
| **Instance field** | Field stored separately in each object |
| **Effectively final** | Local or parameter that is never reassigned after it receives its value |
| **`UPPER_SNAKE_CASE`** | Naming convention for constants: capital letters and underscores |

## 7. Syntax and Language Rules

### 7.1 Local forms

```java
final int max = 10;
final var limit = 100;
final int chosen;
chosen = 7;
```

`final` comes before the type. One assignment. Then the name is stable.

### 7.2 Field forms

```java
static final int MAX_ATTEMPTS = 3;
static final int TIMEOUT_SECONDS;
static {
    TIMEOUT_SECONDS = 30;
}

static class Limit {
    final int max;
    Limit(int max) {
        this.max = max;
    }
}
```

A blank `final` static field cannot be assigned from `main`. JLS §8.3.1.2 requires a static initializer of the declaring class. A blank `final` instance field cannot be left for a later setter method. Every constructor must assign it.

### 7.3 What `final` does not allow

| Illegal action | Example |
|----------------|---------|
| Second assignment | `final int max = 3; max = 4;` |
| Increment | `final int n = 1; n++;` |
| Read a blank final too early | `final int chosen; System.out.println(chosen);` |
| Assign a blank final twice | `chosen = 7; chosen = 8;` |
| Leave a blank `final` static unassigned | `static final int LIMIT;` with no static initializer |
| Leave a blank `final` instance field unassigned | constructor that never stores `max` |
| Point a `final` array local at a new array | `scores = new int[3];` |

### 7.4 Names that look related and are later topics

- `final class` means the class cannot be subclassed. Module 07.
- `final` method means the method cannot be overridden. Module 07.
- `finally` is an exception-cleanup clause. Module 14. It is a different keyword.
- The Java Memory Model gives extra initialization guarantees for `final` fields. Module 25. This chapter stays at the language assignment rule.

## 8. Step-by-Step Examples

### 8.1 Final locals, class constants, arrays, and instance fields (Verified)

File: `examples/02-fundamentals/10-final-and-constants/FinalAndConstants.java`

```powershell
cd examples\fundamentals\final-and-constants
javac FinalAndConstants.java
java FinalAndConstants
```

**Verified** output on Oracle JDK 21.0.9:

```text
maxAttempts=3
language=Java
doubleMax=6
timeoutSeconds=30
max=10
small=10
chosen=7
limit=100
languageName=Java
score0=9
score1=4
builder=Java
firstMax=10
secondMax=20
```

Read the important lines:

- `maxAttempts=3` and `language=Java` are `static final` constants.
- `doubleMax=6` is `MAX_ATTEMPTS * 2`, another constant expression.
- `timeoutSeconds=30` was assigned in the static initializer before `main`.
- `small=10` shows that the constant-variable local `max` narrowed to `byte`.
- `chosen=7` is a blank final local assigned after the declaration.
- `limit=100` is `final var`.
- `score0=9` and `score1=4` show slot writes through a `final` array local.
- `builder=Java` shows `append` changing a `StringBuilder` that a `final` local still references.
- `firstMax=10` and `secondMax=20` show two objects, each with its own once-only instance field.

### 8.2 Reassigning a `final` local (Verified `javac` error)

`BrokenFinalReassign.java` writes `final int max = 3; max = 4;`.

**Verified** `javac` output:

```text
BrokenFinalReassign.java:10: error: cannot assign a value to final variable max
        max = 4;
        ^
1 error
```

The first assignment already happened in the declaration.

### 8.3 Incrementing a `final` local (Verified `javac` error)

`BrokenFinalIncrement.java` writes `final int n = 1; n++;`.

**Verified** `javac` output:

```text
BrokenFinalIncrement.java:10: error: cannot assign a value to final variable n
        n++;
        ^
1 error
```

`++` stores a new value. `final` rejects that store.

### 8.4 Reading a blank final too early (Verified `javac` error)

`BrokenBlankFinalUnassigned.java` prints `chosen` before any assignment.

**Verified** `javac` output:

```text
BrokenBlankFinalUnassigned.java:10: error: variable chosen might not have been initialized
        System.out.println(chosen);
                           ^
1 error
```

A blank final is still a local. Definite assignment still applies.

### 8.5 Assigning a blank final twice (Verified `javac` error)

`BrokenBlankFinalTwice.java` writes `chosen = 7; chosen = 8;`.

**Verified** `javac` output:

```text
BrokenBlankFinalTwice.java:11: error: variable chosen might already have been assigned
        chosen = 8;
        ^
1 error
```

The first later assignment is the once-only store. The second is illegal.

### 8.6 Blank `final` static field with no initializer (Verified `javac` error)

`BrokenStaticFinalUnassigned.java` declares `static final int LIMIT;` and never assigns it.

**Verified** `javac` output:

```text
BrokenStaticFinalUnassigned.java:8: error: variable LIMIT might not have been initialized
    static final int LIMIT;
                     ^
1 error
```

A non-`final` static `int` would start at `0`. A `final` static field must receive its once-only value during class initialization.

### 8.7 Blank `final` instance field missing from a constructor (Verified `javac` error)

`BrokenInstanceFinalUnassigned.java` declares `final int max;` and a constructor that never assigns it.

**Verified** `javac` output:

```text
BrokenInstanceFinalUnassigned.java:13: error: variable max might not have been initialized
        }
        ^
1 error
```

The error points at the end of the constructor. JLS §8.3.1.2 requires the field to be assigned by then.

### 8.8 `final` that is not a constant variable (Verified `javac` error)

`BrokenFinalNotConstant.java` writes `final int max = Integer.parseInt("100"); byte small = max;`.

**Verified** `javac` output:

```text
BrokenFinalNotConstant.java:11: error: incompatible types: possible lossy conversion from int to byte
        byte small = max;
                     ^
1 error
```

`max` cannot change after assignment, and it is still not a constant variable. `parseInt` runs at run time. The Verified program’s `final int max = 10;` is different: `10` is a constant expression, so `byte small = max;` compiled.

A JDK 21.0.9 probe of the non-`final` form `int max = 100; byte small = max;` produced the same lossy-conversion error. Constant narrowing needs both a fitting value and a constant expression.

### 8.9 Replacing a `final` array (Verified `javac` error)

`BrokenFinalArrayReassign.java` writes a slot and then writes `scores = new int[3];`.

**Verified** `javac` output:

```text
BrokenFinalArrayReassign.java:12: error: cannot assign a value to final variable scores
        scores = new int[3];
        ^
1 error
```

`scores[0] = 9;` in that file is legal. The illegal line tries to make `scores` refer to a different array.

### 8.10 Blank final chosen after a condition (Illustrative)

```java
final int chosen;
if (args.length == 0) {
    chosen = 7;
} else {
    chosen = 8;
}
System.out.println(chosen);
```

Each path assigns `chosen` once. After the `if`, the local is definitely assigned. Module 03 teaches `if`.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Treating `final` as “the object cannot change” | `final` freezes the variable; a referred object or array may still change |
| Writing `n++` on a `final int` | `++` is an assignment |
| Declaring `final int chosen;` and reading it immediately | A blank final must be assigned before a read |
| Assigning a blank final on only one branch | Every reading path must assign it once |
| Expecting `static final int LIMIT;` to default to `0` | A `final` field must be assigned during initialization |
| Leaving a blank `final` instance field for a later method | Every constructor must assign it |
| Assuming every `final int` may narrow to `byte` | Only a constant variable with a fitting value may narrow that way |
| Believing `javac` requires `MAX_ATTEMPTS` | `UPPER_SNAKE_CASE` is a convention |
| Confusing `final` with `finally` | `finally` is exception cleanup; Module 14 |
| Thinking `final var` is a different inference rule | `var` infers the type; `final` freezes the local |

## 10. Edge Cases and Limitations

- **`final` and `volatile` cannot be combined** on a field. JLS §8.3.1.4. `volatile` is Module 25.
- **A `final` field can still be observed at its default** if construction leaks `this` before the assignment finishes. That initialization-safety topic is Module 25. Ordinary constructors in this chapter assign first and publish later.
- **Constant variables may be inlined** into other classes. If class `A` compiles against `B.MAX_ATTEMPTS` and `B` later changes that constant, `A` may keep the old value until `A` is recompiled. JLS §13.4.9 records that binary-compatibility consequence. Recompile dependents after changing a public constant.
- **`null` can be the once-only value** of a `final` reference. The local still cannot be pointed at a different object later.
- **Array length is fixed**, and a `final` array local also cannot be replaced. Those are two different freezes: the array object’s length, and the variable’s reference.
- **`switch` case labels need constant expressions.** Module 03 teaches `switch`. A constant variable may appear in a case label; a `parseInt` local may not.
- **Effectively final capture** waits for local classes and lambdas.
- **Records** make their components `final` automatically. Module 15.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Assign-once locals | Prevents accidental overwrite; documents intent | A value computed in branches needs a blank final or a helper |
| Blank finals | Allows one assignment after a decision | Every path must be checked; [Chapter 11](11-scope-shadowing-and-blocks.md) deepens that analysis |
| `static final` constants | One shared named value | Public constants become part of the API; changing them can require recompilation |
| Instance `final` fields | Each object keeps a stable value after construction | Constructors must assign every blank final field |
| `final` references without deep freeze | Matches Java’s reference model | Readers may think the object is immutable |
| Convention-only constant names | Compiler stays out of style | A constant named `maxAttempts` still compiles and is easier to miss |

Use `final` when a name should keep one value. Skip `final` when the algorithm genuinely needs to update the variable, such as a running total.

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | Java `final` | JavaScript `const` | Go `const` |
|-------|--------------|--------------------|------------|
| What is frozen | the variable’s assignment | the binding | the name’s compile-time value, for allowed constant types |
| Object mutation | allowed if the object is mutable | allowed for object properties | constants are not objects |
| Blank later assignment | legal once, before use | `const` needs an initializer | constants need a compile-time value |
| Field / member constants | `static final` | no class-constant keyword of this kind | `const` at package level |

The useful Java mental model is assign-once storage, plus a stricter constant-variable subset.

## 13. Real-World Use Cases

- A parser keeps `static final int MAX_ATTEMPTS = 3;` so every method uses the same retry limit.
- A timeout computed from configuration can be a blank `final` static assigned in a static initializer, then read as a stable value.
- A constructed object stores `final String id` so later methods cannot replace the identifier.
- A method computes a result in a branch and stores it in a blank `final` local before returning it.
- A `final` local holding a `StringBuilder` still allows `append`, which is the point of a growable buffer.
- Public library constants such as `Integer.MAX_VALUE` are `static final` constant variables.

## 14. Revision and Mastery

Track B:

1. Why may a `final` variable be assigned only once, and why is `++` illegal?
2. What is a blank final, and what two assignment checks still apply?
3. Why must a blank `final` static field be assigned in a static initializer rather than in `main`?
4. Why must every constructor assign a blank `final` instance field?
5. What extra properties does a constant variable have, compared with `final int max = Integer.parseInt("100");`?
6. Why can `scores[0] = 9` compile when `scores` is `final`, while `scores = new int[3]` cannot?
7. Why is `UPPER_SNAKE_CASE` not a compiler rule?

## 15. Exercises

### Beginner

1. What does `final` mean for a local such as `final int max = 10;`?
2. Compile and run `FinalAndConstants`. What do `doubleMax`, `small`, and `firstMax` print?
3. Why does `final int max = 3; max = 4;` fail to compile?

### Intermediate

4. Why is `n++` illegal when `n` is `final`?
5. A blank final `chosen` is assigned `7` and later assigned `8`. Which assignment is the problem, and what does `javac` say?
6. Why does `final int max = 10; byte small = max;` compile, while `final int max = Integer.parseInt("100"); byte small = max;` does not?

### Advanced

7. A `final int[] scores = new int[2];` local receives `scores[0] = 9;` and then `scores = new int[3];`. Which line is legal, and why?
8. A class declares `static final int LIMIT;` and assigns `LIMIT = 5;` as the first line of `main`. Why is that not a legal blank-final static assignment?

## 16. Solutions and Discussion

1. `max` may be assigned only once. After `10` is stored, later assignment, including `++`, is a compile-time error.
2. `doubleMax=6`, `small=10`, and `firstMax=10`. `DOUBLE_MAX` is `MAX_ATTEMPTS * 2`. `max` is a constant variable, so `10` narrows to `byte`. `first` is a `Limit` constructed with `10`.
3. The declaration already assigned `3`. `final` rejects the second assignment.
4. `n++` stores `n + 1` back into `n`. That store is an assignment to a `final` variable.
5. The second assignment is the problem. The first assignment is the once-only store. `javac` reports `variable chosen might already have been assigned`.
6. `final int max = 10;` is a constant variable, and `10` fits in a `byte`. `parseInt` is not a constant expression, so that `max` is an ordinary `final int` and needs a cast to become a `byte`.
7. `scores[0] = 9;` is legal because it changes a slot of the existing array. `scores = new int[3];` is illegal because it would assign a new array reference to a `final` variable.
8. JLS §8.3.1.2 requires a blank `final` class variable to be definitely assigned by a static initializer of its class. `main` runs later, so the field is not assigned during class initialization.

## 17. Interview Questions

1. **Does `final` make an object immutable?**  
   `final` prevents reassignment of the variable. If the variable refers to a mutable object or array, that object or array may still change.

2. **What is a blank final?**  
   A `final` variable declared without an initializer. It must be assigned once before use, and fields have extra constructor or static-initializer rules.

3. **What is a constant variable?**  
   A `final` primitive or `String` initialized with a constant expression. Those variables can take part in other constant expressions and in constant narrowing.

4. **Why name constants `MAX_ATTEMPTS`?**  
   `UPPER_SNAKE_CASE` is the usual Java convention for named constants. The compiler does not require it.

## 18. Chapter Summary

- A `final` variable may be assigned only once. After that, the variable keeps the same value.
- A blank final is assigned later, still once, and still before any read.
- `static final` fields are the usual class constants. Instance `final` fields stay with each object after construction.
- A constant variable is a `final` primitive or `String` initialized with a constant expression. That is the form that can narrow like a constant.
- `final` freezes the variable. Arrays and mutable objects reached through a `final` reference may still change.
- `UPPER_SNAKE_CASE` is the naming convention for constants.
- The Verified program prints constants, a blank final local, a narrowed constant variable, array slots, a mutated `StringBuilder`, and two instance `final` fields. The broken files record reassignment, increment, blank-final, and constant-narrowing errors.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Scope, shadowing, definite assignment in depth | [Chapter 11](11-scope-shadowing-and-blocks.md) |
| `if` and other control flow | Module 03 |
| Methods and `final` parameters | Module 04 |
| Interfaces and implicit `final` fields | Module 05 |
| Classes, constructors, nested classes, field design | Module 06 |
| Immutability design | Modules 06 and 09 |
| `final` classes and methods | Module 07 |
| Arrays in depth | Module 11 |
| `StringBuilder` in depth | Module 11 |
| `finally` and `try`-with-resources | Module 14 |
| Records | Module 15 |
| Effectively final capture | Modules 06 and 16 |
| `final` field initialization safety | Module 25 |

Next: [11-scope-shadowing-and-blocks.md](11-scope-shadowing-and-blocks.md).

## 20. References and Further Reading

- [JLS Java SE 21, §4.12.4 `final` Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.4)
- [JLS §8.3.1.2 `final` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.2)
- [JLS §15.29 Constant Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.29)
- [JLS Chapter 16 Definite Assignment](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html)
- [JLS §13.4.9 `final` Fields and `static` Constant Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-13.html#jls-13.4.9)
- [Module 02 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 2–3 passed for a Technical chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → constant inlining is named as a binary-compatibility caveat; this is not a benchmark chapter.
- Security → assign-once mistakes are correctness issues.
- `final` classes and methods → Module 07.
- Full immutability design → Modules 06 and 09.
- Java Memory Model freeze of `final` fields → Module 25.
