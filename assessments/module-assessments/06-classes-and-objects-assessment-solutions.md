# Solutions: Module 06 — Classes and Objects

> **Assessment:** [06-classes-and-objects-assessment.md](06-classes-and-objects-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29.

## Part A — Conceptual Questions

1. Fields, methods, member classes, and member interfaces are members. Constructors, instance initializers, and static initializers are not.
2. `0`, `false`, and `null`.
3. `size` is the parameter. `this.size` is the receiver's field.
4. When a class declares no constructors of its own.
5. It must be the first statement, there is at most one explicit constructor call, its arguments cannot use instance state of the new object, and the chain cannot recurse.
6. Static initialization, evaluation of constructor arguments, instance field initialization, then the constructor body.
7. It is a constant variable. The value is substituted at compile time, so the read is not an active use of `Server`.
8. Constants, utility methods, and static factories are good uses. A mutable static field is global state that unrelated callers can change.
9. Each inner member instance has an enclosing outer instance. A static nested instance does not.
10. The enclosing instance of the `Outer` class.
11. The nested object can outlive the block and keeps a copy of the value. Keeping the variable unchanged means both stay consistent.
12. A `final` reference field can still refer to a mutable object whose contents change.
13. It makes construction of objects with several optional settings readable and lets each setting have a default.
14. `equals` is reflexive, symmetric, transitive, consistent, and returns `false` for `null`. Equal objects must have equal hash codes.
15. The class name, `@`, and the hexadecimal hash code. Overriding gives a readable view of the object's state.
16. A shallow copy duplicates one object and shares its components. A deep copy also duplicates owned mutable components. A defensive copy protects internal state from outside references on input or output.

## Part B — Coding Challenges

### B1

```java
public class SessionDemo {
    public static void main(String[] args) {
        Session ada = new Session("Ada");
        ada.extend(10).extend(5);
        System.out.println("ada=" + ada.describe());
        Session lin = new Session("Lin", 60);
        System.out.println("lin=" + lin.describe());
    }
}

class Session {
    private final String user;
    private int minutes;

    Session(String user) {
        this(user, 30);
    }

    Session(String user, int minutes) {
        this.user = user;
        this.minutes = minutes;
    }

    Session extend(int extra) {
        minutes = minutes + extra;
        return this;
    }

    String describe() {
        return user + ":" + minutes;
    }
}
```

**Verified output:**

```text
ada=Ada:45
lin=Lin:60
```

### B2

```java
import java.util.Objects;

public class MoneyDemo {
    public static void main(String[] args) {
        Money a = new Money(500, "USD");
        Money b = new Money(500, "USD");
        Money c = a.plus(250);
        System.out.println("identity=" + (a == b));
        System.out.println("equal=" + a.equals(b));
        System.out.println("sameHash=" + (a.hashCode() == b.hashCode()));
        System.out.println("a=" + a);
        System.out.println("c=" + c);
    }
}

final class Money {
    private final int amount;
    private final String currency;

    Money(int amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    Money plus(int cents) {
        return new Money(amount + cents, currency);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Money money)) {
            return false;
        }
        return amount == money.amount && Objects.equals(currency, money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }

    @Override
    public String toString() {
        return "Money[" + amount + " " + currency + "]";
    }
}
```

**Verified output:**

```text
identity=false
equal=true
sameHash=true
a=Money[500 USD]
c=Money[750 USD]
```

### B3

```java
public class PlaylistDemo {
    public static void main(String[] args) {
        int[] source = {120, 180};
        Playlist playlist = new Playlist.Builder("Mix").tracks(source).build();
        source[0] = 0;
        source[1] = 0;
        System.out.println(playlist);
        System.out.println("capped=" + longest(200, playlist));
    }

    static int longest(int max, Playlist p) {
        class Capped {
            int value() {
                int total = p.total();
                if (total > max) {
                    return max;
                }
                return total;
            }
        }
        return new Capped().value();
    }
}

final class Playlist {
    private final String title;
    private final int[] tracks;

    private Playlist(String title, int[] tracks) {
        this.title = title;
        this.tracks = tracks.clone();
    }

    int[] tracks() {
        return tracks.clone();
    }

    int total() {
        int sum = 0;
        for (int length : tracks) {
            sum = sum + length;
        }
        return sum;
    }

    @Override
    public String toString() {
        return "Playlist[" + title + ", " + total() + "]";
    }

    static final class Builder {
        private final String title;
        private int[] tracks = new int[0];

        Builder(String title) {
            this.title = title;
        }

        Builder tracks(int[] lengths) {
            this.tracks = lengths.clone();
            return this;
        }

        Playlist build() {
            return new Playlist(title, tracks);
        }
    }
}
```

**Verified output:**

```text
Playlist[Mix, 300]
capped=200
```

## Part C — Debugging Exercises

### C1

Both occurrences of `level` name the parameter. Write `this.level = level;`.

### C2

`Box` declares a constructor, so it has no default constructor. Pass a size with `new Box(4)` or declare `Box()`.

### C3

A static method has no receiver to read `entries` from. Make `count()` an instance method or pass a `Registry` into it.

### C4

`Inner` needs an enclosing `Outer`. Write `new Outer().new Inner()`, or declare `static class Inner` if it does not use the outer object.

### C5

`equals(Code)` overloads rather than overrides `equals(Object)`, `hashCode` is missing, and `value.equals(...)` fails for a `null` value. Override `equals(Object)` with `@Override`, use `Objects.equals`, and add a matching `hashCode`.

### C6

`data()` returns the internal array. Return `data.clone()`.

## Part D — Advanced / Expert Problems

1. `S M I T1 T0 A I T1`. Invoking `main` initializes `Trace`, so `S` comes first. `new Trace()` initializes `i` once, runs `Trace(int)`, and resumes `Trace()`. For the second object, `A` is evaluated before instance initialization. This output was verified.
2. No. `clone()` copies only the array, so the `Person` objects are shared. Copy each `Person` on input and output:

```java
final class Report {
    private final Person[] people;

    Report(Person[] people) {
        this.people = copyAll(people);
    }

    Person[] people() {
        return copyAll(people);
    }

    private static Person[] copyAll(Person[] source) {
        Person[] result = new Person[source.length];
        for (int i = 0; i < source.length; i++) {
            result[i] = new Person(source[i]);
        }
        return result;
    }
}
```

This assumes `Person` has a `Person(Person)` copy constructor, as in Chapter 12. Making `Person` immutable is an even simpler fix.

3. Changing `id` after the key is stored changes its hash code, and the collection may be unable to find it. Make `Key` immutable.
4. Every request shares one `currentUser`, so overlapping or successive requests interfere. Pass a per-request object, such as a `RequestContext`, to the code that needs the user.
5. `toString` recurses forever and fails with `StackOverflowError`. Print a short identifier for `next` instead of the whole object.
