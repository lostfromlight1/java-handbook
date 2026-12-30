/**
 * Compile-fail demonstration for Module 07 Chapter 02.
 *
 * Account has no no-argument constructor, so a subclass constructor
 * cannot rely on the implicit super().
 *
 * Compile (expected to fail):
 *   javac BrokenMissingSuper.java
 *
 * Target: Java 21.
 */
class Account {
    // The only constructor requires an owner.
    Account(String owner) {
    }
}

class SavingsAccount extends Account {
    // This body does not start with super(...) or this(...), so Java
    // inserts super(). Account has no matching constructor.
    SavingsAccount(String owner, int rate) {
    }
}
