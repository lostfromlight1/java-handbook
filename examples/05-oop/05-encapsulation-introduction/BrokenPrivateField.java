/**
 * Compile-fail demonstration for Module 05 Chapter 05.
 *
 * Account hides cents with private. This file tries to read and
 * write that field from another class. javac must reject both
 * accesses. The file is not meant to run.
 *
 * Compile (expected to fail):
 *   javac BrokenPrivateField.java
 *
 * Target: Java 21.
 */
public class BrokenPrivateField {

    public static void main(String[] args) {
        Account ada = new Account("Ada", 100);

        // These two lines ask for the hidden field from outside
        // Account. private means other classes cannot name cents.
        System.out.println(ada.cents);
        ada.cents = 999;
    }
}

class Account {
    // Hidden representation. Other classes, including
    // BrokenPrivateField, cannot name these fields.
    private String owner;
    private int cents;

    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public int balance() {
        return cents;
    }
}
