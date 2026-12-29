# Overloading

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 03 — Overloading  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/03-overloading/Overloading.java` compiled and ran. `BrokenReturnTypeOnly.java`, `BrokenParameterNamesOnly.java`, `BrokenAmbiguousMix.java`, `BrokenAmbiguousNull.java`, `BrokenNoApplicable.java`, and `BrokenReturnTypeIgnored.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain **overloading**: several methods share a name and differ in their parameter lists.
- State which parts of a declaration can distinguish two overloads.
- Predict which overload the compiler selects for a call.
- Explain why that choice uses the **compile-time types** of the arguments.
- Recognize an **ambiguous** call and a call with **no applicable** method.
- Use one overload to call another when a shorter form should reuse the full form.
- Decide when a shared name helps and when distinct names are clearer.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — method signature
- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — arguments, compatible types
- [../02-java-fundamentals/07-type-conversion-and-casting.md](../02-java-fundamentals/07-type-conversion-and-casting.md) — widening
- [../02-java-fundamentals/13-wrapper-types-and-boxing.md](../02-java-fundamentals/13-wrapper-types-and-boxing.md) — `Integer` and boxing

Refreshers used here:

- A method's **signature** is its name plus its parameter types. `max(int, int)` and `max(double, double)` are different signatures.
- An argument must be compatible with its parameter. An `int` widens to a `double`. A `double` does not become an `int` without a cast.
- **Boxing** wraps a primitive in an object, such as `int` to `Integer`. **Unboxing** reads the primitive back out.
- `null` is a reference value. It cannot be passed to a primitive parameter such as `int`.

## 3. Why This Concept Exists

Some operations are the same idea for more than one kind of input. Finding the larger of two `int` values and finding the larger of two `double` values are both "maximum". Giving them unrelated names, such as `maxInt` and `maxDouble`, forces every caller to remember which name matches the types in hand.

**Overloading** lets those methods share one name. The caller writes `max(...)`, and the compiler selects the declaration whose parameters fit the arguments.

You already use this. `System.out.println` is overloaded for `int`, `double`, `boolean`, `char`, `String`, and other types. One name prints many kinds of values.

Java uses overloading for another reason as well. The language has no default parameter values. A shorter overload can supply a usual value and call the longer overload.

## 4. Conceptual Explanation

### 4.1 Same name, different parameter lists

JLS §8.4.9: if two methods of a class have the same name and signatures that are not override-equivalent, the name is **overloaded**.

```java
static int max(int left, int right) {
    return left > right ? left : right;
}

static double max(double left, double right) {
    return left > right ? left : right;
}
```

Both methods are named `max`. Their signatures are `max(int, int)` and `max(double, double)`. The Verified program prints `maxInt=9` for `max(3, 9)` and `maxDouble=9.5` for `max(3.0, 9.5)`.

Each overload is a separate method with its own body. Sharing a name does not share the code unless one method calls the other.

### 4.2 What can distinguish overloads

Two declarations overload a name when their signatures differ. The signature changes when any of these change:

| Change | Example signatures |
|--------|--------------------|
| Parameter types | `max(int, int)` and `max(double, double)` |
| Number of parameters | `describe()` and `describe(String)` |
| Order of different types | `pair(int, String)` and `pair(String, int)` |

The Verified program prints `none=none` and `named=Ada`. It also prints `countFirst=3:Ada` and `nameFirst=Ada:3`. Swapping the argument order selected the other overload, which is why the printed pieces appear in the opposite order.

### 4.3 What cannot distinguish overloads

The signature leaves out the return type, the parameter names, and the `throws` clause. Two methods that differ only in those parts have the same signature, and the class cannot declare both.

```java
static int value() { return 1; }
static String value() { return "1"; } // already defined
```

```java
static void print(int x) { }
static void print(int y) { } // already defined
```

The recorded compiles report `method value() is already defined` and `method print(int) is already defined`. A different `throws` clause is the same kind of mistake: `run()` and `run() throws Exception` are one signature.

Chapter 01 showed the same rule with `twice(int)` declared twice. Overloading starts only after the parameter list itself is different.

### 4.4 The compiler chooses the overload

JLS §8.4.9 and §15.12.2: the call is resolved at **compile time**. The compiler uses the method name, the number of arguments, and the compile-time types of the argument expressions. It then records which method the call means.

At run time, that chosen method runs. For the `static` methods in this chapter, the choice made by `javac` is the method that executes.

This is why a call that fits no overload, or that fits two overloads equally well, fails to compile. The program never starts with an unresolved name.

### 4.5 Compile-time types decide the call

The compiler looks at the type of each argument expression as written in the source. It does not wait to see which object a variable holds while the program runs.

```java
static String text(String value) { return "String"; }
static String text(Object value) { return "Object"; }

Object stored = "Ada";
text(stored);
```

`stored` is declared as `Object`. The Verified program prints `declaredObject=Object`, even though the value inside `stored` is the `String` `"Ada"`. The call `text("Ada")` prints `text=String`, because the literal's type is `String`.

Choosing a method from the runtime type of the receiver is **overriding**, which Module 07 teaches. Overloading uses the types known at compile time.

### 4.6 Closest match among primitive types

When several overloads can accept the arguments, the compiler prefers the **most specific** one (JLS §15.12.2.5). Informally, a method is more specific when its parameter types are closer to the arguments.

```java
static String numeric(int value) { return "int"; }
static String numeric(long value) { return "long"; }
```

`numeric(1)` prints `intArg=int`. The literal `1` is an `int`, so `numeric(int)` is an exact match. `numeric(long)` would also work, because `int` widens to `long`, but the exact match wins.

`numeric(1L)` prints `longArg=long`. The literal `1L` is a `long`, and a `long` does not narrow to an `int` in a call.

A `char` widens to an `int`. With both `kind(char)` and `kind(int)`, the Verified program prints `letter=char:A` for `kind('A')` and `code=int:65` for `kind(65)`. With only the `numeric` overloads, which have no `char` version, `numeric('A')` prints `charWidens=int`.

The same widening rule selects `max(double, double)` for `max(3, 9.5)`. The `int` argument `3` widens to `3.0`. The Verified program prints `maxWiden=9.5`.

### 4.7 Widening is tried before boxing

Overload resolution happens in phases (JLS §15.12.2). The first phase allows identity and widening. It does not allow boxing. Only if that phase finds no method does the compiler try again and allow boxing and unboxing.

That order keeps older calls stable. A call that already matched by widening keeps matching that way after a boxed overload is added.

```java
static String preferWiden(long value) { return "long"; }
static String preferWiden(Integer value) { return "Integer"; }
```

`preferWiden(1)` prints `widenBeatsBox=long`. The `int` widens to `long` in the first phase, so the `Integer` overload is never considered for that call.

Some calls never need that second phase, and one call does:

| Call | Phase | Why |
|------|-------|-----|
| `numeric(Integer.valueOf(1))` | first | the argument is already an `Integer`, so `numeric(Integer)` is an exact match |
| `numeric(null)` | first | `null` already matches a reference parameter; `Integer` is more specific than `Object` |
| `numeric(1.5)` | second | no primitive overload accepts `double`, so `1.5` boxes to `Double`, and `Double` matches `Object` |

The Verified program prints `boxed=Integer`, `nullArg=Integer`, and `decimal=Object`. Only the `double` call uses boxing. `null` is a reference value, so matching it to `Integer` is a reference conversion, not boxing.

### 4.8 Reference types and `null`

For reference parameters, the more specific type is the subtype. `String` is more specific than `Object`.

```java
text("Ada");  // String
text(null);   // String
```

The Verified program prints `text=String` and `textNull=String`. The `null` literal can be a `String` or an `Object`. `text(String)` wins because every `String` is an `Object`, while the reverse is false.

If neither reference type is more specific, a `null` argument is ambiguous. `String` and `StringBuilder` are unrelated for this purpose, so `either(null)` fails to compile.

### 4.9 Ambiguous calls

A call is **ambiguous** when two or more overloads are applicable and none is more specific than the others. The compiler reports the call and names the methods that matched.

```java
static void mix(int a, double b) { }
static void mix(double a, int b) { }

mix(1, 2); // ambiguous
```

Each overload can accept `mix(1, 2)` by widening one argument. The first widens `2` to `2.0`. The second widens `1` to `1.0`. Neither parameter list is closer on both positions, so the call fails.

A cast makes the choice explicit: `mix(1, 2.0)` selects `mix(int, double)`.

Boxing can create the same tie:

```java
static void g(int i, Integer n) { }
static void g(Integer n, int i) { }

g(1, 1); // ambiguous
```

Each overload needs one boxing conversion. Neither is more specific.

### 4.10 No applicable method

If every phase fails, the compiler reports `no suitable method found` and explains why each overload was rejected.

`show(1.5)` fails when the only overloads are `show(String)` and `show(int)`. A `double` does not convert to a `String`, and converting a `double` to an `int` would lose the fraction.

### 4.11 The return type does not select the overload

Overload resolution finishes before the compiler checks whether the result fits the surrounding code. JLS example 15.12.2-2 makes the same point: the chosen method is the one whose parameters match, even when its return type is inconvenient.

```java
static int test(String s) { return s.length(); }
static String test(Object o) { return "obj"; }

String s = test("Ada"); // selects test(String)
```

`"Ada"` is a `String`, so `test(String)` is more specific than `test(Object)`. That method returns an `int`. The assignment to `String` then fails with `int cannot be converted to String`. The compiler does not switch to `test(Object)` to make the assignment work.

### 4.12 One overload can call another

A short overload often forwards to a longer one. That is how Java code offers a usual value without default parameters.

```java
static int clamp(int value, int low, int high) {
    if (value < low) {
        return low;
    }
    if (value > high) {
        return high;
    }
    return value;
}

static int clamp(int value) {
    return clamp(value, 0, 100);
}
```

`clamp(150)` selects the one-argument method, which calls `clamp(150, 0, 100)`. The Verified program prints `defaultClamp=100` and `rangeClamp=0`.

Keep the shared work in one body. If both overloads copy the same checks, a later fix can update one copy and miss the other.

### 4.13 When a shared name helps

Overloading helps when every overload means the same operation and the arguments make the choice obvious. `max`, `println`, and `clamp` fit that description.

Distinct names are clearer when the overloads would do different jobs, or when a reader cannot see the argument types. `print(String)` and `print(int)` are fine. `save(String)` that writes a file and `save(int)` that stores a record id are easier to follow as `saveText` and `saveId`.

A large family of overloads also gets harder to predict, especially once widening, boxing, and `null` enter the call. Chapter 04 adds varargs, which is another source of surprising choices.

## 5. Mechanism and Execution Flow

For a call such as `max(3, 9.5)`:

1. The compiler evaluates nothing yet. It looks up methods named `max` that the call can access.
2. It keeps the overloads whose parameter count matches the argument count.
3. It tries to match each argument using widening and the other conversions allowed without boxing.
4. If more than one overload still matches, it selects the most specific one.
5. If that phase finds nothing, it repeats the search and allows boxing and unboxing.
6. If the call is still unmatched, it tries variable-arity matching, which Chapter 04 explains.
7. If exactly one method wins, the compiler checks that the call is otherwise legal, including the return type.
8. When the program runs, that method's body executes with the argument values.

```mermaid
flowchart TD
  call["Call with a name and arguments"] --> lookup["Find accessible methods with that name"]
  lookup --> widen["Match using widening, without boxing"]
  widen -->|one most specific method| chosen["Record the chosen method"]
  widen -->|no match| boxing["Match again and allow boxing"]
  boxing -->|one most specific method| chosen
  boxing -->|no match| varargs["Try varargs matching"]
  widen -->|equally specific methods| amb["Compile error: ambiguous"]
  boxing -->|equally specific methods| amb
  varargs -->|no match| none["Compile error: no suitable method"]
  varargs -->|one most specific method| chosen
  chosen --> run["At run time, execute that method"]
```

Follow the arrows from the top. The compiler walks the match steps in order and stops at the first step that finds usable methods. A tie at that step is an error. Only a successful choice reaches the run-time step. The varargs step is listed so the sequence is complete; this chapter's examples are resolved before that step.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Overloading** | Declaring methods with the same name and different signatures |
| **Overload** | One of those methods |
| **Signature** | The method name plus its parameter types |
| **Overload resolution** | The compile-time process that selects one method for a call |
| **Applicable method** | A method the arguments can be passed to under the current phase's conversions |
| **Most specific method** | The applicable method whose parameter types are closest to the arguments |
| **Ambiguous call** | A call with two or more applicable methods and no single most specific method |
| **Widening** | A conversion to a wider type, such as `int` to `long` or `int` to `double` |
| **Boxing** | Wrapping a primitive in its wrapper object, such as `int` to `Integer` |

## 7. Syntax and Language Rules

- Overloads share a name and must differ in parameter types, parameter count, or the order of different parameter types.
- The return type, parameter names, modifiers, and `throws` clause do not distinguish overloads.
- The compiler selects the overload from the argument count and the compile-time argument types (JLS §15.12.2).
- Widening is considered before boxing.
- Among applicable methods, the most specific method is chosen (JLS §15.12.2.5).
- A call with no applicable method, or with no single most specific method, is a compile-time error.
- The return type of the call is checked after the overload is chosen.
- `null` matches reference parameters. If several reference overloads match, the most specific reference type wins.

## 8. Step-by-Step Examples

### 8.1 Verified program

File: [`examples/04-methods/03-overloading/Overloading.java`](../examples/04-methods/03-overloading/Overloading.java)

```bash
javac Overloading.java
java Overloading
```

**Verified output:**

```text
maxInt=9
maxDouble=9.5
maxWiden=9.5
none=none
named=Ada
countFirst=3:Ada
nameFirst=Ada:3
letter=char:A
code=int:65
intArg=int
longArg=long
boxed=Integer
charWidens=int
nullArg=Integer
decimal=Object
widenBeatsBox=long
text=String
textNull=String
declaredObject=Object
defaultClamp=100
rangeClamp=0
```

Reading the important results:

- `maxInt`, `maxDouble`, and `maxWiden` show an exact `int` match, an exact `double` match, and a widened mixed call.
- `none` and `named` show overloads that differ by parameter count.
- `countFirst` and `nameFirst` show overloads that differ by parameter order.
- `letter` and `code` show that a `char` literal and an `int` literal select different overloads.
- `intArg`, `longArg`, and `charWidens` show exact matches and widening.
- `boxed`, `nullArg`, and `decimal` show choices that need a reference parameter.
- `widenBeatsBox=long` shows widening winning over boxing.
- `text`, `textNull`, and `declaredObject` show the most specific reference type, including the compile-time type of a variable.
- `defaultClamp` and `rangeClamp` show a short overload calling the full overload.

### 8.2 Verified compile failure: return type only

File: [`examples/04-methods/03-overloading/BrokenReturnTypeOnly.java`](../examples/04-methods/03-overloading/BrokenReturnTypeOnly.java)

```text
BrokenReturnTypeOnly.java:13: error: method value() is already defined in class BrokenReturnTypeOnly
    static String value() {
                  ^
1 error
```

### 8.3 Verified compile failure: parameter names only

File: [`examples/04-methods/03-overloading/BrokenParameterNamesOnly.java`](../examples/04-methods/03-overloading/BrokenParameterNamesOnly.java)

```text
BrokenParameterNamesOnly.java:12: error: method print(int) is already defined in class BrokenParameterNamesOnly
    static void print(int y) {
                ^
1 error
```

### 8.4 Verified compile failure: ambiguous widening

File: [`examples/04-methods/03-overloading/BrokenAmbiguousMix.java`](../examples/04-methods/03-overloading/BrokenAmbiguousMix.java)

```text
BrokenAmbiguousMix.java:16: error: reference to mix is ambiguous
        mix(1, 2);
        ^
  both method mix(int,double) in BrokenAmbiguousMix and method mix(double,int) in BrokenAmbiguousMix match
1 error
```

### 8.5 Verified compile failure: ambiguous `null`

File: [`examples/04-methods/03-overloading/BrokenAmbiguousNull.java`](../examples/04-methods/03-overloading/BrokenAmbiguousNull.java)

```text
BrokenAmbiguousNull.java:16: error: reference to either is ambiguous
        either(null);
        ^
  both method either(String) in BrokenAmbiguousNull and method either(StringBuilder) in BrokenAmbiguousNull match
1 error
```

### 8.6 Verified compile failure: no applicable overload

File: [`examples/04-methods/03-overloading/BrokenNoApplicable.java`](../examples/04-methods/03-overloading/BrokenNoApplicable.java)

```text
BrokenNoApplicable.java:17: error: no suitable method found for show(double)
        show(1.5);
        ^
    method BrokenNoApplicable.show(String) is not applicable
      (argument mismatch; double cannot be converted to String)
    method BrokenNoApplicable.show(int) is not applicable
      (argument mismatch; possible lossy conversion from double to int)
1 error
```

### 8.7 Verified compile failure: return type ignored during selection

File: [`examples/04-methods/03-overloading/BrokenReturnTypeIgnored.java`](../examples/04-methods/03-overloading/BrokenReturnTypeIgnored.java)

```text
BrokenReturnTypeIgnored.java:19: error: incompatible types: int cannot be converted to String
        String s = test("Ada");
                       ^
1 error
```

### 8.8 A cast that resolves a tie (Illustrative)

```java
mix(1, 2.0); // selects mix(int, double)
mix(1.0, 2); // selects mix(double, int)
```

The cast, or a literal whose type already matches, gives one overload an exact argument and leaves the other needing a conversion.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Changing only the return type | The second declaration is rejected as already defined |
| Renaming parameters to create an overload | Parameter names are not part of the signature |
| Expecting the runtime object to choose the overload | The declared type of the argument chooses it |
| Expecting the assignment target to choose the overload | The arguments choose it; the return type is checked afterward |
| Assuming `preferWiden(1)` selects `Integer` | `int` widens to `long` before boxing is considered |
| Calling `mix(1, 2)` with crossed `int`/`double` overloads | The call is ambiguous |
| Passing `null` to unrelated reference overloads | The call is ambiguous |
| Copying the same logic into every overload | One overload should call the other |

## 10. Edge Cases and Limitations

- An `int` literal does not select a `byte` parameter. Invocation conversion does not narrow `5` to `byte`, as Chapter 02 showed.
- If both `f(int)` and `f(Integer)` exist, `f(1)` selects `f(int)` and `f(null)` selects `f(Integer)`. `null` cannot be unboxed to `int`.
- A method added later can change which overload a recompiled call selects. Code compiled against the old class keeps the method chosen at its own compile time (JLS §15.12.2).
- Varargs matching is a later phase. A fixed-arity match wins over a varargs match. Chapter 04 covers the pitfalls.
- Generic methods, lambdas, and method references add further overload rules. Those belong to Modules 13 and 16.
- Constructors can be overloaded too. Module 06 teaches constructors.
- This chapter's methods are `static`. An instance call still chooses the overload at compile time; the runtime receiver then matters for overriding, which Module 07 teaches.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Overload one operation for several types | Callers learn one name | Readers must know the resolution rules |
| Short overload that calls the full overload | A usual value without default parameters | The short form hides the supplied value |
| Distinct names for different jobs | The call site states the intent | More names to remember |
| Many overloads that differ only slightly | Flexible calls | Ambiguous and surprising matches become more likely |

Prefer overloads that do the same job. Prefer one implementation that the other overloads call. When a call would be unclear, a distinct name or an explicit cast is easier to maintain than a clever overload set.

## 12. Language Comparisons

| Language | How similar operations are named |
|----------|----------------------------------|
| Java | Overloads share a name and differ in parameter lists. There are no default parameter values. |
| Python | One function can give parameters default values. The same name is not declared once per type. |
| Go | Methods are not overloaded. Each method name in a type is unique, and extra cases use different names or options. |
| C# | Overloading works much like Java, and C# also allows optional parameters. |

A reader coming from Python may look for `clamp(value, low=0, high=100)`. Java's substitute is the pair of `clamp` overloads in this chapter.

## 13. Real-World Use Cases

- Printing values with `System.out.println`
- `Math.max` and `Math.abs` for more than one numeric type
- `String.valueOf` for converting different types to text
- A parser that accepts either text or an already split value, when both paths mean the same parse
- A helper with a full form and a short form that fills in a usual bound

## 14. Revision and Mastery

Track B recap:

- Overloads share a name and differ in signatures.
- Return type, parameter names, and `throws` do not create overloads.
- The compiler selects the overload from compile-time argument types.
- Widening is considered before boxing.
- The most specific applicable method wins. A tie is ambiguous.
- The return type is checked after selection.

Mastery checks:

1. Why does `text(stored)` select `text(Object)` when `stored` holds `"Ada"`?
2. Why does `preferWiden(1)` select `long` rather than `Integer`?
3. Why does `String s = test("Ada")` fail even though `test(Object)` returns a `String`?

## 15. Exercises

### Beginner

1. Write `area(int side)` for a square and `area(int width, int height)` for a rectangle.
2. In `describe()` and `describe("Ada")`, what differs between the two signatures?
3. Why is a second method `static long max(int left, int right)` illegal beside `static int max(int left, int right)`?
4. Which overload does `kind(65)` select when both `kind(char)` and `kind(int)` exist?

### Intermediate

5. Which `max` overload does `max(3, 9.5)` select, and what value does it return?
6. `Object stored = "Ada";` Which overload does `text(stored)` select?
7. Fix the ambiguous call `mix(1, 2)` so that `mix(int, double)` is selected.
8. Write `clamp(int value)` so that it uses the range `0` to `100` by calling the three-argument `clamp`.

### Advanced

9. With `preferWiden(long)` and `preferWiden(Integer)`, which method does `preferWiden(1)` select, and in which phase?
10. Why is `either(null)` ambiguous for `either(String)` and `either(StringBuilder)`, while `text(null)` is legal for `text(String)` and `text(Object)`?
11. When should `save(String)` and `save(int)` be renamed instead of overloaded?

## 16. Interview Questions

1. **What is method overloading?** Several methods share a name and differ in their parameter lists. The compiler selects one from the call's arguments.
2. **Can two methods differ only by return type?** No. The return type is not part of the signature.
3. **When is an overload chosen?** At compile time, using the argument count and the compile-time argument types.
4. **What makes a call ambiguous?** Two or more applicable overloads, and none more specific than the others.
5. **How does Java offer a usual argument value?** A shorter overload supplies the value and calls the longer overload.

## 17. Solutions and Discussion

1. `static int area(int side) { return side * side; }` and `static int area(int width, int height) { return width * height; }` The parameter counts differ, so the names can match.
2. `describe()` has no parameters. `describe(String)` has one `String` parameter. The parameter count is part of the signature.
3. Both declarations have the signature `max(int, int)`. The return type does not make a new overload.
4. `kind(int)`. The literal `65` has type `int`.
5. `max(double, double)`. The `int` widens to `double`, and the result is `9.5`.
6. `text(Object)`. Resolution uses the declared type of `stored`, which is `Object`.
7. Write `mix(1, 2.0)`. The second argument is already a `double`, so `mix(int, double)` matches exactly.
8. `static int clamp(int value) { return clamp(value, 0, 100); }` The short call reuses the full range check.
9. `preferWiden(long)`. In the first phase, `int` widens to `long` and boxing is not allowed, so the `Integer` overload is not a candidate yet.
10. `String` is a subtype of `Object`, so `text(String)` is more specific. `String` and `StringBuilder` are unrelated, so neither `null` match is more specific.
11. Rename them when the two methods do different jobs. A shared name promises the same operation, and a reader who cannot see the argument types cannot tell the jobs apart.

## 18. Chapter Summary

- Overloading gives one name to methods with different parameter lists.
- The signature, not the return type, decides whether two declarations can coexist.
- The compiler chooses the overload from the compile-time argument types.
- Widening is tried before boxing, and the most specific match wins.
- An ambiguous call and an unmatched call are compile-time errors.
- A short overload can call a longer one to supply a usual value.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Varargs | [Chapter 04](04-varargs.md) |
| Pass-by-value | Chapter 06 |
| Instance methods | Chapter 08 |
| Constructors | Module 06 |
| Overriding | Module 07 |
| Generic methods | Module 13 |

Next: [04-varargs.md](04-varargs.md)

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.9 Overloading](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.9)
- [JLS §8.4.2 Method Signature](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.2)
- [JLS §15.12.2 Determine Method Signature](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2)
- [JLS §15.12.2.5 Choosing the Most Specific Method](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2.5)
- [JLS §5.3 Invocation Contexts](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.3)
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

- Performance → overload resolution is a compile-time choice; call cost belongs with later JVM chapters.
- Security → validating arguments is covered with contracts in Chapter 09.
