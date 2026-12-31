# Marker Interfaces

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 07 — Marker Interfaces  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/07-marker-interfaces/MarkerInterfaces.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a marker interface as an interface with no methods.
- Implement a marker to tag a type.
- Test the tag with `instanceof`.
- Explain why a marker-typed variable still cannot call methods the marker does not declare.
- Contrast a marker interface with an annotation at introduction level.
- Recognize standard markers such as `Serializable` and `Cloneable` without studying those APIs in full.

## 2. Prerequisites

- [06-functional-interfaces-introduction.md](06-functional-interfaces-introduction.md) — `@FunctionalInterface` as an annotation check; SAM versus no abstract methods
- [02-declaring-and-implementing-interfaces.md](02-declaring-and-implementing-interfaces.md) — `implements` and interface types
- [01-why-interfaces.md](01-why-interfaces.md) — an interface is a type

Refreshers used here:

- An interface can be implemented by a class that also implements other interfaces.
- `instanceof` asks about the runtime type of an object.
- `new` cannot construct an interface.
- An annotation is metadata written on a declaration. Chapter 06 used `@FunctionalInterface` as one example.

## 3. Why This Concept Exists

Some facts about a type are tags, not operations. A payment might be audited. A class might be allowed to take part in serialization. The caller does not need a new method. The caller needs to know whether the tag is present.

A **marker interface** is an interface that declares no methods. Implementing it is the whole claim. The marker is still a type, so the compiler can require it, and `instanceof` can test it.

Annotations later became a more general tagging tool. Markers remain useful when the tag should also be a type.

## 4. Conceptual Explanation

### 4.1 An empty interface is still a contract of membership

```java
interface Audited {
}
```

`Audited` declares no methods. `class CardPayment implements Payable, Audited` says the card payment is payable and audited. The class supplies no extra marker methods, because there are none.

The Verified program printed `cardAudited=true` and `cashAudited=false`. `CashPayment` implements `Payable` only.

### 4.2 A marker is a type, and it adds no operations

```java
Audited audited = new CardPayment("Ada", 250);
```

The assignment is legal because `CardPayment` implements `Audited`. The variable type is `Audited`, so the compiler allows only the members of `Audited` and the public `Object` methods. `BrokenMarkerMethodCall.java` called `audited.amount()`. The compile failed with `cannot find symbol` for `amount()` on `Audited`.

The object still has `amount()`. The marker type does not expose it. A caller that needs payment operations uses `Payable`.

`new Audited()` is illegal. `BrokenInstantiateMarker.java` failed with `Audited is abstract; cannot be instantiated`.

### 4.3 `instanceof` tests the tag

```java
if (payment instanceof Audited) {
    return "audited:" + payment.kind() + ":" + payment.amount();
}
```

The parameter type is `Payable`, so `kind()` and `amount()` are legal. The `instanceof` test asks whether the same object also carries `Audited`. The Verified program printed `cardAudit=audited:card:Ada:250` and `cashAudit=plain:cash:Lin`.

This is the usual marker pattern: keep the operations on a real contract, and use the marker as an extra membership test.

### 4.4 Standard markers

`java.io.Serializable` is a marker. A class that implements it tells the serialization machinery that the object may be serialized. This handbook does not teach serialization here. The local point is that `Serializable` declares no methods. The tag is the API.

`java.lang.Cloneable` is also a marker. Implementing it is permission for `Object.clone()` to attempt a field-for-field copy instead of failing only because the type is not `Cloneable`. Implementing `Cloneable` does not by itself clone the object. Cloning details belong with later copying and API chapters. The marker itself is empty.

These standard markers show why empty interfaces exist in the library. New designs often prefer annotations, but readers still meet these types.

### 4.5 Markers versus annotations

An **annotation** is metadata written with `@`, such as `@FunctionalInterface`. An annotation type is a special kind of interface type (JLS §9.6). Applying `@Audited` does not make the class implement that annotation type. An annotation can carry values. A marker interface cannot carry values; it is only present or absent.

```java
class CardPayment implements Payable, Audited {
}

@Audited
class AnnotatedCard implements Payable {
}
```

`CardPayment` is an `Audited`. `AnnotatedCard` is not an instance of the annotation type. `card instanceof Audited` tests the marker. A method can require `Audited payment` for implementors. A method cannot require "annotated with `@Audited`" by writing the payment's parameter type.

| Question | Marker interface | Annotation applied to a class |
|----------|------------------|--------------------------------|
| Does the tagged class become that type? | Yes | No |
| Can a method require the tag as the payment's parameter type? | Yes | No |
| Can `instanceof` on the payment test the tag? | Yes | No |
| Can the tag carry values? | No | Yes, when the annotation type declares elements |
| Depth in this handbook | This chapter | Module 20 |

Use a marker when the tag should participate in the type system. Use an annotation when the tag is extra information about a declaration. Module 20 teaches annotation declarations in full. This comparison is enough to choose the idea.

### 4.6 A marker is not a functional interface

Chapter 06 said a functional interface needs exactly one abstract method. A marker has zero abstract methods, so it is not functional. `@FunctionalInterface` on a marker would fail for that reason. Chapter 06 showed the same "no abstract method" failure on `MarkerRule`, which had only a default method.

## 5. Mechanism and Execution Flow

For `card instanceof Audited`:

1. `CardPayment` implements `Payable` and `Audited`.
2. The object is one `CardPayment`.
3. `instanceof Audited` succeeds because the class implements the marker.
4. `cash instanceof Audited` fails because `CashPayment` does not implement it.

```mermaid
flowchart TD
  object["CardPayment object"] --> payable["Implements Payable"]
  object --> audited["Implements Audited"]
  audited --> test["instanceof Audited is true"]
  payable --> ops["kind() and amount() come from Payable"]
```

The marker adds a type membership. It does not add a method body. Dispatch is unchanged: payment calls still use `Payable` methods on the object.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Marker interface** | Interface with no methods, used as a type tag |
| **Tag** | Membership claim that a type carries the marker |
| **Annotation** | Metadata on a declaration, written with `@` |
| **`Serializable`** | Standard marker for types that may take part in serialization |
| **`Cloneable`** | Standard marker that permits cloning through `Object.clone()` |

## 7. Syntax and Language Rules

- `interface Marker { }` declares a marker interface.
- A class implements a marker with `implements`, often beside other interfaces.
- A marker is a type. Variables, `instanceof`, and casts can use it.
- A marker-typed variable cannot call methods the marker does not declare.
- `new` cannot construct a marker.
- An annotation type is a special interface type. Applying an annotation does not make the tagged class implement that type. Module 20 teaches annotation declarations in depth.

## 8. Step-by-Step Examples

### 8.1 Tag a class (Illustrative)

```java
interface Audited {
}

class CardPayment implements Payable, Audited {
}
```

The empty body is the whole marker declaration. The class claims the tag by implementing it.

### 8.2 Test the tag (Illustrative)

```java
boolean audited = card instanceof Audited;
```

The test does not call a marker method. There is none.

### 8.3 Verified program

File: [`examples/08-interfaces/07-marker-interfaces/MarkerInterfaces.java`](../examples/08-interfaces/07-marker-interfaces/MarkerInterfaces.java)

```bash
javac MarkerInterfaces.java
java MarkerInterfaces
```

**Verified output:**

```text
-- instanceof on a marker --
cardAudited=true
cashAudited=false
-- marker checked before extra handling --
cardAudit=audited:card:Ada:250
cashAudit=plain:cash:Lin
```

- `CardPayment` carries `Audited`. `CashPayment` does not.
- Payment operations still come from `Payable`.
- The marker decides which label the helper prints.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/07-marker-interfaces/BrokenMarkerMethodCall.java`](../examples/08-interfaces/07-marker-interfaces/BrokenMarkerMethodCall.java)

**Verified `javac` result:**

```text
BrokenMarkerMethodCall.java:10: error: cannot find symbol
        System.out.println(audited.amount());
                                  ^
  symbol:   method amount()
  location: variable audited of type Audited
1 error
```

File: [`examples/08-interfaces/07-marker-interfaces/BrokenInstantiateMarker.java`](../examples/08-interfaces/07-marker-interfaces/BrokenInstantiateMarker.java)

**Verified `javac` result:**

```text
BrokenInstantiateMarker.java:10: error: Audited is abstract; cannot be instantiated
        Audited audited = new Audited();
                          ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Adding methods to a type meant to stay a marker | The interface is no longer only a tag | Keep operations on a separate contract |
| Calling a payment method on an `Audited` variable | The marker declares no such method | Use `Payable`, or test `instanceof` and keep a `Payable` variable |
| Instantiating a marker | An interface is abstract | Implement the marker on a class |
| Using a marker when the tag needs values | A marker is only present or absent | Use an annotation with elements, taught in Module 20 |
| Treating `Serializable` as a list of methods to implement | It is a marker | Implement the tag; serialization APIs come later |

## 10. Edge Cases and Limitations

- A marker can extend another interface. Then it is no longer empty, and implementors must satisfy the inherited methods.
- An annotation can be retained at run time and read by reflection. That is Module 20, not this chapter.
- `Cloneable` is a marker with a special meaning for `Object.clone()`. Implementing it does not by itself clone the object or add a public `clone` method.
- A marker on a class is inherited by subclasses. A subclass of `CardPayment` is also `Audited`.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Marker interface | The tag is a type; methods and `instanceof` can require it | Empty types can multiply |
| Annotation | Rich metadata, optional values, declaration-level tags | Applying it does not make the class that annotation type |
| Method on the main contract | Callers see the fact as an operation | Every implementor must answer, even when the fact is a rare tag |
| Combined interface such as a payable-and-audited type | Callers get operations and the tag together | Less flexible than a separate marker |

Prefer a marker when membership itself is the API. Prefer an annotation when the information is metadata. Prefer a real method when callers need an answer, not only a tag.

## 12. Real-World Use Cases

A reporting helper prints an audit line only for `Audited` payments.

A library documents that only `Serializable` types may be passed to a serialization utility.

A framework treats `Cloneable` as permission for `Object.clone()` to attempt a copy, then still requires a careful `clone` implementation.

A new domain type uses `@Audited` later, after Module 20, when the tag needs a reason string rather than a type.

## 13. Revision and Mastery

- A marker interface declares no methods.
- Implementing it tags the type.
- The marker is still a type, so `instanceof` and parameter types can use it.
- Marker variables do not gain the methods of other contracts.
- Annotations are metadata. Markers are types.

## 14. Exercises

1. What does `interface Audited { }` require from `CardPayment`?
2. Why did `cardAudited` print `true` and `cashAudited` print `false`?
3. Why did `audited.amount()` fail to compile?
4. Why can `auditLabel` call `payment.amount()`?
5. Why is `new Audited()` illegal?
6. Is a marker a functional interface?
7. When is a marker better than an annotation?
8. What does `Serializable` add as a type, without studying serialization APIs?

## 15. Exercise Solutions

1. Nothing beyond implementing the interface. There are no methods to supply.
2. `CardPayment` implements `Audited`. `CashPayment` does not.
3. The variable type is `Audited`, and `Audited` declares no `amount()` method.
4. The parameter type is `Payable`, which declares `amount()`.
5. `Audited` is an interface. Interfaces cannot be constructed with `new`.
6. No. A functional interface needs one abstract method. A marker has none.
7. When callers or method parameters need the tag as a type.
8. Membership: a class that implements `Serializable` carries that marker type.

## 16. Interview Questions

1. What is a marker interface?
2. How can code test a marker?
3. Why is a marker still a type even with no methods?
4. How does a marker differ from an annotation?
5. Name one standard marker interface.

## 17. Interview Question Solutions

1. An interface with no methods, used to tag a type.
2. With `instanceof`, or by requiring the marker as a type.
3. Java interfaces are types. Emptiness does not remove type membership.
4. A marker is a type. An annotation is metadata and can carry values.
5. `Serializable` or `Cloneable`.

## 18. Chapter Summary

- Marker interfaces tag types without adding methods.
- The tag is visible in the type system.
- Operations stay on real contracts.
- Annotations are a different tagging tool, deepened in Module 20.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Interfaces versus abstract classes | Chapter 08 (`08-interfaces-versus-abstract-classes.md`) |
| Annotation declarations | Module 20 |
| Serialization and cloning APIs | Later library chapters |

Next: [Chapter 08 — Interfaces versus Abstract Classes](08-interfaces-versus-abstract-classes.md).

## 20. References and Further Reading

- [JLS Java SE 21, §9.1 Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1)
- [Java SE 21 `Serializable`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/Serializable.html)
- [Java SE 21 `Cloneable`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Cloneable.html)
- [Module 08 Chapter 06 — Functional Interfaces Introduction](06-functional-interfaces-introduction.md)
- [Module 08 index](README.md)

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

- Performance → marker tests are ordinary type tests.
- Security → serialization security is outside this marker introduction.
- Internal behavior → how the JVM records interface membership belongs to later JVM chapters.
- Language comparisons → tagging mechanisms in other languages are outside this chapter.
