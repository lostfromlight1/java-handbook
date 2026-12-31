/**
 * Compile-fail demonstration for Module 07 Chapter 09.
 *
 * A class that is not listed in permits cannot extend the sealed class.
 *
 * Compile (expected to fail):
 *   javac BrokenUnpermittedSubclass.java
 *
 * Target: Java 21.
 */
sealed class Account permits SavingsAccount {
}

final class SavingsAccount extends Account {
}

final class CheckingAccount extends Account {
}
