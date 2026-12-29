/**
 * Compile-fail demonstration for Module 06 Chapter 11.
 *
 * An overriding toString must remain public, like Object.toString.
 *
 * Compile (expected to fail):
 *   javac BrokenToStringAccess.java
 *
 * Target: Java 21.
 */
public class BrokenToStringAccess {

    // Missing public reduces access from public to package access.
    String toString() {
        return "broken";
    }
}
