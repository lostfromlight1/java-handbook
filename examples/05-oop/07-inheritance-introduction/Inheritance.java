/**
 * Inheritance introduction for Module 05 Chapter 07.
 *
 * Inheritance models an is-a relationship. A SavingsAccount is an
 * Account: it can deposit and report a balance, and it also adds
 * interest. extends is the Java form used here. Full extends
 * mechanics wait for Module 07.
 *
 * Compile and run:
 *   javac Inheritance.java
 *   java Inheritance
 *
 * Target: Java 21.
 */
public class Inheritance {

    public static void main(String[] args) {
        Account checking = new Account("Ada", 100);
        SavingsAccount savings = new SavingsAccount("Lin", 200, 10);

        // Both objects can receive Account operations. A savings
        // account is an account, so deposit and balance still apply.
        checking.deposit(25);
        savings.deposit(50);
        System.out.println("checking=" + checking.balance());
        System.out.println("savingsAfterDeposit=" + savings.balance());

        // addInterest is a savings operation. Checking accounts
        // in this teaching model do not have that method.
        savings.addInterest();
        System.out.println("savingsAfterInterest=" + savings.balance());

        // Each type can publish a label. The savings label uses
        // the Account label and then adds the word savings.
        System.out.println("checkingLabel=" + checking.label());
        System.out.println("savingsLabel=" + savings.label());

        // A SavingsAccount object can be stored in an Account
        // variable, because a savings account is an account.
        // Chapter 08 uses that fact for polymorphism.
        Account asAccount = savings;
        System.out.println("asAccountBalance=" + asAccount.balance());
        System.out.println("sameObject=" + (asAccount == savings));
    }
}

class Account {
    // Superclass for ordinary accounts. Fields stay private so
    // subclasses and callers use the public surface.
    private final String owner;
    private int cents;

    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String owner() {
        return owner;
    }

    public int balance() {
        return cents;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }

    public String label() {
        return owner + ":" + cents;
    }
}

class SavingsAccount extends Account {
    // Extra state that ordinary accounts in this model do not have.
    private final int ratePercent;

    // The subclass constructor first builds the Account part
    // with super(owner, cents), then stores the interest rate.
    public SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    // Uses the inherited public surface. cents stays private in
    // Account, so this method cannot name cents directly.
    public void addInterest() {
        int interest = balance() * ratePercent / 100;
        deposit(interest);
    }

    // Same signature as Account.label. The savings version asks
    // the Account version for the owner:cents text, then adds a tag.
    public String label() {
        return super.label() + ":savings";
    }
}
