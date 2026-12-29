/**
 * Compile-fail demonstration for Module 06 Chapter 04.
 *
 * Once a class declares any constructor, javac stops supplying
 * the default no-argument constructor.
 *
 * Compile (expected to fail):
 *   javac BrokenMissingConstructor.java
 *
 * Target: Java 21.
 */
public class BrokenMissingConstructor {

    public static void main(String[] args) {
        // No Account() exists, because Account(String) was declared.
        Account account = new Account();
    }
}

class Account { // class with one declared constructor
    private final String owner; // required state for every Account

    // The only constructor requires an owner.
    Account(String owner) {
        this.owner = owner;
    }
}
