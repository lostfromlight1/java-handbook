/**
 * Compile-fail demonstration for Module 06 Chapter 05.
 *
 * An instance field initializer may not read a later instance
 * field by its simple name.
 *
 * Compile (expected to fail):
 *   javac BrokenForwardReference.java
 *
 * Target: Java 21.
 */
public class BrokenForwardReference {

    // later is declared below, so this simple-name read is rejected.
    private int early = later;

    // The field that early tries to read ahead of its declaration.
    private int later = 5;
}
