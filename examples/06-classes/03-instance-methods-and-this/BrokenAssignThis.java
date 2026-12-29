/**
 * Compile-fail demonstration for Module 06 Chapter 03.
 *
 * this names the receiver of the current call. It cannot be
 * reassigned to another object.
 *
 * Compile (expected to fail):
 *   javac BrokenAssignThis.java
 *
 * Target: Java 21.
 */
public class BrokenAssignThis {

    // Tries to make the current call's receiver a different object.
    void swapReceiver(BrokenAssignThis other) {
        this = other;
    }
}
