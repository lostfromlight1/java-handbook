# Assessment: Module 07 — Inheritance and Polymorphism

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Prerequisites:** Rewritten Module 07 chapters 01–09  
> **Estimated time:** 100–130 minutes  
> **Solutions:** [07-inheritance-and-polymorphism-assessment-solutions.md](07-inheritance-and-polymorphism-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers `extends`, constructor chaining, overriding versus overloading, `final` classes and methods, abstract classes, `Object` on hierarchies, dynamic dispatch, Liskov substitution, and an introduction to sealed classes.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Use tools from Modules 01–07. Do not use records, interfaces, lambdas, collections, or `try`/`catch`.

## Part A — Conceptual Questions

1. What does `extends` establish between two classes, and which members can a subclass object contain even when it cannot name them?
2. When must a subclass constructor begin with an explicit `super(...)`?
3. What is the difference between overriding an instance method and overloading a method name?
4. Why does a `static` method with the same signature in a subclass hide rather than override the superclass method?
5. What does `final` prevent on a class, and what does `final` prevent on an instance method?
6. Why can an abstract class not be constructed with `new`?
7. What is a template method, and why is it often `final`?
8. Why is every class an `Object`, and why should hierarchy `equals` stay symmetric?
9. For `Account value = new SavingsAccount(...); value.label();`, whose `label` runs, and what type decides that choice?
10. State the Liskov substitution idea in terms of preconditions, postconditions, and invariants.
11. Why can a compiling override still be a bad substitute for the superclass method?
12. What does `sealed` restrict, and what does `permits` name?
13. Which modifiers may a direct subclass of a sealed class use?
14. Why can a `switch` on a sealed type omit `default` when every permitted direct subclass is covered?

## Part B — Coding Challenges

### B1. Beginner

Write `TicketDemo.java`.

- Write class `Ticket` with a `private` `title`, constructor `Ticket(String title)`, accessor `title()`, and `label()` that returns `ticket:` followed by the title.
- Write class `Pass` that `extends Ticket`. Its constructor must call `super(title)`. Override `label()` so it returns `pass:` followed by `title()`.
- In `main`, create `Ticket ticket = new Ticket("Open");` and `Ticket pass = new Pass("Gate");`.
- Print `ticket=` followed by `ticket.label()`, then `pass=` followed by `pass.label()`.

### B2. Intermediate

Write `DocumentDemo.java`.

- Write abstract class `Document` with a `private` `title` and constructor `Document(String title)`.
- Add `final String header()` that returns `header:`, the title, `:`, and the result of `body()`.
- Declare `abstract String body()`.
- Write `final class Memo extends Document`. `body()` returns `memo`.
- In `main`, store `new Memo("Notes")` in a `Document` variable.
- Print `header=` followed by `header()`, then `body=` followed by `body()`.

### B3. Advanced

Write `PaymentDemo.java`.

- Write `sealed abstract class PaymentResult permits Approved, Declined, Pending`.
- Write `final class Approved` with a token, `final class Declined` with a reason, and `final class Pending` with no extra state.
- Add `static String describe(PaymentResult result)` that uses an exhaustive `switch` with no `default`:
  - `Approved` → `approved:` plus the token
  - `Declined` → `declined:` plus the reason
  - `Pending` → `pending`
- In `main`, print `approved=`, `declined=`, and `pending=` for one object of each kind. Use token `pay-17` and reason `limit`.

## Part C — Debugging Exercises

### C1. Missing superclass constructor

```java
class Account {
    Account(String owner) { }
}
class SavingsAccount extends Account {
}
```

### C2. Extending a closed type

```java
final class Token {
}
class GiftToken extends Token {
}
```

### C3. Almost an override

```java
class Account {
    String label() { return "account"; }
}
class SavingsAccount extends Account {
    String label(String prefix) { return prefix + ":savings"; }
}
```

A caller holds `Account value = new SavingsAccount();` and writes `value.label()`. What prints, and why?

### C4. Abstract construction

```java
abstract class ShapeNote {
    abstract String kind();
}
ShapeNote note = new ShapeNote();
```

### C5. Weaker substitute

```java
class Account {
    void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount");
        }
        // add amount to the balance
    }
}
class BonusAccount extends Account {
    @Override
    void deposit(int amount) {
        // add amount even when amount is 0
    }
}
```

A caller of `Account` rejects a non-positive deposit. Why is `BonusAccount` a poor substitute?

### C6. Sealed subclass modifier

```java
sealed class Result permits Ok {
}
class Ok extends Result {
}
```

## Part D — Advanced / Expert Problems

1. Predict the output:

```java
class Base {
    Base() { System.out.print("B "); }
    String name() { return "base"; }
    final String stamp() { return "stamp:" + name(); }
}
class Child extends Base {
    Child() { System.out.print("C "); }
    String name() { return "child"; }
}
public class PredictDemo {
    public static void main(String[] args) {
        Base value = new Child();
        System.out.println(value.name());
        System.out.println(value.stamp());
    }
}
```

2. `SavingsAccount.equals(Account)` compares owner and balance and returns `true` for a plain `Account` with the same owner and balance. `Account.equals(SavingsAccount)` returns `false` because the classes differ. Which `equals` contract fails, and what should a hierarchy equality design do instead?
3. `Child` declares `static String greeting()` with the same signature as `Base.greeting()`. A variable `Base value = new Child();` calls `value.greeting()`. Which body runs, and why is that different from `value.name()` if `name` is an instance method?
4. A sealed `Result` permits `Approved` and `Declined`. A `switch` expression on `Result` covers only `Approved`. What does the compiler do, and what are two honest ways to make the `switch` compile?
5. `OpenAccount` is a `non-sealed` permitted subclass of sealed `Account`. `ExtraAccount` extends `OpenAccount` and is not listed in `Account`'s `permits` clause. Why is `ExtraAccount` legal, and how can a `switch` on `Account` still be exhaustive?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 07 index](../../07-inheritance-and-polymorphism/README.md)
- [examples/07-inheritance/](../../examples/07-inheritance/)
- [01-extends-and-subclassing.md](../../07-inheritance-and-polymorphism/01-extends-and-subclassing.md)
- [09-sealed-classes-introduction.md](../../07-inheritance-and-polymorphism/09-sealed-classes-introduction.md)
