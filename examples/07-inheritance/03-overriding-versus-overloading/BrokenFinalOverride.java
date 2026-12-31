/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * A final method cannot be overridden or hidden. Chapter 04 teaches
 * when to mark a method final. This file records only the override ban.
 *
 * Compile (expected to fail):
 *   javac BrokenFinalOverride.java
 *
 * Target: Java 21.
 */
class Account {
    final String label() {
        return "account";
    }
}

class SavingsAccount extends Account {
    @Override
    String label() {
        return "savings";
    }
}
