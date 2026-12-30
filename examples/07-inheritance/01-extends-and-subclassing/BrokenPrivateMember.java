/**
 * Compile-fail demonstration for Module 07 Chapter 01.
 *
 * A private field of the superclass is not inherited, so subclass
 * code cannot refer to it by name.
 *
 * Compile (expected to fail):
 *   javac BrokenPrivateMember.java
 *
 * Target: Java 21.
 */
class Account {
    // Private, so SavingsAccount does not inherit this field.
    private int cents;

    // Stores the opening balance inside Account.
    Account(int cents) {
        this.cents = cents;
    }
}

class SavingsAccount extends Account {
    // Forwards the opening balance to Account.
    SavingsAccount(int cents) {
        super(cents);
    }

    // cents is not a member of SavingsAccount.
    int doubled() {
        return cents * 2;
    }
}
