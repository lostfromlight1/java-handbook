# Multiple Interfaces

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 03 — Multiple Interfaces  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/03-multiple-interfaces/MultipleInterfaces.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a class that implements several interfaces.
- Combine `extends` of one class with `implements` of one or more interfaces.
- Explain how one method body can satisfy the same signature on two interfaces.
- Predict the compile error when two interfaces demand the same signature with incompatible return types.
- Declare an interface that extends several interfaces.
- Recognize a default-method conflict as a preview of Chapter 04, and know that the class must resolve it.

## 2. Prerequisites

- [02-declaring-and-implementing-interfaces.md](02-declaring-and-implementing-interfaces.md) — `interface`, `implements`, public methods, interface `extends`
- [01-why-interfaces.md](01-why-interfaces.md) — why a class may need a second contract
- [../07-inheritance-and-polymorphism/01-extends-and-subclassing.md](../07-inheritance-and-polymorphism/01-extends-and-subclassing.md) — one direct superclass

Refreshers used here:

- A class may extend only one class.
- A concrete implementor supplies public bodies for unfinished interface methods.
- An interface can extend another interface.
- Default methods, introduced fully in Chapter 04, are interface methods with bodies. This chapter only previews the conflict two such methods can create.

## 3. Why This Concept Exists

A card payment can be payable, printable as a receipt, and nameable. Those capabilities are independent. Putting all of them on one superclass would force every payment subclass to inherit receipt behavior it may not have. Putting them on unrelated classes would leave callers with no shared types.

Multiple interfaces let one class claim several contracts. The class still has at most one superclass. Callers choose the contract they need: a `Payable` variable, a `ReceiptSource` variable, or the class itself.

The new design questions are:

- What if two contracts declare the same method signature?
- What if those methods have the same signature and incompatible return types?
- What if two contracts later provide two different default bodies for the same method?

## 4. Conceptual Explanation

### 4.1 One class, several `implements` names

```java
class CardPayment implements Payable, ReceiptSource {
    public String kind() { return "card:Ada"; }
    public int amount() { return 250; }
    public String receipt() { return kind() + ":" + amount(); }
}
```

The class lists each contract after `implements`, separated by commas (JLS §8.1.5). A concrete class must supply every unfinished method from every listed interface.

The Verified program stored one `CardPayment` in a `Payable` variable and a `ReceiptSource` variable. `payableKind` printed `card:Ada`. `receipt` printed `card:Ada:250`. The object did not change. The contract in view changed.

### 4.2 `extends` still comes first, and still names one class

```java
interface Auditable {
    String auditId();
}

class AuditedCardPayment extends CardPayment implements Auditable {
    private final String auditId;

    AuditedCardPayment(String owner, int cents, String auditId) {
        super(owner, cents);
        this.auditId = auditId;
    }

    public String auditId() { return auditId; }
}
```

The header order is fixed: modifiers, `class`, name, optional `extends`, optional `implements`. `extends` names at most one class. `implements` may name several interfaces.

`AuditedCardPayment` inherits `kind()`, `amount()`, and `receipt()` from `CardPayment` and adds `auditId()`. The Verified program also implements `CompletePayment`, defined in section 4.5, and printed `superKind=card:Lin` and `auditId=aud-9`.

`BrokenSecondExtends.java` tried `extends Payment, ReceiptSource`. The compile failed with `'{' expected`. A second class name does not become an interface just because `implements` appears later.

### 4.3 One method can satisfy two contracts

`Payable` and `Named` both declare `String kind()`. `CardPayment` implements both interfaces and writes one `public String kind()` body. That single body satisfies both contracts.

The Verified program printed `namedKind=card:Ada` and `sameKind=true`. A `Named` variable and a `Payable` variable called the same method on the same object.

This works because both methods have the same signature, `kind()`, and the same return type. A signature is the method name plus the parameter types. Callers of either contract see a `String kind()`.

### 4.4 The same signature with incompatible return types cannot be implemented twice

```java
interface Named {
    String kind();
}
interface Coded {
    int kind();
}
```

No single method can return both `String` and `int`. `BrokenConflictingReturns.java` tried to implement both interfaces. The compile failed with `kind() in CardPayment cannot implement kind() in Coded` and `return type String is not compatible with int`. The compiler also reported that `CardPayment` does not override `kind()` in `Coded`.

The repair is design-level: rename one method, or do not claim both contracts on one class. Java has no second `kind()` that differs only by return type.

### 4.5 An interface can combine several interfaces

```java
interface CompletePayment extends Payable, Auditable {
}
```

An interface may extend more than one interface (JLS §9.1.3). `CompletePayment` includes `kind()`, `amount()`, and `auditId()`. A class that implements `CompletePayment` must satisfy the combined contract.

The Verified `AuditedCardPayment` implemented `CompletePayment`. A `CompletePayment` variable could call `amount()` and `auditId()`. Combining interfaces is useful when callers often need the pair of capabilities together.

### 4.6 Conflicting defaults: a preview

A **default method** is an interface method with a body, written with `default`. Chapter 04 teaches default methods in full. This chapter only needs the conflict that multiple interfaces can create.

```java
interface Left {
    default String label() { return "left"; }
}
interface Right {
    default String label() { return "right"; }
}
```

If a class implements both interfaces and writes no `label()` of its own, Java cannot choose between the two bodies. `BrokenDefaultConflict.java` failed with `class CardPayment inherits unrelated defaults for label() from types Left and Right`.

The class resolves the conflict by declaring its own `label()`. Chapter 04 shows that override and the other default-method rules. The local lesson is: multiple interfaces are safe when the contracts fit together. Two unrelated default bodies for one signature do not fit until the class chooses.

### 4.7 Many small contracts versus one large contract

| Design | Gain | Cost |
|--------|------|------|
| Several small interfaces | A class implements only the capabilities it has | Callers may need more than one variable type |
| One combined interface | Callers see the pair of capabilities at once | Implementors must supply the whole combination |
| One superclass with every capability | Shared state is easy | Unrelated types and optional capabilities get forced into the hierarchy |

Prefer separate interfaces when a type might have one capability without the other. Combine them in a subinterface when the pair is the usual caller view.

## 5. Mechanism and Execution Flow

For `class CardPayment implements Payable, ReceiptSource, Named`:

1. The compiler reads each interface and collects unfinished methods.
2. Methods with the same signature and compatible returns, such as two `String kind()` declarations, become one requirement.
3. The same signature with incompatible returns, such as `String kind()` and `int kind()`, makes the class illegal.
4. The class must supply public bodies for the remaining unfinished methods.
5. One constructed object can be stored in any of the implemented interface types.
6. A call through one of those variables uses the object's method bodies.

```mermaid
flowchart TD
  list["Read implements A, B, C"] --> collect["Collect unfinished methods"]
  collect --> clash{"Same signature, incompatible returns?"}
  clash -->|yes| fail["Compile error"]
  clash -->|no| bodies{"Does the concrete class supply the bodies?"}
  bodies -->|no| missing["Compile error"]
  bodies -->|yes| ok["One object, several interface types"]
```

If two interfaces also contribute conflicting default bodies, add one more compile-time check: the class must override that method. Chapter 04 explains default inheritance in detail.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Multiple implementation** | One class implementing more than one interface |
| **Combined contract** | The full set of methods required by every implemented interface |
| **Matching methods** | Same signature and compatible return types, so one body can satisfy both contracts |
| **Incompatible contracts** | Two required methods that one body cannot satisfy |
| **Default-method conflict** | Two inherited default bodies for one signature, with no class override |

## 7. Syntax and Language Rules

- `class C implements I, J` claims both contracts (JLS §8.1.5).
- `class C extends S implements I, J` is legal. `extends` names one class and comes before `implements`.
- One method body can implement matching methods from several interfaces.
- Incompatible return types for the same name and parameters prevent the class from implementing both interfaces.
- `interface K extends I, J` combines contracts (JLS §9.1.3).
- Conflicting inherited default methods must be resolved by the implementing class. Chapter 04 teaches the default-method rules.

## 8. Step-by-Step Examples

### 8.1 Two contracts on one class (Illustrative)

```java
class CardPayment implements Payable, ReceiptSource {
    public String kind() { return "card:Ada"; }
    public int amount() { return 250; }
    public String receipt() { return "card:Ada:250"; }
}
```

The class is a `Payable` and a `ReceiptSource`. Each interface variable sees its own methods.

### 8.2 Matching `kind()` methods (Illustrative)

```java
interface Payable { String kind(); }
interface Named { String kind(); }

class CardPayment implements Payable, Named {
    public String kind() { return "card:Ada"; }
}
```

One body satisfies both contracts.

### 8.3 Verified program

File: [`examples/08-interfaces/03-multiple-interfaces/MultipleInterfaces.java`](../examples/08-interfaces/03-multiple-interfaces/MultipleInterfaces.java)

```bash
javac MultipleInterfaces.java
java MultipleInterfaces
```

**Verified output:**

```text
-- two contracts, one class --
payableKind=card:Ada
receipt=card:Ada:250
-- one method, two contracts --
namedKind=card:Ada
sameKind=true
-- extends plus implements --
superKind=card:Lin
auditId=aud-9
auditedReceipt=card:Lin:80
-- interface extending two interfaces --
completeAmount=80
completeAudit=aud-9
```

- One `CardPayment` is used as `Payable` and as `ReceiptSource`.
- `Named.kind()` and `Payable.kind()` share one body.
- `AuditedCardPayment` extends `CardPayment` and adds audit behavior.
- `CompletePayment` combines `Payable` and `Auditable`.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/03-multiple-interfaces/BrokenConflictingReturns.java`](../examples/08-interfaces/03-multiple-interfaces/BrokenConflictingReturns.java)

**Verified `javac` result:**

```text
BrokenConflictingReturns.java:23: error: CardPayment is not abstract and does not override abstract method kind() in Coded
class CardPayment implements Named, Coded {
^
BrokenConflictingReturns.java:25: error: kind() in CardPayment cannot implement kind() in Coded
    public String kind() {
                  ^
  return type String is not compatible with int
2 errors
```

File: [`examples/08-interfaces/03-multiple-interfaces/BrokenDefaultConflict.java`](../examples/08-interfaces/03-multiple-interfaces/BrokenDefaultConflict.java)

**Verified `javac` result:**

```text
BrokenDefaultConflict.java:29: error: types Left and Right are incompatible;
class CardPayment implements Left, Right {
^
  class CardPayment inherits unrelated defaults for label() from types Left and Right
1 error
```

This file is a preview. Chapter 04 teaches `default` and the override that resolves the conflict.

File: [`examples/08-interfaces/03-multiple-interfaces/BrokenSecondExtends.java`](../examples/08-interfaces/03-multiple-interfaces/BrokenSecondExtends.java)

**Verified `javac` result:**

```text
BrokenSecondExtends.java:20: error: '{' expected
class CardPayment extends Payment, ReceiptSource implements Payable {
                                 ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Using a second `extends` name for another capability | A class has one superclass | Implement another interface |
| Implementing two interfaces and supplying only one contract | The combined contract is unfinished | Supply every required method |
| Assuming two `kind()` methods can differ only by return type | Return type alone does not distinguish methods | Rename one method or drop one contract |
| Expecting Java to pick one of two conflicting default bodies | The two bodies are unrelated | Override the method on the class |
| Putting `implements` before `extends` | The header order is fixed | Write `extends` first, then `implements` |

## 10. Edge Cases and Limitations

- A class can implement an interface that its superclass already implements. The subclass is still that interface type.
- Two interfaces can declare the same constant name. Using the simple name from the class can then be ambiguous. Qualify the constant with the interface name.
- An interface cannot implement another interface. It extends interfaces.
- Default-method conflicts have more cases when one interface extends the other. Chapter 04 covers those rules.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Several interfaces | Optional capabilities stay optional | More type names |
| Combined subinterface | A common pair of capabilities is one type | Less flexibility for partial implementors |
| Shared method signature | One body serves two contracts | The two contracts must agree on meaning |
| Class override of conflicting defaults | The class chooses the behavior | Chapter 04's rules must be applied carefully |

Prefer independent interfaces when capabilities vary. Give a shared method the same meaning on every contract that declares it.

## 12. Real-World Use Cases

A card payment implements payable and receipt contracts, while a cash payment implements only payable.

A named payable uses one `kind()` method for both a display name and a payment kind, when those meanings truly match.

An audited card extends the ordinary card class and adds an audit contract.

A reporting API accepts `CompletePayment` when it needs both amount and audit id.

## 13. Revision and Mastery

- A class may implement several interfaces and extend one class.
- Methods with the same signature and compatible returns can share one body.
- The same signature with incompatible return types cannot be implemented twice.
- An interface can extend several interfaces.
- Conflicting default methods need a class override. Chapter 04 teaches the full default-method rules.

## 14. Exercises

1. Why can `CardPayment` be stored in both a `Payable` variable and a `ReceiptSource` variable?
2. Where does `extends` appear relative to `implements`?
3. How can one `kind()` body satisfy both `Payable` and `Named`?
4. Why did `BrokenConflictingReturns` fail?
5. What methods does `CompletePayment` require?
6. Why did `BrokenDefaultConflict` fail, and what should the class do?
7. Why is `extends Payment, ReceiptSource` illegal even if `ReceiptSource` is meant as a capability?
8. When is a combined subinterface better than two separate interface variables?

## 15. Exercise Solutions

1. The class implements both interfaces, so the object belongs to both types.
2. `extends` comes first and names one class. `implements` follows and may name several interfaces.
3. Both methods have the signature `kind()` and return `String`. One public body satisfies both.
4. `Named.kind()` returns `String` and `Coded.kind()` returns `int`. One method cannot satisfy both.
5. `kind()`, `amount()`, and `auditId()`.
6. The class inherited two unrelated default `label()` bodies. It should override `label()`.
7. Both names after `extends` would be superclasses. Capabilities belong on `implements`.
8. When callers usually need both capabilities together and implementors can honor the combined contract.

## 16. Interview Questions

1. Can a class implement more than one interface?
2. Can a class extend a class and implement interfaces in the same declaration?
3. What happens if two interfaces declare the same method signature with compatible returns?
4. What happens if those return types are incompatible?
5. What is a default-method conflict?

## 17. Interview Question Solutions

1. Yes. The class lists them after `implements`.
2. Yes. `extends` names one class, then `implements` names the interfaces.
3. One implementing method can satisfy both contracts.
4. The class cannot implement both interfaces.
5. Two inherited default bodies for one signature, with no class method to choose between them.

## 18. Chapter Summary

- Multiple interfaces let one class claim several contracts.
- `extends` remains single and comes before `implements`.
- Matching methods can share a body. Incompatible methods cannot.
- Interfaces can combine other interfaces.
- Default-method conflicts are resolved in Chapter 04.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Default methods and conflict resolution | Chapter 04 (`04-default-methods.md`) |
| Static and private interface methods | Chapter 05 |
| Interfaces versus abstract classes | Chapter 08 |

Next: [Chapter 04 — Default Methods](04-default-methods.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.5 Superinterfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.5)
- [JLS §9.1.3 Superinterfaces of an Interface](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1.3)
- [JLS §9.4.1 Inheritance and Overriding](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4.1)
- [Module 08 Chapter 02 — Declaring and Implementing Interfaces](02-declaring-and-implementing-interfaces.md)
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

- Performance → multiple interface types do not change the teaching focus.
- Security → no new trust boundary is introduced by listing several interfaces.
- Internal behavior → default-method resolution at the JVM level belongs with Chapter 04 and later JVM chapters.
- Language comparisons → multiple inheritance in other languages is outside this chapter.
