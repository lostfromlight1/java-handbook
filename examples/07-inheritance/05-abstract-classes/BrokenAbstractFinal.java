/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * An abstract method cannot be final. final forbids overriding, and an
 * abstract method must be overridden by a concrete subclass.
 *
 * Compile (expected to fail):
 *   javac BrokenAbstractFinal.java
 *
 * Target: Java 21.
 */
abstract class Account {
    abstract final String kind();
}
