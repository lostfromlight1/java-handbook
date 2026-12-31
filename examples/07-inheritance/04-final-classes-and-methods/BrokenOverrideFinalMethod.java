/**
 * Compile-fail demonstration for Module 07 Chapter 04.
 *
 * A final instance method cannot be overridden, even when the class
 * itself is open to subclassing.
 *
 * Compile (expected to fail):
 *   javac BrokenOverrideFinalMethod.java
 *
 * Target: Java 21.
 */
class Account {
    final String id() {
        return "account";
    }
}

class SavingsAccount extends Account {
    @Override
    String id() {
        return "savings";
    }
}
