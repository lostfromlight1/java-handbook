# var and Type Inference

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 09 — var and Type Inference  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/09-var-type-inference/VarTypeInference.java` compiled and ran, the eleven broken files produced the recorded `javac` errors, and two extra probes confirmed `var values = new int[4];` and `for (var i = 0; i < 2; i++)` on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **local-variable type inference** and say what `var` asks the compiler to do.
- Write `var name = initializer;` for a local variable, and explain that the local still has one fixed compile-time type.
- Predict the inferred type of common initializers: `42`, `42L`, `3.14`, `1.5f`, `'A'`, `"Java"`, `true`, and a method that returns a known type.
- Explain why `var` needs an initializer, why `var missing = null;` fails, and why `var count = 42; count = "43";` fails.
- List the places `var` is allowed, and the places it is not: fields, parameters, method returns, and catch formals.
- Choose `var` when the name and initializer already show the type, and keep an explicit type when the reader would otherwise guess.
- Read the `javac` messages for missing initializers, `null`, compound declarations, extra array brackets, array initializers, lambdas, and fields.

## 2. Prerequisites

- [01-identifiers-keywords-and-comments.md](01-identifiers-keywords-and-comments.md) — `var` as a contextual keyword and restricted type name
- [02-primitive-types.md](02-primitive-types.md) — static typing; eight primitives
- [03-literals-and-variables.md](03-literals-and-variables.md) — declaration, initialization, `L` and `f` suffixes, `null`
- [06-strings-introduction.md](06-strings-introduction.md) — `String` as text; `equals`
- [07-type-conversion-and-casting.md](07-type-conversion-and-casting.md) — `byte small = 100;` versus `int` to `byte`
- [08-operators-and-expressions.md](08-operators-and-expressions.md) — `+` on numbers versus strings; comparisons yield `boolean`

Refreshers used here:

- A **type** decides which values and operations are legal. Java checks that at compile time.
- A **local variable** is declared inside a method or block. It must be assigned before it is read.
- A **literal** is source text for a fixed value. `42` is `int`. `42L` is `long`. `3.14` is `double`. `3.14f` is `float`.
- `=` stores a compatible value. After a variable exists, a later store is **assignment**.
- `Integer.parseInt("42")` reads decimal text and returns an `int`.
- A **field** is a variable declared on a class. Module 06 teaches fields in depth. This chapter needs only one rule: a field must name its type.

This chapter needs a few extra forms. They are explained before the examples rely on them:

- `var` is the reserved type name that asks the compiler to infer a local’s type.
- An **array** is a fixed-length sequence of values of one type. `new int[4]` creates an `int` array of length 4. `{ 6 }` is an **array initializer**. Module 11 teaches arrays.
- A **lambda expression** is a compact function value, such as `() -> "hello"`. Module 16 teaches lambdas. This chapter needs one rule: a lambda needs a target type.
- A `for` loop repeats a statement. Module 03 teaches loops. Section 7.4 records the `var` forms Java already allows in loop headers.
- `(String) null` is a **cast** that gives `null` the reference type `String`. Chapter 07 taught the cast spelling. Chapter 03 introduced `null` as a reference literal. Module 10 deepens reference typing.
- `new StringBuilder()` constructs a `StringBuilder`, a standard-library class that holds growable text. Module 11 teaches it. This chapter uses the constructor call only as an initializer whose type is visible in the source.
- `compute()` is a stand-in method name used in Illustrative snippets. The name does not show a return type, so a reader cannot infer one from the call alone.
- `ArrayList` is a resizable list class. Modules 12 and 13 teach lists. **Diamond** `<>` asks the compiler to infer type arguments. Module 13 teaches that mechanism. This chapter names one `var` interaction so the trap is visible.

Generic collections such as `List` wait for Modules 12 and 13. This chapter uses primitives, `String`, and a few named later forms.

## 3. Why This Concept Exists

Until Java 10, every local declaration named its type on the left:

```java
int count = 42;
String language = "Java";
boolean ready = count > 5;
```

Those left-hand types are often repeats of information already sitting in the initializer. `42` is already an `int`. `"Java"` is already a `String`. Repeating a short type is harmless. Repeating a long type on every intermediate local adds ceremony.

JEP 286 added **local-variable type inference** so a local with an initializer may be written:

```java
var count = 42;
var language = "Java";
var ready = count > 5;
```

The compiler still knows the types. `count` is `int`. `language` is `String`. `ready` is `boolean`. The source is shorter. The type safety stays.

Java keeps that bargain by restricting `var`:

1. Inference uses the initializer as a **standalone expression**. Later assignments do not rewrite the type.
2. `var` needs a first value now. `var count;` has nothing to infer.
3. `var` is for locals. Fields, parameters, and return types still name their types so callers and readers can see the contract.

`var` is a reading tool. Use it when the name and initializer already tell a reader the type. Write the type when that information is missing.

## 4. Conceptual Explanation

### 4.1 `var` infers a type. The variable stays statically typed.

**Local-variable type inference** means the compiler computes the type of a local from its initializer, instead of reading that type from the left-hand side.

`var` is the spelling that requests this inference. Chapter 01 already classified `var` as a **contextual keyword** and a **restricted type name**. In a local declaration, `var` means “infer the type.” A local may still be named `var`, as in `int var = 1;`. A class may not be named `var`.

Java remains **statically typed**. JLS §4.11: every variable and every expression has a type known at compile time. After `var count = 42;`, `count` has type `int` for the rest of its life. A later `count = 43;` is legal. A later `count = "43";` is a compile-time error, the same error you would get from `int count = 42; count = "43";`.

Useful mental model: `var` is a request to write the inferred type in for you. It is not a runtime “any value” box. JavaScript’s `var` is a different language feature with a different meaning.

### 4.2 The initializer is typed as a standalone expression

JLS §14.4.1: if the local type is `var`, the compiler takes `T`, the type of the initializer **when treated as if it did not appear in an assignment context**. The local’s declared type is then that type, after a capture-variable projection that this chapter can name and defer.

“Standalone expression” means the compiler looks at the right-hand side as if it stood alone, without a target type coming from the left. That single rule explains several failures:

| Initializer | Why `var` fails | What to write instead |
|-------------|-----------------|------------------------|
| missing | nothing to type | `int count = 42;` or `var count = 42;` |
| `null` | `null` has the null type, which is not a usable local type | `String missing = null;` or `var missing = (String) null;` |
| `{ 6 }` | an array initializer needs a known array type | `int[] values = { 6 };` |
| `() -> "hello"` | a lambda needs a target type | give the lambda an explicit functional type later |

For ordinary expressions, standalone typing matches what you already know:

| Declaration | Inferred type | Why |
|-------------|---------------|-----|
| `var count = 42;` | `int` | decimal integer literal |
| `var amount = 42L;` | `long` | `L` suffix |
| `var price = 3.14;` | `double` | fractional literal without `f` |
| `var ratio = 1.5f;` | `float` | `f` suffix |
| `var letter = 'A';` | `char` | character literal |
| `var language = "Java";` | `String` | string literal |
| `var ready = true;` | `boolean` | boolean literal |
| `var parsed = Integer.parseInt("42");` | `int` | `parseInt` returns `int` |
| `var ready = count > 5;` | `boolean` | comparison |

The left-hand `var` does **not** pull a target type back onto the initializer. That is why `var` and some generic forms need extra care. Section 10 records the diamond trap and defers generic inference to Module 13.

### 4.3 Literal suffixes decide the inferred numeric type

Chapter 03 taught that `42` is `int`, `42L` is `long`, `3.14` is `double`, and `3.14f` is `float`. `var` uses those same literal types. It does not guess a “more convenient” type.

`byte flags = 0;` compiles because `0` is an `int` constant that fits in a `byte`. `var flags = 0;` infers `int`. The `0` did not become a `byte`. The Verified program prints `smallAfterAssign=200` after `var small = 100; small = 200;`, which a `byte` could not store.

The same trap appears for `short` and for a `long` you intended to write as `17L`. If the type is part of the meaning, write the type or the suffix.

OpenJDK’s local-variable type inference style guide (G7) says boolean, character, `long`, and string literals infer a precise type, and that unadorned integer literals need care. Prefer an explicit `byte`, `short`, or `long` when those widths matter.

### 4.4 After inference, assignment still checks the type

`var` changes how the type is **written**. It does not relax assignment.

```java
var count = 42;
count = 43;     // legal: 43 is an int
count = "43";   // illegal: String cannot be converted to int
```

The compiler checks later stores against the inferred type. There is no second inference pass that looks at later assignments. JEP 286 rejected that design because it would create “action at a distance”: a store many lines later could change what the declaration meant.

### 4.5 `var` is for locals with initializers

JEP 286 and the Java 21 language guide restrict `var` to local declarations that already have enough information:

- a local variable declaration with an initializer
- an enhanced `for` index, such as `for (var element : values)` once arrays and collections exist
- a local declared in a traditional `for` header, such as `for (var i = 0; i < 2; i++)`
- a resource in `try`-with-resources, once I/O and exceptions exist
- from Java 11, each parameter of an implicitly typed lambda, such as `(var a, var b) -> a + b`

Java 21 also allows `var` in some pattern declarations, such as `case Point(var x, var y)`. Patterns are Module 10 and Module 15.

`var` is **not** allowed for:

- fields
- method parameters
- constructor parameters
- method return types
- catch formals
- a declaration with no initializer

Those positions are part of a wider contract. A field type is visible to other methods. A parameter type is part of the method signature. A return type is part of what callers compile against. Inference stays inside the method body, where the initializer is next to the name.

### 4.6 When `var` helps, and when an explicit type is clearer

OpenJDK’s style guide starts from four principles: reading matters more than writing; code should be clear from local reasoning; readability should not depend on an IDE; explicit types are a trade-off.

Use `var` when all of these are true:

- the local is a local, and it has an initializer
- the name says what the value is for
- the initializer already shows the type, such as `new StringBuilder()` or `"Java"` or `Integer.parseInt(text)`
- the local is used near the declaration

Keep an explicit type when:

- the initializer hides the type, such as `var result = compute();`
- you need `byte`, `short`, or `long` and the initializer is a plain integer literal
- you need a broader declared type rather than the concrete class of `new`. An **interface** is a type that names a contract without naming one implementation. Module 05 teaches interfaces. Until then, write the type you want the local to have, such as `String language = "Java";`
- a numeric widening was intentional, such as storing a `float` field in a `double`
- a teammate reading a patch without an IDE would have to hunt for the type

`var count = 42;` saves almost nothing, because `int` is already short. `var language = "Java";` is still readable, because the string literal shows the type. The Verified program uses both styles so you can see the inference, and it also keeps `String explicit = language;` to show that explicit types remain available.

### 4.7 `var` does not change runtime behavior

After compilation, a local declared with `var` is an ordinary typed local. The JVM sees the inferred type, not a special `var` slot. There is no extra boxing, no extra runtime type check, and no extra allocation caused by writing `var` instead of `int` or `String`.

JLS versus implementation: the inference rules are language rules. A particular compiler must follow JLS §14.4. HotSpot later executes the already-typed bytecode.

## 5. Mechanism and Execution Flow

For a declaration `var name = initializer;`, the compiler does this:

```mermaid
flowchart TD
  startDecl["See var name = initializer"]
  checkForm["Reject missing initializer, extra brackets, compound list, array braces, or self-reference"]
  standalone["Type the initializer as a standalone expression"]
  nullCheck{"Is that type the null type?"}
  rejectNull["Compile error: cannot infer"]
  assignType["Give the local that inferred type"]
  laterUse["Later reads and assignments use the inferred type"]
  startDecl --> checkForm --> standalone --> nullCheck
  nullCheck -->|yes| rejectNull
  nullCheck -->|no| assignType --> laterUse
```

Read the diagram from top to bottom.

1. The compiler sees a local whose type slot is `var`.
2. It rejects the illegal shapes listed in JLS §14.4 before inference is useful.
3. It types the initializer as a standalone expression. Lambdas, method references, and array initializers fail here because they need a target type.
4. The null type is rejected. `null` does not tell the compiler which reference type you meant.
5. The local keeps that inferred type. Later assignment uses ordinary conversion rules.

At runtime, executing the declaration evaluates the initializer and stores the value in the local, the same way `int count = 42;` does.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Local-variable type inference** | Compiler computation of a local’s type from its initializer |
| **`var`** | Reserved type name that requests that inference in allowed local positions |
| **Manifest type** | A type written explicitly in source, such as `int` or `String` |
| **Inferred type** | The type the compiler assigns to a `var` local |
| **Standalone expression** | An expression typed without a target type from the surrounding assignment |
| **Target type** | The type a surrounding context supplies, such as the left-hand type of an assignment |
| **Statically typed** | Types of variables and expressions are known at compile time |
| **Initializer** | Expression that gives a variable its first value in the declaration |
| **Compound declaration** | One statement that declares more than one variable, such as `int a = 1, b = 2;` |
| **Reserved type name** | A spelling that cannot name a class or interface; `var` is one of them |

## 7. Syntax and Language Rules

### 7.1 The legal local form

```java
var count = 42;
final var max = 100;
```

`final var` is legal. [Chapter 10](10-final-and-constants.md) teaches `final`. The `final` modifier does not change inference. It still means the local cannot be assigned again.

One declaration, one variable, one initializer.

### 7.2 Compile-time restrictions from JLS §14.4

It is a compile-time error if the local type is `var` and any of these are true:

| Illegal shape | Example | Reason |
|---------------|---------|--------|
| More than one declarator | `var b = 2, c = 3.0;` | each `var` local is inferred separately, and a compound list would hide mixed types |
| Extra bracket pairs on the name | `var d[] = new int[4];` | the array type must come from the initializer |
| No initializer | `var e;` | nothing to infer |
| Array initializer | `var f = { 6 };` | braces need a target array type |
| Self-reference | `var g = (g = 7);` | the name is used before its type exists |

JLS example 14.4-1 lists those six forms. The legal contrast is `var a = 1;`.

### 7.3 Typing rules from JLS §14.4.1

- The initializer is typed as a standalone expression.
- If that type is the null type, compilation fails.
- A lambda or method reference fails because it is not in an assignment context.
- Capture variables in the initializer type are projected away. Module 13 can return to that projection. Beginners rarely meet capture variables before generics.

JLS example 14.4.1-1: `var a = 1;` has type `int`. `var g = null;` is illegal. `var f = () -> "hello";` is illegal.

### 7.4 Other legal `var` positions, named now

Java 21 also accepts `var` in loop headers. A JDK 21.0.9 probe compiled and ran:

```java
for (var i = 0; i < 2; i++) {
    System.out.println("i=" + i);
}
```

**Verified** output of that probe:

```text
i=0
i=1
```

Module 03 teaches `for`. After that chapter, `var` in a loop header is the same inference rule applied to a loop local.

`try (var input = ...)` waits for exceptions and I/O. Lambda parameters written `(var a, var b)` wait for Module 16.

### 7.5 Places that still need a manifest type

```java
String language = "Java";          // field: legal, Module 06
public void show(int count) { }    // parameter: legal, Module 04
public int size() { return 1; }    // return type: legal, Module 04
```

The `var` versions of those three lines do not compile. The Verified error files show the field and parameter messages. Return types fail with the same `'var' is not allowed here` family of errors.

## 8. Step-by-Step Examples

### 8.1 Inferring locals from literals, comparisons, and `parseInt` (Verified)

File: `examples/02-fundamentals/09-var-type-inference/VarTypeInference.java`

```powershell
cd examples\fundamentals\var-type-inference
javac VarTypeInference.java
java VarTypeInference
```

**Verified** output on Oracle JDK 21.0.9:

```text
count=42
countPlusOne=43
amountPlusOne=43
price=3.14
ratioTimesTwo=3.0
smallPlusOne=101
smallAfterAssign=200
letter=A
language=Java
languageLength=4
languagePlusOne=Java1
ready=true
notReady=false
countAfterAssign=43
parsedPlusOne=43
missingIsNull=true
explicitEquals=true
```

Read the important lines:

- `countPlusOne=43` shows that `var count = 42` is an `int`. Integer `+` adds.
- `languagePlusOne=Java1` shows that `var language = "Java"` is a `String`. `+` concatenates.
- `amountPlusOne=43` uses `42L`, so the local is a `long`.
- `price=3.14` comes from a `double` literal.
- `ratioTimesTwo=3.0` comes from `1.5f`.
- `smallAfterAssign=200` shows that `var small = 100` is an `int`. A `byte` cannot hold `200`.
- `letter=A` comes from a `char` literal.
- `ready=true` comes from a comparison.
- `countAfterAssign=43` is a same-type assignment after inference.
- `parsedPlusOne=43` shows that `parseInt` still returns `int` when the left-hand type is `var`.
- `missingIsNull=true` uses `var missing = (String) null;`. The cast supplies a reference type. Bare `null` would not compile.
- `explicitEquals=true` copies the `String` into an explicitly typed local.

### 8.2 Missing initializer (Verified `javac` error)

`BrokenVarNoInitializer.java` writes `var count;` and then assigns.

**Verified** `javac` output:

```text
BrokenVarNoInitializer.java:9: error: cannot infer type for local variable count
        var count;
            ^
  (cannot use 'var' on variable without initializer)
1 error
```

An ordinary local may be declared first and assigned later: `int count; count = 42;`. `var` needs the initializer in the declaration, because that is the only expression inference consults.

### 8.3 `null` initializer (Verified `javac` error)

`BrokenVarNull.java` writes `var missing = null;`.

**Verified** `javac` output:

```text
BrokenVarNull.java:9: error: cannot infer type for local variable missing
        var missing = null;
            ^
  (variable initializer is 'null')
1 error
```

`null` can be stored in any reference variable. That flexibility is exactly why `var` cannot choose a type. Write `String missing = null;` or give `var` a typed cast.

### 8.4 Field declared with `var` (Verified `javac` error)

`BrokenVarField.java` writes `var language = "Java";` as a field.

**Verified** `javac` output:

```text
BrokenVarField.java:8: error: 'var' is not allowed here
    var language = "Java";
    ^
1 error
```

JEP 286 reserved inference for locals. A field is visible outside one method body, so its type stays explicit.

### 8.5 Reassignment to another type (Verified `javac` error)

`BrokenVarReassign.java` writes `var count = 42; count = "43";`.

**Verified** `javac` output:

```text
BrokenVarReassign.java:10: error: incompatible types: String cannot be converted to int
        count = "43";
                ^
1 error
```

The message is an ordinary assignment error. After inference, `count` is an `int`. Java did not become dynamically typed.

### 8.6 Compound declaration (Verified `javac` error)

`BrokenVarMultiple.java` writes `var left = 1, right = 2;`.

**Verified** `javac` output:

```text
BrokenVarMultiple.java:9: error: 'var' is not allowed in a compound declaration
        var left = 1, right = 2;
        ^
1 error
```

`int left = 1, right = 2;` is legal because both names share the written type `int`. With `var`, each initializer could have a different type, so the language requires separate declarations.

### 8.7 Integer literal inferred as `int` (Verified `javac` error)

`BrokenVarByteAssign.java` writes `var small = 100; byte narrowed = small;`.

**Verified** `javac` output:

```text
BrokenVarByteAssign.java:11: error: incompatible types: possible lossy conversion from int to byte
        byte narrowed = small;
                        ^
1 error
```

`byte narrowed = 100;` compiles because `100` is a constant that fits. `small` is an `int` variable, so the assignment needs a cast or a written `byte` local.

### 8.8 Array initializer and extra brackets (Verified `javac` errors)

`BrokenVarArrayInitializer.java` writes `var values = { 6 };`.

**Verified** `javac` output:

```text
BrokenVarArrayInitializer.java:10: error: cannot infer type for local variable values
        var values = { 6 };
            ^
  (array initializer needs an explicit target-type)
1 error
```

`BrokenVarExtraBrackets.java` writes `var values[] = new int[4];`.

**Verified** `javac` output:

```text
BrokenVarExtraBrackets.java:10: error: 'var' is not allowed as an element type of an array
        var values[] = new int[4];
        ^
1 error
```

A JDK 21.0.9 probe compiled this legal form and printed `4`:

```java
var values = new int[4];
System.out.println(values.length);
```

**Verified** probe output:

```text
4
```

Module 11 teaches arrays. The `var` rule is already usable: write the creation expression, and leave brackets off the name.

### 8.9 Lambda without a target type (Verified `javac` error)

`BrokenVarLambda.java` writes `var greeting = () -> "hello";`.

**Verified** `javac` output:

```text
BrokenVarLambda.java:10: error: cannot infer type for local variable greeting
        var greeting = () -> "hello";
            ^
  (lambda expression needs an explicit target-type)
1 error
```

The lambda is legal when a target type is present. `var` does not supply that type. Module 16 teaches lambdas and the interfaces that give them a type.

### 8.10 Parameter declared with `var` (Verified `javac` error)

`BrokenVarParameter.java` writes `public static void show(var count)`.

**Verified** `javac` output:

```text
BrokenVarParameter.java:8: error: 'var' is not allowed here
    public static void show(var count) {
                            ^
1 error
```

A parameter type is part of the method signature. Callers compile against that signature. Module 04 teaches methods.

### 8.11 Self-reference in the initializer (Verified `javac` error)

`BrokenVarSelfRef.java` writes `var count = (count = 7);`.

**Verified** `javac` output:

```text
BrokenVarSelfRef.java:9: error: cannot infer type for local variable count
        var count = (count = 7);
            ^
  (cannot use 'var' on self-referencing variable)
1 error
```

The initializer uses `count` before the declaration has a type. Split the work: declare the local, then assign.

### 8.12 Explicit type when the initializer is a method with a vague name (Illustrative)

```java
int parsed = Integer.parseInt("42");
var alsoParsed = Integer.parseInt("42");
```

Both infer or declare `int`. The method name already says “parse an int,” so `var` is readable.

```java
int result = compute();
```

If `compute()` returns `int` but the name does not say so, write `int`. `var result = compute();` hides the type from a reader who is looking at that one line.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Treating `var` as a dynamic type | The local still has one compile-time type |
| Writing `var count;` | Inference needs an initializer |
| Writing `var missing = null;` | The null type is rejected |
| Expecting `var flags = 0;` to be a `byte` | `0` is an `int` literal, so the local is `int` |
| Writing `var left = 1, right = 2;` | Compound `var` declarations are illegal |
| Writing `var values[] = new int[4];` | Brackets on the name are illegal with `var` |
| Writing `var values = { 6 };` | Array braces need a target type |
| Writing `var language = "Java";` as a field | `var` is not allowed on fields |
| Reassigning a `var` local to another type | Assignment still checks the inferred type |
| Using `var` because an IDE can show the type | Readers also see patches, docs, and browser diffs |
| Reading Java `var` as JavaScript `var` | Java `var` is compile-time local inference |

## 10. Edge Cases and Limitations

- **`var` with a `long` needs `L`.** `var base = 17;` infers `int`. Write `var base = 17L;` or `long base = 17;`.
- **`var` with a `float` field can drop an intended widening.** If a `float` value is stored in a `var` local, the local is `float`. Write `double` when you meant to widen.
- **`final var` is legal.** [Chapter 10](10-final-and-constants.md) teaches `final`. Inference still uses the initializer.
- **A local may be named `var`.** `int var = 1;` is legal and confusing. Chapter 01 already advised against that name.
- **`var` can infer types you cannot write.** Anonymous class types and some intersection types have no source spelling. JLS example 14.4.1-1 includes those cases. They wait for later type-system chapters.
- **Diamond with `var` can infer a too-wide type.** `new ArrayList<>()` has no target type when the left-hand side is `var`, so diamond can fall back to `Object`. Module 13 teaches that trap. Until then, write the type arguments, or write the left-hand type.
- **`List.of()` with `var` has the same missing-target problem.** Module 13.
- **Method references need a target type**, like lambdas. A **method reference** is a compact way to name a method as a value, written `Type::method` or `object::method`. `var action = this::run;` fails until a functional type is written. Module 16.
- **Capture conversion** can change a generic initializer type before it becomes the local’s type. Module 13.
- **`var` in patterns** such as `case Point(var x, var y)` wait for Modules 10 and 15.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Infer only from the initializer | Local reasoning; no action at a distance | Declarations such as `var count;` stay illegal |
| Restrict `var` to locals | Method signatures and fields stay explicit | You still write types at API boundaries |
| Reject `null`, lambdas, and array braces | Diagnostics stay tied to a missing target type | Some legal explicit declarations have no `var` form |
| Allow mutable `var` locals | Matches ordinary Java locals; no second keyword | `var` does not mean “immutable” |
| Keep `var` as a reserved type name, not a keyword | Old code can still name a local `var` | A class named `var` from older code must be renamed |
| Let the reader omit a redundant type | Less ceremony on obvious initializers | A vague initializer becomes harder to read |

Java chose one spelling, `var`, rather than a separate immutable form such as `val`. [Chapter 10](10-final-and-constants.md)’s `final` remains the way to freeze a local.

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | JavaScript | Python 3 | Go | Java 21 |
|-------|------------|----------|----|---------|
| Local inference spelling | `var` / `let` / `const` | assignment creates the name | `:=` | `var` |
| Typing after declaration | dynamic | dynamic | static | static |
| Need an initializer | `var x;` is legal | name appears on first assignment | `:=` needs a right-hand side | `var` needs an initializer |
| Fields / struct members | objects are dynamic | attributes are dynamic | fields have types | fields need manifest types |

The false friend is the word `var`. In Java it is a compile-time request for a still-static local type.

## 13. Real-World Use Cases

- A constructor call with a long class name is a common `var` win: `var builder = new StringBuilder();`. The initializer already shows the type.
- A parse step can stay readable: `var count = Integer.parseInt(text);`. The method name carries the type.
- A comparison local can use `var ready = count > 5;` when the name says the local is a flag. An explicit `boolean` is equally clear.
- A numeric constant that must be `long` should keep the suffix or the type: `long timeoutMillis = 5_000L;`.
- A field that other methods read should keep its type: `private final String language;`. Module 06 writes fields.
- A public method should keep parameter and return types, so callers see the contract without opening the body.

## 14. Revision and Mastery

Track B:

1. Why is `var count = 42;` still statically typed?
2. Why does inference type the initializer as a standalone expression?
3. Why is `var flags = 0;` an `int` even when you meant a `byte`?
4. Why does `var missing = null;` fail while `String missing = null;` compiles?
5. Why are fields and parameters excluded from `var`?
6. Why is `var greeting = () -> "hello";` illegal?
7. When should a reader keep an explicit type even though `var` would compile?

## 15. Exercises

### Beginner

1. What type does `var count = 42;` infer? What type does `var language = "Java";` infer?
2. Compile and run `VarTypeInference`. What do `languagePlusOne` and `smallAfterAssign` print, and why?
3. Why does `var count;` fail to compile?

### Intermediate

4. Why does `var small = 100; byte narrowed = small;` fail, while `byte narrowed = 100;` compiles?
5. Why is `var left = 1, right = 2;` illegal, while `int left = 1, right = 2;` is legal?
6. A teammate writes `var missing = null;` and then plans to assign a `String` later. What should they write instead, and why?

### Advanced

7. Why does `var greeting = () -> "hello";` fail, even though a lambda can be stored when a target type is present?
8. `var price = 3.14;` infers `double`. A teammate then writes `var ratio = 1.5;` and expects a `float`. What type do they actually get, and how should they ask for `float`?

## 16. Solutions and Discussion

1. `int` and `String`. The integer literal is `int`. The string literal is `String`.
2. `languagePlusOne=Java1` because `language` is a `String`, so `+` concatenates. `smallAfterAssign=200` because `var small = 100` inferred `int`, which can hold `200`.
3. `var` needs an initializer. Without one, the compiler has no expression to type. The message is `cannot use 'var' on variable without initializer`.
4. `100` is an `int` constant that fits in a `byte`, so the constant assignment compiles. `small` is an `int` variable, and an `int` variable needs a cast to become a `byte`.
5. Both `int` names share one written type. Two `var` names could infer two different types from two initializers, so the language requires separate declarations.
6. Write `String missing = null;` or `var missing = (String) null;`. Bare `null` has the null type, which `var` rejects. A later assignment cannot supply the missing declaration type, because inference uses only the initializer.
7. A lambda is typed from a target type. `var` types the initializer as a standalone expression, so that target type is missing. The message is `lambda expression needs an explicit target-type`.
8. They get `double`. A fractional literal without `f` is `double`. Write `var ratio = 1.5f;` or `float ratio = 1.5f;`.

## 17. Interview Questions

1. **Is Java `var` dynamically typed?**  
   No. The compiler infers one static type from the initializer. Later assignment must match that type.

2. **Why can’t `var` be used on fields?**  
   Field types are part of the class’s visible state. JEP 286 limited inference to locals, where the initializer sits next to the name.

3. **What type does `var x = 0;` have?**  
   `int`. An unadorned integer literal is `int`.

4. **Why is `var x = null;` illegal?**  
   `null` has the null type. Inference would have no reference type to give the local.

## 18. Chapter Summary

- `var` asks the compiler to infer a local’s type from the initializer. The local is still statically typed.
- Inference types the initializer as a standalone expression. That is why `null`, lambdas, and array braces fail.
- Literal suffixes still decide numeric types. `100` infers `int`. `42L` infers `long`. `1.5f` infers `float`.
- `var` needs one variable, one initializer, and no extra brackets. It is for locals, loop locals, and a few later local forms. Fields, parameters, and return types keep manifest types.
- Use `var` when the name and initializer already show the type. Write the type when the reader would otherwise guess.
- The Verified program prints inferred `int`, `long`, `double`, `float`, `char`, `String`, and `boolean` locals. The broken files record the main `javac` diagnostics.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `final` locals and constants | [Chapter 10](10-final-and-constants.md) |
| Scope, shadowing, definite assignment | [Chapter 11](11-scope-shadowing-and-blocks.md) |
| Methods, parameters, return types | Module 04 |
| `for` loops, including `var` loop indexes in real programs | Module 03 |
| Fields | Module 06 |
| Arrays in depth | Module 11 |
| Collections | Module 12 |
| Generic inference, diamond, `List.of` | Module 13 |
| Lambdas and method references | Module 16 |
| Pattern `var` | Modules 10 and 15 |
| `try`-with-resources | Modules 14 and 21 |

Next: [10-final-and-constants.md](10-final-and-constants.md).

## 20. References and Further Reading

- [JEP 286: Local-Variable Type Inference](https://openjdk.org/jeps/286)
- [JLS Java SE 21, §14.4 Local Variable Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.4)
- [JLS §14.4.1 Local Variable Declarators and Types](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.4.1)
- [JLS §3.8 Identifiers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.8)
- [JLS §3.9 Keywords](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.9)
- [JLS §4.11 Where Types Are Used](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.11)
- [Java 21 Language Guide: Local Variable Type Inference](https://docs.oracle.com/en/java/javase/21/language/local-variable-type-inference.html)
- [Local Variable Type Inference: Style Guidelines](https://openjdk.org/projects/amber/guides/lvti-style-guide)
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

- Performance → `var` does not change runtime representation; there is no benchmark topic here.
- Security → inference mistakes are correctness and readability issues.
- Generic diamond / `List.of` depth → named in Edge Cases; Module 13 teaches the mechanism.
- Full array, lambda, loop, field, and method chapters → first-mention rules only; dedicated chapters follow.
