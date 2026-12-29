/**
 * Compile-fail demonstration for Module 06 Chapter 07.
 *
 * An inner class object needs an enclosing outer object. A plain
 * new Inner() in a static method has none available.
 *
 * Compile (expected to fail):
 *   javac BrokenInnerFromStatic.java
 *
 * Target: Java 21.
 */
public class BrokenInnerFromStatic {

    // Non-static member class, so each instance needs an outer instance.
    class Inner {
    }

    public static void main(String[] args) {
        // main is static and has no this to supply the enclosing instance.
        Inner inner = new Inner();
    }
}
