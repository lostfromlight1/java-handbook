/**
 * Compile-fail demonstration for Module 07 Chapter 02.
 *
 * In Java 21, super(...) must be the first statement of the constructor.
 *
 * Compile (expected to fail):
 *   javac BrokenLateSuper.java
 *
 * Target: Java 21.
 */
class Account {
    // Superclass constructor that the subclass must call.
    Account(int cents) {
    }
}

class SavingsAccount extends Account {
    SavingsAccount() {
        // This statement sits before super(...), which Java 21 rejects.
        System.out.println("starting");
        super(0);
    }
}
