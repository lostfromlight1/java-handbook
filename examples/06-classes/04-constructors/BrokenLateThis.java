/**
 * Compile-fail demonstration for Module 06 Chapter 04.
 *
 * In Java 21 an explicit constructor invocation such as this(...)
 * must be the first statement in the constructor body.
 *
 * Compile (expected to fail):
 *   javac BrokenLateThis.java
 *
 * Target: Java 21.
 */
public class BrokenLateThis {

    private final int cents; // the field both paths should fill

    BrokenLateThis() { // convenience path that forwards too late
        // This statement sits before this(...), which Java 21 rejects.
        System.out.println("starting");
        this(0);
    }

    // Target of the forwarding call.
    BrokenLateThis(int cents) {
        this.cents = cents;
    }
}
