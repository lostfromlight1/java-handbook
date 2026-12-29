# Polymorphism Introduction

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 08 — Polymorphism Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/08-polymorphism-introduction/Polymorphism.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **polymorphism** as one call site running different method bodies because the receiver's runtime type differs.
- Distinguish a variable's **declared type** from an object's **runtime type**.
- Store a `SavingsAccount` in an `Account` variable and call `label()`.
- Predict that `Account.label()` and `SavingsAccount.label()` can produce different text from the same call form.
- Explain why a method that is not replaced still uses the superclass body.
- Leave dynamic-dispatch mechanics to Module 07 after this observable rule is clear.

## 2. Prerequisites

- [07-inheritance-introduction.md](07-inheritance-introduction.md) — is-a, `extends`, same-signature subclass methods
- [04-messages-and-method-calls-on-objects.md](04-messages-and-method-calls-on-objects.md) — receivers
- [02-objects-state-and-behavior.md](02-objects-state-and-behavior.md) — identity
- [../04-methods-and-functions/02-parameters-and-return-values.md](../04-methods-and-functions/02-parameters-and-return-values.md) — parameters

Refreshers used here:

- A savings account is an account.
- An instance call runs on a receiver.
- A subclass can declare `label()` with the same signature as `Account.label()`.
- A parameter receives a copy of the argument value. For a reference, that copy still names the same object.

This chapter uses those tools. The new question is which `label` body runs when the variable type is `Account`.

## 3. Why This Concept Exists

Chapter 07 stored a savings object in an `Account` variable and called `balance()`. `balance` was not replaced, so the account body was enough.

`label` is different. Checking accounts print `Ada:125`. Savings accounts print a tag and a rate. A statement printer wants one loop, or one helper, that says `account.label()` for every account. The printer should not need a separate branch for every subclass that exists today.

**Polymorphism** is that ability. The call site stays `account.label()`. The runtime type of the receiver chooses the body. A checking object uses `Account.label`. A savings object uses `SavingsAccount.label`.

Without that rule, every helper would inspect types by hand. Adding a new account kind would force edits in every printer.

## 4. Conceptual Explanation

### 4.1 Declared type versus runtime type

The **declared type** is the type of the variable or parameter. The **runtime type** is the class of the object the reference currently names.

```java
Account second = savings;
```

`second` has declared type `Account`. The object has runtime type `SavingsAccount`. Chapter 07 already showed that this assignment is legal because of is-a.

The compiler uses the declared type to decide which calls are legal. `second.label()` is legal because `Account` declares `label`. `second.ratePercent()` is not legal, because `Account` does not declare that method.

The runtime type decides which `label` body runs.

### 4.2 One call, different bodies

The Verified program stored a checking object in `first` and a savings object in `second`. Both variables had declared type `Account`.

The run printed:

- `firstLabel=Ada:125`
- `secondLabel=Lin:275:savings:10`

The source form was the same: `first.label()` and `second.label()`. The bodies differed because the runtime types differed.

That is the observable polymorphism rule for this chapter: when a subclass replaces an instance method, a call through a superclass variable uses the subclass body if the object is an instance of the subclass.

### 4.3 A helper with one call site

```java
static void printLabel(String tag, Account account) {
    System.out.println(tag + "=" + account.label());
}
```

`printLabel("printChecking", checking)` printed `printChecking=Ada:125`.
`printLabel("printSavings", savings)` printed `printSavings=Lin:275:savings:10`.

The helper contains one call: `account.label()`. The argument's runtime type chooses the body. Adding another account subclass later can reuse this helper if that subclass also replaces `label`.

### 4.4 Methods that are not replaced

`SavingsAccount` does not declare `deposit` or `balance`. Those calls use `Account` bodies for both runtime types.

After both objects deposited `25`, the run printed `firstAfter=150` and `secondAfter=300`. Then `firstLabelAfter=Ada:150` and `secondLabelAfter=Lin:300:savings:10`. The balances used the shared deposit rule. The labels still used the runtime-specific `label` bodies.

Polymorphism applies to the replaced instance method. It does not invent a new `deposit` for savings.

### 4.5 The compiler still uses the declared type

Polymorphism does not make every subclass method visible through a superclass variable.

```java
Account second = savings;
second.ratePercent(); // does not compile
```

`ratePercent` exists on the savings object. The declared type `Account` does not publish it. Module 07 teaches casts when a caller truly needs the subclass method. This chapter's printer only needs `label`, which `Account` already declares.

### 4.6 Replacement must keep the account meaning

If `SavingsAccount.label` returned a random string unrelated to the owner and balance, the printer would still call it, and the statement would become untrustworthy. Polymorphism is useful when the subclass body still fulfills the superclass operation's meaning.

Module 07 teaches substitution more formally. The local rule is: replace a method only when the subclass version still does the job callers expect from `Account.label`.

### 4.7 This chapter does not teach dispatch internals

**Dynamic dispatch** is the JVM mechanism that selects the body from the runtime class. Module 07 teaches that mechanism, including lookup and substitution. This chapter records the observable result: the same call can print different labels.

Do not treat a HotSpot implementation detail as required knowledge here. The Verified output is the evidence the reader needs now.

### 4.8 Overloading is a different idea

Module 04 taught **overloading**: several methods with one name and different parameter lists, chosen at compile time. Polymorphism in this chapter is about one instance method signature and different runtime bodies. The words are sometimes mixed in casual speech. Keep them separate.

## 5. Mechanism and Execution Flow

For `second.label()` when `second` refers to a `SavingsAccount`:

1. The compiler checks that `Account` declares `label()`.
2. At run time, the receiver is the savings object.
3. The savings `label` body runs.
4. That body calls `super.label()`, which produces `Lin:275`.
5. The savings body returns `Lin:275:savings:10`.

For `printLabel("printSavings", savings)`:

1. The argument reference is copied into parameter `account`.
2. `account` has declared type `Account` and still names the savings object.
3. `account.label()` follows the same runtime rule as step 3 above.

```mermaid
flowchart TD
  call["account.label()"] --> declared["Declared type Account allows the call"]
  declared --> runtime{"Runtime type of the object?"}
  runtime -->|Account| accountBody["Account.label returns owner:cents"]
  runtime -->|SavingsAccount| savingsBody["SavingsAccount.label adds savings and rate"]
```

Follow the runtime-type branch. The call form stays the same. The body follows the object.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Polymorphism** | One call site; runtime type chooses the instance-method body |
| **Declared type** | Type of the variable or parameter |
| **Runtime type** | Class of the object the reference names |
| **Replace a method** | Subclass declares an instance method with the same signature |
| **Dynamic dispatch** | Mechanism that selects the body; taught in Module 07 |
| **Overloading** | Same name, different parameter lists; Module 04 |

## 7. Syntax and Language Rules

- A subclass object can be stored in a superclass variable.
- The compiler allows calls declared on the variable's type.
- A replaced instance method runs the subclass body when the object is a subclass instance.
- A method the subclass does not replace runs the superclass body.
- Subclass-only methods are not callable through the superclass variable without later tools.
- Module 07 deepens overriding rules and dispatch.

## 8. Step-by-Step Examples

### 8.1 Same call form, two objects (Illustrative)

```java
Account first = new Account("Ada", 125);
Account second = new SavingsAccount("Lin", 275, 10);
System.out.println(first.label());
System.out.println(second.label());
```

Both calls are `label()` on an `Account` variable. The printed text differs because the objects differ.

### 8.2 Verified program

File: [`examples/05-oop/08-polymorphism-introduction/Polymorphism.java`](../examples/05-oop/08-polymorphism-introduction/Polymorphism.java)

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

    public int ratePercent() {
        return ratePercent;
    }

    public String label() {
        return super.label() + ":savings:" + ratePercent;
    }
}

Account first = new Account("Ada", 125);
Account second = new SavingsAccount("Lin", 275, 10);
System.out.println(first.label());
System.out.println(second.label());
printLabel("printSavings", second);
```

Both variables have declared type `Account`. `second` refers to a savings object, so `second.label()` uses the savings body. `printLabel` contains one `account.label()` call and still prints the savings form when it receives that object.

```bash
javac Polymorphism.java
java Polymorphism
```

**Verified output:**

```text
firstLabel=Ada:125
secondLabel=Lin:275:savings:10
printChecking=Ada:125
printSavings=Lin:275:savings:10
firstAfter=150
secondAfter=300
firstLabelAfter=Ada:150
secondLabelAfter=Lin:300:savings:10
```

Reading the important results:

- `firstLabel=Ada:125` shows `Account.label` for a checking object.
- `secondLabel=Lin:275:savings:10` shows `SavingsAccount.label` even though `second` has declared type `Account`.
- `printChecking` and `printSavings` show one helper call site producing both forms.
- `firstAfter=150` and `secondAfter=300` show shared `deposit` behavior.
- `firstLabelAfter` and `secondLabelAfter` show that labels still follow runtime type after the deposits.

### 8.3 A call the declared type rejects (Illustrative)

```java
Account second = new SavingsAccount("Lin", 275, 10);
second.ratePercent();
```

The object has `ratePercent`. The variable type `Account` does not. `javac` rejects the call. Polymorphism chooses among methods the declared type already allows.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Expecting the declared type to choose `label` | The runtime type chooses a replaced instance method | Look at the object, not only the variable type |
| Calling `ratePercent()` on an `Account` variable | The declared type does not declare that method | Use a `SavingsAccount` variable, or wait for Module 07 casts |
| Confusing polymorphism with overloading | Overloading is compile-time parameter lists | Keep the two ideas separate |
| Replacing `label` with a body that ignores the account | Callers of `Account.label` receive untrustworthy text | Keep the superclass meaning |
| Branching on type in every printer | New subclasses force edits everywhere | Call the shared operation and let runtime type choose |
| Thinking unreplaced methods also change | `deposit` was not replaced | Only the replaced instance method uses the subclass body |

## 10. Edge Cases and Limitations

- If the `Account` reference is `null`, `label()` throws `NullPointerException`. There is no runtime object.
- Static methods are not chosen by runtime receiver type. This chapter's calls are instance calls.
- Private methods are not replaced in the same way. Module 07 teaches the overriding rules.
- This chapter uses one subclass. More subclasses can replace `label` too.
- A cast can recover a subclass method. That tool is Module 07.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Helper parameter of type `Account` | One printer for checking and savings | The helper can call only `Account` operations |
| Replacing `label` in `SavingsAccount` | Statements show the savings tag | The subclass must keep the label meaningful |
| Leaving `deposit` unreplaced | Shared money rule stays in one place | Savings-specific deposit rules would need a careful replacement |
| Deferring dispatch internals | The observable rule stays readable | Readers wait until Module 07 for lookup details |

## 12. Real-World Use Cases

A statement job holds a list of accounts and calls `label()` on each. Savings accounts print their tag. Checking accounts print the short form.

A game loop calls `sprite.draw()` on many sprites. Each runtime type draws itself. The loop stays one call.

A payroll helper calls `employee.pay()` . Salaried and hourly employees can compute pay differently if they replace that operation.

## 13. Revision and Mastery

Track B summary:

- Declared type controls which calls compile.
- Runtime type chooses a replaced instance-method body.
- One helper can print every account label.
- Unreplaced methods keep the superclass body.
- Dispatch mechanics wait for Module 07.

Ask:

1. What is the declared type of `second` in the Verified program?
2. What is the runtime type of the object `second` names?
3. Why did `second.label()` print the savings form?
4. Why did `second.deposit(25)` still use `Account.deposit`?
5. Why does `second.ratePercent()` fail to compile?
6. How is this different from overloading?
7. What later module teaches dynamic dispatch?

## 14. Exercises

1. Define polymorphism in terms of a call site and a runtime type.
2. `Account second = new SavingsAccount("Lin", 275, 10);` What are the declared type and the runtime type?
3. What does `second.label()` print for that object?
4. Write a helper that accepts an `Account` and prints `label()`.
5. Why can that helper print both checking and savings labels?
6. Does `SavingsAccount` replace `balance` in the Verified program?
7. Why is `account.ratePercent()` illegal when `account` has type `Account`?
8. After a savings balance of `275` deposits `25`, what does the savings label print?
9. Name one difference between polymorphism and overloading.
10. A printer uses `if (account instanceof SavingsAccount)` and two label formats. What polymorphism call could replace that branch for labeling?

## 15. Exercise Solutions

1. Polymorphism means one call site can run different instance-method bodies because the receiver's runtime type differs.
2. Declared type `Account`. Runtime type `SavingsAccount`.
3. `Lin:275:savings:10`
4. `static void print(Account account) { System.out.println(account.label()); }`
5. The call `account.label()` uses the runtime type of the argument.
6. No. `balance` stays the `Account` method.
7. `Account` does not declare `ratePercent`. The compiler uses the declared type.
8. `Lin:300:savings:10`
9. Overloading chooses among methods with different parameter lists at compile time. This polymorphism chooses a replaced instance body from the runtime type.
10. `account.label()`

## 16. Interview Questions

1. What is polymorphism?
2. What is the difference between declared type and runtime type?
3. Why can a helper take `Account` and still print a savings label?
4. Why can't that helper call a savings-only method?
5. How is overriding-based polymorphism different from overloading?

## 17. Interview Question Solutions

1. The ability of one call to run different bodies depending on the receiver's runtime type.
2. Declared type is the variable or parameter type. Runtime type is the object's class.
3. `label` is declared on `Account`, and the savings object replaces `label`.
4. The compiler allows only methods visible on the declared type.
5. Overloading is compile-time selection by parameter lists. This polymorphism is runtime selection of a replaced instance method.

## 18. Chapter Summary

- Polymorphism lets one call site serve different runtime types.
- Declared type and runtime type have different jobs.
- Replaced instance methods follow the object.
- Unreplaced methods keep the superclass body.
- Dispatch internals wait for Module 07.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Composition | Chapter 09 (`09-composition-and-relationships-introduction.md`) |
| Dynamic dispatch, casts, overriding rules | Module 07 |
| Interfaces as another polymorphism tool | Module 08 |

Next: Chapter 09 (`09-composition-and-relationships-introduction.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §15.12.4.4 Locate Method to Invoke](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.4)
- [Module 05 Chapter 07 — Inheritance Introduction](07-inheritance-introduction.md)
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

- Performance → dispatch cost is not the teaching point.
- Security → untrustworthy subclass bodies are a design risk; security APIs are later.
- Internal behavior → vtables are deferred; this chapter uses the observable JLS rule.
- Language comparisons → duck typing in other languages is outside this Java-first module.
