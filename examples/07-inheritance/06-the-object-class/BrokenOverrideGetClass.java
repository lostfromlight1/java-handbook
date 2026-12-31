/**
 * Compile-fail demonstration for Module 07 Chapter 06.
 *
 * Object.getClass() is final. A subclass cannot override it.
 *
 * Compile (expected to fail):
 *   javac BrokenOverrideGetClass.java
 *
 * Target: Java 21.
 */
class Account {
    @Override
    public Class<?> getClass() {
        return Account.class;
    }
}
