/**
 * Classes as blueprints for Module 05 Chapter 03.
 *
 * A class is a named type that describes fields and methods.
 * An object is one instance of that class, created with new.
 * One class can produce many objects. Each object has its own
 * instance fields. The class is the blueprint; the objects are
 * the things the program actually uses.
 *
 * Compile and run:
 *   javac ClassBlueprints.java
 *   java ClassBlueprints
 *
 * Target: Java 21.
 */
public class ClassBlueprints {

    public static void main(String[] args) {
        // new Account(...) creates one Account object from the
        // Account class. ada and lin are two instances of one class.
        Account ada = new Account("Ada", 100);
        Account lin = new Account("Lin", 40);

        // The two objects share a type. They are still different
        // objects, which == reports as identity.
        System.out.println("sameObject=" + (ada == lin));
        System.out.println("ada=" + ada.label());
        System.out.println("lin=" + lin.label());

        // Changing one instance leaves the other instance alone.
        // The class did not change. One object's state did.
        ada.deposit(25);
        System.out.println("adaAfter=" + ada.label());
        System.out.println("linStill=" + lin.label());

        // The same class can create a third object later.
        Account guest = new Account("Guest", 0);
        System.out.println("guest=" + guest.label());

        // Matching labels do not mean matching identity. This
        // object starts with the same owner and cents as ada now
        // holds, and it is still a new object.
        Account adaTwin = new Account("Ada", 125);
        System.out.println("twinLabel=" + adaTwin.label());
        System.out.println("twinSameObject=" + (ada == adaTwin));

        // Ticket declares no constructor, so the compiler supplies
        // a default constructor with no parameters (JLS §8.8.9).
        // new Ticket() uses that constructor. The field starts at
        // the value written in the class body.
        Ticket ticket = new Ticket();
        System.out.println("ticket=" + ticket.code);
    }
}

class Account {
    // Instance fields: each Account object stores its own owner
    // and cents. The class names the fields. The object holds
    // the current values.
    String owner;
    int cents;

    // Constructor: runs when new creates an Account. It writes
    // the starting state of this object. Module 06 teaches
    // constructors in full. This chapter uses one constructor
    // so instances can start with useful values.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    void deposit(int amount) {
        cents = cents + amount;
    }

    int balance() {
        return cents;
    }

    String label() {
        return owner + ":" + cents;
    }
}

class Ticket {
    // No constructor is declared. The compiler supplies a default
    // constructor. The field initializer runs when the object is
    // created, so every new Ticket starts with code "T-1".
    String code = "T-1";
}
