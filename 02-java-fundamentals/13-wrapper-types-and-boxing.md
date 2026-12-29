# Wrapper Types and Boxing

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 13 — Wrapper Types and Boxing  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/13-wrapper-types-boxing/WrapperBoxing.java` and `WrapperProbes.java` compiled and ran. `UnboxNull.java` produced the recorded `NullPointerException`. `BrokenIntFromNull.java` and `BrokenParseIntToInteger.java` produced the recorded `javac` errors. `DeprecatedIntegerConstructor.java` compiled with the recorded removal warning and then ran. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Name the eight **wrapper classes** and the primitive each one holds.
- Distinguish an `int` value from an `Integer` object, including `Integer.MAX_VALUE` as a named constant.
- Explain **boxing** as the conversion from a primitive to its wrapper, and **unboxing** as the reverse conversion.
- Predict when the compiler inserts boxing, such as `Integer boxed = 42` and `Object asObject = 42`.
- Use `Integer.valueOf`, `Integer.parseInt`, and `intValue`, and say why `new Integer(...)` is deprecated for removal.
- Explain that a wrapper local may be `null`, while a primitive local cannot.
- Compare wrapped values with `equals`, and treat `==` on wrappers as an identity test.
- State the JLS identity rule for boxing constant values in `-128`..`127`, and treat identity outside that range as unspecified.
- Recognize `NullPointerException` when a `null` wrapper is unboxed.

## 2. Prerequisites

- [02-primitive-types.md](02-primitive-types.md) — eight primitives; `Integer.MAX_VALUE` as a named constant
- [03-literals-and-variables.md](03-literals-and-variables.md) — `null` literal; locals versus fields
- [06-strings-introduction.md](06-strings-introduction.md) — reference types, `equals` versus `==`, `null`, `NullPointerException`
- [07-type-conversion-and-casting.md](07-type-conversion-and-casting.md) — `Integer.parseInt`, `NumberFormatException`

Refreshers used here:

- A **primitive** holds its value directly. An `int` local stores `42`, not a reference to `42`.
- A **reference type** variable holds a reference to an object, or `null`.
- `==` on primitives compares values. `==` on references asks whether both sides are `null` or both refer to the same object.
- `equals` on a `String` compares content. Wrapper classes also override `equals` to compare wrapped values.
- `Integer.parseInt("42")` reads decimal text and returns an `int`.
- `Integer.MAX_VALUE` is a `static final` constant. Using that name does not create an `Integer` object for your local.

This chapter needs a few extra forms. They are explained before the Verified programs use them:

- A **class** is a named type that can have fields and methods. Module 06 teaches classes. This chapter uses the library classes `Integer`, `Boolean`, and the other wrappers.
- `boxed.intValue()` calls an instance method on an `Integer` object and returns the primitive `int`.
- `static` methods such as `Integer.valueOf(42)` are called on the class name. Module 04 teaches methods. This chapter uses those library calls.
- A **compile warning** reports a problem that still allows a `.class` file. A **compile error** stops compilation.
- `@Deprecated(since="9", forRemoval=true)` marks an API that remains in Java 21 and is scheduled for later removal.

Generics, collections, and the full autoboxing trap catalog are later topics. This chapter teaches wrappers and boxing at a usable first level.

## 3. Why This Concept Exists

Java keeps two families of types.

Primitives are cheap and direct: `int`, `boolean`, `char`, and the rest. Some parts of the language and library need **objects**:

- A variable of type `Object` can refer to any object. It cannot hold a raw `int` unless that `int` is first wrapped.
- Later collections such as `List<Integer>` store objects. Generics cannot take `int` as a type argument.
- A missing number is sometimes represented as `null`. A primitive `int` has no `null` value.

A **wrapper class** puts one primitive value inside an object. **Boxing** creates that object from a primitive. **Unboxing** reads the primitive back out.

Chapter 02 already used `Integer.MAX_VALUE`. That constant lives on the `Integer` class. This chapter is about `Integer` as a type for values: `Integer boxed = 42`.

## 4. Conceptual Explanation

### 4.1 Eight primitives, eight wrappers

Each primitive has a matching wrapper in `java.lang`:

| Primitive | Wrapper | Unwrap method |
|-----------|---------|----------------|
| `boolean` | `Boolean` | `booleanValue()` |
| `byte` | `Byte` | `byteValue()` |
| `short` | `Short` | `shortValue()` |
| `char` | `Character` | `charValue()` |
| `int` | `Integer` | `intValue()` |
| `long` | `Long` | `longValue()` |
| `float` | `Float` | `floatValue()` |
| `double` | `Double` | `doubleValue()` |

`Integer` and `Character` use longer names than their primitives. The other six wrappers capitalize the primitive name.

`Integer`, `Long`, `Double`, and the other numeric wrappers extend `Number`. That fact matters later for APIs that accept any number object. This chapter uses `Number` only as orientation.

Wrapper classes are **value-based**. The library asks you to treat equal instances as interchangeable and to avoid using them as lock objects. Synchronization waits for Module 24. The usable rule now: compare wrapped values with `equals`, and do not depend on two wrappers being the same object unless a documented cache rule says so.

### 4.2 `int` and `Integer` are different types

```java
int primitive = 42;
Integer boxed = 42;
```

`primitive` holds the 32-bit value `42`. `boxed` holds a reference to an `Integer` object whose field is `42`.

Those types are not interchangeable in every context:

| Question | `int` | `Integer` |
|----------|-------|-----------|
| Can the local be `null`? | no | yes |
| Can you call `intValue()`? | no | yes |
| Can you write `boxed + 1`? | yes, ordinary `+` | yes, after unboxing |
| Does `==` compare the numeric value? | yes | no; `==` tests identity |
| Does assignment copy the numeric value into a new primitive slot? | yes | assignment copies the reference |

`int value = null;` is a compile error: `incompatible types: <null> cannot be converted to int`.

`Integer missing = null;` compiles. The local then refers to no object.

### 4.3 Boxing conversion

JLS §5.1.7: **boxing conversion** treats a primitive expression as the corresponding wrapper reference. There are nine boxing conversions: the eight primitives, plus the null type to the null type.

```java
Integer boxed = primitive;
Object asObject = primitive;
```

In the first assignment, the target type is `Integer`, so `42` is boxed to `Integer`. In the second, the target type is `Object`. Java boxes `42` to `Integer`, then treats that `Integer` as an `Object`.

At run time, boxing an `int` `p` produces an `Integer` `r` such that `r.intValue() == p`. The other wrappers follow the same pattern. `NaN` boxing produces a wrapper whose `isNaN()` is `true`.

Boxing can throw `OutOfMemoryError` if a new wrapper instance must be allocated and memory is exhausted.

The compiler inserts boxing. You do not have to write `Integer.valueOf(primitive)` for `Integer boxed = primitive`. Writing `valueOf` is still useful when you want the conversion to be visible.

### 4.4 Unboxing conversion

JLS §5.1.8: **unboxing conversion** treats a wrapper reference as the corresponding primitive.

```java
int unboxed = boxed;
int plus = boxed + 1;
```

`unboxed` receives `boxed.intValue()`. `boxed + 1` unboxes `boxed`, adds `1`, and produces an `int`.

If the wrapper reference is `null`, unboxing throws `NullPointerException`. The Verified failure program assigned `Integer missing = null` to an `int` and recorded:

```text
NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because "<local1>" is null
```

That message is the JDK’s description of the failed unboxing call. Test `missing == null` before unboxing, or keep the value as a primitive when absence is impossible.

### 4.5 `valueOf`, `parseInt`, and the deprecated constructors

`Integer` offers several conversions:

| Call | Returns | Typical use |
|------|---------|-------------|
| `Integer.parseInt("42")` | `int` | text to primitive |
| `Integer.valueOf("42")` | `Integer` | text to wrapper |
| `Integer.valueOf(42)` | `Integer` | primitive to wrapper |
| `boxed.intValue()` | `int` | wrapper to primitive |

`valueOf(String)` parses the same way `parseInt` does, then returns an `Integer`. Bad text still throws `NumberFormatException`.

`Integer.parseInt("42")` returns `int`. A primitive has no methods. `parsed.equals(42)` fails to compile with `int cannot be dereferenced`. If you need an `Integer`, write `Integer.valueOf("42")`, or assign the `int` to an `Integer` and let boxing happen.

The constructors `Integer(int)` and `Integer(String)` are deprecated since Java 9 and marked for removal. The Verified compile of `new Integer(42)` printed:

```text
warning: [removal] Integer(int) in Integer has been deprecated and marked for removal
```

The program still ran and printed `constructed=42`. Prefer `valueOf`. The API says `valueOf(int)` is likely to yield better space and time performance because it can reuse cached instances.

`Boolean.parseBoolean("True")` returns `true`. Any string other than `"true"`, ignoring case, yields `false`, including `null`. That is a library parsing rule, not a boxing rule. Chapter 05 used primitive `boolean`. This chapter needs `Boolean` as the wrapper.

### 4.6 `equals` and `==`

Chapter 06 taught that `==` on references tests identity, and `equals` tests content. Wrappers follow that split.

```java
Integer farA = 128;
Integer farB = 128;
boolean sameObject = farA == farB;
boolean sameValue = farA.equals(farB);
```

On the Verified run, `farSame` printed `false` and `farEquals` printed `true`. The two objects held the same `int` and were still distinct objects.

Use `equals` when the question is “do these wrappers hold the same value?” Use `==` when the question is “is this the same object?” or “is this reference `null`?”

`farA.equals(farB)` is safe when `farA` is non-null. If `farA` might be `null`, test for `null` first, or write `Integer.valueOf(128).equals(farA)` so the receiver is never `null`.

When one operand of `==` is a primitive and the other is a wrapper, Java unboxes the wrapper and compares primitive values. `boxed == 42` unboxes `boxed`. If `boxed` is `null`, that comparison throws `NullPointerException`. Module 10 deepens these mixed comparisons.

### 4.7 Caching and identity

Chapter 10 defined a **constant expression** as a compile-time expression built from literals, certain operators, and constant variables. JLS §5.1.7 gives a pragmatic identity rule. If boxing converts a constant expression of type `boolean`, `byte`, `char`, `short`, `int`, or `long`, and the value is `true`, `false`, a `char` in `'\u0000'`..`'\u007f'`, or an integer in `-128`..`127`, then two boxing conversions of that value always produce references `a` and `b` with `a == b`.

The Verified program boxed the constants `127` twice. `cacheSame` printed `true`. That result is required by the JLS.

The same program boxed the constants `128` twice. `farSame` printed `false` on this JDK. The JLS does not require `false`. It only refuses to promise identity outside the listed ranges. Another implementation could share those objects. Do not write code that depends on two boxed `Integer` values of `128` being the same object.

`Integer.valueOf(int)` always caches `-128` through `127`, and may cache a wider range. The Verified probe called `Integer.valueOf(n)` twice with a runtime `n` of `127`. `runtime127Same` printed `true`, which matches that API cache guarantee. The same probe with `128` printed `runtime128Same=false` on this JDK.

`Boolean.valueOf(true)` returns `Boolean.TRUE`. The probe printed `booleanSame=true`.

Character boxing of `'A'` printed `charASame=true`. Character boxing of `(char) 200` printed `char200Same=false` on this JDK. `200` is outside `'\u0000'`..`'\u007f'`.

`new Integer(128)` always allocates a new object. The probe printed `valueOfVsNew=false` and `valueOfVsNewEquals=true`.

Module 10 returns to caches, unboxing `NullPointerException`, and `==` traps in more combinations. This chapter needs the first rule: compare values with `equals`, and treat identity as unspecified unless the JLS constant-range rule applies.

### 4.8 When to use a primitive and when to use a wrapper

Prefer the primitive when the value is always present and ordinary operators are enough:

```java
int age = 21;
int next = age + 1;
```

Use the wrapper when the surrounding type needs an object, or when `null` is a deliberate “no value” marker:

```java
Integer maybeAge = null;
Object asObject = 21;
```

`null` as a missing value is easy to unbox by accident. Module 18 teaches `Optional` as a clearer “maybe absent” type. Until then, if you store a wrapper, test for `null` before unboxing.

### 4.9 False friends

| Idea | Habit from some other languages | Java in this chapter |
|------|----------------------------------|----------------------|
| Every number is an object | some languages box always | Java has primitives and wrappers |
| `==` on boxed integers | sometimes compares values | wrapper `==` tests identity |
| `null` as `0` | some APIs coerce | unboxing `null` throws |
| `parseInt` returns a wrapper | easy mix-up with `valueOf` | `parseInt` returns `int` |
| `new Integer(42)` | older Java style | deprecated for removal; use `valueOf` |

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  prim["int value 42"]
  box["boxing conversion"]
  wrap["Integer object holding 42"]
  obj["Object reference to that Integer"]
  unbox["unboxing conversion"]
  back["int value 42"]
  missing["Integer missing = null"]
  npe["unboxing throws NullPointerException"]

  prim --> box --> wrap
  wrap --> obj
  wrap --> unbox --> back
  missing --> npe
```

The diagram shows the two successful paths and the failure path. Boxing turns a primitive into a wrapper object. That object can be used where a reference is required, including `Object`. Unboxing reads the primitive back. Unboxing `null` throws.

For `Integer boxed = primitive;`:

1. The compiler sees `int` assigned to `Integer`.
2. It inserts a boxing conversion.
3. At run time, an `Integer` is obtained whose `intValue()` is `42`.
4. `boxed` stores a reference to that object.

For `int plus = boxed + 1;`:

1. `+` needs numeric operands.
2. `boxed` is unboxed to `int`.
3. The addition produces `43`.

For `int value = missing;` when `missing` is `null`:

1. The compiler inserts unboxing from `Integer` to `int`.
2. At run time, unboxing `null` throws `NullPointerException`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Wrapper class** | Class that holds one primitive value in an object |
| **Boxing** | Conversion from a primitive to its wrapper |
| **Unboxing** | Conversion from a wrapper to its primitive |
| **Autoboxing** | Compiler-inserted boxing or unboxing |
| **`valueOf`** | Factory method that returns a wrapper instance |
| **`parseInt`** | `Integer` method that returns a primitive `int` from text |
| **Value-based class** | Library class whose equal instances should be treated as interchangeable |
| **Identity** | Whether two references point to the same object |

## 7. Syntax and Language Rules

- Each of the eight primitives has one wrapper class in `java.lang`.
- `Integer boxed = 42;` is legal. The compiler boxes.
- `int n = boxed;` is legal when `boxed` is a non-null `Integer`. A `null` wrapper throws at run time.
- `int n = null;` is a compile error.
- `Object o = 42;` boxes, then stores the wrapper as an `Object`.
- `Integer.parseInt` returns `int`. `Integer.valueOf` returns `Integer`.
- Prefer `Integer.valueOf` to `new Integer(...)`. The constructor is deprecated for removal.
- Compare wrapper values with `equals`. Use `==` for identity or a `null` test.
- Boxing constant integers in `-128`..`127` shares identity. Other boxed identities are unspecified.
- Unboxing `null` throws `NullPointerException`.

## 8. Step-by-Step Examples

### 8.1 Verified program: `WrapperBoxing`

File: [`examples/02-fundamentals/13-wrapper-types-boxing/WrapperBoxing.java`](../examples/02-fundamentals/13-wrapper-types-boxing/WrapperBoxing.java)

```powershell
javac WrapperBoxing.java
java WrapperBoxing
```

```text
primitive=42
boxed=42
unboxed=42
asObject=42
fromValueOf=42
fromText=42
parsed=42
plus=43
intValue=42
cacheSame=true
farSame=false
farEquals=true
flag=true
letter=A
wide=42
price=3.5
missingIsNull=true
```

How to read the output:

- `primitive`, `boxed`, `unboxed`, and `asObject` all print `42`. Boxing and unboxing preserve the numeric value.
- `fromValueOf` and `fromText` are `Integer` results. `parsed` is the primitive from `parseInt`.
- `plus=43` shows unboxing before `+`. `intValue=42` is the explicit unwrap.
- `cacheSame=true` is the JLS constant-range identity rule for `127`.
- `farSame=false` is this JDK’s result for boxed `128`. `farEquals=true` is the value comparison.
- `flag`, `letter`, `wide`, and `price` show other wrappers.
- `missingIsNull=true` is the `null` test on an `Integer` local.

### 8.2 Verified probes: `WrapperProbes`

File: [`examples/02-fundamentals/13-wrapper-types-boxing/WrapperProbes.java`](../examples/02-fundamentals/13-wrapper-types-boxing/WrapperProbes.java)

```powershell
javac WrapperProbes.java
java WrapperProbes
```

`javac` also printed the removal warning for `new Integer(128)`.

```text
runtime127Same=true
runtime128Same=false
valueOfVsNew=false
valueOfVsNewEquals=true
booleanSame=true
charASame=true
char200Same=false
parsedBox=42
```

- `runtime127Same=true` shows `Integer.valueOf` cache reuse for `127` on this JDK.
- `runtime128Same=false` shows distinct objects for `128` on this JDK.
- `valueOfVsNew=false` shows that `new Integer(128)` allocated a different object. `equals` still matched.
- `booleanSame=true` shows shared `Boolean.TRUE`.
- `charASame=true` is required for `'A'`. `char200Same=false` is this JDK’s result for a `char` outside the required range.
- `parsedBox=42` shows `parseInt` returning `int`, then boxing into `Integer`.

### 8.3 Verified runtime failure: unboxing `null`

File: [`examples/02-fundamentals/13-wrapper-types-boxing/UnboxNull.java`](../examples/02-fundamentals/13-wrapper-types-boxing/UnboxNull.java)

```java
Integer missing = null;
int value = missing;
```

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because "<local1>" is null
	at UnboxNull.main(UnboxNull.java:11)
```

The assignment compiled. Unboxing needed an `Integer` object and found `null`.

### 8.4 Verified compile failure: `null` assigned to `int`

File: [`examples/02-fundamentals/13-wrapper-types-boxing/BrokenIntFromNull.java`](../examples/02-fundamentals/13-wrapper-types-boxing/BrokenIntFromNull.java)

```text
BrokenIntFromNull.java:9: error: incompatible types: <null> cannot be converted to int
        int value = null;
                    ^
1 error
```

A primitive local has no `null` value.

### 8.5 Verified compile failure: `equals` on a parsed `int`

File: [`examples/02-fundamentals/13-wrapper-types-boxing/BrokenParseIntToInteger.java`](../examples/02-fundamentals/13-wrapper-types-boxing/BrokenParseIntToInteger.java)

```java
int parsed = Integer.parseInt("42");
System.out.println(parsed.equals(42));
```

```text
BrokenParseIntToInteger.java:11: error: int cannot be dereferenced
        System.out.println(parsed.equals(42));
                                 ^
1 error
```

`parseInt` returned a primitive. Method calls need a reference.

### 8.6 Verified deprecated constructor

File: [`examples/02-fundamentals/13-wrapper-types-boxing/DeprecatedIntegerConstructor.java`](../examples/02-fundamentals/13-wrapper-types-boxing/DeprecatedIntegerConstructor.java)

```powershell
javac -Xlint:removal DeprecatedIntegerConstructor.java
java DeprecatedIntegerConstructor
```

```text
DeprecatedIntegerConstructor.java:11: warning: [removal] Integer(int) in Integer has been deprecated and marked for removal
        Integer constructed = new Integer(42);
                              ^
1 warning
```

```text
constructed=42
```

The constructor still works in Java 21. The warning is the reason to write `Integer.valueOf(42)` instead.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| `Integer` and `int` are the same type | `int` is primitive. `Integer` is a wrapper reference type |
| `Integer.MAX_VALUE` means the local is an `Integer` | That name is an `int` constant on the `Integer` class |
| `parseInt` returns `Integer` | `parseInt` returns `int`. `valueOf` returns `Integer` |
| `==` compares boxed numbers | Wrapper `==` tests identity. Use `equals` for values |
| Boxed `128 == 128` is always false | This JDK printed `false`. The JLS does not promise identity there |
| A missing `Integer` unboxes to `0` | Unboxing `null` throws `NullPointerException` |
| `new Integer(42)` is the ordinary constructor style | It is deprecated for removal. Prefer `valueOf` |
| `int` can store `null` | Only a reference type can store `null` |

## 10. Edge Cases and Limitations

- Boxing a constant `int` outside `-128`..`127` may or may not share identity. Recorded `farSame=false` is a JDK observation, not a JLS requirement.
- `Integer.valueOf` may cache values outside `-128`..`127`. The guaranteed cache range is `-128` through `127`.
- `boxed == 42` unboxes `boxed`. A `null` `boxed` throws.
- `Integer` arithmetic such as `boxed + 1` unboxes. Overflow still wraps as Chapter 04 described.
- `Boolean.parseBoolean` returns `false` for every string except `"true"` ignoring case.
- Wrapper fields with no initializer default to `null`. Primitive fields default to `0`, `false`, or `'\u0000'`. Chapter 03 taught field defaults.
- `Float` and `Double` boxing preserve `NaN` as `isNaN()`. `NaN == NaN` remains false for primitives, as Chapter 04 taught.
- Collections and generic type arguments need wrappers. Those APIs wait for Modules 13 and 15.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Always-present count or flag | primitive | no `null`, no allocation, ordinary operators |
| API that requires `Object` or a wrapper | wrapper or boxing | primitives are not references |
| Text to number, primitive result | `parseInt` | returns `int` directly |
| Text to number, wrapper result | `valueOf(String)` | returns `Integer` |
| Possible absence | wrapper plus a `null` test, later `Optional` | primitive `0` is a real value |
| Value comparison of wrappers | `equals` | `==` tests identity |

Boxing is convenient. It can also hide allocation and `null` failures. Keep primitives as the default for local numeric work.

## 12. Language Comparisons

| Topic | Java | Python 3 | C |
|-------|------|----------|---|
| Ordinary integer | `int` primitive | `int` object | `int` value |
| Object form | `Integer` | already an object | no built-in wrapper |
| Missing number | `Integer` `null` | `None` | sentinel or separate flag |
| Equality of boxed values | `equals` | `==` compares values | n/a |

Python integers are objects. Java keeps a primitive `int` for ordinary arithmetic and a wrapper `Integer` for object contexts.

## 13. Real-World Use Cases

- A loop counter stays `int`. The value is always present.
- A method that accepts `Object` can receive `42` because the compiler boxes.
- `Integer.parseInt(args[0])` converts a command-line token to `int` after the Chapter 12 length check.
- A search that might find no index can return `Integer` `null`, or later `OptionalInt`.
- Configuration text `"42"` becomes an `Integer` with `Integer.valueOf("42")` when the next API needs a wrapper.
- Equality of two `Integer` results from different sources uses `equals`.

## 14. Revision and Mastery

Track B:

1. Why does Java keep both `int` and `Integer`?
2. What conversion does `Integer boxed = 42` use?
3. What happens at run time when a `null` `Integer` is unboxed?
4. Why is `parsed.equals(42)` illegal after `int parsed = Integer.parseInt("42")`?
5. When does the JLS require two boxed constants to share identity?
6. Why is `farA.equals(farB)` the value test for two `Integer` locals?
7. Why prefer `Integer.valueOf(42)` to `new Integer(42)`?
8. Why can `Object asObject = 42` compile?

## 15. Exercises

### Beginner

1. Name the wrapper class for `int`, `boolean`, and `char`.
2. Compile and run `WrapperBoxing`. What do `cacheSame` and `farEquals` print?
3. Why does `int value = null;` fail to compile?

### Intermediate

4. What is the difference between `Integer.parseInt("42")` and `Integer.valueOf("42")`?
5. Why does unboxing `Integer missing = null` throw, while `missing == null` is a legal test?
6. After `Integer boxed = 42; int plus = boxed + 1;`, which conversions run?

### Advanced

7. The Verified program printed `farSame=false` for two boxed `128` values. May another Java implementation print `true`? Why?
8. Why is `new Integer(42)` a poor choice on Java 21 even though it still compiles?
9. `Object asObject = 42;` compiles. Which two conversions make that assignment legal?

## 16. Solutions and Discussion

1. `Integer`, `Boolean`, and `Character`.
2. `cacheSame=true` and `farEquals=true`. Constant `127` boxing shares identity. `equals` compares the wrapped `128` values.
3. `null` is a reference value. `int` is primitive and cannot hold `null`.
4. `parseInt` returns primitive `int`. `valueOf("42")` returns an `Integer` object.
5. `==` can test a reference for `null` without unboxing. Assignment to `int` unboxes, and unboxing `null` throws `NullPointerException`.
6. `boxed` is unboxed to `int`, then `+` adds `1`.
7. Yes. The JLS requires identity only for the listed constant ranges. Outside those ranges, an implementation may share or not share.
8. The constructor is deprecated for removal, and `valueOf` can reuse cached instances.
9. Boxing converts `42` to `Integer`. A widening reference conversion then treats that `Integer` as an `Object`.

## 17. Interview Questions

1. **What is boxing?**  
   The conversion from a primitive value to its wrapper object, such as `int` to `Integer`.

2. **What is the difference between `parseInt` and `valueOf`?**  
   `Integer.parseInt` returns `int`. `Integer.valueOf` returns `Integer`.

3. **Why can `Integer a = 128; Integer b = 128; a == b` be false?**  
   `==` tests identity. Boxing `128` is not required to share one object. `equals` compares the values.

4. **What happens if you unbox a `null` `Integer`?**  
   Unboxing throws `NullPointerException`.

## 18. Chapter Summary

- Each primitive has a wrapper class. `Integer` holds an `int` in an object.
- Boxing converts a primitive to a wrapper. Unboxing converts a wrapper to a primitive. The compiler can insert both.
- `parseInt` returns a primitive. `valueOf` returns a wrapper. `new Integer(...)` is deprecated for removal.
- A wrapper may be `null`. Unboxing `null` throws. A primitive cannot be `null`.
- Wrapper `equals` compares values. Wrapper `==` tests identity. Constant boxing in `-128`..`127` shares identity.
- The Verified programs print boxing, parsing, cache identity, and other wrappers. The failure programs record unboxing `null`, `null` assigned to `int`, `equals` on `int`, and the deprecated-constructor warning.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Statements, expressions, unreachable code | [Chapter 14](14-statements-expressions-and-blocks.md) |
| Boxing caches, unbox NPE, and `==` traps in depth | Module 10 |
| Generics and why `List<int>` is illegal | Module 13 |
| Collections that store wrappers | Module 15 |
| `Optional` and `OptionalInt` | Module 18 |
| Classes, constructors, and instance methods | Module 06 |
| Full exception handling | Module 14 |

Next chapter: [14-statements-expressions-and-blocks.md](14-statements-expressions-and-blocks.md).

## 20. References and Further Reading

- [JLS Java SE 21, §5.1.7 Boxing Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.7)
- [JLS §5.1.8 Unboxing Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.8)
- [JLS §5.2 Assignment Contexts](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.2)
- [JDK 21 `Integer`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Integer.html)
- [JDK 21 `Boolean`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Boolean.html)
- [JDK 21 `Character`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Character.html)
- [Module 02 Chapter 02 — primitive types](02-primitive-types.md)
- [Module 02 Chapter 06 — `equals` and `null`](06-strings-introduction.md)
- [Module 02 index](README.md)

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

- Performance → allocation cost of boxing waits until later JVM and collections chapters.
- Security → wrappers are not a security boundary.
- Full autobox NPE and `==` catalog → first-mention rules here; Module 10 deepens the traps.
- Generics and collections → Modules 13 and 15.
- `Number` API catalog → later numeric library use.
