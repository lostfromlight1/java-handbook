# Default Methods

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 04 — Default Methods  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/04-default-methods/DefaultMethods.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a `default` method on an interface and explain why it has a body.
- Use a default method to add an operation without breaking existing implementors.
- Override a default method on a class.
- Predict that a concrete class method wins over an interface default.
- Predict that a more specific interface default wins over a parent-interface default.
- Resolve unrelated default conflicts with a class override and `Interface.super`.
- Explain why an interface cannot give `equals`, `hashCode`, or `toString` a default body.

## 2. Prerequisites

- [03-multiple-interfaces.md](03-multiple-interfaces.md) — several interfaces; default-conflict preview
- [02-declaring-and-implementing-interfaces.md](02-declaring-and-implementing-interfaces.md) — interface methods and public bodies
- [../07-inheritance-and-polymorphism/03-overriding-versus-overloading.md](../07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) — overriding
- [../07-inheritance-and-polymorphism/06-the-object-class.md](../07-inheritance-and-polymorphism/06-the-object-class.md) — `Object` methods

Refreshers used here:

- An interface method with no body is public and abstract.
- A class method overrides an inherited instance method when the signatures match.
- `Object` supplies `equals`, `hashCode`, and `toString` to every class.
- Chapter 03 previewed that two unrelated default bodies need a class override.

## 3. Why This Concept Exists

Java 8 added default methods so a published interface could gain a new operation without forcing every existing implementor to change. Before that, adding `receipt()` to `Payable` would have broken every class that already implemented `Payable`.

A **default method** is an interface instance method with a body, declared with `default` (JLS §9.4). Implementors inherit that body unless a class method or a more specific default replaces it.

Default methods also create new inheritance questions. Two interfaces can offer two bodies. A superclass can already have the method. Java needs conflict rules, or multiple interfaces would become unsafe.

## 4. Conceptual Explanation

### 4.1 A default method is an interface method with a body

```java
interface Payable {
    String kind();
    int amount();
    default String receipt() {
        return kind() + ":" + amount();
    }
}
```

`receipt()` is public. The `default` keyword says the interface supplies a body. `CardPayment` can implement `kind()` and `amount()` and inherit `receipt()`. The Verified program printed `cardReceipt=card:Ada:250`.

A default method is not a static method and not a constructor. It runs on a receiver. Inside the body, `kind()` and `amount()` dispatch to the implementing object.

`BrokenDefaultWithoutBody.java` wrote `default String receipt();`. The compile failed with `missing method body, or declare abstract`.

### 4.2 Default methods let an API evolve

Suppose `Payable` originally declared only `kind()` and `amount()`. Many classes already implemented it. Adding `default String receipt()` gives callers a new operation. Old implementors still compile, because they inherit the default body.

A library author can later improve the default. Implementors that overrode `receipt()` keep their own bodies.

This is evolution, with a cost: every implementor now has `receipt()`, including types that might have preferred not to offer it. Add a default only when the new operation belongs on that contract.

### 4.3 A class may override a default

```java
class CashPayment implements Payable {
    public String receipt() {
        return "cash-receipt:" + owner + ":" + cents;
    }
}
```

`CashPayment` replaces the inherited default. The Verified program printed `cashReceipt=cash-receipt:Lin:80`. Dispatch uses the class body, as it does for any override.

### 4.4 A class method wins over an interface default

```java
class ReceiptBase {
    public String receipt() { return "class-receipt"; }
}
class DescribedCard extends ReceiptBase implements Payable {
    // inherits receipt() from ReceiptBase
}
```

`DescribedCard` inherits `receipt()` from `ReceiptBase` and also inherits the `Payable` default. The class method wins. The Verified program printed `describedReceipt=class-receipt`.

The rule is: a concrete method from a class or superclass beats an interface default (JLS §9.4.1, §15.12.4.4). Classes remain the primary home of implementation. An abstract class method with no body does not win. An interface default can implement that abstract method.

### 4.5 A more specific interface wins

```java
interface AuditablePayable extends Payable {
    default String receipt() {
        return "audit:" + kind() + ":" + amount();
    }
}
```

`AuditedCard` implements `AuditablePayable` and writes no `receipt()`. The more specific interface default wins over `Payable.receipt()`. The Verified program printed `auditedReceipt=audit:card:Sam:40`.

If one inherited default comes from a subinterface of another inherited default's interface, the subinterface default is more specific.

### 4.6 Unrelated defaults need a class override

If `LeftReceipt` and `RightReceipt` both declare `default String receipt()` and neither interface is a subtype of the other, a class that implements both inherits two unrelated bodies. Chapter 03 previewed that conflict.

The class resolves it by declaring `receipt()`. Inside that override, `LeftReceipt.super.receipt()` selects one inherited default. The Verified `ChosenCard` did that and printed `chosenReceipt=left`. An ordinary `receipt()` call inside that override would call the same method again and recurse.

If two interfaces inherit the same default from one parent interface, that shared body is not a conflict. The class inherits one method, not two unrelated bodies.

`BrokenUnresolvedDefault.java` implemented both interfaces and wrote no override. The compile failed with `class ChosenCard inherits unrelated defaults for receipt() from types LeftReceipt and RightReceipt`.

`Interface.super.method()` is the interface form of a super call. It names which inherited default to invoke. It is legal in the implementing class. Chapter 05 keeps static and private interface methods separate from this instance-call form.

### 4.7 Default methods cannot replace `Object` methods

An interface cannot declare a default `equals`, `hashCode`, or `toString` (JLS §9.4.1.2). Those methods belong to `Object`, and every class already inherits them from a class. `BrokenDefaultEquals.java` failed with `default method equals in interface Payable overrides a member of java.lang.Object`.

A class can still override `equals`. The ban is on putting that default on the interface.

### 4.8 Rules in one table

| Situation | Body that runs |
|-----------|----------------|
| Class overrides the default | Class body |
| Superclass already has a concrete method | Superclass body |
| Subinterface redeclares the default | Subinterface body |
| Two unrelated defaults, class overrides and may call `I.super` | Class body, optionally forwarding |
| Two unrelated defaults, no class override | Compile error |

## 5. Mechanism and Execution Flow

A default-method call has a compile-time step and a runtime step.

At compile time, the compiler checks that the class is well-formed and that the call site's type declares the method. `Payable audited` may call `receipt()` because `Payable` declares it. If a class inherits unrelated defaults and writes no override, the class does not compile.

At run time, lookup uses the receiver's class (JLS §15.12.4.4). The Verified variables `audited` and `described` both have declared type `Payable`. The calls still printed `audit:card:Sam:40` and `class-receipt`, because the objects were an `AuditedCard` and a `DescribedCard`.

For `Payable card = new CardPayment("Ada", 250); card.receipt();`:

1. The compiler checks that `Payable` declares `receipt()`.
2. The compiler checks that `CardPayment` is well-formed. It inherits one default and needs no override.
3. At run time, lookup starts at `CardPayment`.
4. `CardPayment` has no concrete `receipt()`, so the inherited default runs.
5. The default calls `kind()` and `amount()` on the same receiver.
6. Those calls select `CardPayment`'s methods and return `card:Ada:250`.

```mermaid
flowchart TD
  runtime["Runtime class of the receiver"] --> classMethod{"Does that class or a superclass declare a concrete receipt?"}
  classMethod -->|yes| classBody["Use the class body"]
  classMethod -->|no| defaults{"Which interface defaults does that class inherit?"}
  defaults -->|one, or one most specific| ifaceBody["Use that default"]
  defaults -->|unrelated defaults and no class override| fail["The class would not have compiled"]
```

The diagram is the method a given class inherits, chosen from the runtime class. `I.super.receipt()` is the special call that names one inherited default. An ordinary `receipt()` call still dispatches on the receiver.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Default method** | Public interface instance method with a body, declared with `default` |
| **API evolution** | Adding an operation to a published interface without breaking existing implementors |
| **Class-wins rule** | A concrete class method beats an interface default |
| **More specific default** | A default on a subinterface beats a default on a parent interface |
| **`Interface.super`** | Call that selects one inherited default from a named interface |

## 7. Syntax and Language Rules

- `default ReturnType name(...) { ... }` declares a default method (JLS §9.4).
- A default method is implicitly `public`.
- A default method must have a body.
- A class may override a default method.
- A concrete class method wins over an interface default.
- A default on a subinterface wins over a default on a superinterface.
- Unrelated inherited defaults require a class override.
- `I.super.method(...)` invokes `I`'s default from the implementing class.
- An interface cannot declare a default method that overrides `equals`, `hashCode`, or `toString` from `Object`.
- Default methods arrived in Java 8.

## 8. Step-by-Step Examples

### 8.1 Inherit a default (Illustrative)

```java
interface Payable {
    String kind();
    int amount();
    default String receipt() {
        return kind() + ":" + amount();
    }
}

class CardPayment implements Payable {
    public String kind() { return "card:Ada"; }
    public int amount() { return 250; }
}
```

`CardPayment` inherits `receipt()`. The default uses the object's `kind()` and `amount()`.

### 8.2 Resolve a conflict (Illustrative)

```java
class ChosenCard implements LeftReceipt, RightReceipt {
    public String receipt() {
        return LeftReceipt.super.receipt();
    }
}
```

The class override makes the type legal. `LeftReceipt.super.receipt()` selects the left default.

### 8.3 Verified program

File: [`examples/08-interfaces/04-default-methods/DefaultMethods.java`](../examples/08-interfaces/04-default-methods/DefaultMethods.java)

```bash
javac DefaultMethods.java
java DefaultMethods
```

**Verified output:**

```text
-- inherited default --
cardReceipt=card:Ada:250
-- class override --
cashReceipt=cash-receipt:Lin:80
-- more specific interface --
auditedReceipt=audit:card:Sam:40
-- class wins over default --
describedReceipt=class-receipt
-- Interface.super --
chosenReceipt=left
```

- `CardPayment` inherits the `Payable` default.
- `CashPayment` overrides it.
- `AuditedCard` uses the more specific `AuditablePayable` default.
- `DescribedCard` keeps the superclass `receipt()`.
- `ChosenCard` resolves two unrelated defaults with `LeftReceipt.super.receipt()`.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/04-default-methods/BrokenUnresolvedDefault.java`](../examples/08-interfaces/04-default-methods/BrokenUnresolvedDefault.java)

**Verified `javac` result:**

```text
BrokenUnresolvedDefault.java:26: error: types LeftReceipt and RightReceipt are incompatible;
class ChosenCard implements LeftReceipt, RightReceipt {
^
  class ChosenCard inherits unrelated defaults for receipt() from types LeftReceipt and RightReceipt
1 error
```

File: [`examples/08-interfaces/04-default-methods/BrokenDefaultEquals.java`](../examples/08-interfaces/04-default-methods/BrokenDefaultEquals.java)

**Verified `javac` result:**

```text
BrokenDefaultEquals.java:15: error: default method equals in interface Payable overrides a member of java.lang.Object
    default boolean equals(Object other) {
                    ^
1 error
```

File: [`examples/08-interfaces/04-default-methods/BrokenDefaultWithoutBody.java`](../examples/08-interfaces/04-default-methods/BrokenDefaultWithoutBody.java)

**Verified `javac` result:**

```text
BrokenDefaultWithoutBody.java:14: error: missing method body, or declare abstract
    default String receipt();
                   ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Adding a new abstract method to a published interface | Existing implementors become incomplete | Add a default method when the operation has a reasonable inherited body |
| Writing `default` and omitting the body | A default method must have a body | Add the body, or drop `default` and leave the method abstract |
| Expecting an interface default to beat a superclass method | Class methods win | Override on the class if the default should run |
| Implementing two unrelated defaults and writing no override | Java will not pick a body | Override the method, optionally with `I.super` |
| Putting default `equals` on an interface | Interfaces cannot default-override `Object` methods | Override `equals` on the class |
| Treating a default method as static | A default method has a receiver | Call it on an object |

## 10. Edge Cases and Limitations

- A default method can be redeclared as abstract on a subinterface. Implementors must then supply a body.
- An abstract class can inherit a default and leave it as the implementation, or override it.
- `Interface.super` names a direct superinterface of the class or of the current interface. It is not a general search of every ancestor.
- Default methods do not give interfaces instance fields. The body can use other interface methods and constants.
- Private interface methods, taught in Chapter 05, can share code between default methods.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Default method on a published interface | Old implementors keep compiling | Every implementor now has the operation |
| Override on one class | That type can specialize the behavior | Callers must still honor the documented contract |
| `I.super` in a conflict override | The class can reuse one inherited body | The choice must be documented |
| Leaving an interface without defaults | The contract stays a pure list of required methods | Later additions break implementors |

Prefer a default when the new operation has one honest inherited meaning. Prefer a required method when every implementor must decide.

## 12. Real-World Use Cases

A payment library adds `receipt()` as a default so old `Payable` classes keep compiling.

A cash payment overrides `receipt()` because its printed form differs.

An audited payment interface replaces the ordinary receipt default with an audited form.

A class that inherits two receipt defaults overrides `receipt()` and forwards to the chosen interface.

## 13. Revision and Mastery

- A default method gives an interface a public instance body.
- Defaults let an interface evolve.
- A class may override a default.
- Class methods win over interface defaults.
- A more specific interface default wins over a parent default.
- Unrelated defaults need a class override. `I.super` can select one body.
- Interfaces cannot default-override `Object` methods.

## 14. Exercises

1. Why can `CardPayment` omit `receipt()` in the Verified program?
2. Why did `CashPayment.receipt()` print a different form?
3. Why did `DescribedCard` print `class-receipt`?
4. Why did `AuditedCard` print the audit receipt?
5. Why did `BrokenUnresolvedDefault` fail?
6. What does `LeftReceipt.super.receipt()` do in `ChosenCard`?
7. Why is a default `equals` illegal on an interface?
8. When is a new abstract method a better API change than a default method?

## 15. Exercise Solutions

1. `Payable` supplies a default `receipt()` body, and `CardPayment` inherits it.
2. `CashPayment` overrides the default.
3. The superclass method `ReceiptBase.receipt()` wins over the `Payable` default.
4. `AuditablePayable` is more specific than `Payable`, so its default wins.
5. The class inherited two unrelated default `receipt()` bodies and wrote no override.
6. It invokes the default `receipt()` from `LeftReceipt`.
7. `equals` is a public `Object` method. An interface cannot override it with a default.
8. When every implementor must supply its own meaning and no inherited body would be honest.

## 16. Interview Questions

1. What is a default method?
2. Why were default methods added?
3. What wins: a superclass method or an interface default?
4. How does a class resolve two unrelated defaults?
5. Can an interface declare a default `toString`?

## 17. Interview Question Solutions

1. A public interface instance method with a body, declared with `default`.
2. So a published interface could gain operations without breaking existing implementors.
3. The superclass method.
4. Override the method. The override may call `I.super` to reuse one inherited default.
5. No. An interface cannot default-override `toString`, `equals`, or `hashCode` from `Object`.

## 18. Chapter Summary

- Default methods give interfaces bodies.
- They support API evolution.
- Class methods and more specific defaults decide which body runs.
- Unrelated defaults need a class override.
- `Object` methods stay on classes.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Static and private interface methods | Chapter 05 (`05-static-and-private-interface-methods.md`) |
| Functional interfaces | Chapter 06 |
| Interfaces versus abstract classes | Chapter 08 |

Next: [Chapter 05 — Static and Private Interface Methods](05-static-and-private-interface-methods.md).

## 20. References and Further Reading

- [JLS Java SE 21, §9.4 Method Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4)
- [JLS §9.4.1 Inheritance and Overriding](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4.1)
- [JLS §15.12.4.4 Locate Method to Invoke](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.4)
- [Module 08 Chapter 03 — Multiple Interfaces](03-multiple-interfaces.md)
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

- Performance → default-method dispatch cost is not the teaching goal.
- Security → default bodies can hide behavior; a full API-security treatment belongs later.
- Internal behavior → HotSpot default-method resolution is an implementation topic for later JVM chapters.
- Language comparisons → mixin and trait forms in other languages are outside this chapter.
