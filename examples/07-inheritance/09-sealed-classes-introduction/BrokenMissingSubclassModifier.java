/**
 * Compile-fail demonstration for Module 07 Chapter 09.
 *
 * A direct subclass of a sealed class must be final, sealed, or
 * non-sealed.
 *
 * Compile (expected to fail):
 *   javac BrokenMissingSubclassModifier.java
 *
 * Target: Java 21.
 */
sealed class Account permits SavingsAccount {
}

class SavingsAccount extends Account {
}
