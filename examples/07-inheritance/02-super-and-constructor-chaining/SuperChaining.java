/**
 * super(...) and super.method for Module 07 Chapter 02.
 *
 * A subclass constructor must arrange for a direct-superclass
 * constructor to run. super(...) does that explicitly. If the
 * constructor starts with neither super(...) nor this(...), Java
 * inserts super() with no arguments.
 *
 * super.label() calls the superclass version of a method on the
 * current object. A plain label() call would use the subclass
 * version when the subclass declares the same method.
 *
 * Compile and run:
 *   javac SuperChaining.java
 *   java SuperChaining
 *
 * Target: Java 21.
 */
public class SuperChaining {

    public static void main(String[] args) {
        System.out.println("-- explicit super --");
        // The argument is evaluated before any constructor body runs.
        SavingsAccount savings = new SavingsAccount(trace("arg", "Lin"), 200, 10);
        System.out.println("label=" + savings.label());
        System.out.println("superLabel=" + savings.accountLabel());

        System.out.println("-- this then super --");
        // This constructor forwards with this(...). The superclass
        // constructor still runs, and subclass field setup runs once.
        SavingsAccount standard = new SavingsAccount("Ada", 100);
        System.out.println("standardRate=" + standard.ratePercent());
        System.out.println("standardLabel=" + standard.label());

        System.out.println("-- implicit super --");
        // Counter declares no constructor, so its default constructor
        // calls the no-argument Account constructor.
        Counter counter = new Counter();
        System.out.println("counterOwner=" + counter.owner());

        System.out.println("-- override during construction --");
        // LabelAccount's constructor calls label(). The object is a
        // RiskyLabel, so the subclass method runs before RiskyLabel's
        // own field has been assigned.
        new RiskyLabel("Sam");
    }

    // Prints a label and returns the value, so argument evaluation
    // is visible before constructor bodies start.
    static String trace(String label, String value) {
        System.out.println(label);
        return value;
    }
}

// Superclass whose constructor and field setup are part of every subclass object.
class Account {
    private final String owner;
    private int cents;

    // Instance field initializer. It runs after the superclass
    // constructor and before this constructor's body.
    private final String opened = mark("account field");

    // Builds the account part of the object.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
        System.out.println("Account body owner=" + owner + " opened=" + opened);
    }

    // No-argument form used by the implicit super() in Counter.
    Account() {
        this("guest", 0);
    }

    String owner() {
        return owner;
    }

    // Superclass label. A subclass can still reach this with super.label().
    String label() {
        return owner + ":" + cents;
    }

    // Records that this initializer ran, then returns a marker string.
    private static String mark(String text) {
        System.out.println(text);
        return text;
    }
}

// Subclass that replaces label and can still call the Account version.
class SavingsAccount extends Account {
    private final int ratePercent;

    // Subclass instance field initializer.
    private final String kind = mark("savings field");

    // Forwards to the three-argument constructor. Instance setup of
    // SavingsAccount happens once, after super(...) returns.
    SavingsAccount(String owner, int cents) {
        this(owner, cents, 1);
        System.out.println("SavingsAccount() resumed kind=" + kind);
    }

    // super(owner, cents) builds the Account part first.
    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
        System.out.println("SavingsAccount body rate=" + ratePercent + " kind=" + kind);
    }

    int ratePercent() {
        return ratePercent;
    }

    // Same signature as Account.label. A call on a SavingsAccount
    // uses this body. Chapter 03 states the override rules.
    String label() {
        return super.label() + ":savings:" + ratePercent;
    }

    // Explicitly asks for the superclass method on this same object.
    String accountLabel() {
        return super.label();
    }

    private static String mark(String text) {
        System.out.println(text);
        return text;
    }
}

// Declares no constructor. The compiler supplies one that calls super().
class Counter extends Account {
}

// Superclass that calls an overridable method from its constructor.
class LabelAccount {
    LabelAccount() {
        // During new RiskyLabel(...), this call runs RiskyLabel.label,
        // not a LabelAccount method, because the runtime type is RiskyLabel.
        System.out.println("constructed " + label());
    }

    String label() {
        return "account";
    }
}

// Shows why a constructor should not call a method a subclass can replace.
class RiskyLabel extends LabelAccount {
    // Assigned only after the superclass constructor returns.
    private final String name;

    RiskyLabel(String name) {
        super();
        this.name = name;
    }

    // Runs while name is still null, because the superclass
    // constructor calls label() before this constructor body.
    String label() {
        return "risky:" + name;
    }
}
