# Encapsulation Introduction

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 05 — Encapsulation Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/05-encapsulation-introduction/Encapsulation.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenPrivateField.java` produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **encapsulation** as hiding representation and publishing a controlled surface.
- Mark fields `private` and methods `public` in a simple class.
- Explain why a caller should use `balance()` and `deposit(25)` rather than writing `cents`.
- Predict the `javac` error from accessing a `private` field in another class.
- Use a public method to enforce a simple rule, such as refusing a non-positive deposit.
- Distinguish a visible teaching field from a production field that stays hidden.

## 2. Prerequisites

- [04-messages-and-method-calls-on-objects.md](04-messages-and-method-calls-on-objects.md) — receivers, commands, and queries
- [03-classes-as-blueprints.md](03-classes-as-blueprints.md) — class versus object
- [02-objects-state-and-behavior.md](02-objects-state-and-behavior.md) — state and behavior
- [../04-methods-and-functions/09-method-contracts-and-javadoc.md](../04-methods-and-functions/09-method-contracts-and-javadoc.md) — preconditions and published operations
- [../02-java-fundamentals/03-literals-and-variables.md](../02-java-fundamentals/03-literals-and-variables.md) — fields and assignment

Refreshers used here:

- An object holds state in fields. Behavior is usually instance methods.
- A command changes state. A query reads state.
- `this` is the current receiver inside an instance method.
- Earlier Module 05 teaching types left fields visible so state was easy to inspect.

This chapter replaces that teaching shortcut with a hidden representation.

## 3. Why This Concept Exists

Chapters 01 through 04 used accounts whose `cents` field was visible. Those teaching types omitted an access modifier, so the field was package-private and the demo `main` class could still write it. That made the first object lessons easy to see. It also let a caller write `ada.cents = -50` or `ada.cents = ada.cents + 25`. The account could not insist that a deposit be positive, because the field was an open door into the representation.

**Encapsulation** closes that door. The account keeps `cents` for itself. Callers use `deposit` and `balance`. The method can refuse a bad amount. The field can change later, from `int` cents to another representation, without rewriting every caller that only used the methods.

Without encapsulation, every caller becomes responsible for the account's rules. One forgotten check leaves a negative balance. One representation change breaks every direct field write.

## 4. Conceptual Explanation

### 4.1 Encapsulation hides internals and publishes a surface

**Encapsulation** means two related decisions:

1. Hide the representation: the fields and helper details that store state.
2. Publish a surface: the constructors and methods callers are meant to use.

For the Verified `Account`, the hidden representation is `private String owner` and `private int cents`. The public surface is the constructor, `owner()`, `balance()`, and `deposit(int)`.

The caller still uses messages, as Chapter 04 taught. The difference is that the caller can no longer skip the message and write the field.

### 4.2 `private` and `public` are the local access tools

Java marks access with modifiers. This chapter uses two of them:

| Modifier | Local meaning in this chapter |
|----------|-------------------------------|
| `private` | Only code in the same class can use this member |
| `public` | Any code that can access the class can use this member |

`private int cents;` means `Encapsulation.main` cannot write `ada.cents`. `public int balance()` means `main` can call `ada.balance()`.

Java also has package access, used when no modifier is written, and `protected`. Module 09 teaches the full access rules, including packages. This chapter needs `private` and `public` now, because encapsulation cannot be practiced without them. Earlier teaching classes omitted modifiers, which made members accessible to other classes in the same unnamed package. That was a shortcut, not the production default this module now uses.

A member with no modifier is **package-private**. Other classes in the same package can use it. The Verified examples in this module live in the unnamed package, so omitted modifiers were visible to the demo `main` class. `private` is what actually hides a field from that `main`.

### 4.3 Hidden fields still exist on each object

`private` does not mean the field disappears. Each `Account` object still has its own `cents`. Methods of `Account` still read and write `cents` and `this.cents`.

The Verified run printed `start=100` and `after25=125`. Those numbers came from the hidden field, read through `balance()`. After rejected deposits, `afterReject=125` showed that the hidden field had not changed.

`lin=40` and `adaStill=125` showed that hiding the field did not merge the two accounts. Encapsulation hides representation from other classes. It does not turn instance fields into shared class state.

### 4.4 The public surface is the caller's contract

A caller of the Verified account can:

- create `new Account("Ada", 100)`
- ask `ada.owner()` and `ada.balance()`
- request `ada.deposit(25)` and read the `boolean` result

A caller cannot name `ada.cents`. The compile-fail program tried both a read and a write. `javac` reported:

```text
BrokenPrivateField.java:20: error: cents has private access in Account
        System.out.println(ada.cents);
                              ^
BrokenPrivateField.java:21: error: cents has private access in Account
        ada.cents = 999;
           ^
2 errors
```

That error is the language enforcing the hidden representation. The caller must use the public surface.

### 4.5 Methods can enforce a simple rule

The Verified `deposit` method refuses a non-positive amount:

```java
public boolean deposit(int amount) {
    if (amount <= 0) {
        return false;
    }
    cents = cents + amount;
    return true;
}
```

The run printed `deposit25=true` and `after25=125`. It printed `deposit0=false`, `depositNeg=false`, and `afterReject=125`.

The rule lives in one place: the account's method. If `cents` were visible, a caller could add `0` or `-10` by writing the field, and the method's check would never run.

This teaching method returns `false` for a rejected deposit. Module 04 also used exceptions for rejected arguments. Module 14 teaches exception design. The local point is that the object, not the caller, guards the field.

### 4.6 Getters are queries; setters are not automatic

`balance()` and `owner()` are queries that publish selected state. They are often called **getters**. A getter is useful when callers need the value.

A **setter** that writes a field with no check, such as `setCents(int cents)`, can reopen the same hole encapsulation closed. If any caller can set any balance, the deposit rule is optional again.

This chapter publishes `deposit` rather than `setCents`. The command names the allowed change. Module 09 deepens API design. The local rule is: publish operations that match the object's rules, not every field as a free write.

### 4.7 Encapsulation is not only privacy syntax

Writing `private` on every field is the usual Java start. Encapsulation also means:

- callers depend on method names and results, not on field names
- the class can reject illegal changes
- helper methods can stay `private` when they are not part of the surface

A class with `private` fields and a public `setCents` that stores any `int` has hidden the name and still exposed the representation. The modifier is necessary here. The published operations still have to protect the object's rules.

### 4.8 Earlier visible fields were a teaching shortcut

Chapters 01 through 04 said the fields were visible on purpose. This chapter is the promised change. New teaching types in the rest of Module 05 hide fields unless a later chapter has a specific reason to show a representation.

Visible fields remain legal Java. They are a poor default for types whose state has rules.

## 5. Mechanism and Execution Flow

For `ada.deposit(25)` on the Verified account:

1. `main` cannot write `ada.cents`, because `cents` is `private`.
2. `main` calls the public method `deposit` with argument `25`.
3. Inside `Account.deposit`, `amount <= 0` is `false`.
4. The method writes `cents`, which `Account` is allowed to access.
5. The method returns `true`.
6. `ada.balance()` reads the hidden field and returns `125`.

For `ada.deposit(-10)`:

1. `main` calls the public method.
2. `amount <= 0` is `true`.
3. The method returns `false` and leaves `cents` unchanged.

For `ada.cents = 999` in another class:

1. `javac` checks access.
2. `cents` is `private` in `Account`.
3. Compilation fails. The assignment never runs.

```mermaid
flowchart TD
  caller["Caller in another class"] --> surface{"Uses public method?"}
  surface -->|yes| method["Account method runs"]
  method --> rule{"Amount allowed?"}
  rule -->|yes| write["Method writes private cents"]
  rule -->|no| reject["State stays unchanged"]
  surface -->|"no: names cents"| compile["javac: private access error"]
```

Follow the public-method path for legal calls. Follow the compile-error path when another class names the hidden field.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Encapsulation** | Hiding representation and publishing a controlled surface |
| **Representation** | The fields and internal details that store state |
| **Public surface** | Constructors and methods other classes are meant to use |
| **`private`** | Access limited to the same class |
| **`public`** | Access allowed from other classes |
| **Package-private** | Access when no modifier is written; same package only |
| **Getter** | Query that publishes a value from an object |
| **Precondition** | A rule the caller must satisfy for a method, such as "deposit amount is positive" in this teaching account |
| **Invariant** | A rule that should remain true of an object's state. This teaching constructor still accepts any starting `cents`; a stricter account would keep a state rule such as "balance is never negative" |

## 7. Syntax and Language Rules

- `private int cents;` hides the field from other classes.
- `public int balance()` publishes a query.
- Code inside `Account` can still use `cents`.
- Other classes must use the public surface.
- A member with no access modifier is package-private.
- `protected` and the full package rules are Module 09.
- Returning `false` from `deposit` is this example's rejection signal. Other designs throw.

## 8. Step-by-Step Examples

### 8.1 Visible field versus hidden field (Illustrative)

```java
// Earlier teaching shortcut
ada.cents = ada.cents + 25;

// Encapsulated call
ada.deposit(25);
```

The first line writes the representation. The second line asks the account to deposit, so the account can apply its rule.

### 8.2 Verified program

File: [`examples/05-oop/05-encapsulation-introduction/Encapsulation.java`](../examples/05-oop/05-encapsulation-introduction/Encapsulation.java)

The teaching type and the key lines of `main`, shown here as an Illustrative excerpt:

```java
class Account {
    private String owner;
    private int cents;

    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String owner() {
        return owner;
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
}

Account ada = new Account("Ada", 100);
ada.deposit(25);
ada.deposit(0);
ada.deposit(-10);
System.out.println(ada.balance());
```

`cents` is hidden. `deposit` is the public command. A positive amount changes the balance. Zero and negative amounts are refused. `balance()` is the public query.

```bash
javac Encapsulation.java
java Encapsulation
```

**Verified output:**

```text
owner=Ada
start=100
deposit25=true
after25=125
deposit0=false
depositNeg=false
afterReject=125
lin=40
adaStill=125
```

Reading the important results:

- `owner=Ada` and `start=100` show public queries reading hidden fields.
- `deposit25=true` and `after25=125` show an accepted command.
- `deposit0=false`, `depositNeg=false`, and `afterReject=125` show refused commands that left state unchanged.
- `lin=40` and `adaStill=125` show separate hidden state on two objects.

### 8.3 Compile-fail: naming a private field

File: [`examples/05-oop/05-encapsulation-introduction/BrokenPrivateField.java`](../examples/05-oop/05-encapsulation-introduction/BrokenPrivateField.java)

```bash
javac BrokenPrivateField.java
```

**Verified `javac` result:** `cents has private access in Account` for both the read and the write. Two errors. The program does not run.

### 8.4 A setter that undoes encapsulation (Illustrative)

```java
public void setCents(int cents) {
    this.cents = cents;
}
```

The field is `private`, and any caller can still store `-50`. The public surface no longer protects the balance. Prefer commands such as `deposit` that name the allowed change.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Leaving fields visible "for convenience" | Callers can skip the object's rules | Hide fields; publish methods |
| Adding a setter for every field | The setter can write illegal state | Publish commands that enforce the rules |
| Thinking `private` deletes the field | Methods of the class still use it | Hide from other classes; keep using it inside the class |
| Believing omitted modifiers mean `private` | No modifier means package-private | Write `private` when other classes must not see the member |
| Checking the amount only in `main` | Another caller can forget the check | Put the check in the account method |
| Publishing the representation and the methods | Callers will keep using the fields | Make the methods the supported path |

## 10. Edge Cases and Limitations

- `private` is class access, not object access. One `Account` method can read another `Account` object's private fields, because the code is still inside `Account`. Module 09 can deepen that rule. The local point is that `main` is a different class.
- The teaching constructor stores the starting `cents` without rejecting a negative start. A stricter account would validate construction too. Module 06 constructors and Module 14 exceptions deepen that.
- Returning `false` can be ignored by a careless caller. An exception makes ignoring harder. That trade-off belongs with Module 14.
- Encapsulation does not by itself make an object immutable. A public command can still change hidden state.
- Nested classes have extra access rules. Module 06 teaches nested classes.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| `private` fields and public methods | Rules live in one place | Callers must use the methods |
| `deposit` returning `boolean` | Simple teaching signal | Callers can ignore `false` |
| Query methods for owner and balance | Callers can read without writing | Each published query is part of the surface you must keep |
| Visible teaching fields in earlier chapters | Easy first inspection of state | Illegal writes were possible |

## 12. Real-World Use Cases

A payment service calls `account.deposit(refund)` and never writes a balance field. Auditors can change how the balance is stored without rewriting the service.

A user type hides a password hash. Callers ask `checkPassword(attempt)` rather than reading the stored hash.

A game character hides health. `takeHit(damage)` applies the rule that health does not fall below zero. Direct field writes would skip that rule.

## 13. Revision and Mastery

Track B summary:

- Encapsulation hides representation and publishes a surface.
- `private` hides a member from other classes. `public` publishes it.
- Other classes that name a private field fail to compile.
- Methods can enforce rules that field writes would skip.
- A setter with no check can undo encapsulation.
- Full access modifiers are Module 09.

Ask:

1. Why did earlier chapters leave `cents` visible?
2. Who can use a `private` field?
3. What does `javac` report when `main` writes `ada.cents`?
4. Why can `balance()` still return the hidden value?
5. Why did `afterReject=125` stay true after `deposit(-10)`?
6. Why is `setCents` a weak public surface for this account?
7. What access does a member have when no modifier is written?

## 14. Exercises

1. Define encapsulation in one or two sentences.
2. Mark `cents` so other classes cannot name it.
3. Write a public query that returns the hidden balance.
4. After `new Account("Ada", 100)` and `deposit(25)`, what does `balance()` return?
5. What does `deposit(0)` return in the Verified account, and what happens to the balance?
6. Why does `ada.cents` fail to compile in `BrokenPrivateField`?
7. Why is checking `amount > 0` only in `main` weaker than checking it in `deposit`?
8. A class has `private int cents` and `public void setCents(int cents) { this.cents = cents; }`. Can a caller store `-50`?
9. What is the difference between `private` and package-private for a field?
10. Why can `Account.deposit` write `cents` when `main` cannot?

## 15. Exercise Solutions

1. Encapsulation hides an object's representation and publishes a controlled set of operations.
2. `private int cents;`
3. `public int balance() { return cents; }`
4. `125`
5. It returns `false`. The balance stays unchanged.
6. `cents` has private access in `Account`, and `BrokenPrivateField` is a different class.
7. Another caller can skip the check in `main`. The method check runs for every caller of `deposit`.
8. Yes. The setter writes any `int` into the hidden field.
9. `private` is same class only. Package-private also allows other classes in the same package.
10. `deposit` is code inside `Account`, and `private` allows the same class to use the field.

## 16. Interview Questions

1. What is encapsulation?
2. What is the difference between `private` and `public`?
3. Why are getters not automatically good design?
4. Can one object of a class access another object's private fields from a method of that class?
5. Why is a visible field a problem for a type with rules?

## 17. Interview Question Solutions

1. Hiding representation and controlling access through a published surface so the object can protect its rules.
2. `private` is same class only. `public` is available to other classes.
3. A getter can be a useful query. A setter that writes any value can expose the representation again.
4. Yes. `private` is enforced by class, not by object identity.
5. Callers can write illegal state and skip the methods that would have checked it.

## 18. Chapter Summary

- Encapsulation hides fields and publishes methods.
- `private` and `public` are the local tools for that split.
- Other classes cannot name a private field.
- Public commands can enforce simple rules.
- Visible teaching fields were a shortcut; new types hide state.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Abstraction | Chapter 06 (`06-abstraction-introduction.md`) |
| Full access modifiers and packages | Module 09 |
| Constructor validation | Module 06 |
| Exception design for rejected arguments | Module 14 |
| Immutability | Module 06 |

Next: Chapter 06 (`06-abstraction-introduction.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §6.6 Access Control](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.6)
- [JLS §8.3 Field Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3)
- [Module 05 Chapter 04 — Messages and Method Calls on Objects](04-messages-and-method-calls-on-objects.md)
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

- Performance → access checks are a compile-time concern here; runtime cost is negligible.
- Security → hiding a password hash is mentioned as a use case; broader security design is later.
- Internal behavior → access is a language rule enforced by `javac` and the JVM; bytecode access flags are deferred.
- Language comparisons → other languages' property syntax is outside this Java-first module.
