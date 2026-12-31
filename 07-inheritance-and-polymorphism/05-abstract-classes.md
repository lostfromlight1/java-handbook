# Abstract Classes

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 05 — Abstract Classes  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/05-abstract-classes/AbstractAccounts.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare an `abstract` class and explain why `new` cannot construct it.
- Declare an `abstract` method and implement it in a concrete subclass.
- Share fields, constructors, and concrete methods on an abstract superclass.
- Leave an intermediate subclass `abstract` when it is still incomplete.
- Write a template method that keeps an algorithm in the superclass and calls subclass steps.
- Distinguish an abstract class from a class that merely hides its constructors.

## 2. Prerequisites

- [04-final-classes-and-methods.md](04-final-classes-and-methods.md) — `final` methods and the ban on `final abstract` classes
- [03-overriding-versus-overloading.md](03-overriding-versus-overloading.md) — overriding and `@Override`
- [02-super-and-constructor-chaining.md](02-super-and-constructor-chaining.md) — `super(...)` and construction order
- [../05-object-oriented-programming/06-abstraction-introduction.md](../05-object-oriented-programming/06-abstraction-introduction.md) — what versus how

Refreshers used here:

- Abstraction separates what a type offers from how a class carries that offer out.
- A subclass constructor calls a superclass constructor.
- An overridden instance method follows the runtime type of the receiver.
- A `final` method cannot be overridden.
- A class with no `extends` clause extends `Object`.

## 3. Why This Concept Exists

`SavingsAccount` and `CheckingAccount` both have an owner, a balance, and a label. They differ in the kind text. Copying the shared fields into each class would duplicate the account rules. Leaving `Account` as a concrete class with a placeholder `kind()` would allow `new Account(...)`, even though a plain account of no particular kind is not a finished product in this design.

An **abstract class** is a class that is incomplete, or meant to be treated as incomplete (JLS §8.1.1.1). It can store the shared state and the shared methods. It can leave `kind()` for each concrete subclass. Callers can still use an `Account` variable, because every savings or checking object is an account. They cannot write `new Account(...)`.

Module 05 taught abstraction as a design idea. This chapter teaches one Java type form that expresses an incomplete class. Module 08 teaches interfaces, another type form for a contract. An abstract class can hold state and constructors. That is the difference this chapter needs.

## 4. Conceptual Explanation

### 4.1 An abstract class is incomplete on purpose

```java
abstract class Account {
    abstract String kind();
}
```

`abstract` on the class says the type is not finished. `new Account()` is a compile error. `BrokenInstantiateAbstract.java` failed with `Account is abstract; cannot be instantiated`.

A variable can still have type `Account`:

```java
Account savings = new SavingsAccount("Lin", 200, 10);
```

The object is a `SavingsAccount`. The declared type is `Account`. Instantiating the concrete subclass runs the abstract class's constructor and field initializers (JLS §8.1.1.1).

An abstract class does not have to declare an abstract method. A designer may mark a class `abstract` because objects of that exact class should not exist, even when every method already has a body. The more common teaching case, and the one in the Verified program, combines the class modifier with at least one abstract method.

### 4.2 An abstract method has a signature and no body

An **abstract method** declares a name, parameters, return type, and optional `throws` clause. It does not declare a body (JLS §8.4.3.1). The declaration ends with a semicolon.

```java
abstract String kind();
```

A concrete method is a method that is not abstract. `Account.label()` in the Verified program is concrete. It can call `kind()`, because every concrete account object will have a `kind()` body.

A class that declares an abstract method must be abstract. `BrokenAbstractInConcrete.java` declared `abstract String kind()` inside a non-abstract `Account` and failed with `Account is not abstract and does not override abstract method kind() in Account`.

### 4.3 A concrete subclass must complete every abstract method

Every subclass that is not itself abstract must implement each inherited abstract method (JLS §8.4.3.1).

`BrokenMissingImplementation.java` declared `class SavingsAccount extends Account` with no `kind()` and failed with `SavingsAccount is not abstract and does not override abstract method kind() in Account`.

The Verified subclasses implement `kind()`:

- `SavingsAccount` returns `savings:` plus the rate.
- `CheckingAccount` returns `checking`.
- `VipAccount` returns `vip`.

The run printed `savingsKind=savings:10`, `checkingKind=checking`, and `vipKind=vip`. `label()` is concrete on `Account` and calls `kind()`, so the labels include those kind texts: `savingsLabel=Lin:200:savings:10` and `checkingLabel=Ada:125:checking`.

Mark the implementation with `@Override`. The method overrides the abstract declaration.

### 4.4 An abstract subclass may stay incomplete

A subclass of an abstract class may itself be abstract. It may leave inherited abstract methods unimplemented, and it may add new abstract methods.

`PremiumAccount` extends `Account` and is still abstract. It adds `abstract int fee()`. `VipAccount` extends `PremiumAccount` and implements both `kind()` and `fee()`. The run printed `vipLabel=Sam:1000:vip:fee:5`.

`new PremiumAccount("Sam", 1000)` would fail for the same reason as `new Account(...)`. The first concrete class in the chain is the one that can be constructed.

### 4.5 Shared state and constructors still belong on the abstract class

An abstract class can declare fields, constructors, and concrete methods. Those members are the partial implementation.

`Account` stores `owner` and `cents`. Its constructor assigns them. `SavingsAccount` calls `super(owner, cents)`. When `new SavingsAccount(...)` runs, `Account`'s constructor runs first, then the savings constructor. Abstractness changes instantiation. It does not skip construction of the superclass part.

`owner()` and `balance()` are concrete queries. Every subclass inherits them.

### 4.6 A template method keeps the algorithm and calls subclass steps

A **template method** is a concrete method, often `final`, that runs a fixed algorithm and calls methods that subclasses supply.

```java
final String statement() {
    return "statement:" + kind() + ":" + label();
}
```

The Verified run printed `savingsStatement=statement:savings:10:Lin:200:savings:10` and `checkingStatement=statement:checking:Ada:125:checking`. `statement()` itself was not overridden. The abstract `kind()` call and the overridable `label()` call followed the runtime type. `VipAccount` overrides `label()`, so `vipStatement=statement:vip:Sam:1000:vip:fee:5`.

Chapter 04 already showed a `final` wrapper calling an open method. The new piece is the abstract step: the superclass algorithm can require a subclass method that the superclass does not implement.

Keep constructors away from abstract or overridable calls, as Chapter 02 taught. During `Account`'s constructor, a subclass `kind()` could run before the subclass fields exist.

### 4.7 Abstract methods have modifier limits

An abstract method must be implementable by a subclass. Several modifiers contradict that:

| Combination | Why it is illegal |
|-------------|-------------------|
| `abstract` and `private` | A private method is not inherited, so a subclass cannot implement it |
| `abstract` and `final` | `final` forbids the override that would supply the body |
| `abstract` and `static` | Static methods are not overridden |
| `abstract` class and `final` class | Chapter 04: one requires subclasses and the other forbids them |

The recorded compiles:

- `BrokenAbstractPrivate.java` — `illegal combination of modifiers: abstract and private`
- `BrokenAbstractFinal.java` — `illegal combination of modifiers: abstract and final`
- `BrokenAbstractStatic.java` — `illegal combination of modifiers: abstract and static`

An abstract method may be `public`, `protected`, or package access, subject to the override access rules from Chapter 03.

### 4.8 `super` cannot call an abstract method

An abstract method has no body, so `super.kind()` cannot invoke it. JLS §8.4.3.1's `toString` example makes the same point: after a class redeclares `toString` as abstract, a subclass cannot call `super.toString()`.

`BrokenSuperAbstract.java` returned `super.kind()` from `SavingsAccount.kind()` and failed with `abstract method kind() in Account cannot be accessed directly`.

If a later concrete method on the abstract class should remain callable, keep that method concrete. An abstract redeclaration removes the superclass body from `super` calls.

### 4.9 Preventing `new` is not the same as making a class abstract

JLS §8.1.1.1: if the intent is only to prevent instantiation, declare a private no-argument constructor and no other constructors. `Math` is a `final` class with a private constructor. It is not abstract.

Use an abstract class when subclasses are supposed to complete or specialize the type. Use a private constructor when the class is a collection of static members and no instance should exist.

### 4.10 Abstract classes and interfaces

An **interface** is a type that mainly declares a contract. Module 08 teaches interfaces in full. The local distinction:

| Tool | What it can hold | Instantiation |
|------|------------------|---------------|
| Abstract class | Fields, constructors, concrete methods, abstract methods | Cannot `new` the abstract class; a concrete subclass can be constructed |
| Interface | A contract for implementors; Module 08 adds the member rules | An interface is not constructed with `new` |

Choose an abstract class when subclasses share state or a partial implementation. Choose an interface when unrelated classes should offer the same operations. A class may extend one class and, later, implement interfaces. This chapter stays with class inheritance.

## 5. Mechanism and Execution Flow

For `Account savings = new SavingsAccount("Lin", 200, 10)`:

1. `SavingsAccount`'s constructor calls `super("Lin", 200)`.
2. `Account`'s constructor stores the owner and cents.
3. `SavingsAccount`'s constructor stores the rate.
4. `savings.kind()` uses `SavingsAccount.kind()`.
5. `savings.label()` uses `Account.label()`, which calls `kind()` on the same object.
6. `savings.statement()` uses `Account.statement()`, which calls `kind()` and `label()`.

For `new VipAccount("Sam", 1000, 5)`:

1. Construction chains `VipAccount` → `PremiumAccount` → `Account`.
2. `VipAccount` supplies `kind()` and `fee()`.
3. `label()` is `VipAccount.label()`, which calls `super.label()` and appends the fee.

```mermaid
flowchart TD
  request["Need an Account value"] --> concrete{"Which concrete class?"}
  concrete -->|SavingsAccount| sav["Construct Account part, then savings part"]
  concrete -->|CheckingAccount| chk["Construct Account part, then checking part"]
  concrete -->|VipAccount| vip["Construct Account, PremiumAccount, then VipAccount"]
  sav --> call["Call kind, label, or statement on the Account variable"]
  chk --> call
  vip --> call
  call --> body["Runtime type supplies abstract and overridden bodies"]
```

The abstract class is a legal variable type. Construction always names a concrete subclass. Calls on the variable use the bodies that subclass completed.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Abstract class** | Class declared `abstract`; incomplete, and not instantiable with `new` |
| **Abstract method** | Method with a signature and no body |
| **Concrete method** | Method that is not abstract |
| **Concrete class** | Class that is not abstract and can be instantiated if a constructor is accessible |
| **Partial implementation** | Shared fields and concrete methods on an abstract class |
| **Template method** | Concrete algorithm that calls steps supplied by subclasses |

## 7. Syntax and Language Rules

- `abstract class Name` cannot be instantiated with `new` (JLS §8.1.1.1).
- A class that declares or inherits an unfinished abstract method must be abstract.
- A concrete subclass must implement every inherited abstract method (JLS §8.4.3.1).
- An abstract method has no body and ends with `;`.
- An abstract method cannot be `private`, `static`, or `final`.
- An abstract class cannot be `final`.
- `super.abstractMethod()` is illegal.
- Abstract classes may declare constructors, fields, and concrete methods.
- Interfaces are Module 08.

## 8. Step-by-Step Examples

### 8.1 Require a subclass method (Illustrative)

```java
abstract class Account {
    abstract String kind();

    String label() {
        return kind();
    }
}

class CheckingAccount extends Account {
    @Override
    String kind() {
        return "checking";
    }
}
```

`new CheckingAccount()` is legal. `new Account()` is not. `label()` can call `kind()` because a concrete account has a `kind()` body.

### 8.2 Keep an intermediate class abstract (Illustrative)

```java
abstract class PremiumAccount extends Account {
    abstract int fee();
}
```

`PremiumAccount` still cannot be constructed. A concrete subclass must implement both `kind()` and `fee()`.

### 8.3 Verified program

File: [`examples/07-inheritance/05-abstract-classes/AbstractAccounts.java`](../examples/07-inheritance/05-abstract-classes/AbstractAccounts.java)

```bash
javac AbstractAccounts.java
java AbstractAccounts
```

**Verified output:**

```text
-- concrete subclasses --
savingsKind=savings:10
checkingKind=checking
savingsLabel=Lin:200:savings:10
checkingLabel=Ada:125:checking
-- template method --
savingsStatement=statement:savings:10:Lin:200:savings:10
checkingStatement=statement:checking:Ada:125:checking
-- abstract subclass --
vipKind=vip
vipLabel=Sam:1000:vip:fee:5
vipStatement=statement:vip:Sam:1000:vip:fee:5
```

- Each concrete class supplies `kind()`.
- `label()` and `statement()` live on `Account` and still print subclass kind text.
- `VipAccount` completes `PremiumAccount` and overrides `label()`.

### 8.4 Compile-fail demonstrations

File: [`examples/07-inheritance/05-abstract-classes/BrokenInstantiateAbstract.java`](../examples/07-inheritance/05-abstract-classes/BrokenInstantiateAbstract.java)

**Verified `javac` result:**

```text
BrokenInstantiateAbstract.java:16: error: Account is abstract; cannot be instantiated
    Account account = new Account();
                      ^
1 error
```

File: [`examples/07-inheritance/05-abstract-classes/BrokenMissingImplementation.java`](../examples/07-inheritance/05-abstract-classes/BrokenMissingImplementation.java)

**Verified `javac` result:**

```text
BrokenMissingImplementation.java:15: error: SavingsAccount is not abstract and does not override abstract method kind() in Account
class SavingsAccount extends Account {
^
1 error
```

File: [`examples/07-inheritance/05-abstract-classes/BrokenAbstractInConcrete.java`](../examples/07-inheritance/05-abstract-classes/BrokenAbstractInConcrete.java)

**Verified `javac` result:**

```text
BrokenAbstractInConcrete.java:11: error: Account is not abstract and does not override abstract method kind() in Account
class Account {
^
1 error
```

File: [`examples/07-inheritance/05-abstract-classes/BrokenAbstractPrivate.java`](../examples/07-inheritance/05-abstract-classes/BrokenAbstractPrivate.java)

**Verified `javac` result:**

```text
BrokenAbstractPrivate.java:13: error: illegal combination of modifiers: abstract and private
    private abstract String kind();
                            ^
1 error
```

File: [`examples/07-inheritance/05-abstract-classes/BrokenAbstractFinal.java`](../examples/07-inheritance/05-abstract-classes/BrokenAbstractFinal.java)

**Verified `javac` result:**

```text
BrokenAbstractFinal.java:13: error: illegal combination of modifiers: abstract and final
    abstract final String kind();
                          ^
1 error
```

File: [`examples/07-inheritance/05-abstract-classes/BrokenAbstractStatic.java`](../examples/07-inheritance/05-abstract-classes/BrokenAbstractStatic.java)

**Verified `javac` result:**

```text
BrokenAbstractStatic.java:13: error: illegal combination of modifiers: abstract and static
    abstract static String kind();
                           ^
1 error
```

File: [`examples/07-inheritance/05-abstract-classes/BrokenSuperAbstract.java`](../examples/07-inheritance/05-abstract-classes/BrokenSuperAbstract.java)

**Verified `javac` result:**

```text
BrokenSuperAbstract.java:18: error: abstract method kind() in Account cannot be accessed directly
        return super.kind();
                    ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Writing `new Account()` for an abstract `Account` | The class is incomplete | Construct a concrete subclass |
| Leaving a concrete subclass without `kind()` | The inherited method is still abstract | Implement the method, or mark the subclass abstract |
| Declaring an abstract method in a concrete class | The class would be incomplete | Mark the class `abstract` |
| Making an abstract method `private` or `final` | A subclass could not implement it | Use an inheritable, overridable declaration |
| Calling `super.kind()` when `kind()` is abstract | There is no superclass body | Implement the method, or keep a concrete helper |
| Using `abstract` only to stop `new` on a utility class | Abstract means subclasses are expected | Use a private constructor, as `Math` does |
| Calling `kind()` from the abstract constructor | The subclass body may run before subclass fields exist | Call abstract methods after construction |

## 10. Edge Cases and Limitations

- An abstract class may declare no abstract methods. It is still not instantiable.
- An abstract class may override a concrete method with an abstract method. Subclasses must then supply a new body, and `super` cannot reach the replaced concrete method through the abstract declaration.
- Enum constants can have abstract methods that each constant implements. Module 15 teaches enums.
- A class cannot extend two classes, so an abstract class uses one superclass chain. Interfaces, in Module 08, are the tool for a second contract.
- Anonymous classes can extend an abstract class and implement its methods in one expression. Module 06 taught anonymous classes. This chapter uses named subclasses.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Abstract class with shared state | One place for fields, constructors, and common methods | Subclasses are tied to that class hierarchy |
| Abstract method | The compiler requires a concrete subclass to finish the type | Every concrete subclass must supply the body |
| Template method | The algorithm stays consistent | Subclass steps must honor the algorithm's expectations |
| Concrete class with a default method body | Subclasses may override optionally | Callers can construct the base class even when that object is not meaningful |
| Private constructor on a utility class | No instances, and no subclass story | The class cannot be completed by inheritance |

Use an abstract class when the shared implementation is real and the missing steps are few and named. Keep the abstract surface small. A long list of abstract methods pushes every subclass to implement details the superclass could have shared.

Chapter 08 teaches that subclass steps must still honor the superclass contract. The local rule is: implement `kind()` so `label()` and `statement()` remain trustworthy.

## 12. Real-World Use Cases

A payment base class stores the amount and currency, and declares `abstract boolean authorize()`. Each provider subclass supplies authorization.

A report class implements `print()` as a template: write header, call `abstract void writeRows()`, write footer.

A game entity abstract class stores position and health. Each enemy subclass implements `act()`.

A parser abstract class shares token reading and leaves `parseValue()` to each format.

## 13. Revision and Mastery

- An abstract class cannot be constructed with `new`.
- An abstract method has a signature and no body.
- A concrete subclass must implement every inherited abstract method.
- An abstract subclass may remain incomplete.
- Abstract classes can hold fields, constructors, and concrete methods.
- A template method keeps an algorithm and calls subclass steps.
- Abstract methods cannot be `private`, `static`, or `final`.
- A private constructor prevents instances without declaring an abstract class.

## 14. Exercises

1. Why is `new Account()` illegal in the Verified design?
2. What must `CheckingAccount` declare in order to be concrete?
3. Why can `Account.label()` call `kind()` even though `Account` does not implement `kind()`?
4. Why is `PremiumAccount` still abstract?
5. `statement()` is `final`. Why do savings and checking statements still differ?
6. Why is `private abstract String kind()` illegal?
7. Why does `super.kind()` fail in `BrokenSuperAbstract`?
8. When is a private constructor a better choice than an abstract class?

## 15. Exercise Solutions

1. `Account` is abstract. Java does not instantiate an incomplete class with `new`.
2. A concrete `kind()` method. Without it, `CheckingAccount` would inherit an abstract method and could not be concrete.
3. `label()` runs only on a concrete object. That object has a `kind()` body supplied by its class.
4. It declares `abstract int fee()` and does not implement it. A further subclass must complete the type.
5. `statement()` calls `kind()` and `label()`. Those calls follow the runtime type, so each subclass still shapes the text.
6. A private method is not inherited. No subclass could implement it, so the combination is illegal.
7. `Account.kind()` is abstract and has no body. `super.kind()` cannot invoke it.
8. When the class should have no instances and no subclasses, such as a holder of static helpers.

## 16. Interview Questions

1. What is an abstract class?
2. What is an abstract method?
3. Can an abstract class have a constructor?
4. What must a concrete subclass do?
5. How is an abstract class different from a class with a private constructor?

## 17. Interview Question Solutions

1. A class declared `abstract`. It is incomplete or treated as incomplete, and it cannot be instantiated with `new`.
2. A method with a signature and no body. A concrete subclass must implement it.
3. Yes. Subclass construction still runs the abstract class's constructor.
4. Implement every inherited abstract method, unless the subclass is itself abstract.
5. An abstract class is meant to be subclassed and completed. A private constructor only prevents instantiation, as with a static utility class.

## 18. Chapter Summary

- An abstract class shares a partial implementation and stays uninstantiable.
- Abstract methods name the steps subclasses must supply.
- Concrete subclasses complete the type.
- Template methods keep an algorithm on the abstract class.
- Interfaces, in Module 08, publish a contract without this class-state model.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `Object` as the root class | [Chapter 06](06-the-object-class.md) |
| Dynamic dispatch of abstract and overridden methods | Chapter 07 |
| Subclass contracts | Chapter 08 |
| Interfaces versus abstract classes | Module 08 |
| Enum constant bodies and abstract enum methods | Module 15 |

Next: [Chapter 06](06-the-object-class.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.1.1 `abstract` Classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.1)
- [JLS §8.4.3.1 `abstract` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.1)
- [Module 05 Chapter 06 — Abstraction Introduction](../05-object-oriented-programming/06-abstraction-introduction.md)
- [Module 07 index](README.md)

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

- Performance → abstract calls are ordinary instance calls; cost is not the teaching goal.
- Security → no trust boundary is introduced by `abstract` itself.
- Internal behavior → dispatch mechanics belong to Chapter 07.
- Language comparisons → abstract types in other languages are outside this chapter.
