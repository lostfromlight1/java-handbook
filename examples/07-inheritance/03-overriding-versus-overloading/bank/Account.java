package bank;

/**
 * Package-access method used by BrokenPackageOverride.
 *
 * label() has no access modifier, so only code in package bank can use
 * it. A subclass in another package does not inherit this method.
 *
 * Compile from the chapter example folder together with the subclass:
 *   javac bank/Account.java branch/BrokenPackageOverride.java
 *
 * Target: Java 21.
 */
public class Account {
    // No modifier: package access, not public or protected.
    String label() {
        return "account";
    }
}
