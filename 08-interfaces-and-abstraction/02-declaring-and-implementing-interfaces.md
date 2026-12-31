# Declaring and Implementing Interfaces

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 02 — Declaring and Implementing Interfaces  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/02-declaring-and-implementing-interfaces/DeclareImplement.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder, including the sealed-interface traps, produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare an `interface` and list the members this chapter uses: constants and methods with no body.
- Write `implements` and supply `public` bodies for every unfinished contract method.
- Explain why an implementing method cannot narrow access.
- Read an interface field as a `public static final` constant.
- Declare an interface that `extends` another interface.
- Leave an abstract class as a partial implementor, and complete the contract in a concrete subclass.
- Declare a sealed interface and name its permitted implementors and subinterfaces.

## 2. Prerequisites

- [01-why-interfaces.md](01-why-interfaces.md) — contracts, interface-typed variables, multiple implementation as an idea
- [../07-inheritance-and-polymorphism/05-abstract-classes.md](../07-inheritance-and-polymorphism/05-abstract-classes.md) — abstract classes and unfinished methods
- [../07-inheritance-and-polymorphism/09-sealed-classes-introduction.md](../07-inheritance-and-polymorphism/09-sealed-classes-introduction.md) — sealed classes, `permits`, and `final` / `sealed` / `non-sealed`
- [../07-inheritance-and-polymorphism/03-overriding-versus-overloading.md](../07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) — `@Override` and access on overrides

Refreshers used here:

- An interface names a contract. `new` cannot construct it.
- A concrete implementor must supply every unfinished contract method.
- A sealed class names its direct subclasses. The same closed-set idea applies to interfaces.
- An override cannot reduce visibility.

## 3. Why This Concept Exists

Chapter 01 showed why a contract is useful. This chapter shows how Java writes that contract down.

A declaration has to answer several questions at once:

- What is the interface named, and which methods belong to it?
- Which class claims the contract?
- How visible must the implementing methods be?
- Can an interface hold a named constant?
- Can one interface extend another?
- Can the set of implementors be closed?

Without those rules, two programmers can both say "this type is payable" and still disagree about access, missing methods, or which classes are allowed to join.

## 4. Conceptual Explanation

### 4.1 An interface declaration

```java
interface Payable {
    String CURRENCY = "USD";
    String kind();
    int amount();
}
```

`interface Payable` declares a new type. The body may contain method declarations and constant fields. This chapter uses those two member kinds. Default, static, and private interface methods come in later chapters.

A top-level interface may be `public` or package-private. Nested interfaces exist, as nested classes do. This chapter's examples use package-private top-level interfaces in the default package.

An interface is implicitly abstract (JLS §9.1.1.1). That is why `new Payable()` failed in Chapter 01.

### 4.2 Methods with no body are public and abstract

```java
String kind();
```

In an interface, a method with no body is implicitly `public` and `abstract` (JLS §9.4). Writing `public abstract String kind();` is legal and means the same thing. This handbook writes the short form.

The method has no body, so the interface does not decide how `kind()` works. Each concrete implementor does.

### 4.3 `implements` and public bodies

```java
class CardPayment implements Payable {
    public String kind() { return "card:Ada"; }
    public int amount() { return 250; }
}
```

`implements Payable` is the class's claim. The compiler then requires a concrete class to supply every unfinished method of `Payable`.

The implementing method must be `public`. `BrokenNarrowImplementation.java` wrote `String kind()` with no access modifier. The compile failed with `kind() in CardPayment cannot implement kind() in Payable` and `attempting to assign weaker access privileges; was public`.

`@Override` is optional and useful. It asks the compiler to check that the method really implements or overrides a supertype method.

### 4.4 Interface fields are constants

```java
String CURRENCY = "USD";
```

Every field declared in an interface is implicitly `public`, `static`, and `final` (JLS §9.3). `Payable.CURRENCY` is a named constant. The Verified program printed `currency=USD`.

`BrokenAssignInterfaceConstant.java` tried `Payable.CURRENCY = "EUR";`. The compile failed with `cannot assign a value to static final variable CURRENCY`.

An interface field is not per-object state. Two `CardPayment` objects do not each have their own `CURRENCY`. Modern APIs often put constants on a class instead, because an interface full of constants is easy to misuse as a dumping ground. The language rule still matters: if a field appears in an interface, it is a constant.

### 4.5 An interface can extend another interface

```java
interface AuditablePayment extends Payable {
    String auditId();
}
```

A class uses `implements`. An interface uses `extends` for other interfaces (JLS §9.1.3). `AuditablePayment` inherits `kind()` and `amount()` and adds `auditId()`.

Unlike a class, an interface may extend several interfaces. Chapter 03 uses that when one contract combines others.

A concrete class that implements `AuditablePayment` must supply `kind()`, `amount()`, and `auditId()`. `BrokenMissingPublicOnInterfaceMethod.java` omitted `auditId()`. The compile failed with `AuditedCard is not abstract and does not override abstract method auditId() in AuditablePayment`.

The Verified program stored an `AuditedCard` in an `AuditablePayment` variable and also in a `Payable` variable. Both views are legal, because every auditable payment is a payable.

### 4.6 An abstract class may implement an interface in part

```java
abstract class AbstractCard implements Payable {
    public int amount() { return cents; }
    public abstract String kind();
}
```

The abstract class may implement `amount()` and leave `kind()` unfinished. It is already abstract, so the missing method is legal. `PendingCard` extends `AbstractCard` and supplies `kind()`. The Verified program printed `pendingKind=pending:Sam`.

This is the bridge between Module 07 abstract classes and interfaces. The class can hold state and constructors. The interface still names the contract that callers use.

### 4.7 A sealed interface closes the implementor set

```java
sealed interface Result permits Approved, Declined {
}
```

An interface can be `sealed` (JLS §9.1.1.4). `permits` names the classes and interfaces that may directly implement or extend it. If `permits` is omitted, Java infers the permitted types from named types in the same compilation unit (JLS §9.1.4).

An interface cannot be `final` (JLS §9.1). `sealed` is the modifier that closes an interface. `BrokenFinalInterface.java` wrote `final interface Result` and failed with `illegal combination of modifiers: interface and final`.

A permitted class still follows the Module 07 rule: it must be `final`, `sealed`, or `non-sealed`. A permitted subinterface cannot be `final`, because no interface can. It must be `sealed` or `non-sealed` (JLS §9.1.1.4).

```java
sealed interface Result permits Approved, ExtraResult {
}

non-sealed interface ExtraResult extends Result {
}
```

`BrokenMissingSubinterfaceModifier.java` wrote `interface ExtraResult extends Result` under `sealed interface Result permits ExtraResult`. The compile failed with `sealed or non-sealed modifiers expected`.

The Verified program switched on `Result` and covered `Approved` and `Declined`. `BrokenUnpermittedImplementor.java` let `Declined` implement `Result` while `permits` named only `Approved`. The compile failed with `class is not allowed to extend sealed class: Result (as it is not listed in its 'permits' clause)`. The compiler uses that wording even though the declaration said `implements`.

Records and enums can also be permitted implementors. Module 15 teaches those types. This chapter uses ordinary classes.

Sealed types as a design tool are deepened in Module 15. The local point is that the closed-set idea from Module 07 applies to interfaces as well as classes.

### 4.8 What this chapter does not put on an interface yet

| Member | This chapter | Later |
|--------|--------------|-------|
| Method with no body | Yes | — |
| Constant field | Yes | — |
| `default` method | No | Chapter 04 |
| `static` method | No | Chapter 05 |
| `private` method | No | Chapter 05 |

If a later chapter adds a body to an interface method, the unfinished-method rule still applies to the methods that remain abstract.

## 5. Mechanism and Execution Flow

Declaring and implementing a contract is a compile-time checklist plus a runtime object:

1. The compiler reads `interface Payable` and records `CURRENCY`, `kind()`, and `amount()`.
2. It reads `class CardPayment implements Payable`.
3. It checks that `CardPayment` supplies `public` `kind()` and `amount()`.
4. `new CardPayment("Ada", 250)` constructs one object. The object is a `CardPayment` and a `Payable`.
5. A `Payable` variable can call `kind()` and `amount()`. Dispatch selects `CardPayment`'s bodies.

```mermaid
flowchart TD
  decl["Read implements Payable"] --> methods{"Are all unfinished methods supplied as public?"}
  methods -->|no| fail["Compile error"]
  methods -->|yes| ok["Class is a Payable"]
  ok --> construct["new CardPayment(...)"]
  construct --> call["Payable variable calls kind()"]
  call --> body["Run CardPayment.kind()"]
```

Interface inheritance adds one step at compile time: implementing `AuditablePayment` also requires the inherited `Payable` methods.

A sealed interface adds another compile-time check: a direct implementor must be listed in `permits` and must declare its own extension policy.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Interface declaration** | `interface Name` plus a body of members |
| **`implements`** | Class clause that claims one or more interfaces |
| **Interface constant** | Field in an interface; implicitly `public static final` |
| **Interface inheritance** | `interface B extends A`, so `B` includes `A`'s contract |
| **Partial implementor** | Abstract class that implements some, not all, contract methods |
| **Sealed interface** | Interface that names its permitted direct implementors and subinterfaces |

## 7. Syntax and Language Rules

- `interface Name { ... }` declares an interface (JLS §9.1).
- A method in an interface with no body is implicitly `public abstract` (JLS §9.4).
- A field in an interface is implicitly `public static final` and must be initialized (JLS §9.3).
- `class C implements I` claims `I` (JLS §8.1.5).
- An implementing method of a public interface method must be `public`.
- `interface B extends A` makes `B` a subinterface of `A` (JLS §9.1.3).
- An abstract class may implement an interface and leave methods unfinished.
- `sealed interface Name permits ...` closes the direct implementor and subinterface set (JLS §9.1.1.4, §9.1.4).
- An interface cannot be `final`.
- A permitted implementor class must be `final`, `sealed`, or `non-sealed`.
- A permitted subinterface must be `sealed` or `non-sealed`.

## 8. Step-by-Step Examples

### 8.1 Declare and implement (Illustrative)

```java
interface Payable {
    String kind();
    int amount();
}

class CardPayment implements Payable {
    public String kind() { return "card:Ada"; }
    public int amount() { return 250; }
}
```

The interface names two methods. The class supplies both bodies and marks them `public`.

### 8.2 Extend a contract (Illustrative)

```java
interface AuditablePayment extends Payable {
    String auditId();
}
```

An implementor of `AuditablePayment` needs the `Payable` methods and `auditId()`.

### 8.3 Verified program

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/DeclareImplement.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/DeclareImplement.java)

```bash
javac DeclareImplement.java
java DeclareImplement
```

**Verified output:**

```text
-- implement a declared contract --
cardKind=card:Ada
cardAmount=250
currency=USD
-- interface inheritance --
auditKind=card:Lin
auditId=aud-9
asPayableAmount=80
-- abstract class as partial implementor --
pendingKind=pending:Sam
pendingAmount=40
-- sealed interface --
approved=approved:pay-17
declined=declined:limit
```

- `CardPayment` implements `Payable` with public methods.
- `Payable.CURRENCY` is read as a constant.
- `AuditedCard` implements the extended contract and can be viewed as a `Payable`.
- `PendingCard` completes the unfinished `kind()` method.
- The sealed `Result` switch covers both permitted implementors.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenNarrowImplementation.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenNarrowImplementation.java)

**Verified `javac` result:**

```text
BrokenNarrowImplementation.java:24: error: kind() in CardPayment cannot implement kind() in Payable
    String kind() {
           ^
  attempting to assign weaker access privileges; was public
1 error
```

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenAssignInterfaceConstant.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenAssignInterfaceConstant.java)

**Verified `javac` result:**

```text
BrokenAssignInterfaceConstant.java:11: error: cannot assign a value to static final variable CURRENCY
        Payable.CURRENCY = "EUR";
               ^
1 error
```

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenUnpermittedImplementor.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenUnpermittedImplementor.java)

**Verified `javac` result:**

```text
BrokenUnpermittedImplementor.java:20: error: class is not allowed to extend sealed class: Result (as it is not listed in its 'permits' clause)
final class Declined implements Result {
      ^
1 error
```

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenMissingPublicOnInterfaceMethod.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenMissingPublicOnInterfaceMethod.java)

**Verified `javac` result:**

```text
BrokenMissingPublicOnInterfaceMethod.java:27: error: AuditedCard is not abstract and does not override abstract method auditId() in AuditablePayment
class AuditedCard implements AuditablePayment {
^
1 error
```

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenFinalInterface.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenFinalInterface.java)

**Verified `javac` result:**

```text
BrokenFinalInterface.java:16: error: illegal combination of modifiers: interface and final
final interface Result {
      ^
1 error
```

File: [`examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenMissingSubinterfaceModifier.java`](../examples/08-interfaces/02-declaring-and-implementing-interfaces/BrokenMissingSubinterfaceModifier.java)

**Verified `javac` result:**

```text
BrokenMissingSubinterfaceModifier.java:18: error: sealed or non-sealed modifiers expected
interface ExtraResult extends Result {
^
1 error
```


## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Implementing an interface method without `public` | Interface methods are public | Declare the body `public` |
| Treating an interface field as mutable instance state | The field is a static constant | Put changing state on the implementing class |
| Writing `class C extends SomeInterface` | A class implements interfaces | Use `implements` |
| Writing `interface B implements A` | Interfaces extend other interfaces | Use `extends` |
| Implementing a subinterface and forgetting inherited methods | The subinterface includes the parent contract | Supply every unfinished method |
| Implementing a sealed interface without being permitted | The implementor set is closed | Add the class to `permits`, or implement a `non-sealed` branch if one exists |
| Writing `final interface` | An interface cannot be `final` | Use `sealed` to close the interface |
| Extending a sealed interface with no `sealed` or `non-sealed` | A permitted subinterface must declare its own policy | Add `sealed` or `non-sealed` |
| Assuming a sealed interface can be implemented by any class | Sealing names the allowed direct implementors | Use an ordinary interface when the set should stay open |

## 10. Edge Cases and Limitations

- A class may implement an interface and extend a class in one header: `class AuditedCard extends CardPayment implements AuditablePayment`. Chapter 03 uses several interfaces; combining `extends` and `implements` is already legal.
- An interface method can be declared `public` explicitly. The short form is equivalent.
- Constant fields must have initializers. An interface cannot leave `String CURRENCY;` uninitialized.
- A sealed interface in the unnamed module requires permitted implementors and subinterfaces to be in the same package, matching the sealed-class rule from Module 07.
- `non-sealed` on a permitted implementor or subinterface reopens that branch, as it does for sealed classes.
- An ordinary interface stays open: any accessible class may implement it.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Short method form `String kind();` | The contract stays readable | Readers must remember the implicit `public abstract` |
| Constant on an interface | The name is easy to find on the contract type | Interface constants can become a mixed bag of unrelated values |
| Subinterface | A richer contract reuses a smaller one | Implementors must supply the combined method set |
| Abstract class as partial implementor | Shared state plus a contract | Callers must remember the class is still incomplete |
| Sealed interface | Exhaustive handling of a closed result set | New direct implementors require a change to the sealed declaration |

Prefer a small interface with methods that belong together. Prefer a class constant when the value is not part of a behavioral contract. Prefer sealing when callers need a closed set of kinds.

## 12. Real-World Use Cases

A payment API publishes `Payable` with `kind()` and `amount()`, plus a currency constant.

An audit API extends that contract with `auditId()`, so audited payments remain usable as ordinary payables.

A library implements `Payable` on an abstract card type and leaves `kind()` for each card product.

A compiler or payment service returns a sealed `Result` with approved and declined implementors, then switches on those kinds.

## 13. Revision and Mastery

- `interface` declares the contract. `implements` claims it.
- Unfinished interface methods are public. Implementing bodies must be public.
- Interface fields are constants.
- An interface extends other interfaces. A class implements interfaces.
- An abstract class can implement part of a contract.
- A sealed interface closes the direct implementor and subinterface set. An interface cannot be `final`.

## 14. Exercises

1. What access and completeness do `String kind();` and `int amount();` have on `Payable`?
2. Why did `BrokenNarrowImplementation` fail?
3. Why is `Payable.CURRENCY` readable without a `Payable` object?
4. Which methods must `AuditedCard` supply?
5. Why can `AbstractCard` omit `kind()` while `CardPayment` cannot?
6. What extra rules apply to a permitted class and a permitted subinterface because `Result` is sealed?
7. Why did the unpermitted-implementor error mention `extend` even though the source said `implements`?
8. When should a class implement a subinterface rather than only the parent interface?

## 15. Exercise Solutions

1. They are public and abstract. A concrete implementor must supply public bodies.
2. `kind()` on `CardPayment` was not `public`. An implementing method cannot narrow the interface method's access.
3. Interface fields are `static`. The constant belongs to the interface, not to one object.
4. `kind()`, `amount()`, and `auditId()`.
5. `AbstractCard` is abstract, so it may leave a method unfinished. `CardPayment` is concrete.
6. A permitted class such as `Approved` must be listed in `permits` and must be `final`, `sealed`, or `non-sealed`. A permitted subinterface must be `sealed` or `non-sealed`. An interface cannot be `final`.
7. That is the compiler's recorded wording for an unlisted type under a sealed type. The source still uses `implements`.
8. When callers need the extra operations, such as `auditId()`, and the type really honors the richer contract.

## 16. Interview Questions

1. What does `implements` mean on a class?
2. Why must an implementing method be `public`?
3. What modifiers does an interface field have?
4. How does an interface inherit another interface?
5. What does `sealed` add to an interface?

## 17. Interview Question Solutions

1. The class claims that interface contract and must satisfy its unfinished methods, unless the class is abstract.
2. Interface methods that implementors supply are public. A narrower method would break the contract's visibility.
3. `public`, `static`, and `final`.
4. With `extends`. The subinterface includes the parent methods.
5. It names the types that may directly implement or extend the interface.

## 18. Chapter Summary

- An interface declaration names methods and constants.
- A class implements the interface with public method bodies.
- Interface fields are constants, not instance state.
- Interfaces extend interfaces. Abstract classes can complete a contract in stages.
- Sealed interfaces close the implementor set.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Several interfaces on one class | Chapter 03 (`03-multiple-interfaces.md`) |
| Default methods | Chapter 04 |
| Static and private interface methods | Chapter 05 |
| Records and enums as permitted implementors | Module 15 |
| Deeper sealed-type design | Module 15 |

Next: [Chapter 03 — Multiple Interfaces](03-multiple-interfaces.md).

## 20. References and Further Reading

- [JLS Java SE 21, §9.1 Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1)
- [JLS §9.3 Field Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.3)
- [JLS §9.4 Method Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4)
- [JLS §8.1.5 Superinterfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.5)
- [Module 08 Chapter 01 — Why Interfaces](01-why-interfaces.md)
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

- Performance → declaration rules are the teaching goal.
- Security → sealing can limit implementors; a full security model is outside this chapter.
- Internal behavior → interface constant inlining and `invokeinterface` belong to later JVM chapters.
- Language comparisons → interface declaration forms in other languages are outside this chapter.
