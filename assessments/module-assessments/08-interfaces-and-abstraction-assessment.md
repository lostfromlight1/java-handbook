# Assessment: Module 08 — Interfaces and Abstraction

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Prerequisites:** Rewritten Module 08 chapters 01–09  
> **Estimated time:** 100–130 minutes  
> **Solutions:** [08-interfaces-and-abstraction-assessment-solutions.md](08-interfaces-and-abstraction-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers why interfaces exist; declaring and implementing contracts; multiple interfaces; default methods; static and private interface methods; functional interfaces without lambdas; marker interfaces; interfaces versus abstract classes; and API design with testing seams.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Use tools from Modules 01–08. Interfaces are allowed. Named and anonymous classes from Module 06 are allowed. Sealed types from Module 07 are allowed.
- Do not use records, lambdas, collections, `try`/`catch`, JUnit, or Spring.

## Part A — Conceptual Questions

1. Why is an interface useful when two classes share a capability and do not share a useful superclass besides `Object`?
2. Why is `new Payable()` illegal, and what must a concrete class do after it writes `implements Payable`?
3. Why must a method that implements an unfinished interface method be declared `public`?
4. What modifiers does every interface field have, and why can that field not hold per-object state?
5. Where do `extends` and `implements` appear in a class header, and how many class names may `extends` list?
6. Two interfaces both declare `String kind()`. How can one class satisfy both contracts with a single method body?
7. What is a default method, and how does it let a published interface gain an operation without breaking existing implementors?
8. A class inherits a concrete method from a superclass and also inherits a default method with the same signature from an interface. Which body runs?
9. Two unrelated interfaces both declare `default String label()`. What must the implementing class do, and what does `Left.super.label()` do inside that override?
10. How does a caller invoke a public static method declared on an interface, and why do implementors not inherit that method?
11. Who may call a private instance method declared on an interface, and why must that method have a body?
12. What makes an interface functional, and what compile-time check does `@FunctionalInterface` add?
13. What is a marker interface, and how does a caller test that an object carries the marker?
14. When should a design use an abstract class for shared state, and when should it use an interface for a capability?
15. Why does a fat interface force dummy or missing methods onto a type that can honor only part of the published job?
16. What is a testing seam, and how does accepting a collaborator as an interface in a constructor let a check substitute a fake implementor?

## Part B — Coding Challenges

### B1. Beginner

Write `TicketDemo.java`.

- Write interface `Ticket` with `String label()` and `int cents()`.
- Write class `CardTicket` with a `String holder` and an `int cents`. The constructor is `CardTicket(String holder, int cents)`. `label()` returns `card:` followed by the holder. `cents()` returns the stored cents.
- Write class `CashTicket` with a `String holder` and an `int cents`. The constructor is `CashTicket(String holder, int cents)`. `label()` returns `cash:` followed by the holder. `cents()` returns the stored cents.
- In `main`, store `new CardTicket("Ada", 250)` in a `Ticket` variable named `card`, and store `new CashTicket("Lin", 80)` in a `Ticket` variable named `cash`.
- Print:
  - `card=` followed by `card.label()`
  - `cash=` followed by `cash.label()`
  - `cardCents=` followed by `card.cents()`
  - `cashCents=` followed by `cash.cents()`

### B2. Intermediate

Write `HeaderedDemo.java`.

- Write interface `Headered` with `String title()`, a default method `header()` that returns `header:` followed by `title()`, and a static method `prefix()` that returns `header`.
- Write empty marker interface `Audited`.
- Write class `Note` that implements `Headered` and `Audited`. The constructor is `Note(String title)`. `title()` returns the stored title.
- Write class `PlainNote` that implements `Headered`. The constructor is `PlainNote(String title)`. `title()` returns the stored title.
- In `main`, construct `Note("Open")` and `PlainNote("Gate")`.
- Call `header()` on the `Note`. Call `Headered.prefix()`. Do not call `prefix()` through an instance.
- Use `instanceof` to test whether the `Note` is `Audited` and whether the `PlainNote` is `Audited`.
- Print:
  - `header=` followed by the `Note` header
  - `prefix=` followed by the static prefix
  - `audited=` followed by the `Note` marker check
  - `plainAudited=` followed by the `PlainNote` marker check

### B3. Advanced

Write `StoreDemo.java`.

- Write interface `UserStore` with `String find(String id)`.
- Write class `MemoryStore` that implements `UserStore`. `find` returns `user:` followed by the id.
- Write class `RecordingStore` that implements `UserStore`. `find` records the id, then returns `fake:` followed by the id. Add `last()` that returns the last recorded id.
- Write class `Register` that takes a `UserStore` in the constructor and stores it. `welcome(String id)` returns `welcome:` followed by `store.find(id)`.
- Write `sealed interface RegisterResult permits Ok, Missing`.
- Write `final class Ok implements RegisterResult` with a `String token` and accessor `token()`.
- Write `final class Missing implements RegisterResult`.
- Add `static String describe(RegisterResult result)` that maps `Ok` to `ok:` followed by the token, and maps `Missing` to `missing`. An exhaustive `switch` with no `default` is allowed.
- In `main`:
  - Construct `Register` with a `MemoryStore`. Print `live=` followed by `welcome("u1")`.
  - Construct a `RecordingStore` and a `Register` that receives that store. Print `fake=` followed by `welcome("u2")`.
  - Print `last=` followed by `recording.last()`.
  - Print `ok=` followed by `describe(new Ok("tok-9"))`.
  - Print `missing=` followed by `describe(new Missing())`.

## Part C — Debugging Exercises

### C1. Missing public on an implementing method

```java
interface Payable {
    String kind();
}

class CardPayment implements Payable {
    String kind() {
        return "card:Ada";
    }
}
```

What does the compiler reject, and how do you repair the class?

### C2. Unrelated default methods with no class override

```java
interface Left {
    default String label() {
        return "left";
    }
}

interface Right {
    default String label() {
        return "right";
    }
}

class CardPayment implements Left, Right {
}
```

Why does `CardPayment` fail to compile, and what must the class add?

### C3. Calling an interface static method through an instance

```java
interface Payable {
    static String currency() {
        return "USD";
    }
}

class CardPayment implements Payable {
}

Payable card = new CardPayment();
System.out.println(card.currency());
```

What is wrong with this call, and how should a caller invoke `currency()`?

### C4. Fat interface missing a method

```java
interface ShopDesk {
    String name();
    int cents();
    void send(String text);
    String issue();
}

class PriceOnly implements ShopDesk {
    public String name() {
        return "card";
    }

    public int cents() {
        return 250;
    }
}
```

Why is `PriceOnly` incomplete, and what design change keeps naming and pricing without claiming `ShopDesk`?

### C5. Two methods that differ only by return type

```java
interface Desk {
    int count();
    String count();
}
```

Why can this interface not declare both methods?

### C6. Default method attempting to override `Object.equals`

```java
interface Payable {
    String kind();

    default boolean equals(Object other) {
        return other instanceof Payable;
    }
}
```

Why is this default `equals` illegal on the interface?

## Part D — Advanced / Expert Problems

1. Predict the output:

```java
interface Stamp {
    default String stamp() {
        return "iface:" + label();
    }

    String label();
}

class StampBase {
    public String stamp() {
        return "class-stamp";
    }
}

class CardStamp extends StampBase implements Stamp {
    public String label() {
        return "card";
    }
}

class PlainStamp implements Stamp {
    public String label() {
        return "plain";
    }
}

public class PredictDemo {
    public static void main(String[] args) {
        Stamp card = new CardStamp();
        Stamp plain = new PlainStamp();
        System.out.println(card.stamp());
        System.out.println(plain.stamp());
        System.out.println(plain.label());
    }
}
```

2. `PaymentRule` declares only `boolean accept(int cents)`. `DeskRule` declares `boolean accept(int cents)` and `String label()`. Which type is a functional interface, and what happens if both types are annotated with `@FunctionalInterface`?

3. `SavingsAccount` and `CheckingAccount` both need an owner, a balance in cents, a constructor, and a shared `label()` method. `CardSlip` is not an account, but it can still produce a print line. Which form should hold the shared account state, and which form should name the print capability? Why can an interface field not stand in for the balance?

4. `Payable.card("Ada", 250)` constructs a `CardPayment` and returns it as a `Payable`. A `Checkout` constructor takes `Mailer mailer` and later calls `mailer.send(...)`. Why does the factory hide a class name and still fail to be a testing seam, while the `Checkout` constructor can accept a production mailer or a fake?

5. A class implements `LeftReceipt` and `RightReceipt`. Both interfaces declare `default String receipt()`. The class overrides `receipt()` and returns `LeftReceipt.super.receipt()`. Why does that override make the class legal, and why would an ordinary `receipt()` call inside the same override recurse?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 08 index](../../08-interfaces-and-abstraction/README.md)
- [examples/08-interfaces/](../../examples/08-interfaces/)
- [01-why-interfaces.md](../../08-interfaces-and-abstraction/01-why-interfaces.md)
- [09-api-design-with-interfaces.md](../../08-interfaces-and-abstraction/09-api-design-with-interfaces.md)
