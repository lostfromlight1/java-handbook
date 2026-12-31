# API Design with Interfaces

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 09 — API Design with Interfaces  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/09-api-design-with-interfaces/ApiDesign.java` was compiled with `javac -d` to a temporary directory outside the repository and run with `java -cp` that directory on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK, also with `javac -d` to a temporary directory. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain an **API** as the published types and methods other code is allowed to call.
- Design **small interfaces** so each caller depends on one capability.
- Predict why a fat interface forces dummy methods on types that can honor only part of it.
- Choose an **interface return type** so callers use a contract and stay free of one concrete class.
- State that a method **signature** is the name plus the parameter types, and that the return type is outside that signature.
- Create a **testing seam** by accepting a collaborator as an interface.
- Write a **fake implementor** that honors the same contract and records what the caller did.
- Keep every implementor, including a fake, substitutable for the published contract.

## 2. Prerequisites

- [08-interfaces-versus-abstract-classes.md](08-interfaces-versus-abstract-classes.md) — interfaces for capabilities; abstract classes for families
- [05-static-and-private-interface-methods.md](05-static-and-private-interface-methods.md) — a factory can return an interface type
- [01-why-interfaces.md](01-why-interfaces.md) — contracts, interface-typed variables, tiny contracts
- [../07-inheritance-and-polymorphism/08-liskov-substitution.md](../07-inheritance-and-polymorphism/08-liskov-substitution.md) — a subtype must honor the published contract
- [../07-inheritance-and-polymorphism/03-overriding-versus-overloading.md](../07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) — covariant returns
- [../04-methods-and-functions/01-method-declarations.md](../04-methods-and-functions/01-method-declarations.md) — method signatures
- [../06-classes-and-objects/04-constructors.md](../06-classes-and-objects/04-constructors.md) — constructors receive collaborators

Refreshers used here:

- An interface names a contract. A class that implements it must supply every unfinished method.
- An interface-typed variable may call the members the interface declares or inherits, and the public methods of `Object` such as `toString()`. Class-only methods stay hidden. Chapter 01 recorded that same rule.
- Dispatch still runs the runtime class's method body.
- A method signature is the name together with the parameter types (JLS §8.4.2). The return type is outside the signature.
- A subtype object must remain usable wherever the published contract is expected.

## 3. Why This Concept Exists

Chapters 01 through 08 taught how to declare, implement, and choose interfaces. This chapter asks a design question: after those rules, what should a published contract look like?

A shop program has several jobs. A till prints an item name. A price tag prints cents. A receipt desk produces a receipt line. Checkout sends a confirmation. If every caller depends on one large `ShopDesk` type, each caller sees methods it does not need. A type that can price an item must still pretend to send mail. A test that wants to check checkout must still construct a live mailer.

Three habits keep that API usable:

- **Small interfaces** give each caller only the capability it needs.
- **Interface return types** let a method hand back a contract, so the caller never names one concrete class.
- **Testing seams** let a check substitute a fake implementor for a real collaborator.

Chapter 01 previewed tiny contracts and said this chapter would return to size. Chapter 05 showed a factory that returns an interface and noted that the factory still chooses one concrete class. This chapter teaches the design rules those previews left open. Frameworks that supply collaborators automatically belong to Module 36. The language rule is already enough: depend on the contract, and accept the collaborator from outside.

## 4. Conceptual Explanation

### 4.1 An API is the published surface other code may call

An **API**, short for application programming interface, is the set of types and methods a piece of code publishes for other code to use. In this chapter the published surface is ordinary Java: interfaces, method names, parameter types, and return types.

A caller of `TillLabel.describe` should be able to read the parameter type and know what the method needs. A caller of `ReceiptDesk.issue` should be able to read the return type and know what the method hands back. Those types are the API. The bodies behind them can change, as long as the published contract stays true.

The compiler checks the signature layer of that API. Documentation and implementors still have to keep the behavioral layer, as Chapter 01 and the Liskov chapter already said.

### 4.2 A small interface names one capability

A **small interface** is a contract with a focused job. The Verified program uses two of them:

```java
interface Named {
    String name();
}

interface Priced {
    int cents();
}
```

`TillLabel.describe` takes `Named`. It asks for a name and nothing else. `PriceTag.describe` takes `Priced`. It asks for cents and nothing else. `ShopItem` implements both, so one object can be passed to both helpers. The Verified run printed `item:card` and `price:250`.

The size that matters is the size of the published job, measured by what a caller must know and what an implementor must supply. A one-method contract is often the right size. A two-method contract can still be small when both methods belong to one job, such as `kind()` and `amount()` on a payment. A contract becomes large when it gathers unrelated jobs.

Chapter 01's trade-off still applies: too many tiny types can scatter a design. Split when callers and implementors actually differ. Keep one interface when every honest implementor and every caller needs the same small set of operations.

### 4.3 A fat interface forces unrelated work onto one type

A **fat interface** gathers jobs that do not belong together:

```java
interface ShopDesk {
    String name();
    int cents();
    void send(String text);
    String issue();
}
```

`PriceOnly` can name an item and report a price. It cannot send mail or issue a receipt. `BrokenFatInterface.java` still wrote `class PriceOnly implements ShopDesk` and omitted `send` and `issue`. The compile failed with `PriceOnly is not abstract and does not override abstract method issue() in ShopDesk`.

If `PriceOnly` added empty `send` and `issue` bodies just to compile, a `ShopDesk` caller could invoke those methods and receive no useful work. That implementor would fail substitution: a `ShopDesk` caller expects every published method to do its job. The repair is to split the jobs. `Named` and `Priced` stay small. Mailing belongs on `Mailer`. Issuing a receipt belongs on `ReceiptDesk`.

A class may still implement several small interfaces. `ShopItem` does that. The caller then chooses the contract it needs. The class offers the capabilities. The API stays focused.

### 4.4 Callers should depend on the smallest contract that does the job

The parameter type is part of the API. `describe(Named named)` tells every caller: give me anything with a name. `describe(ShopItem item)` would tell every caller: give me this one class. A gift card, a catalog entry, or a later shop type could implement `Named` without becoming a `ShopItem`.

The same rule applies to fields and local variables. Store the contract the code actually uses. A method that only calls `name()` can keep a `Named` variable. Extra members on the concrete class stay hidden, which protects the caller from depending on details that may change. The public methods of `Object` remain callable, as Chapter 01 already taught.

### 4.5 A return type is part of the API and outside the signature

The **return type** is the type of value a method hands back, or `void` when it hands back nothing (JLS §8.4.5). Callers use that type to decide which members they may call on the result.

A method **signature** is the name together with the parameter types (JLS §8.4.2). Two methods have the same signature when they have the same name and the same formal parameter types. The return type is outside that signature.

That rule has two design consequences:

| Change | Effect on the API |
|--------|-------------------|
| Change a parameter type | The signature changes. Callers must pass a different argument type. |
| Change a return type | The signature stays the same. Callers that use the result must still compile against the new type. |
| Declare two methods that differ only in return type | Illegal. Both declarations have one signature. |

`BrokenReturnTypeOverload.java` declared `int count()` and `String count()` on `Desk`. The compile failed with `method count() is already defined in interface Desk`. Java treats those as one method, `count()`. Overloading needs a different name or different parameter types, as Module 04 taught.

When an interface method is implemented, the implementing return type must be substitutable for the contract return type (JLS §8.4.5 and §9.4.1.2). A reference return may be a subtype. That narrower result is a **covariant return**, already taught in Module 07. A primitive return and `void` must stay identical.

### 4.6 Return an interface when callers need the contract

`ReceiptDesk.issue` in the Verified program returns `ReceiptView`:

```java
interface ReceiptView {
    String line();
}

interface ReceiptDesk {
    ReceiptView issue(Named named, Priced priced);
}
```

`main` stored the result in a `ReceiptView` variable and printed `viewLine=receipt:card:250`. The caller used `line()`. It never named `PaperReceipt`.

`PaperReceipt` also has `paperStock()`, which reports the paper color used by that one class. `BrokenCallerConcreteReturn.java` called `view.paperStock()` on a `ReceiptView` variable. The compile failed with `cannot find symbol` and `method paperStock()` for a variable of type `ReceiptView`. The runtime object was a `PaperReceipt`. The compile-time type was the published contract, so the extra class-only method was invisible.

`ReceiptView` can still call `toString()` and the other public `Object` methods. JLS §9.2 says that an interface with no direct superinterface implicitly declares those methods. The hiding rule is about members that belong only to the concrete class. `paperStock()` is that kind of member. `line()` is the published capability.

That invisibility is useful. A later desk can return a different `ReceiptView` implementor. Callers that stayed on `line()` keep compiling. Callers that had reached for `paperStock()` would have been tied to paper receipts.

### 4.7 A factory or desk can hide the concrete class behind the return type

Chapter 05's `Payable.card` returned `Payable` and constructed `CardPayment`. The same idea applies to instance methods. `PaperReceiptDesk.issue` constructs a `PaperReceipt` and returns it as a `ReceiptView`. In the Verified program the implementing method is declared to return `PaperReceipt`, a subtype of `ReceiptView`. Callers of `ReceiptDesk` still see `ReceiptView`. The covariant return is legal. The published API remains the interface.

The desk still chooses one concrete class inside its body. That is ordinary construction. It is the same limit Chapter 05 recorded: returning an interface hides the class name from the caller. It does not by itself let an outside caller choose a different implementor. The testing-seam habit in the next sections is what lets the caller choose.

`BrokenIncompatibleReturn.java` declared `ReceiptView issue()` and then wrote `public String issue()` on `TextDesk`. The compile failed with `issue() in TextDesk cannot implement issue() in ReceiptDesk` and `return type String is not compatible with ReceiptView`. A `String` cannot stand in for `ReceiptView`. The implementing return type must honor the published result.

### 4.8 A testing seam is a place where a collaborator can be replaced

A **collaborator** is another object that a type uses to finish its work. `Checkout` needs a `Mailer` to send `bought:card:250`.

A **testing seam** is a place in the program where that collaborator can be replaced without rewriting the type that uses it. The usual Java form is an interface-typed constructor parameter or method parameter:

```java
class Checkout {
    private final Mailer mailer;

    Checkout(Mailer mailer) {
        this.mailer = mailer;
    }

    String complete(Named named, Priced priced) {
        String text = "bought:" + named.name() + ":" + priced.cents();
        mailer.send(text);
        return "ok:" + text;
    }
}
```

`Checkout` depends on `Mailer`. Production code can pass `new ConsoleMailer()`. A check can pass a different `Mailer`. `complete` calls `mailer.send(text)` and does not construct a mailer of its own.

`TightCheckout` has no seam. It writes `Mailer mailer = new ConsoleMailer()` inside `complete`. The Verified run printed `mailed=bought:card:250` for that path. A check cannot substitute another mailer, because the choice is locked inside the method.

The seam is a language design. Passing a collaborator in from outside is sometimes called injecting a dependency. This chapter stays at that language level. A framework that creates and supplies those collaborators is Module 36.

### 4.9 A fake implementor honors the contract and records what happened

A **fake** is a simple implementor written for a check. It honors the same interface as the production class. It usually records calls or returns a fixed answer so the check can inspect the result.

`RecordingMailer` implements `Mailer`. `send` stores the text and increments a count. `last()` and `count()` are extra methods for the check. `Checkout` never calls them. It only needs `send`.

The Verified check constructed `Checkout` with the fake, called `complete`, and then read the fake:

- `fakeResult=ok:bought:card:250`
- `fakeLast=bought:card:250`
- `fakeCount=1`
- `check=passed`

The `if` in `main` is a teaching check. It compares the recorded message with the expected text. Dedicated test tools come in Module 30. The design idea is already here: because `Checkout` accepted `Mailer`, the fake could stand in, and the check could see what `complete` sent.

The fake must still be a real implementor. `BrokenFakeMissingSend.java` claimed `Mailer` and supplied only `last()`. The compile failed with `RecordingMailer is not abstract and does not override abstract method send(String) in Mailer`. Extra helper methods do not replace the contract method.

The fake must also honor the behavioral contract. If `Mailer.send` promises to accept the text `Checkout` produces, a fake that ignores `send` and leaves `last()` empty would make a correct `Checkout` look broken. Liskov substitution applies to fakes as well as to production classes.

### 4.10 Production implementor and fake share one seam

The Verified program used the same `Checkout` class twice:

| Run | Mailer passed in | What the check or reader sees |
|-----|------------------|-------------------------------|
| Production path | `ConsoleMailer` | `mailed=bought:card:250` then `liveResult=ok:bought:card:250` |
| Check path | `RecordingMailer` | `fakeLast=bought:card:250` and `check=passed` |
| No seam | `TightCheckout` builds `ConsoleMailer` itself | Always prints `mailed=...` |

One class, two implementors, one contract. That is the practical payoff of designing `Checkout` against `Mailer`.

## 5. Mechanism and Execution Flow

For the Verified check path:

1. `main` constructs `ShopItem("card", 250)`. The object implements `Named` and `Priced`.
2. `main` constructs `RecordingMailer`. The fake starts with an empty last message and a count of `0`.
3. `main` constructs `Checkout` and passes the fake as `Mailer`. The constructor stores that reference.
4. `complete(item, item)` builds `bought:card:250` from `name()` and `cents()`.
5. `mailer.send(text)` dispatches to `RecordingMailer.send`. The fake stores the text and sets the count to `1`.
6. `complete` returns `ok:bought:card:250`.
7. `main` reads `fake.last()` and `fake.count()` and prints `check=passed`.

```mermaid
flowchart TD
  mainCheck["main constructs RecordingMailer"] --> checkout["Checkout stores Mailer"]
  checkout --> complete["complete builds bought:card:250"]
  complete --> send["mailer.send dispatches to the fake"]
  send --> store["RecordingMailer stores text and count"]
  store --> inspect["main reads last() and count()"]
  inspect --> passed["check=passed"]
```

The compiler only knows that `mailer` is a `Mailer`. Dispatch chooses `RecordingMailer.send` because that is the runtime class. The same `complete` body ran earlier with `ConsoleMailer` and printed `mailed=bought:card:250`. The seam is the constructor parameter. The two implementors change what `send` does.

For the interface return type:

1. `main` holds a `PaperReceiptDesk` in a `ReceiptDesk` variable.
2. `issue(item, item)` returns a `PaperReceipt` object.
3. The published return type is `ReceiptView`, so `main` may call `line()`.
4. `line()` dispatches to `PaperReceipt.line()` and the run printed `viewLine=receipt:card:250`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **API** | The published types and methods other code may call |
| **Small interface** | A focused contract that names one capability or one job |
| **Fat interface** | A contract that gathers unrelated jobs |
| **Return type** | The type of value a method hands back, or `void` |
| **Signature** | Method name plus parameter types; the return type is outside it |
| **Covariant return** | An implementing method that returns a subtype of the published return type |
| **Collaborator** | Another object a type uses to finish its work |
| **Testing seam** | A place where a collaborator can be replaced without rewriting the user of that collaborator |
| **Fake** | A simple implementor written for a check |

## 7. Syntax and Language Rules

- An interface method has a return type, a name, and a parameter list (JLS §9.4).
- A signature is the name plus the parameter types (JLS §8.4.2). The return type is outside the signature.
- An interface cannot declare two methods with override-equivalent signatures (JLS §9.4).
- An implementing method must be return-type-substitutable for the interface method (JLS §8.4.5, §9.4.1.2).
- A caller that holds an interface return type may call the members that type declares or inherits, plus the public methods of `Object` (JLS §9.2). Class-only methods stay hidden.
- A concrete class that implements an interface must supply every unfinished method, including when the class is a fake.
- A constructor or method may take an interface parameter. Any implementor of that interface may be passed.

## 8. Step-by-Step Examples

### 8.1 Small interfaces (Illustrative)

```java
interface Named {
    String name();
}

class TillLabel {
    static String describe(Named named) {
        return "item:" + named.name();
    }
}
```

`TillLabel` needs a name. `Named` is the whole dependency.

### 8.2 Interface return type (Illustrative)

```java
interface ReceiptView {
    String line();
}

interface ReceiptDesk {
    ReceiptView issue(Named named, Priced priced);
}
```

The caller of `issue` receives a `ReceiptView` and can call `line()`.

### 8.3 Testing seam and fake (Illustrative)

```java
interface Mailer {
    void send(String text);
}

class RecordingMailer implements Mailer {
    private String last = "";

    public void send(String text) {
        last = text;
    }

    String last() {
        return last;
    }
}
```

A check can pass `RecordingMailer` to `Checkout` and then read `last()`.

### 8.4 Verified program

File: [`examples/08-interfaces/09-api-design-with-interfaces/ApiDesign.java`](../examples/08-interfaces/09-api-design-with-interfaces/ApiDesign.java)

The local verification compiled with `javac -d` to a temporary directory outside the repository and ran `java -cp` that directory. From the example folder, the same program also compiles with:

```bash
javac ApiDesign.java
java ApiDesign
```

**Verified output:**

```text
-- small interfaces --
item:card
price:250
-- interface return type --
viewLine=receipt:card:250
-- production mailer --
mailed=bought:card:250
liveResult=ok:bought:card:250
-- testing seam with a fake --
fakeResult=ok:bought:card:250
fakeLast=bought:card:250
fakeCount=1
check=passed
-- no seam --
mailed=bought:card:250
tightResult=ok:bought:card:250
```

- `TillLabel` and `PriceTag` each used one small contract on the same `ShopItem`.
- `ReceiptDesk.issue` returned a `ReceiptView`. The caller printed `line()`.
- `Checkout` sent through `ConsoleMailer`, then through `RecordingMailer`.
- The fake recorded one send of `bought:card:250`, and the teaching check passed.
- `TightCheckout` constructed `ConsoleMailer` itself, so that path always printed a live mail line.

### 8.5 Compile-fail demonstrations

File: [`examples/08-interfaces/09-api-design-with-interfaces/BrokenFatInterface.java`](../examples/08-interfaces/09-api-design-with-interfaces/BrokenFatInterface.java)

**Verified `javac` result:**

```text
BrokenFatInterface.java:28: error: PriceOnly is not abstract and does not override abstract method issue() in ShopDesk
class PriceOnly implements ShopDesk {
^
1 error
```

`send(String)` is also missing. This `javac` run reported `issue()` first.

File: [`examples/08-interfaces/09-api-design-with-interfaces/BrokenReturnTypeOverload.java`](../examples/08-interfaces/09-api-design-with-interfaces/BrokenReturnTypeOverload.java)

**Verified `javac` result:**

```text
BrokenReturnTypeOverload.java:19: error: method count() is already defined in interface Desk
    String count();
           ^
1 error
```

File: [`examples/08-interfaces/09-api-design-with-interfaces/BrokenCallerConcreteReturn.java`](../examples/08-interfaces/09-api-design-with-interfaces/BrokenCallerConcreteReturn.java)

**Verified `javac` result:**

```text
BrokenCallerConcreteReturn.java:14: error: cannot find symbol
        System.out.println(view.paperStock());
                               ^
  symbol:   method paperStock()
  location: variable view of type ReceiptView
1 error
```

File: [`examples/08-interfaces/09-api-design-with-interfaces/BrokenIncompatibleReturn.java`](../examples/08-interfaces/09-api-design-with-interfaces/BrokenIncompatibleReturn.java)

**Verified `javac` result:**

```text
BrokenIncompatibleReturn.java:23: error: TextDesk is not abstract and does not override abstract method issue() in ReceiptDesk
class TextDesk implements ReceiptDesk {
^
BrokenIncompatibleReturn.java:26: error: issue() in TextDesk cannot implement issue() in ReceiptDesk
    public String issue() {
                  ^
  return type String is not compatible with ReceiptView
2 errors
```

File: [`examples/08-interfaces/09-api-design-with-interfaces/BrokenFakeMissingSend.java`](../examples/08-interfaces/09-api-design-with-interfaces/BrokenFakeMissingSend.java)

**Verified `javac` result:**

```text
BrokenFakeMissingSend.java:19: error: RecordingMailer is not abstract and does not override abstract method send(String) in Mailer
class RecordingMailer implements Mailer {
^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Publishing one fat interface for every shop job | Implementors that can do one job must supply every method, or they fail to compile | Split into small interfaces |
| Taking a concrete class when the method only needs a capability | Later types that share the capability cannot be passed | Take the interface |
| Returning a concrete class from a published method | Callers can reach class-only methods and become tied to that class | Return the interface callers need |
| Declaring two methods that differ only by return type | The return type is outside the signature | Change the name or the parameter types |
| Implementing a contract method with an incompatible return type | The result would not be substitutable for the published type | Return the published type or a subtype |
| Constructing the collaborator inside the method | A check cannot substitute a fake | Accept the collaborator as an interface parameter |
| Writing a fake that omits a contract method | A concrete implementor must supply every unfinished method | Implement the full contract |
| Letting a fake break the behavioral promise | Substitution fails even when the class compiles | Honor the same documented meaning as the production implementor |
| Treating a factory that returns an interface as a testing seam | The factory still chooses one class inside its body | Accept the collaborator from the caller when substitution is required |

## 10. Edge Cases and Limitations

- A small interface can still grow. Adding an abstract method to a published interface breaks existing implementors unless the new method is a default method, as Chapter 04 taught. Add a method only when it belongs on that job.
- Returning an interface hides the concrete class name. The caller still receives one object. If the caller needs a second capability, that capability must appear on a contract the object implements.
- A covariant return is visible to callers that know the implementing class. Callers that hold the interface type still see the published return type.
- A fake may add helper methods such as `last()`. Those helpers belong to the check. Production callers that hold `Mailer` cannot see them, which is the same visibility rule as `paperStock()` on `ReceiptView`. They can still call the public methods of `Object`.
- `TightCheckout` is legal Java. The missing seam is a design limit: substitution has nowhere to happen.
- Constructor parameters and method parameters both make seams. A constructor seam fits a collaborator the object needs for its whole life. A method seam fits a collaborator needed for one call.
- This chapter's check lives in `main`. It shows the seam. It is a teaching check for this module.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Small interface | Callers and fakes stay focused; unrelated jobs stay apart | More type names to learn |
| Combined interface | One type for callers that always need the pair | Implementors must honor every combined method |
| Interface return type | Callers stay on the contract; implementors can change | Class-only helpers stay hidden |
| Concrete return type | Callers can use every public method of that class | The API is tied to one class |
| Constructor seam | Production and checks pass different implementors | The caller must supply the collaborator |
| Internal `new` of a concrete collaborator | Short construction for a demo | No substitution |
| Fake implementor | A check can inspect what the caller sent | The fake must still honor the contract |

Prefer a small interface when callers and implementors differ by job. Prefer an interface return type when callers need the result's capability. Prefer a seam when a collaborator may need a second implementor, including a fake.

## 12. Real-World Use Cases

A till helper accepts any `Named` object and prints a shelf label.

A receipt desk returns `ReceiptView`, so a later on-screen receipt can replace paper without changing callers that only print `line()`.

Checkout accepts `Mailer`. Production code passes a mailer that talks to a real channel. A check passes `RecordingMailer` and asserts the confirmation text.

A price board accepts `Priced` and never learns whether the object is a shop item or a later discount type.

## 13. Revision and Mastery

- An API is the published surface. Parameter types and return types are part of that surface.
- Small interfaces keep each caller on one capability.
- A fat interface forces unrelated methods onto every implementor.
- A signature is the name plus the parameter types. The return type is outside the signature.
- Return an interface when callers need the contract. A covariant return may still name a subtype on the implementing method.
- A testing seam accepts a collaborator as an interface.
- A fake is an implementor. It must compile as one and honor the contract.
- A factory that returns an interface hides a class name. A seam lets the caller choose the implementor.

Track B questions:

- Why can `int count()` and `String count()` not both appear on one interface?
- Why does `ReceiptView view = desk.issue(...)` hide `paperStock()` even when the object is a `PaperReceipt`?
- Why is `Payable.card` from Chapter 05 a factory and still not a testing seam?
- What must a fake do besides compiling?

## 14. Exercises

1. Why can `TillLabel.describe` accept `ShopItem`?
2. Why did `BrokenFatInterface` fail to compile?
3. What is the signature of `issue(Named, Priced)`? Does the return type belong to that signature?
4. Why did `BrokenReturnTypeOverload` fail?
5. Why did `BrokenCallerConcreteReturn` fail, even though the object was a `PaperReceipt`?
6. Why is `public PaperReceipt issue(...)` a legal implementation of `ReceiptView issue(...)`?
7. What makes `Checkout`'s constructor a testing seam?
8. Why did `BrokenFakeMissingSend` fail?
9. Why can a check read `RecordingMailer.last()` while `Checkout` cannot?
10. Why is an empty `send` body on a fake a substitution problem?

## 15. Exercise Solutions

1. `ShopItem` implements `Named`, and `describe` takes `Named`. Every `ShopItem` is a `Named`.
2. `PriceOnly` claimed `ShopDesk` and omitted unfinished methods. A concrete class must supply every contract method. The recorded compile named `issue()`.
3. The signature is `issue(Named, Priced)`. The return type is outside the signature.
4. `int count()` and `String count()` have the same signature, `count()`. An interface cannot declare that signature twice.
5. The compile-time type of `view` is `ReceiptView`. That type publishes `line()` and the public `Object` methods. It does not publish `paperStock()`, which belongs only to `PaperReceipt`.
6. `PaperReceipt` is a subtype of `ReceiptView`, so the narrower return is covariant and still substitutable for callers that expect `ReceiptView`.
7. The constructor accepts `Mailer`. Production code can pass `ConsoleMailer`. A check can pass `RecordingMailer`. `Checkout` does not construct the mailer itself.
8. `RecordingMailer` claimed `Mailer` and omitted `send(String)`. A fake is still a concrete implementor.
9. `last()` is a method on `RecordingMailer`. `Checkout` holds a `Mailer`, so it can call `send` and the public methods of `Object`. It cannot call `last()`. The check holds the fake's own type.
10. If `Mailer.send` promises to handle the text, a fake that ignores the text breaks callers and checks that trusted `send`. Compilation is not enough.

## 16. Interview Questions

1. What is an API in this chapter's terms?
2. Why split `Named` and `Priced` instead of publishing one shop interface?
3. Is the return type part of a method signature?
4. Why return an interface from a published method?
5. What is a testing seam?
6. What is a fake implementor?
7. Why must a fake honor Liskov substitution?

## 17. Interview Question Solutions

1. The published types and methods other code may call, including parameter types and return types.
2. Some callers need only a name. Some need only a price. Separate contracts keep those callers and implementors focused.
3. No. The signature is the name plus the parameter types.
4. Callers then depend on the contract. A different implementor can be returned later, and class-only methods stay hidden.
5. A place where a collaborator can be replaced without rewriting the type that uses it, often an interface-typed constructor or method parameter.
6. A simple implementor written for a check. It honors the same contract and usually records calls or returns a fixed answer.
7. Callers and checks written against the interface must still see the published behavior when the fake is substituted.

## 18. Chapter Summary

- Design the published contract, including interface size, parameter types, and return types.
- Small interfaces keep callers and implementors on one job.
- Return an interface when callers need the contract rather than one concrete class.
- The return type is part of the API and outside the signature.
- A testing seam accepts a collaborator as an interface, so a fake implementor can stand in for a check.
- Every implementor, including a fake, must honor the published contract.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Access modifiers and hiding collaborators | Module 09 |
| Collections of results | Module 12 |
| Exceptions as published failure | Module 14 |
| Dedicated test tools | Module 30 |
| Frameworks that supply collaborators | Module 36 |

Next: [Module 09 — Encapsulation and Design](../09-encapsulation-and-design/README.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.2 Method Signature](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.2)
- [JLS §8.4.5 Method Result](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.5)
- [JLS §9.1 Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1)
- [JLS §9.2 Interface Members](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.2)
- [JLS §9.4 Method Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4)
- [JLS §9.4.1.2 Requirements in Overriding](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4.1.2)
- [Module 07 Chapter 08 — Liskov Substitution](../07-inheritance-and-polymorphism/08-liskov-substitution.md)
- [Module 08 Chapter 01 — Why Interfaces](01-why-interfaces.md)
- [Module 08 Chapter 08 — Interfaces versus Abstract Classes](08-interfaces-versus-abstract-classes.md)
- [Module 08 index](README.md)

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

- Performance → API shape is a design topic; call cost is not the teaching goal.
- Security → no new trust boundary is introduced by splitting a contract or accepting a collaborator.
- Internal behavior → interface-call bytecode belongs with later dispatch detail; this chapter stays at the language and design rules.
- Language comparisons → interface API habits in other languages are outside this chapter.
- Spring and automatic collaborator supply → deferred to Module 36 after local teaching of the language seam.
- Dedicated test frameworks → deferred; this chapter uses a teaching check in `main` and a fake implementor.
