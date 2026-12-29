# Composition and Relationships Introduction

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 09 — Composition and Relationships Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/09-composition-and-relationships-introduction/Composition.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **composition** as a **has-a** relationship: one object holds another object and uses it.
- Distinguish has-a from the is-a test in Chapter 07.
- Build a `Customer` that holds an `Account` and forwards `deposit` and `balance`.
- Build a `StatementPrinter` that uses an `Account` without extending `Account`.
- Prefer composing objects when the is-a sentence is false.
- Recognize that two holders of one account share that account's state.

## 2. Prerequisites

- [08-polymorphism-introduction.md](08-polymorphism-introduction.md) — same call, different runtime type
- [07-inheritance-introduction.md](07-inheritance-introduction.md) — is-a and inheritance misuse
- [05-encapsulation-introduction.md](05-encapsulation-introduction.md) — private fields and a public surface
- [02-objects-state-and-behavior.md](02-objects-state-and-behavior.md) — aliasing

Refreshers used here:

- A savings account is an account. A customer is not an account.
- `private` fields hide representation.
- Two variables can refer to one object.
- An instance call runs on a receiver.

This chapter uses those tools. The new question is how objects should be related when one is not a kind of the other.

## 3. Why This Concept Exists

Chapter 07 rejected `TransactionLog extends Account` because a log is not an account. The log still needs to work with accounts. Inheritance is the wrong relationship. Holding an account is the right one.

A customer has a name and an account. A statement printer needs an account to print. Neither type should inherit `deposit` merely to reuse it.

**Composition** builds a whole from parts. The customer holds an `Account`. The printer holds an `Account`. Each whole uses the part's public surface.

Without composition, programs either duplicate account code or force unrelated types into an inheritance tree. Both choices make the model harder to trust.

## 4. Conceptual Explanation

### 4.1 Has-a is the test

**Has-a** asks: does this object hold or own another object as a part or collaborator?

- A customer has an account.
- A statement printer has an account.
- A savings account is an account.

The first two sentences support a field of type `Account`. The third sentence supports inheritance, as Chapter 07 taught.

**Uses-a** is a nearby idea: a method receives an account and uses it for one call. Composition usually means the object keeps the collaborator in a field.

### 4.2 A field holds the part

```java
class Customer {
    private final String name;
    private final Account account;
}
```

`account` is a reference field. After construction, it names one `Account` object. `final` means the customer does not later point that field at a different account. The account's balance can still change.

The Verified program created `adaAccount`, then `new Customer("Ada", adaAccount)`. The customer has that account. The run printed `sameAccount=true` because `ada.account() == adaAccount`.

### 4.3 The whole uses the part's surface

`Customer.deposit` does not store a second cents field. It forwards the command:

```java
public boolean deposit(int amount) {
    return account.deposit(amount);
}
```

The run printed `balance=125` after Ada deposited `25`. The money lives in the account. The customer is the holder.

`StatementPrinter.statement()` calls `account.label()` and returns `Statement Ada:125`. The printer is not an account. It uses one.

```mermaid
flowchart TD
  customer["Customer Ada"] --> account["Account Ada:125"]
  printer["StatementPrinter"] --> account
```

The diagram shows two wholes holding one account. A deposit through the customer changes the account the printer reads.

### 4.4 Prefer composing when is-a fails

Chapter 07's misuse was `TransactionLog extends Account`. The composed form is:

```java
class TransactionLog {
    private final Account account;

    public TransactionLog(Account account) {
        this.account = account;
    }

    public void recordDeposit(int amount) {
        account.deposit(amount);
    }
}
```

The log has an account. It does not become an account. Callers cannot treat the log as an `Account` and call account operations that do not belong on a log, unless the log chooses to publish them.

This chapter's local advice: **prefer composing** when you need another object's services and the is-a test fails. Module 09 deepens composition versus inheritance as a design comparison. The local rule is enough to choose a field over a false subclass.

### 4.5 Inheritance remains right for true is-a

Composition does not replace Chapter 07. A savings account is an account. `SavingsAccount extends Account` still records that fact, and Chapter 08 used it for polymorphism.

Use inheritance for a true specialization. Use composition for parts, collaborators, and reuse of services.

### 4.6 Shared parts and aliasing

The Verified customer and printer both received `adaAccount`. After `ada.deposit(5)`, the run printed `sharedStatement=Statement Ada:130`. The printer saw the new balance because both holders referred to one account.

That is Chapter 02 aliasing, now in a has-a design. If the printer needed a frozen snapshot, it would need a copy of the values, not a shared mutable account. Module 06 teaches copying. The local warning is: holding the same account means sharing its state.

### 4.7 Forwarding is not the same as inheriting

`Customer.deposit` looks similar to an inherited `deposit`. The difference is the type relationship.

- An inherited method makes the subclass an `Account`.
- A forwarded method keeps `Customer` a customer that has an account.

Callers of `Customer` use customer operations. Callers of `Account` use account operations. The compiler keeps those types apart.

### 4.8 Returning the part can leak the relationship

The teaching `Customer.account()` returns the held account so the Verified program can print `sameAccount=true`. A production customer type might hide the account and publish only `balance` and `deposit`. Returning the part lets callers depend on the collaborator and bypass the customer.

Chapter 06 called that kind of exposure a leak. Encapsulation still applies to composed parts.

### 4.9 Two customers, two accounts

The Verified program also created Lin with a separate account. After Lin deposited `10`, the run printed `linBalance=50` and `adaStill=125`. Has-a does not merge accounts. Each customer holds its own part unless the program deliberately shares one account.

## 5. Mechanism and Execution Flow

For `new Customer("Ada", adaAccount)`:

1. `adaAccount` already refers to an `Account`.
2. The customer stores the name `Ada` and the account reference.
3. No second account is created.

For `ada.deposit(25)`:

1. The call runs on the customer.
2. The customer calls `account.deposit(25)`.
3. The account balance becomes `125`.

For `printer.statement()`:

1. The call runs on the printer.
2. The printer calls `account.label()` on the held account.
3. The printer returns `Statement Ada:125`.

```mermaid
flowchart TD
  createAccount["Create Account"] --> createCustomer["Customer stores that Account"]
  createCustomer --> deposit["customer.deposit forwards to account.deposit"]
  deposit --> print["printer.statement reads account.label"]
```

Follow the arrows. Creation makes the part. The whole forwards work to the part. Another holder can read the same part.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Composition** | Building a whole that holds and uses other objects |
| **Has-a** | The whole holds a part or collaborator |
| **Uses-a** | A method uses another object, often as a parameter |
| **Part / collaborator** | The held object that provides services |
| **Forwarding** | A method of the whole calls a method of the part |
| **Prefer composing** | Choose has-a when is-a is false and the need is reuse of services |

## 7. Syntax and Language Rules

- A field of class type holds a reference to another object, or `null`.
- The constructor of the whole usually receives the part.
- The whole calls public methods on the part.
- The whole does not need `extends` to use the part.
- `final` on the field keeps the reference from being reassigned.
- Returning the part publishes the collaborator.

## 8. Step-by-Step Examples

### 8.1 Customer has an account (Illustrative)

```java
Account adaAccount = new Account("Ada", 100);
Customer ada = new Customer("Ada", adaAccount);
ada.deposit(25);
```

The customer receives the deposit request and forwards it to the held account.

### 8.2 Verified program

File: [`examples/05-oop/09-composition-and-relationships-introduction/Composition.java`](../examples/05-oop/09-composition-and-relationships-introduction/Composition.java)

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

class Customer {
    private final String name;
    private final Account account;

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public boolean deposit(int amount) {
        return account.deposit(amount);
    }

    public int balance() {
        return account.balance();
    }
}

class StatementPrinter {
    private final Account account;

    public StatementPrinter(Account account) {
        this.account = account;
    }

    public String statement() {
        return "Statement " + account.label();
    }
}

Account adaAccount = new Account("Ada", 100);
Customer ada = new Customer("Ada", adaAccount);
ada.deposit(25);
StatementPrinter printer = new StatementPrinter(adaAccount);
```

`Customer` and `StatementPrinter` each hold an `Account`. Neither class extends `Account`. `ada.deposit(25)` forwards to the account. The printer reads the same account's label.

```bash
javac Composition.java
java Composition
```

**Verified output:**

```text
customer=Ada
balance=125
statement=Statement Ada:125
linBalance=50
adaStill=125
sharedStatement=Statement Ada:130
sameAccount=true
```

Reading the important results:

- `customer=Ada` shows the customer's name. `balance=125` shows the held account after a deposit.
- `statement=Statement Ada:125` shows the printer using the same account without inheriting `Account`.
- `linBalance=50` and `adaStill=125` show two customers with separate accounts.
- `sharedStatement=Statement Ada:130` shows that a later customer deposit is visible to the printer that holds the same account.
- `sameAccount=true` shows that the customer holds the original account object.

### 8.3 False inheritance versus composition (Illustrative)

```java
class StatementPrinter extends Account {
    public StatementPrinter(String owner, int cents) {
        super(owner, cents);
    }

    public String statement() {
        return "Statement " + label();
    }
}
```

This sketch can compile, because the constructor calls `super(owner, cents)`. A printer is still not an account. Callers could deposit into a printer. Hold an `Account` field instead.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Extending a type only to reuse its methods | The is-a sentence is false | Hold the other object and forward |
| Copying cents onto the customer | Two balances can drift apart | Keep money in the account |
| Giving every customer the same account by accident | Shared state changes surprise the other holder | Share only when the model wants one account |
| Returning the held account from every getter | Callers bypass the whole | Publish the operations the whole should offer |
| Thinking composition forbids inheritance | True is-a still uses inheritance | Use each relationship for its own test |
| Constructing the whole without storing a live part | The field stays `null` and later calls fail | Require the collaborator at construction and assign it |

## 10. Edge Cases and Limitations

- If the held account is `null`, forwarding throws `NullPointerException`.
- `final` on the field does not freeze the account's balance.
- A customer can hold a `SavingsAccount`, because a savings account is an account. Chapter 08's polymorphism still applies to `label()` on that account.
- This chapter does not teach ownership lifetime or garbage collection.
- Module 09 compares composition and inheritance in more design depth.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Customer holds Account | Clear has-a model; money stays in one place | Customer methods must forward |
| Printer holds Account | Printing reuses `label` without becoming an account | Printer and customer can share mutable state |
| Returning `account()` | Easy teaching identity check | Leaks the part |
| Inheritance for savings | Records is-a and enables polymorphism | Wrong for printers and customers |

## 12. Real-World Use Cases

A checkout service has a payment account and a receipt printer. Neither service is an account.

A car has an engine. The car is not an engine. Starting the car forwards to the engine.

A report job has a list of accounts. The job uses each account. It does not extend `Account`.

## 13. Revision and Mastery

Track B summary:

- Composition is has-a.
- Inheritance is is-a.
- Prefer composing when is-a fails and the need is reuse.
- The whole forwards to the part's public surface.
- Shared parts share state.

Ask:

1. Why is `Customer extends Account` a poor model?
2. What field makes a customer have an account?
3. What does `Customer.deposit` do in the Verified program?
4. Why did `sharedStatement` change after `ada.deposit(5)`?
5. When is inheritance still the right tool?
6. Why can returning `account()` be a leak?
7. Why did Lin's deposit leave Ada's balance at `125`?

## 14. Exercises

1. Define has-a in one sentence.
2. Write the field that lets `StatementPrinter` hold an `Account`.
3. After Ada's account starts at `100` and the customer deposits `25`, what does `balance()` return?
4. Why does `StatementPrinter` call `account.label()` rather than extending `Account`?
5. Two customers hold two accounts. One deposits. Does the other balance change?
6. A customer and a printer hold the same account. The customer deposits. Can the printer see the new label?
7. Rewrite the idea of `TransactionLog extends Account` as composition.
8. Why is forwarding `deposit` different from inheriting `deposit`?
9. What fails if `Customer` stores a `null` account and then calls `deposit`?
10. Why does this chapter say "prefer composing" rather than "never inherit"?

## 15. Exercise Solutions

1. Has-a means an object holds another object as a part or collaborator.
2. `private final Account account;`
3. `125`
4. A printer is not an account. It uses an account.
5. No. Each customer holds a separate account.
6. Yes. Both holders share one account object.
7. Give `TransactionLog` an `Account` field and forward the operations the log needs.
8. Inheritance makes the subclass an account. Forwarding keeps the whole a different type that uses an account.
9. The forwarded call throws `NullPointerException`.
10. True is-a specializations, such as savings accounts, still use inheritance.

## 16. Interview Questions

1. What is composition?
2. How do has-a and is-a differ?
3. Why prefer composition over inheritance for code reuse?
4. What happens if two objects hold the same mutable part?
5. Why might a whole avoid returning its part?

## 17. Interview Question Solutions

1. Building a type that holds and uses other objects as parts or collaborators.
2. Has-a is holding. Is-a is being a specialized kind of another type.
3. Inheritance couples types and can publish operations that do not belong. Composition reuses services without a false is-a claim.
4. A change through one holder is visible through the other.
5. Returning the part lets callers bypass the whole and depend on the collaborator.

## 18. Chapter Summary

- Composition models has-a.
- The whole holds a part and uses its public surface.
- Prefer composing when is-a fails.
- Inheritance remains right for true specializations.
- Shared parts share state.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Module 05 assessment | After this chapter |
| Composition versus inheritance in design depth | Module 09 |
| Copying and defensive copies | Module 06 |
| Collections of parts | Module 12 |

Next: the [Module 05 assessment](../assessments/module-assessments/05-object-oriented-programming-assessment.md).

## 20. References and Further Reading

- [Module 05 Chapter 07 — Inheritance Introduction](07-inheritance-introduction.md)
- [Module 05 Chapter 02 — Objects, State, and Behavior](02-objects-state-and-behavior.md)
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

- Performance → forwarding cost is negligible here.
- Security → returning the held account is noted as a leak; defensive copies belong to Module 06.
- Internal behavior → no JVM claim is required for this design chapter.
- Language comparisons → other languages' mixin composition is outside this Java-first module.
