/**
 * Compile-fail demonstration for Module 07 Chapter 04.
 *
 * A final static method cannot be hidden by a subclass static method.
 *
 * Compile (expected to fail):
 *   javac BrokenHideFinalStatic.java
 *
 * Target: Java 21.
 */
class Account {
    static final String bankName() {
        return "ledger";
    }
}

class SavingsAccount extends Account {
    static String bankName() {
        return "savings-ledger";
    }
}
