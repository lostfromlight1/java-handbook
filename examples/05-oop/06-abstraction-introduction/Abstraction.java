/**
 * Abstraction introduction for Module 05 Chapter 06.
 *
 * Abstraction is the split between what an object offers and how
 * it stores or computes that offer. Callers use deposit and
 * balance. They do not need the field names or the summing loop.
 *
 * Two classes offer the same operations with different internals:
 * Account keeps a running cents field. DepositLog keeps each
 * deposit and sums them when asked for a balance.
 *
 * This chapter does not use interface. Module 08 teaches that.
 *
 * Compile and run:
 *   javac Abstraction.java
 *   java Abstraction
 *
 * Target: Java 21.
 */
public class Abstraction {

    public static void main(String[] args) {
        // Callers of Account use the published operations.
        // They do not name a cents field.
        Account ada = new Account("Ada", 100);
        ada.deposit(25);
        System.out.println("accountOwner=" + ada.owner());
        System.out.println("accountBalance=" + ada.balance());

        // DepositLog offers the same what: deposit and balance.
        // The how is different: it stores each accepted deposit
        // and adds them when balance() is called.
        DepositLog log = new DepositLog(100);
        log.deposit(25);
        System.out.println("logBalance=" + log.balance());
        System.out.println("logDeposits=" + log.depositCount());

        // A rejected deposit is part of the published contract
        // for both types. The internals stay hidden either way.
        boolean accountRejected = ada.deposit(0);
        boolean logRejected = log.deposit(-5);
        System.out.println("accountRejected=" + accountRejected);
        System.out.println("logRejected=" + logRejected);
        System.out.println("accountStill=" + ada.balance());
        System.out.println("logStill=" + log.balance());

        // Math.max is a library abstraction: the caller asks
        // what the larger value is, not how the comparison is
        // written inside Math.
        System.out.println("larger=" + Math.max(ada.balance(), log.balance()));
    }
}

class Account {
    // How Account stores state: owner plus a running total.
    private final String owner;
    private int cents;

    // Constructor: owner stays fixed. cents starts at the opening
    // amount and later changes only through deposit.
    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String owner() {
        return owner;
    }

    // What the caller asks: the current balance.
    public int balance() {
        return cents;
    }

    // What the caller asks: add a positive amount.
    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }
}

class DepositLog {
    // How DepositLog stores state: the starting amount plus
    // every later accepted deposit. balance() recomputes the
    // total. Callers still only need deposit and balance.
    // Teaching limit: the array holds eight later deposits.
    // A ninth accepted deposit would overflow. A production
    // log would grow its storage.
    private final int opening;
    private final int[] deposits = new int[8];
    private int count;

    public DepositLog(int opening) {
        this.opening = opening;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        deposits[count] = amount;
        count = count + 1;
        return true;
    }

    // What the caller asks: the current balance. How this type
    // answers: start from opening and add each stored deposit.
    public int balance() {
        int total = opening;
        for (int i = 0; i < count; i++) {
            total = total + deposits[i];
        }
        return total;
    }

    // Extra query that reveals one how-detail: how many deposits
    // were stored. Account does not offer this, because Account
    // does not keep a deposit list.
    public int depositCount() {
        return count;
    }
}
