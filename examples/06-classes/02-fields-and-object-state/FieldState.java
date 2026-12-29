/**
 * Fields and object state for Module 06 Chapter 02.
 *
 * A field is a variable declared on a class. An instance field
 * belongs to one object. A field with no initializer receives a
 * default value. An invariant is a rule that should remain true
 * of an object's state after construction and after each command.
 *
 * Compile and run:
 *   javac FieldState.java
 *   java FieldState
 *
 * Target: Java 21.
 */
public class FieldState {

    public static void main(String[] args) {
        // Defaults: a newly created object whose constructor does
        // not assign fields still has default field values.
        Blank blank = new Blank();
        System.out.println("defaultCount=" + blank.count);
        System.out.println("defaultReady=" + blank.ready);
        System.out.println("defaultLabelNull=" + (blank.label == null));

        // Two Account objects keep separate instance fields.
        Account ada = new Account("Ada", 100);
        Account lin = new Account("Lin", 40);
        System.out.println("adaStart=" + ada.label());
        System.out.println("linStart=" + lin.label());

        // A command changes one object's cents. The other object
        // keeps its own field values.
        ada.deposit(25);
        System.out.println("adaAfter=" + ada.label());
        System.out.println("linStill=" + lin.label());

        // Invariant preview: after construction and after a
        // successful deposit, cents is the stored balance and
        // owner is the constructed name.
        System.out.println("adaOwner=" + ada.owner());
        System.out.println("adaCents=" + ada.balance());

        // A rejected deposit leaves the invariant intact: the
        // balance does not change.
        ada.deposit(0);
        System.out.println("adaAfterReject=" + ada.balance());
    }
}

class Blank {
    // No initializers. Each new Blank receives field defaults:
    // int 0, boolean false, and null for a reference.
    int count;
    boolean ready;
    String label;
}

class Account {
    // Instance fields: each Account object stores its own owner
    // and cents. owner is final, so it is assigned once.
    private final String owner;
    private int cents;

    // Constructor: writes the starting state of this object.
    // Chapter 04 teaches constructors in full.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    String owner() {
        return owner;
    }

    int balance() {
        return cents;
    }

    String label() {
        return owner + ":" + cents;
    }

    // Command: a positive amount changes this object's cents.
    // A non-positive amount leaves the field unchanged.
    void deposit(int amount) {
        if (amount > 0) {
            cents = cents + amount;
        }
    }
}
