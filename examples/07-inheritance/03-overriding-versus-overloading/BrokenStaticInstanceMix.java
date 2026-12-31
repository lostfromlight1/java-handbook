/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * A subclass cannot override an instance method with a static method,
 * and it cannot hide a static method with an instance method. The two
 * kinds of methods follow different selection rules, so mixing them on
 * one signature is a compile error.
 *
 * Compile (expected to fail):
 *   javac BrokenStaticInstanceMix.java
 *
 * Target: Java 21.
 */
class Account {
    String label() {
        return "account";
    }
}

class SavingsAccount extends Account {
    // Account.label() is an instance method. A static method cannot
    // override or hide it.
    static String label() {
        return "savings";
    }
}
