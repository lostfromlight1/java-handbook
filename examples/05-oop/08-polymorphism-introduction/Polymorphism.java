/**
 * Polymorphism introduction for Module 05 Chapter 08.
 *
 * Polymorphism means one call site can run different method
 * bodies because the receiver's runtime type differs. An Account
 * variable can refer to an Account or a SavingsAccount. label()
 * then uses the body that belongs to that runtime type.
 *
 * Module 07 teaches dynamic dispatch mechanics. This chapter
 * teaches the observable rule.
 *
 * Compile and run:
 *   javac Polymorphism.java
 *   java Polymorphism
 *
 * Target: Java 21.
 */
public class Polymorphism {

    public static void main(String[] args) {
        Account checking = new Account("Ada", 125);
        SavingsAccount savings = new SavingsAccount("Lin", 275, 10);

        // Same declared type, different runtime types.
        Account first = checking;
        Account second = savings;

        System.out.println("firstLabel=" + first.label());
        System.out.println("secondLabel=" + second.label());

        // One helper, one call site: account.label().
        // The runtime type of the argument chooses the body.
        printLabel("printChecking", checking);
        printLabel("printSavings", savings);

        // deposit is not replaced by SavingsAccount, so both
        // runtime types use Account.deposit.
        first.deposit(25);
        second.deposit(25);
        System.out.println("firstAfter=" + first.balance());
        System.out.println("secondAfter=" + second.balance());
        System.out.println("firstLabelAfter=" + first.label());
        System.out.println("secondLabelAfter=" + second.label());
    }

    // The parameter type is Account. The argument may be an
    // Account or a SavingsAccount. The call account.label()
    // is the same source line for both.
    static void printLabel(String tag, Account account) {
        System.out.println(tag + "=" + account.label());
    }
}

class Account {
    // Superclass for ordinary accounts. A variable of type Account
    // can refer to an Account or to a SavingsAccount.
    private final String owner;
    private int cents;

    // Constructor: store the owner and the opening cents on this
    // new account. owner stays fixed; cents later changes through
    // deposit.
    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Query: current balance. SavingsAccount does not replace this.
    public int balance() {
        return cents;
    }

    // Command: add a positive amount. SavingsAccount does not
    // replace this, so both runtime types use this body.
    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }

    // Checking label: owner and cents. A savings object uses the
    // subclass label instead when label() is called on it.
    public String label() {
        return owner + ":" + cents;
    }
}

class SavingsAccount extends Account {
    // Extra savings state. Callers with an Account variable cannot
    // call ratePercent(); the declared type Account does not
    // publish that method.
    private final int ratePercent;

    // Build the Account part first, then store the rate.
    public SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    // Savings-only query. Legal on a SavingsAccount variable.
    // Illegal on an Account variable, even if that variable
    // currently refers to a savings object.
    public int ratePercent() {
        return ratePercent;
    }

    // Same signature as Account.label. When the runtime type is
    // SavingsAccount, this body runs even if the variable type
    // is Account.
    public String label() {
        return super.label() + ":savings:" + ratePercent;
    }
}
