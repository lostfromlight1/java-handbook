/**
 * Compile-fail demonstration for Module 06 Chapter 06.
 *
 * A static method has no receiver, so it cannot name an instance
 * field without saying which object it means.
 *
 * Compile (expected to fail):
 *   javac BrokenStaticAccess.java
 *
 * Target: Java 21.
 */
public class BrokenStaticAccess {

    // Each object has its own count.
    private int count;

    // Which object's count? The compiler cannot tell.
    static int readCount() {
        return count;
    }
}
