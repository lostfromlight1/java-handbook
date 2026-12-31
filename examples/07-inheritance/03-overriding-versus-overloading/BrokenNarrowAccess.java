/**
 * Compile-fail demonstration for Module 07 Chapter 03.
 *
 * An overriding method may widen access. It may not narrow it.
 * Account.label() is public, so SavingsAccount.label() must stay public.
 *
 * Compile (expected to fail):
 *   javac BrokenNarrowAccess.java
 *
 * Target: Java 21.
 */
class Account {
    public String label() {
        return "account";
    }
}

class SavingsAccount extends Account {
    // No modifier means package access, which is narrower than public.
    @Override
    String label() {
        return "savings";
    }
}
