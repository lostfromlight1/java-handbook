# Abstraction Introduction

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 06 — Abstraction Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/06-abstraction-introduction/Abstraction.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **abstraction** as separating **what** an object offers from **how** it stores or computes that offer.
- Read a class's public methods as a **contract**: the operations a caller may use, and the results those operations promise.
- Use `deposit` and `balance` without naming the fields that store the balance.
- Explain how two classes can offer the same operations with different internals.
- Distinguish abstraction from encapsulation, while seeing why they usually appear together.
- Leave Java `interface` types for Module 08, after this chapter has taught the idea.

## 2. Prerequisites

- [05-encapsulation-introduction.md](05-encapsulation-introduction.md) — hidden fields and a public surface
- [04-messages-and-method-calls-on-objects.md](04-messages-and-method-calls-on-objects.md) — commands and queries
- [../04-methods-and-functions/09-method-contracts-and-javadoc.md](../04-methods-and-functions/09-method-contracts-and-javadoc.md) — preconditions and published operations
- [../03-control-flow/07-for-loops.md](../03-control-flow/07-for-loops.md) — `for` loops
- [../02-java-fundamentals/10-final-and-constants.md](../02-java-fundamentals/10-final-and-constants.md) — `final` fields

Refreshers used here:

- Encapsulation hides representation and publishes methods.
- A query returns information. A command changes state.
- A contract says what a method requires and what it promises.
- `final` on a field means the field is assigned once.
- A `for` loop can walk an array.

This chapter uses those tools. The new question is what a caller needs to know.

## 3. Why This Concept Exists

Chapter 05 hid `cents` so callers would use `deposit` and `balance`. Hiding is not the whole story. The caller also needs a clear picture of **what** those methods mean.

A checkout service wants to deposit a refund and read a balance. It does not want to know whether the account stores a running total or a list of deposits. If every caller depends on the storage choice, the account cannot change that choice later.

**Abstraction** is that split. The public operations are the what. The fields, loops, and helper steps are the how. Callers program to the what.

Without abstraction, every user of an account becomes a second implementer of the account. A change from a running total to a deposit list then breaks those users.

## 4. Conceptual Explanation

### 4.1 What versus how

**What** is the offer: create an account, deposit a positive amount, read the balance, read the owner.

**How** is the mechanism: an `int cents` field, or an array of deposits that is summed on each query.

The Verified program printed `accountBalance=125` and `logBalance=125` after the same opening amount and the same deposit. The two objects agreed on the what. They did not share a how.

```mermaid
flowchart TD
  caller["Caller"] --> what["What: deposit and balance"]
  what --> accountHow["Account how: running cents field"]
  what --> logHow["DepositLog how: opening plus stored deposits"]
```

The diagram puts the caller's view on top. Two implementations sit below it. The caller of `Account` uses `Account` methods. The caller of `DepositLog` uses `DepositLog` methods. This chapter does not yet give those two types one shared Java type. That shared type is Module 08.

### 4.2 A contract is the published what

A **contract** is the agreement a caller relies on. Module 04 taught contracts for methods. For the Verified `Account`:

- `deposit(amount)` accepts the amount when `amount > 0`, adds it to the balance, and returns `true`.
- `deposit(amount)` returns `false` and leaves the balance unchanged when `amount <= 0`.
- `balance()` returns the current balance in cents and does not change it.
- `owner()` returns the owner name given at construction.

The caller can use those promises without reading the method bodies. The bodies are the how.

`DepositLog` publishes the same `deposit` and `balance` promises, with one teaching limit: it can store at most eight later deposits. A ninth accepted deposit would fail at run time. Section 4.4 records that limit. `DepositLog` also publishes `depositCount()`, which `Account` does not. That extra query publishes a fact `Account` does not offer. A caller that only needs a balance does not have to use `depositCount()`.

### 4.3 Callers should depend on operations, not storage

The Verified `main` never writes `ada.cents`. It never reads `log.deposits`. Those names are private. Even if they were visible, a caller that used them would be depending on how.

`Math.max(ada.balance(), log.balance())` is a library example of the same idea. The caller asks for the larger `int`. The caller does not need the comparison steps inside `Math`. The run printed `larger=125`.

### 4.4 Two classes, same what, different how

`Account` stores `owner` and a running `cents` total. `deposit` adds to `cents`. `balance` returns `cents`.

`DepositLog` stores an opening amount and up to eight later deposits. `deposit` records the amount. `balance` starts from the opening amount and adds each stored deposit.

Both rejected a bad deposit. The run printed `accountRejected=false`, `logRejected=false`, `accountStill=125`, and `logStill=125`.

The teaching `DepositLog` uses a fixed array of length 8. A ninth accepted deposit would fail at run time. That limit is part of this example's how. A production log would grow its storage. The caller's `deposit` and `balance` contract can stay the same after that change, which is the point of abstraction.

### 4.5 Abstraction and encapsulation work together

| Idea | Question it answers |
|------|---------------------|
| **Encapsulation** | Who may touch the representation? |
| **Abstraction** | What does the caller need to know? |

Encapsulation without a clear contract hides the fields and still leaves callers guessing. Abstraction without hiding is fragile: callers can ignore the contract and read the fields.

Chapter 05 supplied the hiding. This chapter supplies the what-versus-how picture. A well-made `Account` uses both.

### 4.6 This chapter does not define abstraction as `interface`

Java has a type form called `interface`, taught in Module 08. An interface can name a contract that several classes implement. That is one language tool for abstraction.

Abstraction is the design idea. A single class with a clear public surface already abstracts. `Math.max` abstracts. The Verified `Account` abstracts. Do not wait for `interface` to start separating what from how.

This chapter therefore does not introduce `interface` syntax. Using that keyword as the definition would skip the idea and steal a later module's mechanics.

### 4.7 Leaky abstractions

An abstraction **leaks** when the how shows through the what.

Examples:

- `depositCount()` on `DepositLog` publishes a count that `Account` does not offer. The count does not prove array storage, and it does add a detail many balance callers do not need.
- A `balance()` method that returns the internal array lets the caller depend on storage.
- A public field named `cents` makes the running-total how part of the caller's world.

Some leaks are deliberate. A statement printer may need `depositCount()`. The design choice is whether that detail belongs in the contract.

### 4.8 `final` fields in the teaching types

The Verified `Account` stores `owner` in a `final` field. The owner is assigned in the constructor and not reassigned. `cents` is not `final`, because deposits change it.

`final` is a Module 02 tool. Here it supports the contract: the owner query keeps returning the constructed name. `final int[] deposits` still allows writes into the array slots. The reference does not change; the stored deposits can. Module 06 deepens immutability.

## 5. Mechanism and Execution Flow

For `ada.deposit(25)` then `ada.balance()`:

1. The caller uses the `Account` contract: deposit, then balance.
2. `deposit` checks the amount, then adds `25` to the hidden `cents` field.
3. `balance` returns `cents`, which is `125`.
4. The caller never names `cents`.

For `log.deposit(25)` then `log.balance()`:

1. The caller uses the same kind of operations on `DepositLog`.
2. `deposit` stores `25` in the hidden array and increments the hidden count.
3. `balance` sums the opening `100` and the stored deposits, returning `125`.
4. The caller never names the array.

```mermaid
flowchart TD
  ask["Caller asks balance()"] --> which{"Which object?"}
  which -->|Account| running["Return running cents"]
  which -->|DepositLog| sum["Sum opening plus stored deposits"]
  running --> answer["Caller receives 125"]
  sum --> answer
```

Follow either path. The caller's question is the same. The work inside the object differs.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Abstraction** | Separating what is offered from how it is stored or computed |
| **What** | The operations and promises a caller uses |
| **How** | The fields, loops, and steps that fulfill those promises |
| **Contract** | The agreement about required inputs and promised results |
| **Leaky abstraction** | A published detail that exposes the how |
| **`interface`** | A Java type form for contracts, taught in Module 08 |

## 7. Syntax and Language Rules

- Callers use public methods and constructors.
- Private fields and private helpers are part of the how.
- Two classes may offer methods with the same names and similar contracts without sharing a Java type yet.
- This chapter does not declare `interface`.
- A fixed-size array is a how-detail; overflowing it is a limitation of the teaching `DepositLog`.

## 8. Step-by-Step Examples

### 8.1 Caller view of an account (Illustrative)

```java
Account ada = new Account("Ada", 100);
ada.deposit(25);
int current = ada.balance();
```

The caller knows the what. The assignment of `current` uses the promised balance. The caller does not add `25` to a field.

### 8.2 Verified program

File: [`examples/05-oop/06-abstraction-introduction/Abstraction.java`](../examples/05-oop/06-abstraction-introduction/Abstraction.java)

The teaching types and the key lines of `main`, shown here as an Illustrative excerpt:

```java
class Account {
    private final String owner;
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

class DepositLog {
    private final int opening;
    private final int[] deposits = new int[8];
    private int count;

    public DepositLog(int opening) {
        this.opening = opening;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        deposits[count] = amount;
        count = count + 1;
        return true;
    }

    public int balance() {
        int total = opening;
        for (int i = 0; i < count; i++) {
            total = total + deposits[i];
        }
        return total;
    }
}

Account ada = new Account("Ada", 100);
ada.deposit(25);
DepositLog log = new DepositLog(100);
log.deposit(25);
System.out.println(ada.balance());
System.out.println(log.balance());
System.out.println(Math.max(ada.balance(), log.balance()));
```

Both objects answer `balance()` with `125` after the same deposit. `Account` adds to a field. `DepositLog` stores the deposit and sums later. The Verified file also prints `depositCount()`.

```bash
javac Abstraction.java
java Abstraction
```

**Verified output:**

```text
accountOwner=Ada
accountBalance=125
logBalance=125
logDeposits=1
accountRejected=false
logRejected=false
accountStill=125
logStill=125
larger=125
```

Reading the important results:

- `accountBalance=125` and `logBalance=125` show the same what from two hows.
- `logDeposits=1` shows an extra query that reveals a how-detail of `DepositLog`.
- `accountRejected=false` and `logRejected=false` show both contracts refusing a bad deposit. The printed names mean "the deposit was not accepted."
- `accountStill=125` and `logStill=125` show that refused deposits left both balances unchanged.
- `larger=125` shows `Math.max` as a library abstraction over the two balances.

### 8.3 A caller that depends on how (Illustrative)

```java
int current = ada.cents;
```

If `cents` were visible, this caller would break when `Account` switched to a deposit list. `ada.balance()` survives that change.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Defining abstraction as "using `interface`" | The idea exists before that type form | Separate what from how on a class; learn `interface` in Module 08 |
| Treating encapsulation and abstraction as the same word | One hides access; the other hides unnecessary detail | Use both: hide fields, publish a clear contract |
| Returning internal arrays from a query | Callers start depending on storage | Return the promised value, such as the balance |
| Putting storage names in the public surface | The how becomes the caller's problem | Name operations after the domain: `deposit`, `balance` |
| Assuming two classes with `balance()` are interchangeable in Java today | They are still different types | Use each type's methods; Module 08 adds a shared contract type |
| Ignoring a teaching limit such as eight deposits | The how can still fail | Document the limit; grow storage in a later design |

## 10. Edge Cases and Limitations

- `DepositLog` accepts at most eight later deposits. A ninth accepted deposit would throw `ArrayIndexOutOfBoundsException`. The Verified run stores one deposit.
- The teaching contracts return `false` for a bad deposit. Callers can ignore that result.
- `Account` has no `depositCount()`. Abstraction does not require every type to publish every internal fact.
- This chapter does not show one method that accepts either an `Account` or a `DepositLog`. That needs a shared type, deferred to Module 08.
- Abstraction can be too thin. A method named `doStuff()` hides how and also hides what.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Running total in `Account` | `balance()` is a cheap field read | The object does not remember each deposit |
| Deposit list in `DepositLog` | The object can report a count | `balance()` sums; storage can fill |
| Extra `depositCount()` query | Callers can see how many deposits arrived | The list how is partly visible |
| No shared `interface` yet | The idea stays separate from Module 08 syntax | One method cannot yet accept both types |

## 12. Real-World Use Cases

A reporting job calls `account.balance()` for each customer. The job does not know whether balances live in memory or are computed from a ledger.

A maps library offers `distance()`. Callers ask for the what. The how may be a formula or a cached table.

`Math.max` lets callers compare two balances without copying the comparison into every program.

## 13. Revision and Mastery

Track B summary:

- Abstraction separates what from how.
- A contract is the published what.
- Encapsulation hides access; abstraction hides unnecessary detail.
- Two classes can share a what and differ in how.
- `interface` is a later Java tool, not the definition of abstraction.

Ask:

1. What is the what of the Verified `Account`?
2. What is one how-detail of `Account`, and one of `DepositLog`?
3. Why did both balances print `125` after different internals?
4. Why is `depositCount()` a possible leak?
5. Why does this chapter refuse to define abstraction as `interface`?
6. How do encapsulation and abstraction differ?
7. Why would `ada.cents` be a worse caller dependency than `ada.balance()`?

## 14. Exercises

1. Define abstraction in terms of what and how.
2. Name two operations in the Verified `Account` contract.
3. After opening `100` and depositing `25`, what should `balance()` return for both teaching types?
4. Which Verified type can answer `depositCount()`?
5. Why does `main` avoid naming `cents`?
6. Give one example of a leaky abstraction from this chapter.
7. Why is a class with public `deposit` and `balance` already an abstraction, even without `interface`?
8. What happens if a ninth accepted deposit is stored in the teaching `DepositLog`?
9. A query returns the internal `deposits` array. What caller dependency does that create?
10. Does `Math.max` require the caller to know the comparison steps?

## 15. Exercise Solutions

1. Abstraction is separating the operations a caller uses from the storage and steps that fulfill them.
2. For example, `deposit` and `balance`. `owner()` is also part of the surface.
3. `125`
4. `DepositLog`
5. `cents` is how `Account` stores the balance. The contract publishes `balance()`.
6. `depositCount()` reveals that `DepositLog` stores deposits as a list.
7. Callers can use the methods without knowing the fields or the method bodies.
8. The fixed array overflows and the call fails at run time with `ArrayIndexOutOfBoundsException`.
9. Callers can depend on array storage, indexes, and length.
10. No. The caller asks for the larger value.

## 16. Interview Questions

1. What is abstraction in object-oriented design?
2. How is abstraction different from encapsulation?
3. What is a leaky abstraction?
4. Why can a single class already be an abstraction?
5. Why might two classes offer `balance()` and still not be interchangeable in Java?

## 17. Interview Question Solutions

1. Separating what a caller needs from how the implementation fulfills it.
2. Encapsulation controls access to representation. Abstraction controls how much detail the caller must know.
3. A published detail that exposes implementation choices the caller should not need.
4. The public methods can form a contract even when only one class implements them.
5. They are different types until a shared type, such as an interface, is introduced.

## 18. Chapter Summary

- Abstraction is what versus how.
- Contracts publish the what.
- Encapsulation and abstraction support each other.
- Two classes can fulfill similar operations with different internals.
- `interface` comes later; the idea starts now.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Inheritance | Chapter 07 (`07-inheritance-introduction.md`) |
| Interfaces | Module 08 |
| Immutability | Module 06 |
| Growing collections | Module 12 |

Next: Chapter 07 (`07-inheritance-introduction.md`).

## 20. References and Further Reading

- [Module 04 Chapter 09 — Method Contracts and Javadoc](../04-methods-and-functions/09-method-contracts-and-javadoc.md)
- [Module 05 Chapter 05 — Encapsulation Introduction](05-encapsulation-introduction.md)
- [Java SE 21 API, `Math.max`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#max(int,int))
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

- Performance → running total versus summing is noted as a trade-off; measurement belongs later.
- Security → returning internal arrays is mentioned as a leak; defensive copies belong to Module 06.
- Internal behavior → no JVM claim is required for this design chapter.
- Language comparisons → other languages' abstract types are outside this Java-first module.
