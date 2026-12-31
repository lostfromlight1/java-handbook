/**
 * Compile-fail demonstration for Module 07 Chapter 04.
 *
 * A final class cannot be named as a superclass.
 *
 * Compile (expected to fail):
 *   javac BrokenExtendFinalClass.java
 *
 * Target: Java 21.
 */
final class ClosedToken {
    String value() {
        return "token";
    }
}

class FancyToken extends ClosedToken {
}
