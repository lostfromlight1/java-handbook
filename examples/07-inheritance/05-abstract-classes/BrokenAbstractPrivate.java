/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * An abstract method cannot be private. A private method is not
 * inherited, so a subclass could never implement it.
 *
 * Compile (expected to fail):
 *   javac BrokenAbstractPrivate.java
 *
 * Target: Java 21.
 */
abstract class Account {
    private abstract String kind();
}
