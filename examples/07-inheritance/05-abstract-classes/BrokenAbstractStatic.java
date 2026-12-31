/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * An abstract method cannot be static. Static methods are not
 * overridden, so a subclass could not supply the missing body.
 *
 * Compile (expected to fail):
 *   javac BrokenAbstractStatic.java
 *
 * Target: Java 21.
 */
abstract class Account {
    abstract static String kind();
}
