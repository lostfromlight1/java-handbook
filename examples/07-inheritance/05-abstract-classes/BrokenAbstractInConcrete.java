/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * A class that declares an abstract method must itself be abstract.
 *
 * Compile (expected to fail):
 *   javac BrokenAbstractInConcrete.java
 *
 * Target: Java 21.
 */
class Account {
    abstract String kind();
}
