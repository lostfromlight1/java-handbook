# Liskov Substitution

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 08 — Liskov Substitution  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/08-liskov-substitution/SubstitutionDemo.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- State the Liskov Substitution Principle for class subtypes.
- Use a subclass object wherever a superclass caller expects the superclass contract.
- Recognize a strengthened precondition and a weakened postcondition in an override.
- Keep invariants that superclass callers rely on.
- Distinguish a legal override that compiles from a substitute that keeps the published promise.
- Decide when inheritance is the wrong tool because substitution would fail.

## 2. Prerequisites

- [07-dynamic-dispatch.md](07-dynamic-dispatch.md) — the subclass body runs for a superclass call
- [03-overriding-versus-overloading.md](03-overriding-versus-overloading.md) — override rules
- [06-the-object-class.md](06-the-object-class.md) — `equals` symmetry on hierarchies
- [../04-methods-and-functions/09-method-contracts-and-javadoc.md](../04-methods-and-functions/09-method-contracts-and-javadoc.md) — preconditions and postconditions
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — replace a method only when it still does the caller's job

Refreshers used here:

- A **precondition** is what the caller must satisfy before a call.
- A **postcondition** is what the method promises after a normal return.
- An **invariant** is a condition that stays true for every valid object of the type.
- Dispatch runs the subclass override when the receiver is a subclass object.
- The compiler checks signatures, access, and `throws`. It does not check behavioral contracts.

## 3. Why This Concept Exists

Chapter 07 showed that `account.deposit(50)` runs the subclass `deposit` when the object is a subclass. That is useful only when the subclass still does what `Account.deposit` promised.

A statement helper can be written entirely against `Account`. It deposits a positive amount and then reads the balance. If a savings subclass rejects `50`, or accepts `50` and leaves the balance unchanged, the helper is still type-correct and still wrong at run time.

The **Liskov Substitution Principle** is the design rule for that situation: a subtype object must be usable wherever the supertype is expected, without breaking the supertype's published contract. Java will substitute the object. The subclass author must keep the promise.

Module 42 places this principle among broader design principles. This chapter teaches the inheritance form: subtypes must honor contracts.

## 4. Conceptual Explanation

### 4.1 Substitution is about callers, not only about compiles

A `SavingsAccount` can be stored in an `Account` variable. That assignment is legal because of is-a. Substitution asks a further question: can every caller that was written for `Account` use this object and still get `Account` behavior?

The compiler answers the type question. It does not answer the contract question. `StrictSavingsAccount.deposit` and `BrokenSavingsAccount.deposit` both compile. Both can be called through an `Account` variable. Both break a caller that trusted `Account.deposit`.

### 4.2 The principle in this module's terms

If `S` is a subtype of `T`, then objects of type `S` may replace objects of type `T` in callers that use the `T` contract, and those callers must still see correct `T` behavior.

For this handbook's accounts:

- Any legal `Account` call must remain legal on the subclass object.
- After a successful `deposit`, the balance must still have increased by the deposited amount.
- `label()` may add savings text. It must still identify the owner and balance that `Account.label` promised to show.

The subclass may add behavior. It may specialize a label. It may not take away a promise the superclass already published.

### 4.3 A good substitute keeps the contract

`SavingsAccount` in the Verified program inherits `deposit` and overrides `label()`. The helper `depositAndPrint` accepts an `Account`. The run printed `afterDeposit=250` and `savingsLabel=Lin:250:savings:10`.

The helper never named `SavingsAccount`. It still received a correct deposit and a label that includes the owner and the new balance. That is substitution working.

### 4.4 A subclass must not strengthen a precondition

`Account.deposit` requires a positive amount. `StrictSavingsAccount.deposit` also rejects amounts below `100`. The amount `50` is legal for `Account` and illegal for that subclass.

The Verified helper called `depositAndPrint(strict, 50)`. The run printed `strictDeposit=rejected`. The helper was a normal `Account` caller. The subclass demanded more than the superclass contract.

A subclass may weaken a precondition: it may accept inputs the superclass rejected, if the published superclass callers are unaffected. It must not reject an input the superclass promised to accept.

### 4.5 A subclass must not weaken a postcondition

`BrokenSavingsAccount.deposit` accepts a positive amount and then does nothing. The Verified run printed `brokenBefore=200` and `brokenAfter=200`. An `Account` caller that deposited `50` expected `250`.

The override kept the precondition and dropped the postcondition. Dispatch still ran the subclass body. The contract failed.

A subclass may strengthen a postcondition: it may promise more than the superclass. It must still deliver at least the superclass promise.

### 4.6 Invariants and history

An **invariant** of `Account` is that the balance is the result of the deposits and other published operations. A subclass that lets unrelated code set the balance to a negative value can break callers that assume a non-negative published balance, if that invariant is part of the account contract.

A subclass also must not add surprising state changes that the superclass operations forbid. If `Account.label()` is a query that leaves the balance unchanged, a subclass `label()` that silently deposits money breaks callers who print a label twice and expect the same balance.

Chapter 06's broken `equals` is the same idea applied to `Object.equals`: a caller that uses symmetry must still see symmetry after substitution.

### 4.7 Override rules are necessary and not sufficient

Chapter 03's rules make an override legal to the compiler:

- same signature
- substitutable return type
- no narrower access
- no new checked exceptions

Those rules support substitution. A covariant return still gives the caller a usable result. Wider access still lets superclass callers call the method. No new checked exception keeps the caller's declared failure set.

A method can pass every compiler rule and still violate substitution, as the two broken savings classes show. Review the contract, not only the signature.

### 4.8 When inheritance is the wrong tool

If a type cannot honor the superclass contract, it should not be a subclass.

A `FixedDepositAccount` that must reject every ordinary `deposit` is not a substitute for `Account` if `Account` publishes `deposit` as a normal operation. Composition, taught in Module 09, can reuse account data without claiming that every fixed deposit is a substitutable account.

Square-and-rectangle is the classic geometry example: if a rectangle promises independent width and height updates, a square that forces both sides equal cannot honor that promise. The local lesson is the same as the account examples: do not extend a type whose published operations the new type cannot keep.

### 4.9 Document the contract subclasses must keep

Callers cannot honor a contract that was never stated. `Account.deposit` should say that the amount must be positive and that the balance increases by that amount. Subclass authors then know what they may specialize and what they must preserve.

Javadoc, from Module 04, is one place to write that promise. Tests that call through the superclass type are another. A subclass test that only calls subclass methods can miss a broken `Account` caller.

## 5. Mechanism and Execution Flow

For `depositAndPrint(savings, 50)`:

1. The helper receives an `Account` reference to a `SavingsAccount`.
2. `account.deposit(50)` dispatches to the inherited or overridden `deposit`.
3. `SavingsAccount` inherits `Account.deposit`, which accepts `50` and adds it to the balance.
4. `account.balance()` returns `250`.
5. The helper's `Account` expectations hold.

For `depositAndPrint(strict, 50)`:

1. Dispatch selects `StrictSavingsAccount.deposit`.
2. The override rejects `50`.
3. The helper, written for `Account`, sees a failure that `Account.deposit` would not have produced for that input.

For `broken.deposit(50)`:

1. Dispatch selects `BrokenSavingsAccount.deposit`.
2. The override returns normally.
3. The balance stays `200`, so the `Account` postcondition fails.

```mermaid
flowchart TD
  caller["Caller uses Account contract"] --> sub["Receiver is a subclass object"]
  sub --> dispatch["Dispatch runs the subclass method"]
  dispatch --> pre{"Does the override accept every Account-legal input?"}
  pre -->|no| failPre["Substitution fails: stronger precondition"]
  pre -->|yes| post{"Does a normal return keep the Account promise?"}
  post -->|no| failPost["Substitution fails: weaker postcondition"]
  post -->|yes| ok["Caller can use the subclass as an Account"]
```

Dispatch always happens for an override. Substitution asks whether the caller can still trust the superclass contract after that dispatch.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Liskov Substitution Principle** | Subtype objects must be usable wherever the supertype contract is expected |
| **Substitute** | Use a subclass object in a caller written for the superclass |
| **Precondition** | Condition the caller must satisfy before a call |
| **Postcondition** | Promise that holds after a normal return |
| **Invariant** | Condition that remains true for a valid object |
| **Strengthened precondition** | Override that rejects an input the superclass accepted |
| **Weakened postcondition** | Override that delivers less than the superclass promised |

## 7. Syntax and Language Rules

- Java allows a subclass object to be used as a superclass object.
- Dispatch selects the override. The compiler does not check behavioral contracts.
- Override signature rules support substitution and do not guarantee it.
- A subclass method should accept every input the superclass method accepts.
- A subclass method should keep every promise the superclass method published.
- `equals` overrides must keep the `Object.equals` contract, including symmetry.
- SOLID as a named set of principles is Module 42. This chapter teaches substitution for inheritance.

## 8. Step-by-Step Examples

### 8.1 A helper written for the superclass (Illustrative)

```java
static void depositAndPrint(Account account, int amount) {
    account.deposit(amount);
    System.out.println(account.balance());
}
```

The helper is a substitution test. Any object passed as `account` must keep `Account.deposit` and `Account.balance`.

### 8.2 An override that compiles and still fails (Illustrative)

```java
@Override
void deposit(int amount) {
    if (amount < 100) {
        throw new IllegalArgumentException("minimum deposit is 100");
    }
    super.deposit(amount);
}
```

The signature matches. The `Account` caller that deposits `50` no longer succeeds.

### 8.3 Verified program

File: [`examples/07-inheritance/08-liskov-substitution/SubstitutionDemo.java`](../examples/07-inheritance/08-liskov-substitution/SubstitutionDemo.java)

```bash
javac SubstitutionDemo.java
java SubstitutionDemo
```

**Verified output:**

```text
-- good substitution --
afterDeposit=250
savingsLabel=Lin:250:savings:10
-- strengthened precondition --
strictDeposit=rejected
-- weakened postcondition --
brokenBefore=200
brokenAfter=200
brokenLabel=Sam:200:savings:10
```

- The ordinary savings object works in the `Account` helper.
- The strict subclass rejects a deposit that `Account` accepts.
- The broken subclass returns from `deposit` and leaves the balance unchanged.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Treating a compiling override as a correct substitute | The compiler checks signatures, not promises | Check preconditions, postconditions, and invariants |
| Rejecting inputs the superclass accepts | Superclass callers can pass those inputs | Keep the published precondition, or do not subclass |
| Returning normally without keeping the promised result | Callers trust the postcondition | Perform the promised state change or result |
| Changing a query so it mutates state | Callers expect the query to leave the object as it was | Keep queries observationally stable |
| Using inheritance only to reuse fields | The is-a claim may be false | Use composition when substitution would fail |
| Testing only subclass methods | A broken superclass caller can still exist | Call the object through the superclass type |

## 10. Edge Cases and Limitations

- A subclass may add new methods. New methods do not by themselves break substitution. Broken overrides do.
- A subclass may accept more inputs than the superclass. Callers written for the superclass do not pass those extra inputs.
- Checked-exception rules already stop an override from adding a new checked failure. Unchecked failures can still strengthen a precondition if the superclass accepted the input.
- Immutable value types still have contracts: `equals`, `hashCode`, and accessors must remain trustworthy after substitution.
- Interface subtypes have the same duty. Module 08 teaches interfaces.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Subclass that keeps the contract | Callers can use one superclass type | Every override must be reviewed against that contract |
| Subclass that changes the contract | The subclass can enforce a stricter local rule | Superclass callers break |
| Composition instead of inheritance | Reuse without an is-a claim | The new type is not a drop-in substitute |
| Documented superclass contract | Subclass authors know the promise | The documentation must stay accurate |

Prefer inheritance when the new type is a true substitute. Prefer composition when the new type needs some of the old behavior and cannot keep all of the old promises.

## 12. Real-World Use Cases

A payment processor accepts any `Account` and deposits a refund. Every account subclass must accept a positive refund deposit and increase the balance.

A collection client calls `equals` on keys. A subclass key that breaks symmetry makes lookups fail after substitution.

A report printer calls `label()` twice and expects the balance to stay the same. A subclass label that mutates the account breaks that printer.

A read-only account view should not extend a mutable `Account` if callers of `Account` are allowed to deposit.

## 13. Revision and Mastery

- Substitution means a subclass object remains usable under the superclass contract.
- The compiler does not check that contract.
- Do not strengthen a precondition.
- Do not weaken a postcondition.
- Keep invariants that superclass callers rely on.
- Override rules are necessary and not sufficient.
- If the new type cannot keep the contract, do not subclass.

## 14. Exercises

1. What does the Liskov Substitution Principle require of `SavingsAccount`?
2. Why did `depositAndPrint(savings, 50)` succeed?
3. Why did `depositAndPrint(strict, 50)` fail even though `50` is a legal `Account` deposit?
4. What postcondition did `BrokenSavingsAccount.deposit` break?
5. Why is a compiling override not enough?
6. May a subclass accept a deposit of `0` if `Account` rejects `0`? What must callers of `Account` still see?
7. Why is a `label()` override that deposits money a substitution problem?
8. When should a type refuse to extend `Account`?

## 15. Exercise Solutions

1. A `SavingsAccount` object must remain usable wherever an `Account` caller uses the `Account` contract.
2. `SavingsAccount` inherits `Account.deposit`, so a positive deposit still increases the balance. The helper's expectations hold.
3. `Account.deposit` accepts `50`. The subclass requires at least `100`. That is a stronger precondition, so an `Account` caller can fail.
4. After a normal return, `Account.deposit` promises that the balance has increased by the amount. The balance stayed `200`.
5. The compiler checks the signature and related override rules. It does not check behavioral promises.
6. A subclass may accept more inputs. Callers written for `Account` still pass only positive amounts, and those calls must still succeed and keep the postcondition.
7. If `Account.label()` is a query, callers expect the balance to stay unchanged. A mutating label breaks that expectation.
8. When the type cannot honor `Account`'s published operations, such as a product that must reject ordinary deposits.

## 16. Interview Questions

1. What is the Liskov Substitution Principle?
2. What is a strengthened precondition?
3. What is a weakened postcondition?
4. Why can an override compile and still be wrong?
5. How does substitution affect the choice between inheritance and composition?

## 17. Interview Question Solutions

1. A subtype object must be usable wherever the supertype is expected, without breaking the supertype contract.
2. An override that rejects an input or situation the supertype accepted.
3. An override that delivers less than the supertype promised after a normal return.
4. Java checks types and override signatures. It does not check behavioral contracts.
5. Use inheritance when the new type is a true substitute. Use composition when reuse is useful and the subtype contract would fail.

## 18. Chapter Summary

- Dispatch makes substitution possible. Contracts make it safe.
- Subtypes must honor superclass preconditions, postconditions, and invariants.
- A compiling override can still break callers.
- Inheritance is appropriate when the new type is a true substitute.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Sealed classes | [Chapter 09 — Sealed Classes Introduction](09-sealed-classes-introduction.md) |
| Composition versus inheritance | Module 09 |
| Interface subtypes | Module 08 |
| SOLID as a design set | Module 42 |

Next: [Chapter 09 — Sealed Classes Introduction](09-sealed-classes-introduction.md).

## 20. References and Further Reading

- [Module 04 Chapter 09 — Method Contracts and Javadoc](../04-methods-and-functions/09-method-contracts-and-javadoc.md)
- [Module 07 Chapter 07 — Dynamic Dispatch](07-dynamic-dispatch.md)
- [Module 07 Chapter 06 — The Object Class](06-the-object-class.md)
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

- Performance → substitution is a correctness rule, not a performance topic.
- Security → a broken override can be a reliability problem; a full security model is outside this chapter.
- Internal behavior → dispatch was taught in Chapter 07.
- Language comparisons → substitution in other languages is outside this chapter.
- Formal LSP history and proof style → the chapter teaches the programming rule; Module 42 revisits design principles.
