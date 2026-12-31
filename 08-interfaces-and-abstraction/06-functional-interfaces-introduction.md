# Functional Interfaces Introduction

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 06 — Functional Interfaces Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/06-functional-interfaces-introduction/FunctionalInterfaces.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a functional interface as an interface with one abstract method.
- Explain the single abstract method (SAM) idea.
- Use `@FunctionalInterface` to ask the compiler to check that rule.
- Implement a functional interface with a named class or an anonymous class.
- Say why default, static, private, and public `Object` methods do not add a second abstract method.
- Leave lambda expressions for Module 16 after this chapter has taught the interface rule.

## 2. Prerequisites

- [05-static-and-private-interface-methods.md](05-static-and-private-interface-methods.md) — default, static, and private interface methods
- [02-declaring-and-implementing-interfaces.md](02-declaring-and-implementing-interfaces.md) — implementing an interface
- [../06-classes-and-objects/08-local-and-anonymous-classes.md](../06-classes-and-objects/08-local-and-anonymous-classes.md) — anonymous classes
- [../07-inheritance-and-polymorphism/06-the-object-class.md](../07-inheritance-and-polymorphism/06-the-object-class.md) — public `Object` methods

Refreshers used here:

- A concrete implementor supplies every unfinished interface method.
- An anonymous class can implement a type with `new Type() { ... }`.
- Default methods have bodies. Static and private methods also have bodies.
- Every object already has `equals`, `hashCode`, and `toString` from `Object`.

## 3. Why This Concept Exists

Some contracts are a single action: decide whether a payment is acceptable, compare two names, or produce the next value. Those contracts still need a type. A **functional interface** is an interface with exactly one abstract method (JLS §9.8).

The single abstract method is the SAM. Callers depend on that one operation. Implementors supply that one body.

This chapter teaches the interface rule and ordinary implementations. Module 16 teaches lambdas and method references, which are shorter ways to implement the same SAM. Those forms need the SAM idea first.

## 4. Conceptual Explanation

### 4.1 One abstract method

```java
interface PaymentRule {
    boolean accept(int cents);
}
```

`PaymentRule` has one abstract method. It is a functional interface even without an annotation. The annotation is optional for the language rule. It is useful as a compiler check.

A named class can implement it:

```java
final class MinimumAmount implements PaymentRule {
    private final int minimum;

    MinimumAmount(int minimum) {
        this.minimum = minimum;
    }

    public boolean accept(int cents) {
        return cents >= minimum;
    }
}
```

`MinimumAmount(100)` stores the threshold. The Verified program printed `namedAccept=true` for `250` and `namedReject=false` for `40`.

### 4.2 An anonymous class can implement the SAM

Module 06 taught anonymous classes. An anonymous class can implement a functional interface:

```java
PaymentRule positive = new PaymentRule() {
    public boolean accept(int cents) {
        return cents > 0;
    }
};
```

The Verified program printed `anonAccept=true` and `anonReject=false`. This form is enough for this chapter. Module 16 will show a shorter lambda form for the same SAM. This chapter does not use lambda syntax.

`BrokenAnonymousMissingMethod.java` wrote `new PaymentRule() { }` with no `accept` body. The compile failed because the anonymous class did not override `accept(int)`.

### 4.3 `@FunctionalInterface`

```java
@FunctionalInterface
interface PaymentRule {
    boolean accept(int cents);
}
```

`@FunctionalInterface` is an annotation. An **annotation** is metadata written on a declaration. Chapter 07 contrasts markers and annotations more fully. Here the annotation has one job: if the interface is not functional, the compile fails.

`BrokenTwoAbstractMethods.java` annotated an interface with `accept` and `label`. The compile failed with `PaymentRule is not a functional interface` and `multiple non-overriding abstract methods found in interface PaymentRule`.

`BrokenNoAbstractMethod.java` annotated an interface whose only method was a default. The compile failed with `no abstract method found in interface MarkerRule`.

Without the annotation, both interfaces would still compile. They would simply not be functional interfaces.

### 4.4 What does not count as a second abstract method

A functional interface may still declare:

- default methods
- static methods
- private methods
- constants
- public methods that override `Object` methods, such as `equals`

Those members are not extra SAM methods. The Verified `PaymentRule` declared `accept`, a default `describe`, a constant, and a redeclared `equals`. It remained functional. The program printed `described=accept:250` and `sameEquals=true`.

`equals` on the interface does not force `MinimumAmount` to write `equals`. The class still inherits `Object.equals`. The SAM remains `accept`.

Two abstract methods with the same signature count as one SAM, as Chapter 03 already showed for matching methods. Two abstract methods with different signatures make the interface non-functional.

### 4.5 Functional interfaces are still interfaces

A functional interface can be used anywhere an interface can be used. A method can take a `PaymentRule`. A class can implement it and also implement other interfaces. The SAM rule matters when a later feature, such as a lambda, needs exactly one abstract method to implement.

Not every small interface should be annotated. Use `@FunctionalInterface` when the type is meant to stay a SAM and accidental extra abstract methods would be a bug.

### 4.6 What this chapter does not teach yet

| Form | This chapter | Later |
|------|--------------|-------|
| Named class implementing a SAM | Yes | — |
| Anonymous class implementing a SAM | Yes | — |
| Lambda expression | No | Module 16 |
| Method reference | No | Module 16 |
| `java.util.function` types | No | Module 16 |

## 5. Mechanism and Execution Flow

For the anonymous `positive` rule and `positive.accept(1)`:

1. The compiler reads `PaymentRule` and sees one abstract method, `accept`.
2. The anonymous class supplies `accept`.
3. `new PaymentRule() { ... }` constructs an object of that anonymous class.
4. `positive.accept(1)` dispatches to the anonymous body.
5. The body returns `true`.

```mermaid
flowchart TD
  iface["Read interface"] --> count{"How many abstract methods that are not public Object methods?"}
  count -->|exactly one| sam["Functional interface"]
  count -->|zero or many| notSam["Not a functional interface"]
  sam --> impl["Named or anonymous class supplies the SAM body"]
  impl --> call["Call the SAM on the object"]
```

`@FunctionalInterface` adds a compile-time check of the count. It does not change how the later call dispatches.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Functional interface** | Interface with exactly one abstract method |
| **SAM** | The single abstract method of a functional interface |
| **`@FunctionalInterface`** | Annotation that makes the compiler check the SAM rule |
| **Annotation** | Metadata written on a declaration |

## 7. Syntax and Language Rules

- A functional interface has exactly one abstract method, not counting public `Object` methods (JLS §9.8).
- `@FunctionalInterface` is optional for the language rule and required only when you want the compiler check.
- Default, static, and private methods do not count as abstract methods.
- A named class or an anonymous class can implement a functional interface.
- Lambdas and method references are Module 16.
- `@FunctionalInterface` is in `java.lang` and needs no import.

## 8. Step-by-Step Examples

### 8.1 Named implementor (Illustrative)

```java
PaymentRule minimum = new MinimumAmount(100);
boolean ok = minimum.accept(250);
```

`MinimumAmount` supplies the SAM. The caller uses `PaymentRule`.

### 8.2 Anonymous implementor (Illustrative)

```java
PaymentRule positive = new PaymentRule() {
    public boolean accept(int cents) {
        return cents > 0;
    }
};
```

The anonymous class has no separate name. It still implements the one abstract method.

### 8.3 Verified program

File: [`examples/08-interfaces/06-functional-interfaces-introduction/FunctionalInterfaces.java`](../examples/08-interfaces/06-functional-interfaces-introduction/FunctionalInterfaces.java)

```bash
javac FunctionalInterfaces.java
java FunctionalInterfaces
```

**Verified output:**

```text
-- named implementor --
namedAccept=true
namedReject=false
-- anonymous implementor --
anonAccept=true
anonReject=false
-- extra non-abstract members --
described=accept:250
limit=0
sameEquals=true
```

- `MinimumAmount` is a named SAM implementor.
- The anonymous class accepts only positive amounts.
- Default methods, constants, and redeclared `equals` leave the interface functional.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/06-functional-interfaces-introduction/BrokenTwoAbstractMethods.java`](../examples/08-interfaces/06-functional-interfaces-introduction/BrokenTwoAbstractMethods.java)

**Verified `javac` result:**

```text
BrokenTwoAbstractMethods.java:14: error: Unexpected @FunctionalInterface annotation
@FunctionalInterface
^
  PaymentRule is not a functional interface
    multiple non-overriding abstract methods found in interface PaymentRule
1 error
```

File: [`examples/08-interfaces/06-functional-interfaces-introduction/BrokenNoAbstractMethod.java`](../examples/08-interfaces/06-functional-interfaces-introduction/BrokenNoAbstractMethod.java)

**Verified `javac` result:**

```text
BrokenNoAbstractMethod.java:14: error: Unexpected @FunctionalInterface annotation
@FunctionalInterface
^
  MarkerRule is not a functional interface
    no abstract method found in interface MarkerRule
1 error
```

File: [`examples/08-interfaces/06-functional-interfaces-introduction/BrokenAnonymousMissingMethod.java`](../examples/08-interfaces/06-functional-interfaces-introduction/BrokenAnonymousMissingMethod.java)

**Verified `javac` result:**

```text
BrokenAnonymousMissingMethod.java:10: error: <anonymous BrokenAnonymousMissingMethod$1> is not abstract and does not override abstract method accept(int) in PaymentRule
        PaymentRule rule = new PaymentRule() {
                                             ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Adding a second abstract method to a type meant to stay a SAM | The interface is no longer functional | Keep one abstract method, or drop `@FunctionalInterface` if the type is no longer a SAM |
| Thinking default methods break the SAM rule | Default methods have bodies | Count only abstract methods |
| Thinking a functional interface cannot declare `equals` | Public `Object` methods do not count as a second SAM | Redeclare `equals` only when the contract needs that |
| Using `@FunctionalInterface` as if it created the SAM | The annotation only checks the rule | Declare exactly one abstract method |
| Expecting this chapter to teach lambdas | Lambdas are a later implementation form | Implement the SAM with a class for now |

## 10. Edge Cases and Limitations

- An interface with no abstract methods is not functional. Marker interfaces are Chapter 07.
- A subinterface can inherit the SAM and remain functional if it adds no new abstract method.
- If a subinterface adds another abstract method, it is no longer functional.
- `@FunctionalInterface` cannot be placed on a class or annotation type.
- Comparator in the standard library is a functional interface. This chapter uses a local `PaymentRule` so the SAM is visible in one file.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Functional interface | One clear operation; later lambdas can implement it | A second required operation needs a different type |
| Named implementor | Reusable and easy to test | More types for one-off rules |
| Anonymous implementor | Local one-off body | Verbose compared with later lambdas |
| `@FunctionalInterface` | Accidental extra abstract methods fail the compile | The annotation is noise if the type is not meant to stay a SAM |

Prefer a functional interface when the contract is one action. Prefer an ordinary interface when callers need several required operations.

## 12. Real-World Use Cases

A checkout method accepts a `PaymentRule` and asks `accept(cents)`.

A report keeps a named `MinimumAmount` rule and reuses it.

A one-off screen uses an anonymous `PaymentRule` for a positive-amount check.

A library annotates a callback interface with `@FunctionalInterface` so a later extra abstract method cannot sneak in.

## 13. Revision and Mastery

- A functional interface has one abstract method.
- `@FunctionalInterface` asks the compiler to check that rule.
- Named and anonymous classes can implement the SAM.
- Default, static, private, and public `Object` methods do not add a second SAM.
- Lambdas wait for Module 16.

## 14. Exercises

1. What makes `PaymentRule` a functional interface?
2. Why can `PaymentRule` declare `describe` and still be functional?
3. Why can it redeclare `equals`?
4. What does `@FunctionalInterface` add?
5. Why did `BrokenTwoAbstractMethods` fail?
6. Why did `BrokenNoAbstractMethod` fail?
7. Why can this chapter use an anonymous class and still defer lambdas?
8. When is a non-functional interface the better design?

## 15. Exercise Solutions

1. It has one abstract method, `accept`.
2. `describe` is a default method. It has a body, so it is not abstract.
3. Public `Object` methods do not count as a second SAM. Classes already inherit `equals` from `Object`.
4. A compile-time check that the interface is functional.
5. The annotated interface had two abstract methods, `accept` and `label`.
6. The annotated interface had no abstract method. Its only method was a default.
7. An anonymous class already implements the SAM. A lambda is a later, shorter form of the same idea.
8. When callers need more than one required operation on the same contract.

## 16. Interview Questions

1. What is a functional interface?
2. What is a SAM?
3. Do default methods count toward the SAM total?
4. Is `@FunctionalInterface` required for an interface to be functional?
5. What implementation forms does this chapter use?

## 17. Interview Question Solutions

1. An interface with exactly one abstract method.
2. That single abstract method.
3. No. They have bodies.
4. No. The annotation only asks the compiler to check the rule.
5. Named classes and anonymous classes. Lambdas come later.

## 18. Chapter Summary

- Functional interfaces are SAM contracts.
- The annotation checks the SAM rule.
- Ordinary classes can implement the SAM.
- Lambdas are deferred until Module 16.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Marker interfaces | Chapter 07 (`07-marker-interfaces.md`) |
| Lambdas and method references | Module 16 |
| `java.util.function` | Module 16 |

Next: [Chapter 07 — Marker Interfaces](07-marker-interfaces.md).

## 20. References and Further Reading

- [JLS Java SE 21, §9.8 Functional Interfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.8)
- [JLS §9.6.4 Functional Interface Annotation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.6.4)
- [Module 06 Chapter 08 — Local and Anonymous Classes](../06-classes-and-objects/08-local-and-anonymous-classes.md)
- [Module 08 Chapter 05 — Static and Private Interface Methods](05-static-and-private-interface-methods.md)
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

- Performance → SAM dispatch is ordinary interface dispatch.
- Security → callback trust is outside this introduction.
- Internal behavior → lambda metafactories belong to Module 16 and later JVM chapters.
- Language comparisons → function types in other languages are outside this chapter.
