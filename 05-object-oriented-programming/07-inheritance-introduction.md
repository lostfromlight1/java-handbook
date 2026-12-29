# Inheritance Introduction

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 07 — Inheritance Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/07-inheritance-introduction/Inheritance.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **inheritance** as an **is-a** relationship: a subclass is a specialized kind of its superclass.
- Declare a subclass with `extends` and construct it with `super(...)`.
- Call inherited public methods on a subclass object.
- Explain why a subclass cannot name a superclass `private` field.
- Recognize a same-signature subclass method as a replacement label for the inherited operation.
- Reject inheritance used only to reuse code when the is-a test fails.

## 2. Prerequisites

- [06-abstraction-introduction.md](06-abstraction-introduction.md) — what versus how; contracts
- [05-encapsulation-introduction.md](05-encapsulation-introduction.md) — `private` fields and a public surface
- [03-classes-as-blueprints.md](03-classes-as-blueprints.md) — class versus object
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — constructors and instance methods

Refreshers used here:

- A class is a blueprint. `new` creates an instance.
- `private` members are usable inside the same class.
- A constructor initializes a new object.
- Integer division truncates toward zero, as Module 02 taught.

This chapter uses those tools. The new question is when one class should be a specialized kind of another.

## 3. Why This Concept Exists

A savings account can deposit and report a balance, like other accounts. It also has an interest rate. Copying every `Account` method into `SavingsAccount` would duplicate the contract. Treating a savings account as unrelated to accounts would hide the is-a fact.

**Inheritance** lets `SavingsAccount` be an `Account` and add the savings behavior. Callers that already know `deposit` and `balance` can use those operations on a savings object.

Inheritance is easy to misuse. A class can `extends` another class only to grab methods. If the subclass is not a kind of the superclass, callers inherit operations that do not belong. Chapter 09 shows composition as the usual alternative for has-a reuse.

## 4. Conceptual Explanation

### 4.1 Is-a is the test

**Is-a** asks: is every subclass object also a superclass object, with the superclass promises still making sense?

- A savings account is an account.
- A checking account is an account.
- A transaction log is not an account. It may record account events. That is **has-a** or **uses-a**: the log holds or receives an account. It is not is-a.

If the sentence "every `SavingsAccount` is an `Account`" is true in the model, inheritance can be a fit. If the sentence is false, do not inherit.

### 4.2 `extends` declares the subclass

```java
class SavingsAccount extends Account {
    // extra fields and methods
}
```

`Account` is the **superclass**. `SavingsAccount` is the **subclass**. The subclass receives the accessible members of the superclass and can add members of its own.

This chapter teaches `extends` as usable Java. Module 07 deepens the mechanics: overriding rules, `super` calls, constructors, and what is inherited. The local picture is enough to build a savings account.

Java classes have one direct superclass. A class that writes no `extends` clause extends `Object`. This chapter does not explore `Object` methods. Module 07 does.

### 4.3 A subclass object can use inherited public operations

The Verified program created `checking` as an `Account` and `savings` as a `SavingsAccount`. Both received `deposit`. The run printed `checking=125` and `savingsAfterDeposit=250`.

`savings.deposit(50)` is legal because `deposit` is a public `Account` method, and a savings account is an account. The subclass did not rewrite `deposit`.

`savings.addInterest()` is a subclass operation. After interest at 10 percent of `250`, integer arithmetic produced `25`, and the run printed `savingsAfterInterest=275`. An ordinary `Account` in this model has no `addInterest` method.

### 4.4 `super(...)` builds the superclass part

`Account` declares `Account(String, int)` and no default constructor. A `SavingsAccount` constructor must initialize the account part:

```java
public SavingsAccount(String owner, int cents, int ratePercent) {
    super(owner, cents);
    this.ratePercent = ratePercent;
}
```

`super(owner, cents)` calls the superclass constructor. It must be the first statement in this constructor. After it returns, the subclass stores `ratePercent`.

Module 06 and Module 07 deepen constructor chaining. The local rule is: if the superclass needs constructor arguments, the subclass constructor passes them with `super(...)`.

### 4.5 Private superclass fields stay hidden from the subclass

`cents` is `private` in `Account`. `SavingsAccount.addInterest` cannot write `cents = cents + interest`. It uses `balance()` and `deposit(interest)`.

That is encapsulation still working across inheritance. The subclass is a different class. It uses the public surface, just as `main` does.

Protected members can be visible to subclasses. Module 09 teaches `protected`. This chapter keeps the superclass surface public and the fields private.

### 4.6 A same-signature subclass method

`Account.label()` returns `owner:cents`. `SavingsAccount` declares `label()` with the same signature and returns `super.label() + ":savings"`.

`super.label()` means "the superclass version of `label`." The Verified run printed `checkingLabel=Ada:125` and `savingsLabel=Lin:275:savings`.

When the receiver variable has type `SavingsAccount`, as `savings` does, the savings `label` runs. Chapter 08 asks what happens when the same object is labeled through an `Account` variable. Module 07 deepens overriding rules. This chapter needs the local fact: a subclass can declare a method with the same signature and use `super` to call the superclass version.

### 4.7 A subclass object is a superclass object

The Verified program wrote:

```java
Account asAccount = savings;
```

That assignment is legal because a savings account is an account. The run printed `asAccountBalance=275` and `sameObject=true`. `asAccount` and `savings` refer to one object.

The variable type `Account` means the compiler allows `Account` operations on `asAccount`. It does not allow `asAccount.addInterest()` without a cast, because not every account is a savings account. Chapter 08 uses this assignment to show one call site and different runtime types.

### 4.8 Misuse: inheriting only to reuse code

A tempting mistake, shown as a complete subclass of this chapter's `Account`:

```java
class TransactionLog extends Account {
    public TransactionLog(String owner, int cents) {
        super(owner, cents);
    }

    public void record(String event) {
        System.out.println(event);
    }
}
```

The constructor is required because `Account` has no default constructor. After that class compiles, a log would inherit `deposit` and `balance`. A transaction log is not an account. Callers could try to deposit into a log. The is-a test fails.

Reuse of `deposit` is the wrong reason. If a log needs an account, it should hold an `Account` field. Chapter 09 teaches that has-a shape.

Another misuse is inheriting to "add a field" when the subclass would break superclass promises. If `SavingsAccount.deposit` silently discarded money, it would still compile in some designs and still fail the is-a test. Module 07 teaches substitution more formally.

### 4.9 Prefer a true specialization

Good inheritance in this module looks like:

- the subclass is a kind of the superclass
- superclass operations still make sense
- the subclass adds or specializes behavior
- the subclass uses the public surface rather than demanding access to private fields

If those points fail, stop and consider a separate class.

## 5. Mechanism and Execution Flow

For `new SavingsAccount("Lin", 200, 10)`:

1. The subclass constructor starts.
2. `super("Lin", 200)` runs `Account`'s constructor and stores owner and cents.
3. The subclass stores `ratePercent = 10`.
4. `savings` refers to the new object.

For `savings.deposit(50)`:

1. `deposit` is found as the public `Account` method.
2. The hidden cents become `250`.

For `savings.addInterest()`:

1. `balance()` returns `250`.
2. Interest is `250 * 10 / 100`, which is `25`.
3. `deposit(25)` raises the balance to `275`.

For `savings.label()`:

1. The savings `label` runs.
2. `super.label()` produces `Lin:275`.
3. The method returns `Lin:275:savings`.

```mermaid
flowchart TD
  create["new SavingsAccount"] --> superCtor["super builds the Account part"]
  superCtor --> extra["Subclass stores ratePercent"]
  extra --> inherit["Public Account methods remain usable"]
  inherit --> add["addInterest uses balance and deposit"]
  add --> label["savings.label uses super.label plus a tag"]
```

Follow the arrows from construction to the savings operations. Inherited public methods stay available. Extra savings behavior sits on top.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Inheritance** | Declaring a class as a specialized kind of another class |
| **Is-a** | The subclass object is also a superclass object |
| **Superclass** | The class being extended |
| **Subclass** | The class that extends |
| **`extends`** | Java clause that names the superclass |
| **`super(...)`** | Call to a superclass constructor |
| **`super.label()`** | Call to the superclass version of `label` |

## 7. Syntax and Language Rules

- `class Sub extends Super` declares inheritance.
- A subclass constructor uses `super(...)` to initialize the superclass part when needed.
- Public superclass methods can be called on a subclass object.
- A subclass cannot name a superclass `private` field.
- A subclass may declare a method with the same signature as a superclass instance method.
- A subclass object can be stored in a superclass variable.
- Full overriding, casting, and constructor rules are Module 07.

## 8. Step-by-Step Examples

### 8.1 Is-a sentences (Illustrative)

```text
A savings account is an account.     // inheritance can fit
A transaction log is an account.     // false; do not inherit
```

The first sentence supports `SavingsAccount extends Account`. The second sentence rejects `TransactionLog extends Account`.

### 8.2 Verified program

File: [`examples/05-oop/07-inheritance-introduction/Inheritance.java`](../examples/05-oop/07-inheritance-introduction/Inheritance.java)

The teaching types and the key lines of `main`, shown here as an Illustrative excerpt:

```java
class Account {
    private final String owner;
    private int cents;

    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public int balance() {
        return cents;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }

    public String label() {
        return owner + ":" + cents;
    }
}

class SavingsAccount extends Account {
    private final int ratePercent;

    public SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    public void addInterest() {
        int interest = balance() * ratePercent / 100;
        deposit(interest);
    }

    public String label() {
        return super.label() + ":savings";
    }
}

Account checking = new Account("Ada", 100);
SavingsAccount savings = new SavingsAccount("Lin", 200, 10);
checking.deposit(25);
savings.deposit(50);
savings.addInterest();
Account asAccount = savings;
```

`SavingsAccount extends Account` records the is-a relationship. `super(owner, cents)` builds the account part. `addInterest` uses the public surface. `label` specializes the printed form. `asAccount` holds the same savings object through an `Account` variable.

```bash
javac Inheritance.java
java Inheritance
```

**Verified output:**

```text
checking=125
savingsAfterDeposit=250
savingsAfterInterest=275
checkingLabel=Ada:125
savingsLabel=Lin:275:savings
asAccountBalance=275
sameObject=true
```

Reading the important results:

- `checking=125` and `savingsAfterDeposit=250` show inherited `deposit` on both objects.
- `savingsAfterInterest=275` shows the subclass operation: 10 percent of `250` is `25`.
- `checkingLabel=Ada:125` shows the superclass label.
- `savingsLabel=Lin:275:savings` shows the subclass label after interest.
- `asAccountBalance=275` and `sameObject=true` show that the savings object can be named by an `Account` variable.

### 8.3 Misuse sketch (Illustrative)

```java
class TransactionLog extends Account {
    public TransactionLog(String owner, int cents) {
        super(owner, cents);
    }

    public void record(String event) {
        System.out.println(event);
    }
}
```

This sketch can compile. The log can then receive `deposit`. That operation does not belong on a log. Hold an `Account` instead of extending it.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Inheriting only to reuse methods | The is-a sentence is false | Compose: hold the other object as a field |
| Naming `cents` in the subclass | The field is `private` in `Account` | Use `balance()` and `deposit` |
| Forgetting `super(owner, cents)` | `Account` has no default constructor | Pass the superclass constructor arguments |
| Calling `asAccount.addInterest()` | The variable type is `Account` | Keep a `SavingsAccount` variable, or wait for Module 07 casts |
| Replacing `deposit` with a same-signature method that breaks account promises | The subclass is no longer a trustworthy account | Keep superclass promises; specialize carefully |
| Using inheritance for every shared method | Shared methods can live in helpers or collaborators | Inherit only for a true is-a specialization |

## 10. Edge Cases and Limitations

- Integer interest truncates. `250 * 10 / 100` is `25`. A real bank would use a money type. This teaching model uses `int` cents.
- If interest computes to `0`, `deposit(0)` returns `false` and the balance stays unchanged.
- A subclass does not inherit constructors.
- Private methods of the superclass are not callable from the subclass.
- This chapter does not print `asAccount.label()`. Chapter 08 covers the same call through different variable types.
- Multiple inheritance of classes is not available. A class extends one class.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| `SavingsAccount extends Account` | Reuses account operations; records is-a | Couples savings to the account type |
| Public surface for subclass work | Encapsulation stays intact | Subclass code is slightly longer than a raw field write |
| Same-signature `label` | Savings objects print a specialized tag | Callers must understand which label they receive; Chapter 08 continues this |
| Rejecting log-extends-account | Prevents nonsense operations | The log must hold or receive an account explicitly |

## 12. Real-World Use Cases

A payroll system models `SalariedEmployee` as an `Employee` when every salaried employee is an employee and employee operations still apply.

A game models `SavingsAccount` only if the domain says savings accounts are accounts. If savings is a product option on one account type, a field may be simpler. Chapter 09 compares that choice.

A logging helper should not extend `Account` to reuse `label()`. It should receive an account and call `label()`.

## 13. Revision and Mastery

Track B summary:

- Inheritance models is-a.
- `extends` declares a subclass.
- `super(...)` initializes the superclass part.
- Private superclass fields stay hidden from the subclass.
- A subclass can declare a same-signature method and call `super.label()`.
- Failed is-a tests mean do not inherit.

Ask:

1. Why is `SavingsAccount extends Account` a plausible is-a design?
2. Why is `TransactionLog extends Account` a misuse?
3. What does `super(owner, cents)` do?
4. Why can't `addInterest` write `cents` directly?
5. What did `savings.label()` print, and why?
6. Why is `Account asAccount = savings` legal?
7. Why is `asAccount.addInterest()` illegal without further tools?

## 14. Exercises

1. State the is-a test in one sentence.
2. Write the first line of a class `SavingsAccount` that inherits from `Account`.
3. After opening savings at `200`, depositing `50`, and adding 10 percent interest, what is the balance?
4. Why must the savings constructor call `super(owner, cents)`?
5. Which methods does `addInterest` use to change the balance?
6. What does `super.label()` return for owner `Lin` and balance `275`?
7. Can `main` store a `SavingsAccount` in an `Account` variable?
8. Give one inheritance misuse from this chapter.
9. Does a subclass inherit the superclass constructors?
10. Why does this chapter leave `asAccount.label()` to Chapter 08?

## 15. Exercise Solutions

1. Every subclass object should also be a superclass object, and the superclass promises should still make sense.
2. `class SavingsAccount extends Account`
3. `275`
4. `Account` has no default constructor. The account part needs owner and cents.
5. `balance()` and `deposit(interest)`
6. `Lin:275`
7. Yes. A savings account is an account.
8. `TransactionLog extends Account`
9. No. The subclass declares its own constructors and calls `super(...)`.
10. That call is the same operation through a superclass variable, which is the polymorphism chapter's job.

## 16. Interview Questions

1. What is inheritance?
2. What is the is-a test?
3. Why is inheriting for code reuse alone risky?
4. Can a subclass access a superclass private field?
5. What does `super(...)` do in a constructor?

## 17. Interview Question Solutions

1. A mechanism for declaring a class as a specialized kind of another class.
2. Every subclass instance should be usable as a superclass instance without breaking the superclass meaning.
3. The subclass may inherit operations that do not belong, and callers may misuse the type.
4. No. `private` remains same-class access.
5. It invokes a superclass constructor to initialize the superclass part of the new object.

## 18. Chapter Summary

- Inheritance models is-a.
- `extends` and `super(...)` are the local Java tools.
- Subclasses use the public surface of the superclass.
- Same-signature subclass methods can specialize an operation.
- Failed is-a tests mean do not inherit.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Polymorphism | Chapter 08 (`08-polymorphism-introduction.md`) |
| Composition | Chapter 09 |
| Overriding, casts, constructors in depth | Module 07 |
| `protected` | Module 09 |

Next: Chapter 08 (`08-polymorphism-introduction.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.4 Superclasses and Subclasses](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.4)
- [JLS §8.8.7 Constructor Body and `super`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7)
- [JLS §6.6.1 Determining Accessibility](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.6.1)
- [Module 05 Chapter 06 — Abstraction Introduction](06-abstraction-introduction.md)
- [Module 05 index](README.md)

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

- Performance → inheritance cost is not the teaching point.
- Security → broken subclass promises are a design risk; security APIs are later.
- Internal behavior → vtables and override lookup are deferred to Module 07 and later JVM chapters.
- Language comparisons → multiple inheritance in other languages is outside this Java-first module.
