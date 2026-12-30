/**
 * Compile-fail demonstration for Module 07 Chapter 01.
 *
 * A final class cannot be named in an extends clause.
 *
 * Compile (expected to fail):
 *   javac BrokenExtendFinal.java
 *
 * Target: Java 21.
 */
final class Token {
    // A completed type that forbids subclasses.
}

// javac rejects this extends clause because Token is final.
class SpecialToken extends Token {
}
