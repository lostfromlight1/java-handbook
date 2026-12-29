/**
 * Compile-fail demonstration for Module 06 Chapter 09.
 *
 * Once a final field has been assigned, no method can change it.
 *
 * Compile (expected to fail):
 *   javac BrokenFinalMutation.java
 *
 * Target: Java 21.
 */
public class BrokenFinalMutation {

    // Fixed component of the point.
    private final int x;

    // Assigns x once.
    BrokenFinalMutation(int x) {
        this.x = x;
    }

    // Tries to update the object in place.
    void shift(int dx) {
        x = x + dx;
    }
}
