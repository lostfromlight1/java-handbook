/**
 * Compile-fail demonstration for Module 07 Chapter 04.
 *
 * A class cannot be both final and abstract. final forbids subclasses,
 * and abstract requires a subclass to complete the type.
 *
 * Compile (expected to fail):
 *   javac BrokenFinalAndAbstract.java
 *
 * Target: Java 21.
 */
final abstract class BrokenFinalAndAbstract {
}
