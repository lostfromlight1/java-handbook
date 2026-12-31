# Why Interfaces

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 01 — Why Interfaces  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/01-why-interfaces/WhyInterfaces.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain why a shared **contract** is useful when classes are not in one inheritance chain.
- Recognize an **interface** as a type that names operations implementors must provide.
- Use an interface-typed variable and call the contract methods on it.
- Show that one class can implement more than one interface.
- Contrast a contract with class inheritance, including Java's one-superclass rule.
- Say why a concrete class that names an interface must supply every unfinished contract method.

## 2. Prerequisites

- [../07-inheritance-and-polymorphism/01-extends-and-subclassing.md](../07-inheritance-and-polymorphism/01-extends-and-subclassing.md) — `extends` and single class inheritance
- [../07-inheritance-and-polymorphism/07-dynamic-dispatch.md](../07-inheritance-and-polymorphism/07-dynamic-dispatch.md) — runtime selection of instance methods
- [../07-inheritance-and-polymorphism/05-abstract-classes.md](../07-inheritance-and-polymorphism/05-abstract-classes.md) — incomplete types and abstract methods
- [../05-object-oriented-programming/06-abstraction-introduction.md](../05-object-oriented-programming/06-abstraction-introduction.md) — what versus how
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — one call, several bodies

Refreshers used here:

- A subclass object is a superclass object. The variable type decides which members the compiler allows.
- An instance method call uses the runtime class of the receiver.
- An abstract class can leave methods unfinished. `new` cannot construct it.
- Java class inheritance is single: a class names at most one direct superclass.

## 3. Why This Concept Exists

`CardPayment` and `CashPayment` both need a kind and an amount. They do not share a useful superclass besides `Object`. Making `CashPayment` extend `CardPayment` would be a false is-a claim. Copying the same method names into both classes would leave callers with two unrelated types.

An **interface** is a reference type that mainly declares a contract (JLS §9.1). A **contract** here is the set of operations a type promises, plus the documented meaning of those operations. A class that **implements** the interface says it will honor that promise.

Callers can then hold a variable of the interface type. One method can accept any payment that offers `kind()` and `amount()`, even when the objects come from unrelated classes. The same class can also implement a second contract, such as `ReceiptSource`, without needing a second superclass.

Module 05 taught abstraction as a design idea and deferred the Java `interface` form. Module 07 taught class inheritance and abstract classes. This chapter teaches why interfaces exist. Chapter 02 deepens the declaration and implementation rules.

## 4. Conceptual Explanation

### 4.1 A contract names what callers may rely on

A caller of a payment wants two answers:

- What kind of payment is this?
- How many cents does it move?

Those questions do not require the caller to know how a card authorization or a cash drawer works. The contract is the "what". Each implementing class supplies the "how".

A programming contract has two layers:

| Layer | What it covers |
|-------|----------------|
| Signature | Method names, parameter types, and return types the compiler can check |
| Behavior | Documented meaning, such as "amount is in cents and is never negative" |

The compiler checks the signature layer. It does not check that `amount()` returns cents rather than dollars. Behavioral contracts still matter. Chapter 09 returns to API design. Liskov substitution from Module 07 still applies: an implementor must remain usable wherever the interface is expected.

### 4.2 An interface is a type, and it is not a class

```java
interface Payable {
    String kind();
    int amount();
}
```

`Payable` is a type. A variable can have type `Payable`. A method can take a `Payable` parameter. `new Payable()` is illegal, because an interface is not a constructible class. `BrokenInstantiateInterface.java` failed with `Payable is abstract; cannot be instantiated`.

Interface methods with no body are abstract. A concrete class that implements `Payable` must provide bodies for `kind()` and `amount()`. Interface methods that an implementor must supply are `public`. Chapter 02 records the access rules in full.

### 4.3 Implementing a contract

```java
class CashPayment implements Payable {
    private final String owner;
    private final int cents;

    CashPayment(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String kind() { return "cash:" + owner; }
    public int amount() { return cents; }
}
```

`implements Payable` means `CashPayment` claims the `Payable` contract. The compiler then checks that `CashPayment` supplies the required methods. `BrokenMissingContract.java` implemented `kind()` and omitted `amount()`. The compile failed with `CashPayment is not abstract and does not override abstract method amount() in Payable`.

A class may stay `abstract` and leave a contract method unimplemented. A concrete class may not.

### 4.4 An interface variable sees the contract

```java
Payable payment = new CashPayment("Lin", 80);
System.out.println(payment.kind());
```

The assignment is legal because every `CashPayment` is a `Payable`. The compiler allows `payment.kind()` and `payment.amount()`. It rejects a call that `Payable` does not declare, even if `CashPayment` has extra methods.

The call itself uses dispatch. `payment.kind()` runs `CashPayment.kind()` because the object is a `CashPayment`. Module 07 taught that idea for class types. Interface calls follow the same receiver rule. Default methods and interface-call bytecode details come later in this module.

### 4.5 Unrelated classes can share one contract

`CardPayment` and `CashPayment` both implement `Payable`. Neither extends the other. The Verified program stored each object in a `Payable` variable and passed each one to `receipt(Payable payment)`. That method printed `card:Ada:250` and `cash:Lin:80`.

This is the practical reason interfaces exist. Polymorphism no longer requires one class hierarchy. The shared type is the contract.

### 4.6 One class can implement several contracts

Java forbids `class CardPayment extends Payment, ReceiptSource`. A class has one direct superclass. `BrokenClassAsContract.java` failed with `'{' expected`.

A class may implement several interfaces:

```java
class CardPayment implements Payable, ReceiptSource {
    // ...
}
```

`ReceiptSource` is a second contract: the object can produce a receipt line. The Verified program stored a `CardPayment` in a `ReceiptSource` variable and printed `sourceReceipt=card:Sam:40`. `cash instanceof ReceiptSource` printed `false`, because `CashPayment` did not implement that second contract.

Multiple implementation is the second reason interfaces exist. A class can be a payment and a receipt source without inventing a fake superclass that is both.

Chapter 03 deepens multiple interfaces, including what happens when two contracts share a method name.

### 4.7 Inheritance still has a job

Interfaces do not replace class inheritance. Use `extends` when the new type is a specialized version of one existing class and should share that class's state and implementation. Use an interface when the important fact is a capability that several types can offer.

| Need | Tool |
|------|------|
| Share fields, constructors, and a partial implementation | Class, often an abstract class |
| Name a capability that unrelated classes can offer | Interface |
| Specialize one class | `extends` |
| Offer a second capability | `implements` |

Chapter 08 compares interfaces and abstract classes in depth. The local rule is enough for this chapter: a contract is not a substitute for shared state, and a superclass is not a substitute for a second independent capability.

### 4.8 Contracts versus class types as false friends

| Idea | Class inheritance | Interface |
|------|-------------------|-----------|
| Relationship | Often is-a specialization | Can-do or offers-this-contract |
| How many parents of that kind | One direct superclass | Several interfaces |
| Instance fields | A class can declare them | An interface does not hold per-object state |
| Construction | `new Subclass(...)` | `new InterfaceName()` is illegal |
| Unfinished methods | Abstract class methods | Ordinary interface methods with no body |

An interface can declare constants. Those constants are not instance state. Chapter 02 covers that rule.

## 5. Mechanism and Execution Flow

When a class implements an interface, construction still builds one object. The interface adds a type the object belongs to. It does not add a second object.

For `Payable payment = new CashPayment("Lin", 80); payment.kind();`:

1. `new CashPayment("Lin", 80)` constructs a `CashPayment` object.
2. The assignment stores a reference to that object in a `Payable` variable.
3. The compiler checks that `Payable` declares `kind()`.
4. At run time, dispatch selects `CashPayment.kind()`.
5. The method returns `"cash:Lin"`.

```mermaid
flowchart TD
  call["payment.kind()"] --> declared{"Does Payable declare kind?"}
  declared -->|no| compileFail["Compile error"]
  declared -->|yes| runtime["Look at the receiver object"]
  runtime --> body["Run that object's kind body"]
```

The first decision is compile-time: the variable type must offer the method. The second decision is runtime: the object's class supplies the body. That split is why an interface-typed variable can hide extra class methods and still call the right implementation.

When the same object is also a `ReceiptSource`, a second variable type can see `receipt()`. The object did not change. The contract in view changed.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Interface** | A reference type that declares a contract for implementors |
| **Contract** | The operations and documented behavior a type promises |
| **`implements`** | The clause that says a class claims one or more interface contracts |
| **Implementor** | A class that implements an interface |
| **Interface-typed variable** | A variable whose declared type is an interface |
| **Multiple implementation** | One class implementing more than one interface |

## 7. Syntax and Language Rules

- `interface Name { ... }` declares an interface (JLS §9.1).
- `class C implements I` or `class C implements I, J` claims those contracts (JLS §8.1.5).
- An interface method with no body is implicitly abstract. A concrete implementor must supply a `public` body.
- `new` cannot construct an interface.
- A class may implement several interfaces. It may extend only one class.
- An interface variable can call the methods of that interface, and the `Object` methods every object has. Module 07 Chapter 06 already noted that interface-typed variables can call `equals` and `toString`.
- Default methods, static interface methods, and private interface methods are later chapters. This chapter's interfaces declare only methods with no body.

## 8. Step-by-Step Examples

### 8.1 A contract and two implementors (Illustrative)

```java
interface Payable {
    String kind();
    int amount();
}

class CashPayment implements Payable {
    private final String owner;
    private final int cents;

    CashPayment(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String kind() { return "cash:" + owner; }
    public int amount() { return cents; }
}
```

`Payable` names the contract. `CashPayment` supplies the bodies. A caller can write `Payable payment = new CashPayment("Lin", 80);` and then use `kind()` and `amount()`.

### 8.2 One method for every payable (Illustrative)

```java
static String receipt(Payable payment) {
    return payment.kind() + ":" + payment.amount();
}
```

`receipt` does not mention `CardPayment` or `CashPayment`. Any `Payable` works. A new implementor can appear later without changing `receipt`.

### 8.3 Verified program

File: [`examples/08-interfaces/01-why-interfaces/WhyInterfaces.java`](../examples/08-interfaces/01-why-interfaces/WhyInterfaces.java)

```bash
javac WhyInterfaces.java
java WhyInterfaces
```

**Verified output:**

```text
-- contract calls --
cardKind=card:Ada
cashKind=cash:Lin
cardAmount=250
cashAmount=80
-- one method, two implementations --
cardReceipt=card:Ada:250
cashReceipt=cash:Lin:80
-- multiple implementation --
sourceReceipt=card:Sam:40
cashIsReceipt=false
cardIsPayable=true
```

- `card` and `cash` are both `Payable` variables. Each call uses the object's methods.
- `receipt(...)` accepts either implementor.
- `CardPayment` also implements `ReceiptSource`. `CashPayment` does not.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/01-why-interfaces/BrokenInstantiateInterface.java`](../examples/08-interfaces/01-why-interfaces/BrokenInstantiateInterface.java)

**Verified `javac` result:**

```text
BrokenInstantiateInterface.java:10: error: Payable is abstract; cannot be instantiated
        Payable payment = new Payable();
                          ^
1 error
```

An interface is not a constructible class. Create an implementor instead.

File: [`examples/08-interfaces/01-why-interfaces/BrokenMissingContract.java`](../examples/08-interfaces/01-why-interfaces/BrokenMissingContract.java)

**Verified `javac` result:**

```text
BrokenMissingContract.java:23: error: CashPayment is not abstract and does not override abstract method amount() in Payable
class CashPayment implements Payable {
^
1 error
```

Naming the interface is a claim. A concrete class must finish the claim.

File: [`examples/08-interfaces/01-why-interfaces/BrokenClassAsContract.java`](../examples/08-interfaces/01-why-interfaces/BrokenClassAsContract.java)

**Verified `javac` result:**

```text
BrokenClassAsContract.java:22: error: '{' expected
class CardPayment extends Payment, ReceiptSource {
                                 ^
1 error
```

A second capability belongs on `implements`, not on a second `extends` name.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Treating an interface as a class with missing fields | An interface has no per-object state of its own | Put state on the implementing class |
| Writing `new Payable()` | An interface cannot be instantiated | Construct a class that implements `Payable` |
| Implementing only some contract methods on a concrete class | The class would be incomplete | Implement every required method, or declare the class `abstract` |
| Forcing unrelated types into one class hierarchy | The is-a claim becomes false | Share an interface |
| Using a second `extends` for a second capability | Java class inheritance is single | Implement a second interface |
| Assuming the compiler checks the behavioral contract | Only signatures are checked | Document the behavior and honor it in each implementor |

## 10. Edge Cases and Limitations

- A class can implement an interface and still extend a class. `class CardPayment extends Payment implements Payable` is legal. Chapter 03 uses that combination.
- An interface can extend another interface. That is interface inheritance, taught with declaration rules in Chapter 02.
- `instanceof` works with interface types. The Verified program used `cash instanceof ReceiptSource`.
- Two classes with matching method names are still different types until they share a declared contract. Module 05 left that gap open. An interface closes it.
- An empty interface can still be a type. Marker interfaces are Chapter 07.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Interface contract | Unrelated types can be used through one variable | Each implementor must supply the methods, unless a later default method applies |
| Class hierarchy | Shared state and implementation | One superclass, and a false is-a claim is expensive |
| Extra interface on one class | A second capability is visible in the type | Callers must know which contract they need |
| Tiny contract | Easy to implement and to fake in tests | Too many tiny types can scatter a design; Chapter 09 returns to size |

Prefer an interface when callers care about a capability. Prefer a class hierarchy when the types share a real specialization and shared state.

## 12. Real-World Use Cases

A checkout method accepts any `Payable` and prints a receipt line.

A report writer accepts any type that can produce a receipt, even if that type is not a payment.

A test supplies a small `Payable` implementor with fixed amounts, so the checkout method can run without a card network.

A class implements both a storage contract and a printable contract, because those capabilities are independent.

## 13. Revision and Mastery

- An interface names a contract. It is a type, and it is not constructed with `new`.
- Implementing an interface means supplying the contract methods.
- Callers can use an interface-typed variable. Dispatch selects the object's methods.
- Unrelated classes can share one interface.
- One class can implement several interfaces. It can extend only one class.
- The compiler checks signatures. Behavioral contracts still have to be honored.

## 14. Exercises

1. Why can `receipt(Payable payment)` accept both a `CardPayment` and a `CashPayment`?
2. Why is `new Payable()` illegal?
3. What did `BrokenMissingContract` fail to supply?
4. Why is `class CardPayment extends Payment, ReceiptSource` illegal?
5. After `Payable payment = new CashPayment("Lin", 80);`, which `kind()` body runs, and why?
6. Why did `cash instanceof ReceiptSource` print `false` in the Verified program?
7. What can an interface-typed variable not see?
8. When is `extends` a better tool than an interface?

## 15. Exercise Solutions

1. Both classes implement `Payable`. The method depends on the contract, not on a shared superclass.
2. `Payable` is an interface. There is no `Payable` instance to construct. Create an implementor.
3. `amount()`. A concrete class must implement every unfinished interface method.
4. A class may name only one direct superclass. A second capability belongs on `implements`.
5. `CashPayment.kind()` runs. The variable type is `Payable`, and dispatch uses the runtime class of the object.
6. `CashPayment` implements `Payable` only. It is not a `ReceiptSource`.
7. Members that the interface does not declare, such as a class-only helper on `CashPayment`.
8. When the new type is a true specialization of one class and should share that class's state and implementation.

## 16. Interview Questions

1. What is a Java interface?
2. What is a programming contract?
3. Why can a class implement two interfaces and not extend two classes?
4. Can you construct an interface with `new`?
5. What does an interface-typed variable allow a caller to do?

## 17. Interview Question Solutions

1. A reference type that declares a contract for classes that implement it.
2. The operations a type promises, including signatures the compiler checks and behavior the documentation requires.
3. Java class inheritance is single. Interfaces name capabilities, and one class can offer several capabilities.
4. No. Construct a class that implements the interface.
5. Call the contract methods without naming the implementing class. Dispatch still uses the object's class.

## 18. Chapter Summary

- Interfaces exist so unrelated classes can share a contract.
- An interface is a type. Callers can hold it, and implementors supply the methods.
- One class can implement several interfaces.
- Class inheritance remains the tool for one specialization chain.
- Later chapters deepen declaration rules, multiple interfaces, and default methods.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Full `interface` and `implements` rules | Chapter 02 (`02-declaring-and-implementing-interfaces.md`) |
| Several interfaces on one class | Chapter 03 |
| Default methods | Chapter 04 |
| Interfaces versus abstract classes | Chapter 08 |
| Dependency injection in frameworks | Module 36 |

Next: [Chapter 02 — Declaring and Implementing Interfaces](02-declaring-and-implementing-interfaces.md).

## 20. References and Further Reading

- [JLS Java SE 21, §9.1 Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1)
- [JLS §8.1.5 Superinterfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.5)
- [Module 05 Chapter 06 — Abstraction Introduction](../05-object-oriented-programming/06-abstraction-introduction.md)
- [Module 07 Chapter 01 — Extends and Subclassing](../07-inheritance-and-polymorphism/01-extends-and-subclassing.md)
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

- Performance → interface calls are ordinary dispatch; cost is not the teaching goal.
- Security → no trust boundary is introduced by declaring an interface.
- Internal behavior → `invokeinterface` belongs with later dispatch detail; this chapter stays at the language rule.
- Language comparisons → interface forms in other languages are outside this chapter.
