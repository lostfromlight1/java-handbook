/**
 * Compile-fail demonstration for Module 07 Chapter 01.
 *
 * A class can name only one direct superclass.
 *
 * Compile (expected to fail):
 *   javac BrokenMultipleExtends.java
 *
 * Target: Java 21.
 */
class Account {
    // Minimal superclass used only to show the extends rule.
    int balance() {
        return 0;
    }
}

class Auditable {
    // A second class that BrokenAccount tries to extend as well.
    void audit() {
    }
}

// Java rejects two names after extends.
class BrokenAccount extends Account, Auditable {
}
