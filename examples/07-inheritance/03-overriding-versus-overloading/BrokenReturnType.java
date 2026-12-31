/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * An override may keep the same return type or return a subtype.
 * String is not a subtype of Account, so this is not a legal override.
 * The return type also cannot create an overload: the signature is
 * still snapshot().
 *
 * Compile (expected to fail):
 *   javac BrokenReturnType.java
 *
 * Target: Java 21.
 */
class Account {
    Account snapshot() {
        return this;
    }
}

class SavingsAccount extends Account {
    // No @Override here, so the compiler reports the return-type rule
    // without a second annotation error.
    String snapshot() {
        return "savings";
    }
}
