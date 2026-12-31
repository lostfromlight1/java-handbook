/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * A concrete subclass must implement every inherited abstract method.
 *
 * Compile (expected to fail):
 *   javac BrokenMissingImplementation.java
 *
 * Target: Java 21.
 */
abstract class Account {
    abstract String kind();
}

class SavingsAccount extends Account {
}
