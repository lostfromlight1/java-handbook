# Super and Constructor Chaining

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 02 — Super and Constructor Chaining  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-30  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/02-super-and-constructor-chaining/SuperChaining.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-30. `BrokenMissingSuper.java`, `BrokenLateSuper.java`, and `BrokenSuperArgument.java` produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Call a direct-superclass constructor with `super(...)`.
- Explain when Java inserts an implicit `super()`.
- Combine `this(...)` and `super(...)` in one constructor chain.
- Predict construction order across a superclass and a subclass.
- Call a superclass method on the current object with `super.method(...)`.
- Explain why a constructor should avoid calling a method that a subclass can replace.

## 2. Prerequisites

- [01-extends-and-subclassing.md](01-extends-and-subclassing.md) — subclasses and inherited members
- [../06-classes-and-objects/04-constructors.md](../06-classes-and-objects/04-constructors.md) — `this(...)` and default constructors
- [../06-classes-and-objects/05-initialization-order.md](../06-classes-and-objects/05-initialization-order.md) — field initializers and constructor bodies
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — a subclass method can replace a superclass method

Refreshers used here:

- A constructor that does not start with `this(...)` is responsible for finishing initialization of that class.
- Instance field initializers run before the constructor body of their own class.
- `this(...)` arguments are evaluated in a static context and cannot use instance fields of the new object.
- A subclass object is also a superclass object.

## 3. Why This Concept Exists

`SavingsAccount` cannot initialize `Account`'s private fields itself. Those fields belong to `Account`, and `Account`'s constructor is the code that sets them. The subclass therefore has to run a superclass constructor before it fills in its own fields.

`super` is the keyword for that hand-off. `super(...)` selects a constructor of the direct superclass. `super.method(...)` selects a method from the superclass side of the same object, which matters when the subclass has declared a method with the same signature.

## 4. Conceptual Explanation

### 4.1 `super(...)` calls the direct superclass constructor

```java
SavingsAccount(String owner, int cents, int ratePercent) {
    super(owner, cents);
    this.ratePercent = ratePercent;
}
```

`super(owner, cents)` invokes `Account(String, int)` on the object being built. After that constructor returns, the subclass body stores `ratePercent`.

In Java 21, `super(...)` must be the first statement of the constructor. A constructor may contain at most one explicit constructor invocation, so it starts with `super(...)`, with `this(...)`, or with neither.

The arguments of `super(...)` are evaluated in a static context (JLS §8.8.7.1). They may use the constructor's parameters and static members. They may not use `this`, `super`, instance fields, or instance methods of the object under construction.

### 4.2 The implicit `super()`

If a constructor body begins with neither `super(...)` nor `this(...)`, and the class is not `Object`, Java inserts `super();` at the start of the body (JLS §8.8.7).

```java
class Counter extends Account {
}
```

`Counter` declares no constructor, so it receives a default constructor equivalent to `Counter() { super(); }`. That call needs `Account()` to exist and be accessible. The Verified run printed `counterOwner=guest` because `Account()` forwards to `Account("guest", 0)`.

If the superclass has no accessible no-argument constructor, the implicit `super()` fails to compile. The subclass constructor must then call an existing superclass constructor explicitly.

### 4.3 `this(...)` still ends in `super(...)`

```java
SavingsAccount(String owner, int cents) {
    this(owner, cents, 1);
    System.out.println("SavingsAccount() resumed");
}
```

`this(...)` forwards to another constructor of the same class. The constructor at the end of that chain is the one that calls `super(...)`. Instance field initializers of `SavingsAccount` run once, after the superclass constructor returns and before the three-argument body. The two-argument body then resumes.

The Verified trace for `new SavingsAccount("Ada", 100)` shows `savings field` once, then `SavingsAccount body`, then `SavingsAccount() resumed`.

### 4.4 Construction order across the hierarchy

Module 06 described initialization for one class. With a superclass, the same object is initialized from the top of the chain downward (JLS §12.5).

For `new SavingsAccount("Lin", 200, 10)`:

1. The arguments `"Lin"`, `200`, and `10` are evaluated.
2. `SavingsAccount(String, int, int)` starts and immediately calls `super("Lin", 200)`.
3. `Account(String, int)` starts. It has no explicit constructor call, so it first runs `Object`'s constructor.
4. `Account`'s instance field initializers run. `opened` becomes `"account field"`.
5. `Account`'s constructor body runs.
6. `SavingsAccount`'s instance field initializers run. `kind` becomes `"savings field"`.
7. `SavingsAccount`'s constructor body runs.

The superclass part of the object is initialized before the subclass part. That is why `SavingsAccount`'s constructor can safely use values that `Account` stored.

Class initialization is separate. Before the first `new`, Java initializes the classes involved. This chapter's trace starts after that, at argument evaluation.

### 4.5 `super.method(...)`

A subclass may declare a method with the same signature as an inherited method. Module 05 called that a replacement. The call `label()` on a `SavingsAccount` uses the subclass method.

```java
String label() {
    return super.label() + ":savings:" + ratePercent;
}

String accountLabel() {
    return super.label();
}
```

`super.label()` calls `Account.label()` on the current object (JLS §15.12.1). The search starts at the direct superclass, so the subclass method is skipped. The receiver is still `this`.

The Verified run printed `label=Lin:200:savings:10` and `superLabel=Lin:200`.

`super.label()` belongs in an instance method, a constructor, or an instance initializer of the class. A static method has no current instance, so Java 21 rejects `super.method(...)` and the qualified `TypeName.super.method(...)` form in a static context (JLS §15.12.3). Inside an instance method, plain `super.label()` is enough. Qualified enclosing-instance `super` stays deferred.

Chapter 03 states the full rules for when a subclass method overrides a superclass method. This chapter uses one matching method so that `super.method` has a job to do.

### 4.6 Calling an overridable method during construction

Java does not switch to a special "still constructing" rule for method calls. If a superclass constructor calls a method that the subclass has replaced, the subclass method runs even though the subclass constructor has not finished (JLS §12.5).

```java
class LabelAccount {
    LabelAccount() {
        System.out.println("constructed " + label());
    }

    String label() {
        return "account";
    }
}

class RiskyLabel extends LabelAccount {
    private final String name;

    RiskyLabel(String name) {
        super();
        this.name = name;
    }

    String label() {
        return "risky:" + name;
    }
}
```

`new RiskyLabel("Sam")` printed `constructed risky:null`. `LabelAccount`'s constructor ran `label()`. The runtime type was already `RiskyLabel`, so `RiskyLabel.label()` ran while `name` still held its default, `null`.

Keep constructors away from methods that subclasses can replace. Call such a method only after construction, or make the method `private` or `final` so a subclass cannot replace it. Chapter 04 covers `final` methods.

### 4.7 What `super` does not do

- `super(...)` cannot skip a generation. A constructor calls the direct superclass, and that constructor calls its own superclass.
- `super` is not a reference you can store. It is a keyword used in constructor calls and in qualified member access.
- `super(...)` and `super.method(...)` are different forms. The first is a constructor call. The second is a method call.

## 5. Mechanism and Execution Flow

The first savings object in the Verified program follows this sequence:

1. `trace("arg", "Lin")` prints `arg` and returns `"Lin"`.
2. `SavingsAccount` calls `super("Lin", 200)`.
3. `Account` prints `account field`, then `Account body owner=Lin`.
4. `SavingsAccount` prints `savings field`, then `SavingsAccount body rate=10`.
5. `label()` uses the subclass method, which calls `super.label()` and appends the rate.

```mermaid
flowchart TD
  args["Evaluate constructor arguments"] --> sub["SavingsAccount constructor starts"]
  sub --> supCall["super(owner, cents)"]
  supCall --> obj["Object constructor"]
  obj --> accInit["Account field initializers"]
  accInit --> accBody["Account constructor body"]
  accBody --> savInit["SavingsAccount field initializers"]
  savInit --> savBody["SavingsAccount constructor body"]
```

Each box runs once for this object. The subclass body starts only after the superclass body has finished.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`super(...)`** | Call to a constructor of the direct superclass |
| **Implicit `super()`** | No-argument superclass constructor call inserted when the constructor names neither `super(...)` nor `this(...)` |
| **`super.method(...)`** | Call to a superclass method on the current object |
| **Constructor chain** | The sequence of `this(...)` and `super(...)` calls that runs while an object is built |
| **Overridable method** | An instance method that a subclass may replace with the same signature |

## 7. Syntax and Language Rules

- In Java 21, an explicit constructor invocation is the first statement when it is present (JLS §8.8.7).
- A constructor that omits that invocation begins with an implicit `super()` (JLS §8.8.7).
- `super(...)` arguments cannot refer to instance state of the object under construction (JLS §8.8.7.1).
- Instance initializers of a class run after its superclass constructor and before the rest of that class's constructor body (JLS §12.5).
- `super.method(...)` searches from the direct superclass and uses `this` as the receiver (JLS §15.12).

## 8. Step-by-Step Examples

### 8.1 Required explicit call (Illustrative)

```java
class Account {
    Account(String owner) { }
}

class SavingsAccount extends Account {
    SavingsAccount(String owner) {
        super(owner);
    }
}
```

`Account` has no no-argument constructor, so `SavingsAccount` must pass the owner with `super(owner)`.

### 8.2 Reusing the superclass method (Illustrative)

```java
class SavingsAccount extends Account {
    String label() {
        return super.label() + ":savings";
    }
}
```

The subclass label includes the superclass label instead of copying the owner and balance formatting.

### 8.3 Verified program

File: [`examples/07-inheritance/02-super-and-constructor-chaining/SuperChaining.java`](../examples/07-inheritance/02-super-and-constructor-chaining/SuperChaining.java)

An Illustrative excerpt of the construction path:

```java
class Account {
    private final String opened = mark("account field");

    Account(String owner, int cents) {
        System.out.println("Account body owner=" + owner);
    }

    Account() {
        this("guest", 0);
    }

    String label() {
        return owner + ":" + cents;
    }
}

class SavingsAccount extends Account {
    private final String kind = mark("savings field");

    SavingsAccount(String owner, int cents) {
        this(owner, cents, 1);
        System.out.println("SavingsAccount() resumed");
    }

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        System.out.println("SavingsAccount body rate=" + ratePercent);
    }

    String label() {
        return super.label() + ":savings:" + ratePercent;
    }

    String accountLabel() {
        return super.label();
    }
}

class Counter extends Account {
}

new SavingsAccount(trace("arg", "Lin"), 200, 10);
new SavingsAccount("Ada", 100);
new Counter();
new RiskyLabel("Sam");
```

`RiskyLabel` is the class from Section 4.6. `Account()` is used by `Counter`'s implicit constructor.

```bash
javac SuperChaining.java
java SuperChaining
```

**Verified output:**

```text
-- explicit super --
arg
account field
Account body owner=Lin opened=account field
savings field
SavingsAccount body rate=10 kind=savings field
label=Lin:200:savings:10
superLabel=Lin:200
-- this then super --
account field
Account body owner=Ada opened=account field
savings field
SavingsAccount body rate=1 kind=savings field
SavingsAccount() resumed kind=savings field
standardRate=1
standardLabel=Ada:100:savings:1
-- implicit super --
account field
Account body owner=guest opened=account field
counterOwner=guest
-- override during construction --
constructed risky:null
```

- `arg` prints before any field initializer, because arguments are evaluated first.
- `account field` and `Account body` run before `savings field`.
- The two-argument constructor runs subclass field setup once, then resumes after the three-argument body.
- `Counter` uses the implicit `super()` and reaches `Account()`.
- `constructed risky:null` shows the subclass method running before `name` is assigned.

### 8.4 Compile-fail demonstrations

File: [`examples/07-inheritance/02-super-and-constructor-chaining/BrokenMissingSuper.java`](../examples/07-inheritance/02-super-and-constructor-chaining/BrokenMissingSuper.java)

**Verified `javac` result:**

```text
BrokenMissingSuper.java:21: error: constructor Account in class Account cannot be applied to given types;
    SavingsAccount(String owner, int rate) {
                                           ^
  required: String
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```

The compiler reports the subclass constructor because that is where the implicit `super()` was inserted.

File: [`examples/07-inheritance/02-super-and-constructor-chaining/BrokenLateSuper.java`](../examples/07-inheritance/02-super-and-constructor-chaining/BrokenLateSuper.java)

**Verified `javac` result:**

```text
BrokenLateSuper.java:21: error: call to super must be first statement in constructor
        super(0);
             ^
1 error
```

File: [`examples/07-inheritance/02-super-and-constructor-chaining/BrokenSuperArgument.java`](../examples/07-inheritance/02-super-and-constructor-chaining/BrokenSuperArgument.java)

**Verified `javac` result:**

```text
BrokenSuperArgument.java:24: error: cannot reference start before supertype constructor has been called
        super(start);
              ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Omitting `super(owner)` when the superclass requires an owner | The implicit call is `super()`, which does not match | Call the constructor that exists |
| Preparing a value in a statement before `super(...)` | Illegal in Java 21 | Compute it in the argument expression or a static helper |
| Reading an instance field in a `super(...)` argument | That context is static | Pass a parameter or a literal |
| Calling `label()` in a superclass constructor | A subclass replacement may run too early | Finish construction first |
| Writing `super.label()` when the subclass has not replaced `label` | It works, but the plain call already reaches the inherited method | Use `super` when you need the superclass version specifically |
| Expecting `super(...)` to call a grandparent constructor | It calls the direct superclass only | Let each class call its own superclass |

## 10. Edge Cases and Limitations

- Later Java releases allow some statements before `super(...)`. This handbook targets Java 21, where `super(...)` comes first.
- If the superclass constructor throws, the subclass field initializers and constructor body do not run. Exceptions are Module 14.
- A private superclass constructor cannot be called from a subclass in another compilation context where that constructor is inaccessible.
- `super.field` reads the superclass field of the current object. It is useful when the subclass declares a field with the same name. Field hiding is covered with overriding in Chapter 03.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Explicit `super(...)` | The required superclass values are obvious | Every subclass constructor must name them |
| Implicit `super()` | Short when the superclass has a no-argument constructor | Easy to forget that the call still happens |
| `super.method()` from an override | Reuses the superclass behavior | The subclass must remember to call it when the superclass result is still needed |
| No overridable calls from constructors | Subclass state is ready before those methods run | Some setup must move to a factory or a later method |

## 12. Real-World Use Cases

A GUI component subclass calls `super(title)` so the base component can store its title before the subclass adds its own controls.

A specialized exception class calls `super(message)` so the shared exception state is filled by the superclass constructor. Module 14 teaches exceptions.

A subclass of a formatter calls `super.format(value)` and then adds its own decoration to the returned text.

## 13. Revision and Mastery

- Every constructor except `Object`'s eventually calls a superclass constructor.
- `super(...)` is explicit. `super()` is implicit when the constructor names no constructor call.
- Superclass initialization finishes before subclass field initializers and the subclass constructor body.
- `super.method()` calls the superclass version on the current object.
- A constructor that calls an overridable method can observe an unfinished subclass.

## 14. Exercises

1. What call does Java insert at the start of `Counter()` in the Verified program?
2. Why does `BrokenMissingSuper` fail?
3. In `new SavingsAccount("Lin", 200, 10)`, which runs first: `Account`'s field initializer or `SavingsAccount`'s field initializer?
4. What does `accountLabel()` return for that savings account, and why is it different from `label()`?
5. `SavingsAccount(String owner, int cents)` starts with `this(owner, cents, 1)`. When do `SavingsAccount`'s field initializers run?
6. Why is `super(start)` illegal when `start` is an instance field?
7. Explain `constructed risky:null`.
8. Can `SavingsAccount` call `Object`'s constructor directly with `super()`? Assume `Account` has `Account(String, int)` only.

## 15. Exercise Solutions

1. `super()`, which calls `Account()`.
2. The subclass constructor gets an implicit `super()`, and `Account` has no no-argument constructor.
3. `Account`'s field initializer runs first. The superclass part is initialized before the subclass part.
4. `Lin:200`. `accountLabel()` calls `super.label()`, which is `Account.label()`. `label()` uses the subclass method and appends the rate.
5. After `Account`'s constructor returns and before the three-argument `SavingsAccount` body. They do not run again when the two-argument constructor resumes.
6. `super(...)` arguments are evaluated before the superclass constructor has initialized the object, and instance fields are not available in that context.
7. `LabelAccount`'s constructor called `label()`. The object was a `RiskyLabel`, so the subclass method ran while `name` was still `null`.
8. No. `super()` would try to call `Account()`, which does not exist. A constructor calls its direct superclass.

## 16. Interview Questions

1. What is the difference between `this(...)` and `super(...)`?
2. When does a constructor get an implicit `super()`?
3. In what order are superclass and subclass constructors executed?
4. What does `super.method()` do?

## 17. Interview Question Solutions

1. `this(...)` calls another constructor of the same class. `super(...)` calls a constructor of the direct superclass.
2. When the constructor body starts with neither `this(...)` nor `super(...)`, and the class is not `Object`.
3. Arguments are evaluated, then the chain runs upward to `Object`, and constructor bodies finish from the superclass down to the subclass.
4. It invokes the superclass implementation of that method on the current object.

## 18. Chapter Summary

- `super(...)` initializes the superclass part of a subclass object.
- Java supplies `super()` when a constructor does not name a constructor call.
- Construction proceeds from superclass initialization to subclass initialization.
- `super.method()` reaches the superclass method on the same object.
- Constructors should not call methods that a subclass can replace.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Override rules, `@Override`, and hiding | Chapter 03 (`03-overriding-versus-overloading.md`) |
| `final` methods | Chapter 04 |
| Exceptions thrown from constructors | Module 14 |
| Qualified `super` for enclosing instances | Later inheritance and nested-class use |

Next: Chapter 03 (`03-overriding-versus-overloading.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.8.7 Constructor Body](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7)
- [JLS §8.8.7.1 Explicit Constructor Invocations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7.1)
- [JLS §12.5 Creation of New Class Instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.5)
- [JLS §15.12 Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12)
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

- Performance → constructor chaining cost is negligible for ordinary object creation.
- Security → no trust boundary is introduced by `super` itself.
- Internal behavior → bytecode constructor calls belong to Module 26.
- Language comparisons → superclass initialization in other languages is outside this chapter.
