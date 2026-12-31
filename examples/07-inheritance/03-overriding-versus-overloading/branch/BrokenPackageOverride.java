package branch;

import bank.Account;

/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * Account.label() has package access in package bank. This subclass is
 * in package branch, so it does not inherit that method. @Override then
 * fails, because there is no inherited method to override.
 *
 * Compile from the chapter example folder (expected to fail):
 *   javac bank/Account.java branch/BrokenPackageOverride.java
 *
 * Target: Java 21.
 */
public class BrokenPackageOverride extends Account {
    @Override
    String label() {
        return "savings";
    }
}
