/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * @Override tells javac to reject a method that does not override a
 * superclass method. label(int) is an overload of label(), not an
 * override, so the annotation makes the mistake a compile error.
 *
 * Compile (expected to fail):
 *   javac BrokenOverrideAnnotation.java
 *
 * Target: Java 21.
 */
class Account {
    String label() {
        return "account";
    }
}

class SavingsAccount extends Account {
    // The annotation is the safety check. Without it, this method would
    // compile as a new overload and Account.label() would stay in use.
    @Override
    String label(int ignored) {
        return "savings";
    }
}
