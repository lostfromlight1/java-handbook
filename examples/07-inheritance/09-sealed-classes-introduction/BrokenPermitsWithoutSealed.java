/**
 * Compile-fail demonstration for Module 07 Chapter 09.
 *
 * A permits clause requires the sealed modifier.
 *
 * Compile (expected to fail):
 *   javac BrokenPermitsWithoutSealed.java
 *
 * Target: Java 21.
 */
class Account permits SavingsAccount {
}

final class SavingsAccount extends Account {
}
