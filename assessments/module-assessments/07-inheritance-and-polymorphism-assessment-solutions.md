# Solutions: Module 07 — Inheritance and Polymorphism

> **Assessment:** [07-inheritance-and-polymorphism-assessment.md](07-inheritance-and-polymorphism-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31.

## Part A — Conceptual Questions

1. `extends` makes the new class a subclass of the named superclass. The subclass object contains inherited state, including `private` superclass fields that subclass code cannot name.
2. When the direct superclass has no accessible no-argument constructor, or when the subclass must choose a specific superclass constructor.
3. Overriding replaces an accessible instance method with a matching signature. Overloading adds another method with the same name and a different parameter list.
4. `static` methods belong to the class. Selection uses the compile-time type, so a matching subclass declaration hides the superclass method.
5. A `final` class cannot be subclassed. A `final` instance method cannot be overridden.
6. An abstract class may leave methods unimplemented. Construction is reserved for a concrete subclass that supplies those bodies.
7. A template method is a superclass algorithm that calls steps subclasses supply. Making it `final` keeps subclasses from replacing the algorithm.
8. A class that does not name a superclass extends `Object`. Equality that is true in one direction and false in the other breaks callers that expect `a.equals(b)` to match `b.equals(a)`.
9. The `SavingsAccount` override runs. Dynamic dispatch uses the object's runtime class, not the variable's declared type.
10. A subtype must remain usable wherever the supertype is expected: it may not strengthen preconditions, weaken postconditions, or break invariants that callers rely on.
11. The compiler checks signatures and accessibility. It does not check that the override honors the documented contract.
12. `sealed` closes the set of direct subclasses. `permits` names the classes allowed in that set.
13. `final`, `sealed`, or `non-sealed`.
14. The compiler knows the closed set of direct kinds. Covering each permitted subclass makes the `switch` exhaustive.

## Part B — Coding Challenges

### B1

```java
public class TicketDemo {
    public static void main(String[] args) {
        Ticket ticket = new Ticket("Open");
        Ticket pass = new Pass("Gate");
        System.out.println("ticket=" + ticket.label());
        System.out.println("pass=" + pass.label());
    }
}

class Ticket {
    private final String title;

    Ticket(String title) {
        this.title = title;
    }

    String title() {
        return title;
    }

    String label() {
        return "ticket:" + title;
    }
}

class Pass extends Ticket {
    Pass(String title) {
        super(title);
    }

    @Override
    String label() {
        return "pass:" + title();
    }
}
```

**Verified output:**

```text
ticket=ticket:Open
pass=pass:Gate
```

`pass.label()` uses the `Pass` override because `pass` refers to a `Pass` object.

### B2

```java
public class DocumentDemo {
    public static void main(String[] args) {
        Document memo = new Memo("Notes");
        System.out.println("header=" + memo.header());
        System.out.println("body=" + memo.body());
    }
}

abstract class Document {
    private final String title;

    Document(String title) {
        this.title = title;
    }

    final String header() {
        return "header:" + title + ":" + body();
    }

    abstract String body();
}

final class Memo extends Document {
    Memo(String title) {
        super(title);
    }

    @Override
    String body() {
        return "memo";
    }
}
```

**Verified output:**

```text
header=header:Notes:memo
body=memo
```

`header()` is `final`, so `Memo` cannot replace the algorithm. Dispatch still selects `Memo.body()`.

### B3

```java
public class PaymentDemo {
    public static void main(String[] args) {
        PaymentResult approved = new Approved("pay-17");
        PaymentResult declined = new Declined("limit");
        PaymentResult pending = new Pending();
        System.out.println("approved=" + describe(approved));
        System.out.println("declined=" + describe(declined));
        System.out.println("pending=" + describe(pending));
    }

    static String describe(PaymentResult result) {
        return switch (result) {
            case Approved approved -> "approved:" + approved.token();
            case Declined declined -> "declined:" + declined.reason();
            case Pending pending -> "pending";
        };
    }
}

sealed abstract class PaymentResult permits Approved, Declined, Pending {
}

final class Approved extends PaymentResult {
    private final String token;

    Approved(String token) {
        this.token = token;
    }

    String token() {
        return token;
    }
}

final class Declined extends PaymentResult {
    private final String reason;

    Declined(String reason) {
        this.reason = reason;
    }

    String reason() {
        return reason;
    }
}

final class Pending extends PaymentResult {
}
```

**Verified output:**

```text
approved=approved:pay-17
declined=declined:limit
pending=pending
```

Each permitted subclass is `final`. The `switch` covers the closed direct set, so `default` is unnecessary.

## Part C — Debugging Exercises

### C1

`Account` declares `Account(String)` and therefore has no default constructor. `SavingsAccount` needs `SavingsAccount(String owner) { super(owner); }` or another explicit `super(...)` call.

### C2

`Token` is `final`, so `GiftToken` cannot extend it. Remove `final` only if subclassing is part of the design, or compose a `Token` instead of extending it.

### C3

It prints `account`. `label(String)` overloads the name. It does not override `label()`, so dispatch still selects `Account.label()`.

### C4

`ShapeNote` is abstract and cannot be constructed with `new`. Create a concrete subclass that implements `kind()`, then construct that subclass.

### C5

`BonusAccount` accepts a zero deposit that `Account` rejects. Callers of `Account` can no longer rely on the documented precondition, so the subclass is not a safe substitute.

### C6

A direct subclass of a sealed class must be `final`, `sealed`, or `non-sealed`. Declare `final class Ok extends Result`.

## Part D — Advanced / Expert Problems

1. `B C child` then `stamp:child`. Constructing `Child` prints the superclass constructor first. `value.name()` dispatches to `Child.name()`. `stamp()` is `final`, so `Base.stamp()` runs, and its call to `name()` still dispatches to `Child`. This output was verified.
2. Symmetry fails. Hierarchy `equals` should treat two objects as equal only when both directions agree, typically by requiring the same runtime class or another rule that both classes share.
3. `Base.greeting()` runs. Static hiding uses the compile-time type `Base`. An instance method such as `name()` uses the runtime class of the receiver.
4. The compiler rejects the non-exhaustive `switch`. Cover `Declined` as well, or add `default` if the design allows a fallback.
5. `permits` lists only direct subclasses of `Account`. `ExtraAccount` extends the reopened `OpenAccount` branch. A `switch` on `Account` can still be exhaustive because every `ExtraAccount` is an `OpenAccount` and matches `case OpenAccount`.
