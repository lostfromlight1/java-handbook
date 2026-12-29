/**
 * Class declarations and members for Module 06 Chapter 01.
 *
 * A class declaration introduces a named type. The class body
 * can declare fields, methods, constructors, nested types, and
 * initializers. Fields, methods, and nested types are members.
 * Constructors and initializers are not members (JLS §8.2).
 * This program uses one public top-level class, ClassMembers,
 * and a package-private Account type in the same file.
 *
 * Compile and run:
 *   javac ClassMembers.java
 *   java ClassMembers
 *
 * Target: Java 21.
 */
public class ClassMembers {

    public static void main(String[] args) {
        // new uses the Account constructor declared in the class body.
        Account ada = new Account("Ada", 100);

        // Instance methods are members. The call uses ada as receiver.
        ada.deposit(25);
        System.out.println("owner=" + ada.owner());
        System.out.println("balance=" + ada.balance());
        System.out.println("label=" + ada.label());

        // A second object uses the same members with its own state.
        Account lin = new Account("Lin", 40);
        System.out.println("lin=" + lin.label());
        System.out.println("adaStill=" + ada.label());
    }
}

// Package-private top-level class: no access modifier.
// Other classes in this unnamed package, including ClassMembers,
// can use Account. A public class would need its own matching file
// name on this file-system compiler.
class Account {
    // Fields are members. They store this object's state.
    private final String owner;
    private int cents;

    // A constructor is declared in the class body. JLS §8.2:
    // constructors are not members, and they are not inherited.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Methods are members. These queries read the private fields.
    String owner() {
        return owner;
    }

    int balance() {
        return cents;
    }

    String label() {
        return owner + ":" + cents;
    }

    // Command member: changes this object's cents when the amount
    // is positive. A non-positive amount leaves the field alone.
    void deposit(int amount) {
        if (amount > 0) {
            cents = cents + amount;
        }
    }
}
