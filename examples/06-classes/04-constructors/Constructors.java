/**
 * Constructors, overloading, and this(...) for Module 06 Chapter 04.
 *
 * A constructor sets up a new object's state. Several constructors
 * may share a class when their parameter lists differ. Shorter
 * constructors can forward to a fuller one with this(...).
 *
 * Compile and run:
 *   javac Constructors.java
 *   java Constructors
 *
 * Target: Java 21.
 */
public class Constructors {

    public static void main(String[] args) {
        // The compiler picks the overload from the argument list.
        Account full = new Account("Ada", 100, "USD");
        Account twoArgs = new Account("Lin", 40);
        Account oneArg = new Account("Sam");
        Account none = new Account();

        System.out.println("full=" + full.describe());
        System.out.println("twoArgs=" + twoArgs.describe());
        System.out.println("oneArg=" + oneArg.describe());
        System.out.println("none=" + none.describe());

        // Every overload reaches the three-argument constructor, so
        // its normalization rule applies no matter which one is used.
        Account negative = new Account("Kai", -5);
        System.out.println("negative=" + negative.describe());

        // Copy-style constructor: a new object with the same values.
        Account copy = new Account(full);
        copy.deposit(5);
        System.out.println("original=" + full.describe());
        System.out.println("copy=" + copy.describe());

        // No constructor is declared in Empty, so javac supplies a
        // no-argument default constructor.
        Empty empty = new Empty();
        System.out.println("empty=" + empty.value());

        // Writing a return type turns this declaration into a method.
        Oops oops = new Oops();
        System.out.println("oopsBefore=" + oops.value());
        oops.Oops();
        System.out.println("oopsAfter=" + oops.value());
    }
}

// An account whose constructors all funnel into one setup path.
class Account {
    // State that every constructor path must establish.
    private final String owner;
    private int cents;
    private final String currency;

    // Convenience overload. Java 21 requires this(...) to be the
    // first statement of the constructor body.
    Account() {
        this("guest");
    }

    // Forwards to the next overload with a starting balance.
    Account(String owner) {
        this(owner, 0);
    }

    // Adds the default currency and forwards again.
    Account(String owner, int cents) {
        this(owner, cents, "USD");
    }

    // The one place that assigns fields and enforces the rules.
    // Because the other overloads forward here, they cannot skip it.
    Account(String owner, int cents, String currency) {
        this.owner = owner;
        // Normalize invalid balances. Module 14 shows how to reject
        // bad input with an exception instead.
        if (cents < 0) {
            this.cents = 0;
        } else {
            this.cents = cents;
        }
        this.currency = currency;
    }

    // Copy constructor: reads another Account's fields. The result
    // is a separate object.
    Account(Account other) {
        this(other.owner, other.cents, other.currency);
    }

    // An update so the copy can drift away from the original.
    void deposit(int amount) {
        if (amount > 0) {
            cents = cents + amount;
        }
    }

    // Shows the state established by construction.
    String describe() {
        return owner + ":" + cents + ":" + currency;
    }
}

// Declares no constructor. The default constructor is added by the
// compiler and initializes nothing beyond the field defaults.
class Empty {
    // No initializer, so value gets the int default 0.
    private int value;

    int value() {
        return value;
    }
}

// BROKEN DESIGN ON PURPOSE. The void keyword makes Oops() a method
// that happens to share the class name.
class Oops {
    // Remains 0 until a caller invokes Oops() as a method.
    private int value;

    // This is an ordinary method. new Oops() still uses the default
    // constructor and never runs this body.
    void Oops() {
        value = 7;
    }

    int value() {
        return value;
    }
}
