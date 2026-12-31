/**
 * Compile-fail demonstration for Module 07 Chapter 05.
 *
 * An abstract class cannot be instantiated with new.
 *
 * Compile (expected to fail):
 *   javac BrokenInstantiateAbstract.java
 *
 * Target: Java 21.
 */
abstract class Account {
    abstract String kind();
}

class Demo {
    Account account = new Account();
}
