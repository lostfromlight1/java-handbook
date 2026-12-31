# Solutions: Module 08 — Interfaces and Abstraction

> **Assessment:** [08-interfaces-and-abstraction-assessment.md](08-interfaces-and-abstraction-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. Compile-fail traps in Part C were compiled on the same JDK.

## Part A — Conceptual Questions

1. An interface names a capability. Two unrelated classes can implement the same contract and be used through that interface type, even when they share no useful superclass besides `Object`.
2. `Payable` has no instantiable implementation of its own. A concrete class that writes `implements Payable` must supply every unfinished method, or be declared `abstract`.
3. An unfinished interface method is implicitly `public`. A weaker implementing access would break the published contract, so the compiler rejects it.
4. Every interface field is implicitly `public static final`. It belongs to the interface, so it cannot store per-object state.
5. `extends` appears before `implements` when both are present. A class header may list at most one class name after `extends`.
6. Both contracts name the same signature and the same return type. One public `kind()` body satisfies both interfaces.
7. A default method is an interface instance method with a body. Existing implementors inherit the body, so a published interface can add that operation without forcing every class to add a method.
8. The class method wins. Runtime lookup prefers the concrete superclass method over the interface default.
9. The class must override `label()`, because the two defaults are unrelated. `Left.super.label()` calls `Left`'s default body from that override.
10. Call `InterfaceName.method(...)`. Static interface methods belong to the type and are not inherited by implementors. An instance call such as `card.currency()` is illegal.
11. Other methods on the same interface may call a private instance method. The method must have a body because private interface methods are not inherited and implementors cannot supply them.
12. A functional interface has exactly one abstract instance method, aside from public `Object` methods. `@FunctionalInterface` asks the compiler to reject a type that is not functional.
13. A marker interface is empty. A caller tests membership with `instanceof`.
14. Use an abstract class when related types share state and a family. Use an interface when unrelated types share a capability. An interface field is a constant, so it cannot stand in for a per-object balance.
15. A fat interface publishes several jobs. A type that can honor only one job must still supply, or stub, every unfinished method.
16. A testing seam is a place where a collaborator can be replaced. A constructor that takes the collaborator as an interface lets production pass a live implementor and a check pass a fake.

## Part B — Coding Challenges

### B1

```java
/**
 * Module 08 assessment B1.
 * Ticket is the contract. CardTicket and CashTicket are unrelated
 * implementors. Callers hold Ticket variables.
 * Target: Java 21.
 */
public class TicketDemo {
    public static void main(String[] args) {
        // Ticket is the compile-time type. Dispatch uses the runtime class.
        Ticket card = new CardTicket("Ada", 250);
        Ticket cash = new CashTicket("Lin", 80);

        System.out.println("card=" + card.label());
        System.out.println("cash=" + cash.label());
        System.out.println("cardCents=" + card.cents());
        System.out.println("cashCents=" + cash.cents());
    }
}

// Unfinished interface methods are public and abstract.
interface Ticket {
    String label();
    int cents();
}

class CardTicket implements Ticket {
    private final String holder;
    private final int cents;

    CardTicket(String holder, int cents) {
        this.holder = holder;
        this.cents = cents;
    }

    // Implementing methods must be public.
    @Override
    public String label() {
        return "card:" + holder;
    }

    @Override
    public int cents() {
        return cents;
    }
}

class CashTicket implements Ticket {
    private final String holder;
    private final int cents;

    CashTicket(String holder, int cents) {
        this.holder = holder;
        this.cents = cents;
    }

    @Override
    public String label() {
        return "cash:" + holder;
    }

    @Override
    public int cents() {
        return cents;
    }
}
```

**Verified output:**

```text
card=card:Ada
cash=cash:Lin
cardCents=250
cashCents=80
```

### B2

```java
/**
 * Module 08 assessment B2.
 * Headered supplies a default header(). prefix() is static and is
 * called on the interface name. Audited is a marker.
 * Target: Java 21.
 */
public class HeaderedDemo {
    public static void main(String[] args) {
        Note note = new Note("Open");
        PlainNote plain = new PlainNote("Gate");

        System.out.println("header=" + note.header());
        // Static interface methods are not called through an instance.
        System.out.println("prefix=" + Headered.prefix());
        System.out.println("audited=" + (note instanceof Audited));
        System.out.println("plainAudited=" + (plain instanceof Audited));
    }
}

interface Headered {
    String title();

    // Implementors inherit this body unless they override it.
    default String header() {
        return "header:" + title();
    }

    // Static helpers belong to the interface type.
    static String prefix() {
        return "header";
    }
}

// A marker interface has no methods. Membership is the whole claim.
interface Audited {
}

class Note implements Headered, Audited {
    private final String title;

    Note(String title) {
        this.title = title;
    }

    @Override
    public String title() {
        return title;
    }
}

class PlainNote implements Headered {
    private final String title;

    PlainNote(String title) {
        this.title = title;
    }

    @Override
    public String title() {
        return title;
    }
}
```

**Verified output:**

```text
header=header:Open
prefix=header
audited=true
plainAudited=false
```

### B3

```java
/**
 * Module 08 assessment B3.
 * Register depends on UserStore. That constructor parameter is the
 * testing seam. RegisterResult is a sealed interface.
 * Target: Java 21.
 */
public class StoreDemo {
    public static void main(String[] args) {
        Register live = new Register(new MemoryStore());
        System.out.println("live=" + live.welcome("u1"));

        RecordingStore recording = new RecordingStore();
        Register checked = new Register(recording);
        System.out.println("fake=" + checked.welcome("u2"));
        System.out.println("last=" + recording.last());

        System.out.println("ok=" + describe(new Ok("tok-9")));
        System.out.println("missing=" + describe(new Missing()));
    }

    // The switch covers the closed RegisterResult set, so default is omitted.
    static String describe(RegisterResult result) {
        return switch (result) {
            case Ok ok -> "ok:" + ok.token();
            case Missing missing -> "missing";
        };
    }
}

interface UserStore {
    String find(String id);
}

class MemoryStore implements UserStore {
    @Override
    public String find(String id) {
        return "user:" + id;
    }
}

// RecordingStore is a fake. last() belongs to the check.
class RecordingStore implements UserStore {
    private String recorded;

    @Override
    public String find(String id) {
        recorded = id;
        return "fake:" + id;
    }

    String last() {
        return recorded;
    }
}

class Register {
    private final UserStore store;

    Register(UserStore store) {
        this.store = store;
    }

    String welcome(String id) {
        return "welcome:" + store.find(id);
    }
}

sealed interface RegisterResult permits Ok, Missing {
}

final class Ok implements RegisterResult {
    private final String token;

    Ok(String token) {
        this.token = token;
    }

    String token() {
        return token;
    }
}

final class Missing implements RegisterResult {
}
```

**Verified output:**

```text
live=welcome:user:u1
fake=welcome:fake:u2
last=u2
ok=ok:tok-9
missing=missing
```

`Register` never names `MemoryStore` or `RecordingStore`. The constructor seam is what lets the check substitute the fake.

## Part C — Debugging Exercises

### C1

`kind()` on `CardPayment` has package access. An implementing method of an unfinished interface method must be `public`. The compiler reports:

```text
kind() in CardPayment cannot implement kind() in Payable
  attempting to assign weaker access privileges; was public
```

Repair: `public String kind()`.

### C2

`Left` and `Right` each supply a default `label()`. The defaults are unrelated, so `CardPayment` inherits two bodies and does not compile:

```text
class CardPayment inherits unrelated defaults for label() from types Left and Right
```

The class must override `label()`. Inside that override it may call `Left.super.label()` or `Right.super.label()`.

### C3

`currency()` is a static interface method. Implementors do not inherit it. The instance call is illegal:

```text
illegal static interface method call
  the receiver expression should be replaced with the type qualifier 'Payable'
```

Call `Payable.currency()`.

### C4

`PriceOnly` claimed `ShopDesk` and omitted `send` and `issue`. A concrete implementor must supply every unfinished method. The compiler reports `PriceOnly is not abstract and does not override abstract method issue() in ShopDesk`. Split the jobs: let `PriceOnly` implement small naming and pricing contracts, and leave mailing and issuing on other interfaces.

### C5

`int count()` and `String count()` have the same signature. The return type is outside the signature, so the interface declares one method twice. The compiler reports `method count() is already defined in interface Desk`.

### C6

An interface cannot default-override a public method of `Object`. The compiler reports `default method equals in interface Payable overrides a member of java.lang.Object`. Equality belongs on a class that implements `Payable`, if the design needs it.

## Part D — Advanced / Expert Problems

1. The verified output is:

```text
class-stamp
iface:plain
plain
```

`CardStamp` inherits the concrete `stamp()` from `StampBase`, so the class method wins. `PlainStamp` has no class `stamp()`, so the inherited default runs and calls `label()` on the same receiver.

2. `PaymentRule` is a functional interface: one abstract method. `DeskRule` has two abstract methods, so it is not functional. `@FunctionalInterface` on `PaymentRule` compiles. The same annotation on `DeskRule` is a compile-time error.

3. Put the shared owner, balance, constructor, and `label()` on an abstract `Account` class. Name the print capability with an interface that `CardSlip` can also implement. An interface field is `public static final`, so it cannot hold each account's balance.

4. The factory returns a `Payable` and still constructs one `CardPayment` inside the method. Callers cannot substitute another implementor through that factory. The `Checkout` constructor accepts any `Mailer`, so production can pass a live mailer and a check can pass a fake.

5. The class override resolves the unrelated defaults. `LeftReceipt.super.receipt()` selects `LeftReceipt`'s default body. An ordinary `receipt()` call inside the same override would dispatch to the class method again and recurse.

This predict program was compiled and run as `PredictDemo` on Oracle JDK 21.0.9.
