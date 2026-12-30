# Extends and Subclassing

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 01 — Extends and Subclassing  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-30  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/01-extends-and-subclassing/Subclassing.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-30. `BrokenMultipleExtends.java`, `BrokenPrivateMember.java`, `BrokenExtendFinal.java`, and `BrokenCyclicInheritance.java` produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a subclass with `extends` and name its direct superclass.
- Explain which superclass members a subclass inherits.
- Show that a subclass object contains the superclass state, including private fields it cannot name.
- Assign a subclass object to a superclass variable and say which members that variable can use.
- Recover the subclass type with `instanceof` and a cast.
- State the single-inheritance rule, the ban on cycles, and the ban on extending a `final` class.

## 2. Prerequisites

- [../05-object-oriented-programming/07-inheritance-introduction.md](../05-object-oriented-programming/07-inheritance-introduction.md) — is-a and `extends`
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — declared type and runtime type
- [../06-classes-and-objects/01-class-declarations-and-members.md](../06-classes-and-objects/01-class-declarations-and-members.md) — members
- [../06-classes-and-objects/04-constructors.md](../06-classes-and-objects/04-constructors.md) — constructors are not members
- [../03-control-flow/10-pattern-matching-in-switch-intro.md](../03-control-flow/10-pattern-matching-in-switch-intro.md) — `instanceof`

Refreshers used here:

- Inheritance is an is-a relationship: a savings account is an account.
- A member is a field, method, member class, or member interface. Constructors are not members.
- The declared type of a variable decides which members the compiler allows.
- `private` members are usable inside the class that declares them.

## 3. Why This Concept Exists

`Account` already knows how to store an owner and a balance and how to accept a deposit. A savings account needs those same operations, plus a rate and an interest calculation. Copying the account methods into a second class would create two places to fix every bug.

`extends` lets `SavingsAccount` reuse `Account`'s accessible members and add only what is new. The same declaration also makes a `SavingsAccount` usable wherever an `Account` is expected. That second effect is what later chapters use for polymorphism.

## 4. Conceptual Explanation

### 4.1 The `extends` clause

```java
class SavingsAccount extends Account {
    // ...
}
```

`Account` is the **direct superclass** of `SavingsAccount`. `SavingsAccount` is a **direct subclass** of `Account` (JLS §8.1.4).

If a normal class declaration has no `extends` clause, its direct superclass is `Object`. `Object` itself has no superclass. Enum classes and record classes have their own fixed superclasses, taught in Module 15.

A class may name only one class after `extends`. Java class inheritance is single inheritance.

### 4.2 What a subclass inherits

The members of a class are the members it declares plus the members it inherits (JLS §8.2).

| Superclass member | Inherited by a subclass? |
|-------------------|--------------------------|
| `public` member | Yes |
| `protected` member | Yes |
| Member with no access modifier, same package | Yes |
| Member with no access modifier, different package | No |
| `private` member | No |
| Constructor or initializer | No. These are not members |

The full access rules, including packages, are Module 09. This chapter uses `private` and members with no modifier in one package, which is enough to see inheritance at work.

`SavingsAccount` can call `owner()`, `balance()`, and `deposit(int)` because `Account` declares them without `private`. The Verified run printed `owner=Lin` and `balance=200` through those inherited methods.

### 4.3 Private fields still exist on the subclass object

`private int cents` is not a member of `SavingsAccount`. Subclass code that writes `cents` fails to compile.

The field is still part of the object. `new SavingsAccount("Lin", 200, 10)` creates one object that contains the `Account` fields and the `SavingsAccount` field. `balance()` reads `cents` from inside `Account`, and the subclass reaches that value through the inherited method.

```java
void addInterest() {
    int interest = balance() * ratePercent / 100;
    deposit(interest);
}
```

`addInterest` never names `cents`. It uses the public operations `Account` already provides. After a deposit of `50` and then interest, the balance was `275`.

### 4.4 Constructors are not inherited

`Account` declares `Account(String, int)`. `SavingsAccount` does not receive that constructor. A caller writes `new SavingsAccount(...)`, and the subclass constructor passes the account values on with `super(owner, cents)`.

Module 05 introduced that call. Chapter 02 covers the construction sequence in depth. The rule needed here is short: a subclass constructor must arrange for a superclass constructor to run, and `super(...)` is how it passes arguments.

### 4.5 A subclass object is a superclass object

```java
SavingsAccount savings = new SavingsAccount("Lin", 200, 10);
Account asAccount = savings;
```

This assignment is legal because every `SavingsAccount` is an `Account`. `asAccount` and `savings` refer to the same object, and the run printed `sameObject=true`.

The declared type of `asAccount` is `Account`, so the compiler allows `asAccount.balance()`. It rejects `asAccount.ratePercent()`, because `Account` does not declare that method. The object still has the rate. The variable type hides it.

### 4.6 `instanceof` and casts

`instanceof` asks about the runtime type of the object:

```java
checking instanceof SavingsAccount   // false
savings instanceof Account           // true
```

A **cast** tells the compiler to treat a reference as a more specific type:

```java
if (asAccount instanceof SavingsAccount) {
    SavingsAccount again = (SavingsAccount) asAccount;
    System.out.println("castRate=" + again.ratePercent());
}
```

The cast does not create a new object. It produces a reference of type `SavingsAccount` to the same object. If the object is not a `SavingsAccount`, the cast fails at run time with `ClassCastException`. Checking with `instanceof` first avoids that failure. Exception handling is Module 14; the rule to remember now is that a bad cast stops the program.

### 4.7 Chains of inheritance

```java
class PremiumSavingsAccount extends SavingsAccount {
    // ...
}
```

`PremiumSavingsAccount` is a direct subclass of `SavingsAccount` and a subclass of `Account`. It inherits accessible members from both. The run called `ratePercent()` and `balance()` on a premium object, and stored that object in an `Account` variable.

The chain must not loop. `class A extends B` together with `class B extends A` is a compile-time error.

### 4.8 Classes that cannot be extended

A `final` class cannot appear in an `extends` clause (JLS §8.1.1.2). `String` is `final`, and so is the demonstration class `Token`. Chapter 04 explains when to declare a class `final`.

A `sealed` class can be extended only by its permitted subclasses. Chapter 09 introduces sealing.

### 4.9 When subclassing is the wrong tool

Use `extends` when the subclass is a kind of the superclass and can stand in for it. A printer that needs an account's balance should hold an `Account`, which is composition. Module 05 Chapter 07 covered that design test. This chapter covers the language mechanics of a subclass that passes the test.

## 5. Mechanism and Execution Flow

Trace of `new SavingsAccount("Lin", 200, 10)` and the later calls:

1. Java allocates one object with room for `Account`'s fields and `SavingsAccount`'s field.
2. `super("Lin", 200)` stores the owner and the opening cents.
3. The subclass constructor stores `ratePercent`.
4. `savings.deposit(50)` runs `Account.deposit` on that object and updates `cents` to `250`.
5. `savings.addInterest()` reads the balance through `balance()`, computes `25`, and deposits it.
6. `Account asAccount = savings` stores another reference to the same object.

```mermaid
flowchart TD
  obj["One SavingsAccount object"]
  obj --> acc["Account part: owner Lin, cents 275"]
  obj --> sav["SavingsAccount part: ratePercent 10"]
  ref1["savings"] --> obj
  ref2["asAccount"] --> obj
```

Both references name one object. The `Account` reference can use the inherited account operations. The `SavingsAccount` reference can also use `ratePercent`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Direct superclass** | The class named in `extends`, or `Object` when `extends` is omitted |
| **Subclass** | A class that extends another class, directly or indirectly |
| **Inherited member** | A superclass member that becomes a member of the subclass |
| **Single inheritance** | A class has at most one direct superclass |
| **Upcast** | Using a subclass reference where a superclass type is expected |
| **Cast** | An expression such as `(SavingsAccount) ref` that treats a reference as another type |
| **`final` class** | A class that cannot have subclasses |

## 7. Syntax and Language Rules

- `extends` names one accessible class type (JLS §8.1.4).
- A class cannot extend a `final` class, `Enum`, or `Record`.
- `Object` cannot have an `extends` clause.
- Private members are not inherited (JLS §8.2).
- Constructors and initializers are not inherited.
- Inheritance is transitive: a subclass of a subclass is a subclass of the original class.
- A cyclic `extends` chain is a compile-time error.

## 8. Step-by-Step Examples

### 8.1 Inherited method, extra method (Illustrative)

```java
class Account {
    int balance() { return 200; }
}

class SavingsAccount extends Account {
    int ratePercent() { return 10; }
}
```

`new SavingsAccount().balance()` is legal because `balance` is inherited.

### 8.2 Superclass variable (Illustrative)

```java
Account account = new SavingsAccount();
int balance = account.balance();
// account.ratePercent(); // does not compile
```

### 8.3 Verified program

File: [`examples/07-inheritance/01-extends-and-subclassing/Subclassing.java`](../examples/07-inheritance/01-extends-and-subclassing/Subclassing.java)

An Illustrative excerpt of the types:

```java
class Account {
    private final String owner;
    private int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    String owner() { return owner; }
    int balance() { return cents; }

    boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }
}

class SavingsAccount extends Account {
    private final int ratePercent;

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    int ratePercent() { return ratePercent; }

    void addInterest() {
        int interest = balance() * ratePercent / 100;
        deposit(interest);
    }
}

class PremiumSavingsAccount extends SavingsAccount {
    private final int bonus;

    PremiumSavingsAccount(String owner, int cents, int ratePercent, int bonus) {
        super(owner, cents, ratePercent);
        this.bonus = bonus;
    }

    int bonus() { return bonus; }
}
```

The calls in `main` create a savings account, deposit `50`, add interest, assign the object to an `Account` variable, cast it back, and then repeat the inherited calls on a premium account.

```bash
javac Subclassing.java
java Subclassing
```

**Verified output:**

```text
owner=Lin
balance=200
rate=10
afterDeposit=250
afterInterest=275
asAccountBalance=275
sameObject=true
castRate=10
checkingIsSavings=false
savingsIsAccount=true
premiumRate=5
bonus=20
premiumBalance=1000
```

- `owner` and `balance` come from inherited methods.
- `afterInterest=275` is `250` plus 10 percent of `250`.
- `asAccountBalance` and `sameObject` show the superclass variable.
- `castRate=10` shows the cast recovering the subclass method.
- `premiumRate`, `bonus`, and `premiumBalance` show a two-level chain.

### 8.4 Compile-fail demonstrations

File: [`examples/07-inheritance/01-extends-and-subclassing/BrokenMultipleExtends.java`](../examples/07-inheritance/01-extends-and-subclassing/BrokenMultipleExtends.java)

**Verified `javac` result:**

```text
BrokenMultipleExtends.java:25: error: '{' expected
class BrokenAccount extends Account, Auditable {
                                   ^
1 error
```

The grammar allows one class name after `extends`, so the comma is unexpected.

File: [`examples/07-inheritance/01-extends-and-subclassing/BrokenPrivateMember.java`](../examples/07-inheritance/01-extends-and-subclassing/BrokenPrivateMember.java)

**Verified `javac` result:**

```text
BrokenPrivateMember.java:30: error: cents has private access in Account
        return cents * 2;
               ^
1 error
```

File: [`examples/07-inheritance/01-extends-and-subclassing/BrokenExtendFinal.java`](../examples/07-inheritance/01-extends-and-subclassing/BrokenExtendFinal.java)

**Verified `javac` result:**

```text
BrokenExtendFinal.java:16: error: cannot inherit from final Token
class SpecialToken extends Token {
                           ^
1 error
```

File: [`examples/07-inheritance/01-extends-and-subclassing/BrokenCyclicInheritance.java`](../examples/07-inheritance/01-extends-and-subclassing/BrokenCyclicInheritance.java)

**Verified `javac` result:**

```text
BrokenCyclicInheritance.java:12: error: cyclic inheritance involving A
class A extends B {
^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| `class C extends A, B` | A class has one direct superclass | Extend one class. Module 08 adds interfaces |
| Naming a private superclass field in the subclass | Private members are not inherited | Use an inherited method |
| Expecting `new SavingsAccount("Lin", 200)` to use `Account(String, int)` | Constructors are not inherited | Declare a subclass constructor that calls `super` |
| Calling a subclass method on an `Account` variable | The declared type lacks that method | Keep a subclass variable, or cast after `instanceof` |
| Casting without checking the runtime type | The object may be a different subclass | Test with `instanceof` first |
| Extending a class only to reuse one method | The is-a test fails | Hold the other object as a field |

## 10. Edge Cases and Limitations

- A subclass can be declared in a different package from its superclass. It then inherits only `public` and `protected` members.
- Nested classes can extend other classes. The enclosing-instance rules from Module 06 still apply.
- An anonymous class has a direct superclass, even though it has no name.
- Casting `null` to a class type succeeds and yields `null`. Calling a method on that result still fails.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Subclass and inherit methods | Shared behavior stays in one class | The subclass is tied to the superclass |
| Superclass variable | One piece of code can accept every subclass | Subclass-only methods are hidden |
| Cast after `instanceof` | Recovers subclass operations | The caller must know the subclass |
| Composition | Loose coupling when is-a is false | The outer class forwards calls itself |

## 12. Real-World Use Cases

`java.io` stream classes form inheritance chains. A more specific stream is still a stream, and code that accepts the superclass can use the inherited operations.

A payroll system can store `Employee` references that actually refer to `SalariedEmployee` objects, then use the operations every employee shares.

UI toolkits historically used deep subclass chains for widgets. New designs often prefer composition, which Module 09 compares with inheritance.

## 13. Revision and Mastery

- `extends` names one direct superclass.
- A subclass inherits accessible members and does not inherit constructors or private members.
- Private superclass fields still exist on the subclass object.
- A subclass reference can be stored in a superclass variable.
- `instanceof` and a cast recover subclass members when the runtime type matches.

## 14. Exercises

1. What is the direct superclass of `class Point { }`?
2. Which members of `Account` can `SavingsAccount` call in the Verified program?
3. Why does `BrokenPrivateMember` fail even though every `SavingsAccount` has a `cents` field?
4. After `Account a = savings;`, why is `a.ratePercent()` rejected?
5. What does `(SavingsAccount) checking` do at run time if `checking` refers to a plain `Account`?
6. Can `PremiumSavingsAccount` call `balance()`? Explain.
7. Why is `class Token extends String` illegal?
8. Write the `extends` clause that makes `B` a subclass of `A`, and explain why `A` cannot also extend `B`.

## 15. Exercise Solutions

1. `Object`.
2. `owner()`, `balance()`, and `deposit(int)`. `ratePercent()` and `addInterest()` are declared by `SavingsAccount` itself.
3. The field exists on the object, but a private member is not inherited, so the subclass cannot name it.
4. The declared type of `a` is `Account`, and `Account` does not declare `ratePercent`.
5. It throws `ClassCastException`.
6. Yes. `balance()` is inherited from `Account` through `SavingsAccount`.
7. `String` is a `final` class.
8. `class B extends A { }`. If `A` also extended `B`, the hierarchy would be cyclic.

## 16. Interview Questions

1. Does a subclass inherit private members?
2. Can a Java class extend two classes?
3. Why can a subclass object be assigned to a superclass variable?
4. What is the difference between `instanceof` and a cast?

## 17. Interview Question Solutions

1. No. Private members are not inherited. They still exist as part of the subclass object.
2. No. A class has one direct superclass. It may implement several interfaces.
3. A subclass object is a kind of the superclass, so the reference is valid.
4. `instanceof` tests the runtime type. A cast asks the compiler to treat the reference as that type, and fails at run time if the object does not match.

## 18. Chapter Summary

- `extends` creates a subclass with one direct superclass.
- Inheritance passes accessible members down the chain and leaves constructors and private members behind.
- A subclass object can be used as a superclass object.
- Casts recover subclass members after a runtime type check.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `super(...)` and construction order | [Chapter 02](02-super-and-constructor-chaining.md) |
| Overriding and hiding | Chapter 03 |
| `final` classes and methods | Chapter 04 |
| Interfaces and multiple implementation | Module 08 |
| Access modifiers and packages | Module 09 |

Next: [Chapter 02](02-super-and-constructor-chaining.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.4 Superclasses and Subclasses](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.4)
- [JLS §8.2 Class Members](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.2)
- [JLS §8.1.1.2 `sealed`, `non-sealed`, and `final` Classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.2)
- [JLS §15.16 Cast Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.16)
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

- Performance → inheritance does not change the cost of an ordinary field read in a way this chapter needs to measure.
- Security → no trust boundary is introduced by `extends` itself.
- Internal behavior → object layout and dispatch belong to Chapter 07 and Module 26.
- Language comparisons → multiple inheritance in other languages is outside this chapter.
