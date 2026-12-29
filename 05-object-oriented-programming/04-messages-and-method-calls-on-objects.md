# Messages and Method Calls on Objects

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 04 — Messages and Method Calls on Objects  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/04-messages-and-method-calls-on-objects/Messages.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Read an instance call as a **message** sent to a **receiver**.
- Identify the receiver, the method name, and the arguments in `ada.deposit(25)`.
- Predict that the same method name on two receivers uses each receiver's state.
- Use `this` as the current receiver inside an instance method.
- Distinguish a command message from a query message.
- Predict `NullPointerException` when an instance call is made on `null`.

## 2. Prerequisites

- [03-classes-as-blueprints.md](03-classes-as-blueprints.md) — class versus object; creating instances
- [02-objects-state-and-behavior.md](02-objects-state-and-behavior.md) — state, behavior, and separate objects
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — instance methods, `this`, and `null` receivers
- [../04-methods-and-functions/10-method-design.md](../04-methods-and-functions/10-method-design.md) — query versus command
- [../04-methods-and-functions/02-parameters-and-return-values.md](../04-methods-and-functions/02-parameters-and-return-values.md) — arguments and returns

Refreshers used here:

- An instance method runs on one object.
- `this` names the current object inside an instance method or constructor.
- A command changes state. A query returns information and leaves state unchanged.
- A local reference must be assigned before use. A `null` reference names no object.
- `==` on object references tests identity: same object, or both `null`.
- Module 04 already showed that an instance call on `null` throws `NullPointerException`.

This chapter uses those tools. The new question is how a caller asks one object to do work.

## 3. Why This Concept Exists

Chapter 03 created several `Account` objects from one class. The program still needs a way to talk to one of those objects.

`ada.deposit(25)` is that conversation. The caller does not reach into Ada's fields. The caller names the account, names the operation, and sends the amount. The account uses its own state.

Some object-oriented writing calls that a **message**: the caller sends `deposit` with argument `25` to the receiver `ada`. Java's concrete form is an instance method call. The message picture is useful because it keeps the receiver in view. The work happens on the object that received the call.

Without that picture, a beginner often writes a helper that takes the account as an extra argument, or calls the method on the wrong object. The balance then changes in the wrong place, or not at all.

## 4. Conceptual Explanation

### 4.1 A message is an instance call on a receiver

A **receiver** is the object an instance method runs on. In `ada.deposit(25)`:

| Part | Role |
|------|------|
| `ada` | Receiver: the account that should deposit |
| `deposit` | Method name: the operation requested |
| `25` | Argument: the amount sent with the call |

The dot separates the receiver from the method. The parentheses hold the arguments. If the method takes no arguments, the parentheses are still required: `ada.balance()`.

JLS §15.12.4.1 describes the **target reference** of an instance call: the expression to the left of the dot is evaluated, and the method runs on that object. This chapter uses the word receiver for that target.

The call is a request. The method body decides how the receiver's state is read or changed.

### 4.2 The receiver chooses whose state is used

The Verified program sent `deposit(25)` to `ada`, then later sent `deposit(10)` to `lin`.

- After Ada's deposit, the run printed `adaAfterDeposit=125` and `linUntouched=40`.
- After Lin's deposit, the run printed `linAfterDeposit=50` and `adaStill=125`.

The method name was the same. The receiver was different. Each call used the receiver's `cents` field.

That is the practical meaning of behavior on an object. `deposit` is written once on the class. Each call names which account receives it.

```mermaid
flowchart LR
  caller["Caller"] -->|"deposit 25"| ada["ada receiver"]
  caller -->|"deposit 10"| lin["lin receiver"]
  ada --> adaState["Ada cents becomes 125"]
  lin --> linState["Lin cents becomes 50"]
```

The diagram shows two messages with the same method name. Each arrow ends at a different receiver, so each account updates its own cents.

### 4.3 `this` is the receiver inside the method

Inside `deposit`, the method needs the current account. Java provides `this` for that object.

```java
void deposit(int amount) {
    this.cents = this.cents + amount;
}
```

When the caller writes `ada.deposit(25)`, `this` is the object `ada` refers to, and `amount` is `25`. When the caller writes `lin.deposit(10)`, `this` is Lin's object, and `amount` is `10`.

`this.cents` is the receiver's field. `amount` is the argument. The method adds them and stores the result back in the receiver's field.

A method may also write `cents` without `this.` when no local variable hides the field. The Verified program writes `this.cents` so the receiver stays visible while you learn messages. Module 06 deepens field shadowing.

`this` is illegal in a static method, as Module 04 taught. A static method has no receiver.

### 4.4 A method can return the receiver

The Verified `whoAmI` method returns `this`:

```java
Account whoAmI() {
    return this;
}
```

The run printed `adaSelf=true` because `ada.whoAmI() == ada`. That `==` is the identity test from Chapter 02: both sides refer to the same object. It printed `linSelf=true` for the same reason. It printed `crossed=false` because Ada's `whoAmI` did not return Lin's object.

Returning `this` is a preview of fluent calls, where one method returns the receiver so another call can follow. This chapter uses the return only to show that `this` is the receiver.

### 4.5 Command messages and query messages

`ada.deposit(25)` is a **command message**. The useful result is the change to Ada's state. The method returns `void`.

`ada.balance()` is a **query message**. The useful result is the returned balance. The receiver's state stays as it was.

`ada.owner()` is also a query. The run printed `adaOwner=Ada` and `linOwner=Lin`. Each query read the receiver's owner.

The field `owner` and the query `owner()` share a spelling because one is a variable and the other is a method, as Chapter 02 noted for `count` and `count()`. Parentheses mark the call.

A caller that needs the new balance after a deposit sends two messages: first the command, then the query. The Verified program does that with `ada.deposit(25)` and then `ada.balance()`.

### 4.6 Arguments belong to the call; fields belong to the receiver

`deposit(int amount)` has one parameter. The caller supplies the argument. The receiver supplies the fields.

If the caller writes `ada.deposit(25)`, the number `25` does not become a field named `amount` on the account. `amount` is a parameter for this call. After the method returns, that parameter is gone. Ada's `cents` remains.

If the caller writes `ada.deposit(lin.balance())`, the argument is a value read from Lin. The receiver is still Ada. Lin's balance is only the amount sent.

### 4.7 A `null` receiver cannot receive a message

The Verified program assigned `Account missing = null;` and then called `missing.deposit(5)`. The run printed `nullCall=NullPointerException`.

`null` means no object. There is no receiver, so the instance method cannot run. Module 02 and Module 04 already showed this failure. The message picture makes the cause concrete: a message needs a receiver.

The teaching program catches `NullPointerException` so the run can print `nullCall=NullPointerException` instead of aborting with a stack trace. Module 04 used the same demonstration style. Exception handling in full is Module 14. That catch is a demonstration shortcut. Production code usually avoids the `null` receiver, or handles the failure at a boundary that can recover. The catch does not make the call succeed.

### 4.8 The caller names the receiver; later chapters choose among method bodies

This chapter's calls all run on `Account` objects, and `Account` declares the methods being called. The compiler can see that `ada.deposit(25)` matches `Account.deposit`.

Module 07 teaches **dynamic dispatch**: when a subclass overrides a method, the runtime type of the receiver chooses the body. This chapter does not need that rule. The local rule is enough: send the message to the object that should do the work, and that object's method uses that object's state.

### 4.9 Teaching fields stay visible on purpose

The teaching `Account` still leaves fields visible. Chapter 05 hides them. Visible fields make it easy to see that `this.cents` is the receiver's state. The message idea does not depend on public fields. A hidden field is still reached through `this` inside the method.

## 5. Mechanism and Execution Flow

For `ada.deposit(25)` in the Verified program:

1. Evaluate the receiver expression `ada`. It refers to Ada's `Account` object.
2. Evaluate the argument `25`.
3. Run `Account.deposit` with `this` bound to Ada's object and `amount` bound to `25`.
4. The body writes `this.cents`, so Ada's balance becomes `125`.
5. The method returns. Lin's object was not the receiver, so Lin's balance stays `40`.

For `missing.deposit(5)`:

1. Evaluate the receiver expression `missing`. It is `null`.
2. Evaluate the argument `5`. Argument evaluation still happens when the receiver is `null`.
3. When the JVM locates the instance method, a `null` target throws `NullPointerException` (JLS §15.12.4.4). `this` is never bound.
4. The teaching `catch` prints `nullCall=NullPointerException`.

```mermaid
flowchart TD
  call["ada.deposit(25)"] --> recv["Evaluate receiver ada"]
  recv --> args["Evaluate argument 25"]
  args --> bind["Bind this to Ada's object"]
  bind --> body["deposit writes this.cents"]
  body --> done["Ada balance is 125"]
  nullCall["missing.deposit(5)"] --> isNull["Receiver is null"]
  isNull --> npe["NullPointerException"]
```

Follow the left path for a live receiver. Follow the right path when the receiver is `null`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Message** | Informal name for an instance method call sent to a receiver |
| **Receiver** | The object an instance method runs on |
| **Target reference** | JLS name for the receiver expression of an instance call |
| **`this`** | The current receiver inside an instance method or constructor |
| **Command message** | Call whose job is to change the receiver's state |
| **Query message** | Call whose job is to return information from the receiver |
| **`NullPointerException`** | Failure when an instance call is attempted on `null` |

## 7. Syntax and Language Rules

- `receiver.method(arguments)` is an instance call.
- The receiver expression is evaluated first; then the arguments; then the method runs (JLS §15.12.4).
- Inside the instance method, `this` is the receiver.
- A query call can be used as a value: `int current = ada.balance();`.
- A command call that returns `void` is used as a statement: `ada.deposit(25);`.
- An instance call on `null` still evaluates its arguments, then throws `NullPointerException` (JLS §15.12.4.4).
- `this` cannot be used in a static method.

## 8. Step-by-Step Examples

### 8.1 One message, one receiver (Illustrative)

```java
Account ada = new Account("Ada", 100);
ada.deposit(25);
int current = ada.balance();
```

The first call sends a command to Ada's account. The second call asks that same account for its balance. `current` becomes `125` if no other change happened in between.

### 8.2 The same message name, two receivers (Illustrative)

```java
ada.deposit(25);
lin.deposit(10);
```

Each call uses its own receiver. Ada's deposit does not add `10`. Lin's deposit does not add `25`.

### 8.3 Verified program

File: [`examples/05-oop/04-messages-and-method-calls-on-objects/Messages.java`](../examples/05-oop/04-messages-and-method-calls-on-objects/Messages.java)

The teaching type and the key lines of `main`, shown here as an Illustrative excerpt:

```java
class Account {
    String owner;
    int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    void deposit(int amount) {
        this.cents = this.cents + amount;
    }

    int balance() {
        return this.cents;
    }

    String owner() {
        return this.owner;
    }

    Account whoAmI() {
        return this;
    }
}

Account ada = new Account("Ada", 100);
Account lin = new Account("Lin", 40);
ada.deposit(25);
lin.deposit(10);
System.out.println(ada.whoAmI() == ada);
Account missing = null;
try {
    missing.deposit(5);
} catch (NullPointerException ex) {
    System.out.println("nullCall=NullPointerException");
}
```

`ada.deposit(25)` sends `25` to Ada's account. Inside `deposit`, `this` is that account. `whoAmI` returns the receiver. `missing.deposit(5)` has no receiver and fails at run time.

```bash
javac Messages.java
java Messages
```

**Verified output:**

```text
adaAfterDeposit=125
linUntouched=40
linAfterDeposit=50
adaStill=125
adaOwner=Ada
linOwner=Lin
adaSelf=true
linSelf=true
crossed=false
nullCall=NullPointerException
```

Reading the important results:

- `adaAfterDeposit=125` and `linUntouched=40` show that Ada's deposit used Ada as the receiver.
- `linAfterDeposit=50` and `adaStill=125` show that Lin's deposit used Lin as the receiver.
- `adaOwner=Ada` and `linOwner=Lin` show query messages reading each receiver.
- `adaSelf=true` and `linSelf=true` show that `whoAmI` returned the receiver.
- `crossed=false` shows that Ada's `this` was not Lin's object.
- `nullCall=NullPointerException` shows that a `null` receiver cannot receive the message. The teaching `catch` printed that line.

### 8.4 A helper that hides the receiver (Illustrative)

```java
static void deposit(Account account, int amount) {
    account.deposit(amount);
}
```

This helper still needs a receiver. It only moves the name `account` into a parameter. The instance call `ada.deposit(25)` keeps the receiver in the call itself.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Calling `deposit(25)` with no receiver from `main` | `main` is static and has no account `this` | Write `ada.deposit(25)` |
| Sending the message to the wrong account | The named receiver is the object that changes | Choose the receiver that owns the state |
| Treating `amount` as a lasting field | The parameter lasts for the call | Store lasting data in the receiver's fields |
| Using `this` in `main` | `main` is static | Use `this` inside instance methods |
| Calling a method on `null` | There is no receiver | Assign a live object, or check for `null` before the call |
| Expecting `ada.whoAmI()` to return Lin | `this` is the receiver of that call | Send the message to the object you mean |

## 10. Edge Cases and Limitations

- A query can still be written badly and change state. Chapter 02 already warned about a `count()` that increments. The message form does not enforce command-query discipline.
- Arguments are passed by value, as Module 04 taught. If an argument is a reference, the method receives a copy of that reference.
- Overloading can offer several methods with one name. Module 04 taught overload resolution. This chapter uses one `deposit` method.
- When subclasses override methods, the runtime receiver type chooses the body. That is Module 07.
- The teaching `catch` of `NullPointerException` is for demonstration. It is not a general recovery strategy.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Instance call `ada.deposit(25)` | Receiver is visible at the call | The caller must have the account object |
| Static helper with an `Account` parameter | Can sit next to other helpers | The receiver is easier to overlook |
| Writing `this.cents` in teaching code | Receiver stays visible | Production code often writes `cents` when no shadowing exists |
| Returning `this` | Caller can see the receiver; later fluent calls | Easy to overuse before the design needs chaining |

## 12. Real-World Use Cases

A checkout service holds an `Account` and sends `account.deposit(refund)` to that account. The amount is the argument. The account is the receiver.

A game loop sends `enemy.takeHit(damage)` to one enemy. Other enemies keep their own health because they were not the receiver.

A form validator sends `email.isWellFormed()` as a query. The returned boolean is the useful result. The email object is the receiver.

## 13. Revision and Mastery

Track B summary:

- An instance call sends a message to a receiver.
- The receiver is the object to the left of the dot.
- `this` is that receiver inside the method.
- The same method name on two objects uses each object's state.
- A `null` receiver throws `NullPointerException`.
- Override selection is deferred to Module 07.

Ask:

1. In `lin.deposit(10)`, what is the receiver, and what is the argument?
2. After `ada.deposit(25)`, why did Lin's balance stay `40`?
3. What is `this` during `ada.deposit(25)`?
4. Why is `ada.whoAmI() == ada` true?
5. Why does `missing.deposit(5)` throw when `missing` is `null`?
6. Why is `this` illegal in `main`?
7. What later module decides which overridden body runs?

## 14. Exercises

1. Name the receiver, method, and argument in `ada.deposit(25)`.
2. Ada has `100` cents and Lin has `40`. After `lin.deposit(10)`, what are both balances?
3. Inside `deposit`, what does `this.cents` mean?
4. What does `ada.balance()` return after Ada starts at `100` and then deposits `25`?
5. What does `ada.whoAmI() == lin` evaluate to?
6. What happens if `Account missing = null; missing.balance();` runs?
7. Why is the message picture useful even though Java's syntax is a method call?
8. A static helper `deposit(Account account, int amount)` still calls `account.deposit(amount)`. Who is the receiver of that inner call?
9. Why does this chapter write `this.cents` even though `cents` would also compile?
10. Does this chapter need subclass overriding to explain `ada.deposit(25)`?

## 15. Exercise Solutions

1. Receiver `ada`, method `deposit`, argument `25`.
2. Ada still has `100`. Lin has `50`.
3. The `cents` field of the account that received the call.
4. `125`.
5. `false`. Ada's `whoAmI` returns Ada's object.
6. The call throws `NullPointerException` because there is no receiver.
7. It keeps the receiver in view: the work happens on the object that received the call.
8. The object referred to by the parameter `account`.
9. It makes the receiver visible while messages are being learned. `cents` is legal when no local hides the field.
10. No. `Account` declares `deposit`, and the receiver is an `Account`. Overriding is Module 07.

## 16. Interview Questions

1. What is the receiver of an instance method call?
2. What is `this`?
3. Why can two objects respond differently to the same method name?
4. What happens when an instance method is called on `null`?
5. Why is `this` unavailable in a static method?

## 17. Interview Question Solutions

1. The object on which the method runs, named by the expression to the left of the dot.
2. The current receiver inside an instance method or constructor.
3. Each call binds `this` to its own receiver, and each object has its own instance fields.
4. The JVM throws `NullPointerException`.
5. A static method has no current object.

## 18. Chapter Summary

- An instance call is a message to a receiver.
- The receiver supplies `this` and the instance fields.
- Arguments belong to the call.
- Commands change the receiver. Queries read the receiver.
- A `null` receiver cannot receive a message.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Encapsulation | Chapter 05 (`05-encapsulation-introduction.md`) |
| Field shadowing and `this` in depth | Module 06 |
| Overloading | Module 04, already taught |
| Dynamic dispatch and overriding | Module 07 |

Next: Chapter 05 (`05-encapsulation-introduction.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §15.12.4 Run-Time Evaluation of Method Invocation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4)
- [JLS §15.12.4.1 Compute Target Reference](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.1)
- [JLS §15.8.3 `this`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.8.3)
- [Module 04 Chapter 08 — Static and Instance Methods](../04-methods-and-functions/08-static-and-instance-methods.md)
- [Module 05 Chapter 03 — Classes as Blueprints](03-classes-as-blueprints.md)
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

- Performance → call cost is negligible here; dispatch internals belong to Module 07 and later JVM chapters.
- Security → a `null` receiver is a correctness failure; broader API hardening belongs later.
- Internal behavior → invokevirtual and vtables are deferred; this chapter uses the JLS target-reference model.
- Language comparisons → other languages' message-send syntax is outside this Java-first module.
