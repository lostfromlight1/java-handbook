/**
 * Compile-fail demonstration for Module 07 Chapter 02.
 *
 * The arguments of super(...) are evaluated in a static context.
 * An instance field of the object under construction cannot be read.
 *
 * Compile (expected to fail):
 *   javac BrokenSuperArgument.java
 *
 * Target: Java 21.
 */
class Account {
    // Superclass constructor that receives the opening balance.
    Account(int cents) {
    }
}

class SavingsAccount extends Account {
    // Not yet available while super(...) arguments are evaluated.
    private int start = 5;

    SavingsAccount() {
        // start belongs to the instance, so this argument is rejected.
        super(start);
    }
}
