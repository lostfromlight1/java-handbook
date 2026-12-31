/**
 * Compile-fail demonstration for Module 07 Chapter 09.
 *
 * non-sealed is legal only when the direct superclass or a direct
 * superinterface is sealed.
 *
 * Compile (expected to fail):
 *   javac BrokenNonSealedWithoutSealedParent.java
 *
 * Target: Java 21.
 */
class Account {
}

non-sealed class SavingsAccount extends Account {
}
