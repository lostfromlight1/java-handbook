/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * A checked exception is an exception type the compiler requires the
 * caller to handle. Module 14 teaches exceptions in full. The override
 * rule used here is narrower: an override may not add a checked
 * exception that the superclass method did not declare.
 *
 * Compile (expected to fail):
 *   javac BrokenCheckedThrows.java
 *
 * Target: Java 21.
 */
class Account {
    String label() {
        return "account";
    }
}

class SavingsAccount extends Account {
    // Exception is checked. Account.label() declares no checked exception,
    // so this override is illegal.
    @Override
    String label() throws Exception {
        return "savings";
    }
}
