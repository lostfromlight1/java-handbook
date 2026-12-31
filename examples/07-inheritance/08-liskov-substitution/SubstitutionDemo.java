/**
 * Liskov substitution for Module 07 Chapter 08.
 *
 * A subclass object must remain usable wherever the superclass is
 * expected. Dispatch will still call the override. The override must
 * keep the superclass contract: the same legal inputs, and a result
 * that still satisfies the published promise.
 *
 * Compile and run:
 *   javac SubstitutionDemo.java
 *   java SubstitutionDemo
 *
 * Target: Java 21.
 */
public class SubstitutionDemo {

    public static void main(String[] args) {
        System.out.println("-- good substitution --");
        Account savings = new SavingsAccount("Lin", 200, 10);
        // The helper is written for Account. The savings object is used
        // in that Account role and still honors deposit and label.
        depositAndPrint(savings, 50);
        System.out.println("savingsLabel=" + savings.label());

        System.out.println("-- strengthened precondition --");
        Account strict = new StrictSavingsAccount("Ada", 200, 10);
        // Account.deposit accepts 50. This subclass rejects it.
        // The helper is a legal Account caller and still fails.
        try {
            depositAndPrint(strict, 50);
            System.out.println("strictDeposit=accepted");
        } catch (IllegalArgumentException ex) {
            System.out.println("strictDeposit=rejected");
        }

        System.out.println("-- weakened postcondition --");
        Account broken = new BrokenSavingsAccount("Sam", 200, 10);
        int before = broken.balance();
        broken.deposit(50);
        // The caller expected the balance to rise by 50. It did not.
        System.out.println("brokenBefore=" + before);
        System.out.println("brokenAfter=" + broken.balance());
        System.out.println("brokenLabel=" + broken.label());
    }

    // Written against Account. Any Account substitute must keep
    // deposit's promise: a positive amount increases the balance.
    static void depositAndPrint(Account account, int amount) {
        account.deposit(amount);
        System.out.println("afterDeposit=" + account.balance());
    }
}

class Account {
    private final String owner;
    private int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    int balance() {
        return cents;
    }

    // Contract: amount must be positive. After a normal return, the
    // balance has increased by amount.
    void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        cents += amount;
    }

    String label() {
        return owner + ":" + cents;
    }
}

// Honors Account.deposit and still specializes label().
class SavingsAccount extends Account {
    private final int ratePercent;

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    @Override
    String label() {
        return super.label() + ":savings:" + ratePercent;
    }
}

// Rejects deposits below 100, including 50, which Account accepts.
class StrictSavingsAccount extends SavingsAccount {
    StrictSavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents, ratePercent);
    }

    @Override
    void deposit(int amount) {
        if (amount < 100) {
            throw new IllegalArgumentException("minimum deposit is 100");
        }
        super.deposit(amount);
    }
}

// Accepts the call, then leaves the balance unchanged.
class BrokenSavingsAccount extends SavingsAccount {
    BrokenSavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents, ratePercent);
    }

    @Override
    void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        // The published Account promise is not kept.
    }
}
