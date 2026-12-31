/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * super.kind() cannot call an abstract method. That method has no body.
 *
 * Compile (expected to fail):
 *   javac BrokenSuperAbstract.java
 *
 * Target: Java 21.
 */
abstract class Account {
    abstract String kind();
}

class SavingsAccount extends Account {
    @Override
    String kind() {
        return super.kind();
    }
}
