# Assessment: Module 05 — Object-Oriented Programming

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Prerequisites:** Rewritten Module 05 chapters 01–09  
> **Estimated time:** 90–120 minutes  
> **Solutions:** [05-object-oriented-programming-assessment-solutions.md](05-object-oriented-programming-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers why objects exist, state and identity, classes as blueprints, messages and receivers, encapsulation, abstraction, inheritance, polymorphism, and composition.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Use only tools from Modules 01–05. Do not use `interface`, `equals`, or Module 07 casts.

## Part A — Conceptual Questions

1. Why can parallel arrays of names and balances drift apart, and how does an `Account` object keep those values together?
2. What is the difference between an object's identity and its field values?
3. After `Counter alias = first;`, what does `alias.increment()` do to `first.count()`?
4. What is the difference between a class and an object?
5. Why does declaring `Account ada;` fail to create an account?
6. In `ada.deposit(25)`, what is the receiver, and what is `this` inside `deposit`?
7. What happens when an instance method is called on `null`?
8. What do `private` and `public` mean in this module's encapsulation chapter?
9. Why can a public `setCents` undo encapsulation even when `cents` is `private`?
10. What is the difference between encapsulation and abstraction?
11. Why is abstraction not defined as "using `interface`" in this module?
12. What is the is-a test for inheritance?
13. Why is `TransactionLog extends Account` a misuse if a log is not an account?
14. What is the difference between a variable's declared type and an object's runtime type?
15. Why can `Account second = savings; second.label();` print a savings label?
16. What is a has-a relationship, and when should you prefer composing objects?

## Part B — Coding Challenges

### B1. Beginner

Write `CounterDemo.java`.

- Write class `Counter` with a `private int count`, a constructor `Counter(int start)`, `void increment()`, and `int count()`.
- In `main`, create two counters that both start at `1`.
- Increment only the first counter.
- Print `first=`, `second=`, and `sameObject=` using `==` on the two counter variables.

### B2. Intermediate

Write `SafeAccount.java`.

- Write class `Account` with `private` `owner` and `cents`.
- Publish `balance()` and `deposit(int amount)`.
- `deposit` returns `false` and leaves the balance unchanged when `amount <= 0`. Otherwise it adds the amount and returns `true`.
- In `main`, create Ada with `100` cents, deposit `25`, deposit `0`, and print `deposit25=`, `deposit0=`, and `balance=`.

### B3. Advanced

Write `LabelPrint.java`.

- Write `Account` with `label()` returning `owner:cents`.
- Write `SavingsAccount extends Account` with a constructor that calls `super(owner, cents)` and stores `ratePercent`.
- `SavingsAccount.label()` returns `super.label() + ":savings:" + ratePercent`.
- Write `static void printLabel(Account account)` that prints `account.label()`.
- In `main`, print labels for a checking account `Ada` / `125` and a savings account `Lin` / `275` / `10` through that helper.

## Part C — Debugging Exercises

### C1. Class name as receiver

```java
Account.deposit(25);
```

`deposit` is an instance method. Why does this fail? Give one legal fix.

### C2. Unassigned local

```java
Account ada;
ada.deposit(25);
```

Why does this fail to compile?

### C3. Private field from `main`

```java
System.out.println(ada.cents);
```

`cents` is `private` in `Account`, and this line is in another class. What does `javac` report?

### C4. Missing `super`

```java
class SavingsAccount extends Account {
    SavingsAccount(String owner, int cents, int ratePercent) {
        this.ratePercent = ratePercent;
    }
    private final int ratePercent;
}
```

`Account` declares only `Account(String, int)`. Why does this fail to compile?

### C5. Subclass-only method through a superclass variable

```java
Account second = new SavingsAccount("Lin", 275, 10);
second.ratePercent();
```

Why does this fail to compile, even though the object has `ratePercent`?

### C6. Shared composed part

A `Customer` and a `StatementPrinter` both hold the same `Account`. The customer deposits `5`. The printer then prints `statement()`. Why can the printer see the new balance?

## Part D — Advanced / Expert Problems

1. `Account first = new Account("Ada", 100); Account second = new Account("Ada", 100);` What do `first == second` and a hand comparison of owners and balances tell you?
2. A `DepositLog.balance()` sums stored deposits, while `Account.balance()` returns a running field. Both return `125` after the same opening amount and deposit. What abstraction idea does that show?
3. `printLabel(Account account)` calls `account.label()`. Checking and savings objects print different text. Which type chooses the body: declared type or runtime type?
4. A designer writes `StatementPrinter extends Account` so the printer can call `label()`. What relationship is actually true, and how should the printer be built?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 05 index](../../05-object-oriented-programming/README.md)
- [examples/05-oop/](../../examples/05-oop/)
- [01-why-object-oriented-programming.md](../../05-object-oriented-programming/01-why-object-oriented-programming.md)
- [09-composition-and-relationships-introduction.md](../../05-object-oriented-programming/09-composition-and-relationships-introduction.md)
