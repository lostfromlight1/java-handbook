# Interfaces versus Abstract Classes

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 08 — Interfaces versus Abstract Classes  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/08-interfaces-versus-abstract-classes/InterfacesVsAbstract.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Compare what an interface and an abstract class can hold.
- Choose an abstract class when types share state and a partial implementation in one hierarchy.
- Choose an interface when unrelated types share a capability.
- Combine both tools on one class.
- Explain why a class cannot extend two abstract classes.
- Explain why interface fields cannot serve as per-object state.

## 2. Prerequisites

- [07-marker-interfaces.md](07-marker-interfaces.md) — interfaces as types, including empty markers
- [04-default-methods.md](04-default-methods.md) — interface bodies
- [../07-inheritance-and-polymorphism/05-abstract-classes.md](../07-inheritance-and-polymorphism/05-abstract-classes.md) — abstract classes, shared state, template methods
- [../07-inheritance-and-polymorphism/01-extends-and-subclassing.md](../07-inheritance-and-polymorphism/01-extends-and-subclassing.md) — one direct superclass

Refreshers used here:

- An abstract class can declare fields, constructors, concrete methods, and abstract methods.
- An interface names a contract. A class may implement several interfaces.
- Interface fields are constants.
- Default methods give interfaces bodies, but not instance fields or constructors.

## 3. Why This Concept Exists

After Module 07 and the earlier chapters of this module, a designer has two incomplete type forms:

- an abstract class
- an interface

Both can leave methods unfinished. Both can be used as variable types. Both refuse `new`. That similarity hides the real difference.

An abstract class is still a class. It can own state and construction for one hierarchy. An interface is a contract. It can be implemented by types that do not share a superclass besides `Object`. Choosing the wrong form either forces a false is-a hierarchy or loses shared state.

## 4. Conceptual Explanation

### 4.1 What each form can hold

| Feature | Abstract class | Interface |
|---------|----------------|-----------|
| Instance fields | Yes | No. Fields are constants |
| Constructors | Yes | No |
| Concrete instance methods | Yes | Default methods |
| Abstract methods | Yes | Yes |
| Static methods | Yes | Yes |
| How many a class can take | One direct superclass | Several interfaces |
| `new` on the type itself | Illegal | Illegal |

`BrokenInstantiateAbstract.java` tried `new Account("Ada", 100)`. The compile failed with `Account is abstract; cannot be instantiated`. Chapter 01 recorded the same refusal for an interface.

### 4.2 Choose an abstract class for one shared hierarchy

```java
abstract class Account {
    private final String owner;
    private final int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    abstract String kind();

    String label() {
        return owner + ":" + cents + ":" + kind();
    }
}
```

`SavingsAccount` and `CheckingAccount` share owner, balance, construction, and `label()`. They differ in `kind()`. That is one family. The Verified program printed `savingsLabel=Lin:200:savings:10` and `checkingLabel=Ada:125:checking`.

The abstract class is the right tool because the shared state and the template `label()` belong to one is-a family.

### 4.3 Choose an interface for a capability across unrelated types

```java
interface Printable {
    String printLine();
}
```

`CardSlip` is printable. A savings account is also printable. `CardSlip` is not an account. The Verified program stored a `CardSlip` and a savings account in `Printable` variables and printed `cardPrint=print:card:Sam:40` and `savingsPrint=print:Lin:200:savings:10`.

An abstract `Printable` class would have forced `CardSlip` and `Account` into one hierarchy, or would have required duplicated print helpers. The interface names the capability and leaves each class free to keep its own family.

### 4.4 A class can use both

In the Verified program, `Account` is abstract and also `implements Printable`. `SavingsAccount` extends `Account`, inherits the account state, and is printable through the superclass. The program printed `bothLabel=Bea:90:savings:5` and `bothPrint=print:Bea:90:savings:5`.

That combination is common: the abstract class owns the family, and interfaces add capabilities.

### 4.5 Two abstract classes are not a substitute for an interface

`BrokenExtendTwoAbstract.java` wrote `class SavingsAccount extends Account, Printable` with both names as abstract classes. The compile failed with `'{' expected`. Java class inheritance stays single even when the parents are abstract.

If `Printable` needs to be shared by accounts and card slips, it should be an interface.

### 4.6 Interface constants are not shared mutable state

`BrokenInterfaceFieldState.java` treated `Printable.cents` as a writable field. The compile failed with `cannot assign a value to static final variable cents`. Even a legal read would see one constant for the interface, not a balance on one object.

Shared changing state belongs on a class, often the abstract class of the family.

### 4.7 Default methods narrow the gap, and do not close it

Default methods let an interface carry behavior. They do not give the interface instance fields or constructors. A default method can call other interface methods. It cannot read a per-object field on the interface, because no such field exists.

If several implementors need the same fields and the same construction rules, an abstract class is still the better home for that state. The interface can remain the caller-facing capability.

### 4.8 Decision table

| Design question | Prefer |
|-----------------|--------|
| Do the types share fields and constructors in one is-a family? | Abstract class |
| Do unrelated types share a capability? | Interface |
| Does a class need a family and extra capabilities? | Abstract class plus interfaces |
| Does a published contract need a later extra operation? | Interface with a default method |
| Is the type only a tag? | Marker interface |

## 5. Mechanism and Execution Flow

For the Verified savings print:

1. `new SavingsAccount("Lin", 200, 10)` runs the `Account` constructor, then the subclass constructor.
2. The object stores owner, balance, and rate.
3. `Printable receipt = savings` stores the same object in an interface variable.
4. `receipt.printLine()` dispatches to `Account.printLine()`, inherited by `SavingsAccount`.
5. `printLine()` calls `label()`, which calls `kind()` on the savings object.

```mermaid
flowchart TD
  construct["Construct SavingsAccount"] --> state["Account fields hold owner and balance"]
  state --> family["Abstract class supplies label()"]
  family --> capability["Printable view calls printLine()"]
  capability --> dispatch["Runtime class supplies kind()"]
```

The abstract class owns construction and state. The interface owns the printable capability. Dispatch still uses the runtime class.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Abstract class** | Incomplete class that can hold state and constructors |
| **Interface** | Contract type that a class implements |
| **Capability** | Operation a type offers, possibly across unrelated classes |
| **Family** | Classes that share one superclass and its state |

## 7. Syntax and Language Rules

- `abstract class` may declare fields, constructors, and methods.
- `interface` may declare constants, abstract methods, and, since later Java versions, default, static, and private methods.
- A class extends at most one class and may implement several interfaces.
- Neither an abstract class nor an interface can be constructed with `new`.
- Interface fields are `public static final`.

## 8. Step-by-Step Examples

### 8.1 Abstract family (Illustrative)

```java
Account savings = new SavingsAccount("Lin", 200, 10);
System.out.println(savings.label());
```

The abstract class supplies `label()`. The subclass supplies `kind()`.

### 8.2 Interface capability (Illustrative)

```java
Printable card = new CardSlip("Sam", 40);
System.out.println(card.printLine());
```

`CardSlip` is printable without becoming an account.

### 8.3 Verified program

File: [`examples/08-interfaces/08-interfaces-versus-abstract-classes/InterfacesVsAbstract.java`](../examples/08-interfaces/08-interfaces-versus-abstract-classes/InterfacesVsAbstract.java)

```bash
javac InterfacesVsAbstract.java
java InterfacesVsAbstract
```

**Verified output:**

```text
-- abstract class shares state --
savingsLabel=Lin:200:savings:10
checkingLabel=Ada:125:checking
-- interface shares a capability --
cardPrint=print:card:Sam:40
savingsPrint=print:Lin:200:savings:10
-- both tools together --
bothLabel=Bea:90:savings:5
bothPrint=print:Bea:90:savings:5
```

- Savings and checking share the abstract `Account` family.
- A card slip and a savings account share `Printable`.
- `Account` itself implements `Printable`, so the family is also printable.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/08-interfaces-versus-abstract-classes/BrokenExtendTwoAbstract.java`](../examples/08-interfaces/08-interfaces-versus-abstract-classes/BrokenExtendTwoAbstract.java)

**Verified `javac` result:**

```text
BrokenExtendTwoAbstract.java:19: error: '{' expected
class SavingsAccount extends Account, Printable {
                                    ^
1 error
```

File: [`examples/08-interfaces/08-interfaces-versus-abstract-classes/BrokenInterfaceFieldState.java`](../examples/08-interfaces/08-interfaces-versus-abstract-classes/BrokenInterfaceFieldState.java)

**Verified `javac` result:**

```text
BrokenInterfaceFieldState.java:10: error: cannot assign a value to static final variable cents
        Printable.cents = 40;
                 ^
1 error
```

File: [`examples/08-interfaces/08-interfaces-versus-abstract-classes/BrokenInstantiateAbstract.java`](../examples/08-interfaces/08-interfaces-versus-abstract-classes/BrokenInstantiateAbstract.java)

**Verified `javac` result:**

```text
BrokenInstantiateAbstract.java:10: error: Account is abstract; cannot be instantiated
        Account account = new Account("Ada", 100);
                          ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Using an abstract class for a capability that unrelated types share | Those types may already have a superclass | Use an interface |
| Using an interface to share mutable fields | Interface fields are constants | Put state on a class |
| Extending two abstract classes | Class inheritance is single | Extend one class and implement interfaces |
| Assuming default methods make abstract classes obsolete | Interfaces still have no instance fields or constructors | Keep state on a class when the family shares it |
| Instantiating either incomplete type | Both are abstract | Construct a concrete implementor or subclass |

## 10. Edge Cases and Limitations

- An abstract class can implement interfaces and still leave methods unfinished.
- An interface can extend interfaces and still be implemented by a class that extends an abstract class.
- A concrete class can implement an interface without any abstract class in its hierarchy.
- Skeletal implementations in the library often pair an interface with an abstract class. Callers use the interface. Subclasses reuse the abstract class.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Abstract class | Shared state, constructors, template methods | One superclass slot |
| Interface | Multiple capabilities; unrelated implementors | No per-object state on the interface |
| Both | Family plus capabilities | Two type forms to document |
| Interface only, with duplicated fields | Unrelated types stay unrelated | Shared rules get copied |

Prefer the abstract class for a true family. Prefer the interface for a capability. Use both when the design needs both.

## 12. Real-World Use Cases

An account family shares owner and balance on an abstract class.

A print service accepts any `Printable`, including accounts and card slips.

A library publishes `Printable` and also provides an abstract helper class for implementors that want shared print state.

A payment class extends an abstract account and implements `Printable` and `Audited`.

## 13. Revision and Mastery

- Abstract classes hold state and constructors for one family.
- Interfaces name capabilities and allow multiple implementation.
- Default methods add bodies, not instance state.
- A class can extend one abstract class and implement interfaces.
- Neither incomplete type can be constructed with `new`.

## 14. Exercises

1. Why is `Account` an abstract class rather than an interface in the Verified program?
2. Why is `Printable` an interface rather than an abstract class?
3. How can a savings account be both an `Account` and a `Printable`?
4. Why did `BrokenExtendTwoAbstract` fail?
5. Why did `BrokenInterfaceFieldState` fail?
6. What can a default method not add to an interface?
7. When should a concrete class implement an interface and skip an abstract class?
8. Can an abstract class implement an interface?

## 15. Exercise Solutions

1. Savings and checking share owner, balance, construction, and `label()`. That is one family with state.
2. Card slips and accounts are unrelated families that share a print capability.
3. `SavingsAccount` extends `Account`, and `Account` implements `Printable`.
4. A class may name only one superclass, even if both candidate parents are abstract.
5. Interface fields are constants. `cents` is `static final` and cannot be assigned.
6. Instance fields and constructors.
7. When the class does not need shared family state from an abstract parent and only needs the capability.
8. Yes. It can implement some methods and leave others unfinished.

## 16. Interview Questions

1. What can an abstract class hold that an interface cannot?
2. Why can a class implement several interfaces and not extend several classes?
3. Do default methods make abstract classes unnecessary?
4. Where should shared mutable state live?
5. Can a class use an abstract class and interfaces together?

## 17. Interview Question Solutions

1. Instance fields and constructors, plus a single class hierarchy.
2. Interfaces name capabilities. Class inheritance is single.
3. No. Default methods do not provide instance fields or constructors.
4. On a class, often the abstract class of the family.
5. Yes. That is a common design.

## 18. Chapter Summary

- Abstract classes and interfaces solve different incompleteness problems.
- Families with state use abstract classes.
- Capabilities across unrelated types use interfaces.
- Both tools can appear on one class.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| API design with interfaces | Chapter 09 (`09-api-design-with-interfaces.md`) |
| Composition versus inheritance | Module 09 |
| Skeletal library implementations | Later library chapters |

Next: [Chapter 09 — API Design with Interfaces](09-api-design-with-interfaces.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.1.1 `abstract` Classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.1)
- [JLS §9.1 Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1)
- [Module 07 Chapter 05 — Abstract Classes](../07-inheritance-and-polymorphism/05-abstract-classes.md)
- [Module 08 Chapter 04 — Default Methods](04-default-methods.md)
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

- Performance → the choice is a design topic, not a timing topic.
- Security → no new trust boundary is introduced by choosing either form.
- Internal behavior → class versus interface dispatch internals belong to later JVM chapters.
- Language comparisons → abstract types in other languages are outside this chapter.
