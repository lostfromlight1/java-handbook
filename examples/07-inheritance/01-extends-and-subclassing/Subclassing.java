/**
 * extends and subclassing for Module 07 Chapter 01.
 *
 * A subclass declared with extends inherits the accessible members
 * of its superclass. A subclass object is also a superclass object,
 * so it can be stored in a superclass variable. Members declared
 * only by the subclass are not available through that variable
 * until the reference is cast back.
 *
 * Compile and run:
 *   javac Subclassing.java
 *   java Subclassing
 *
 * Target: Java 21.
 */
public class Subclassing {

    public static void main(String[] args) {
        // A SavingsAccount is built from Account state plus a rate.
        SavingsAccount savings = new SavingsAccount("Lin", 200, 10);

        // owner, balance, and deposit are inherited from Account.
        // ratePercent and addInterest are declared by SavingsAccount.
        System.out.println("owner=" + savings.owner());
        System.out.println("balance=" + savings.balance());
        System.out.println("rate=" + savings.ratePercent());

        // deposit runs Account's method on the savings object.
        savings.deposit(50);
        System.out.println("afterDeposit=" + savings.balance());

        // addInterest uses the inherited deposit method.
        savings.addInterest();
        System.out.println("afterInterest=" + savings.balance());

        // A subclass object is a superclass object. The variable
        // type Account still allows only Account's members.
        Account asAccount = savings;
        System.out.println("asAccountBalance=" + asAccount.balance());
        System.out.println("sameObject=" + (asAccount == savings));

        // instanceof asks whether the object is a SavingsAccount.
        // The cast then lets the code call ratePercent.
        if (asAccount instanceof SavingsAccount) {
            SavingsAccount again = (SavingsAccount) asAccount;
            System.out.println("castRate=" + again.ratePercent());
        }

        // A plain Account is not a SavingsAccount.
        Account checking = new Account("Ada", 125);
        System.out.println("checkingIsSavings=" + (checking instanceof SavingsAccount));
        System.out.println("savingsIsAccount=" + (savings instanceof Account));

        // PremiumSavingsAccount extends SavingsAccount, so it is also
        // an Account. Inheritance is transitive.
        PremiumSavingsAccount premium = new PremiumSavingsAccount("Sam", 1000, 5, 20);
        System.out.println("premiumRate=" + premium.ratePercent());
        System.out.println("bonus=" + premium.bonus());
        Account premiumAsAccount = premium;
        System.out.println("premiumBalance=" + premiumAsAccount.balance());
    }
}

// Superclass. Its private fields are part of every Account object,
// including subclass objects, but subclass code cannot name them.
class Account {
    // Private state stays inside Account.
    private final String owner;
    private int cents;

    // Every Account, including a subclass instance, starts here.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Inherited query.
    String owner() {
        return owner;
    }

    // Inherited query. Subclasses use this instead of the private field.
    int balance() {
        return cents;
    }

    // Inherited command. A non-positive amount leaves the balance unchanged.
    boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }
}

// Direct subclass of Account. It inherits Account's accessible members
// and adds a rate.
class SavingsAccount extends Account {
    // Extra state that belongs only to savings accounts.
    private final int ratePercent;

    // super(owner, cents) builds the Account part first.
    // Chapter 02 explains superclass constructor calls in depth.
    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    // New query. Code that holds only an Account reference cannot call this.
    int ratePercent() {
        return ratePercent;
    }

    // Uses inherited methods because cents itself is private in Account.
    void addInterest() {
        int interest = balance() * ratePercent / 100;
        deposit(interest);
    }
}

// Subclass of SavingsAccount. It inherits from both SavingsAccount and Account.
class PremiumSavingsAccount extends SavingsAccount {
    // Extra premium state.
    private final int bonus;

    // The SavingsAccount constructor needs owner, cents, and rate.
    PremiumSavingsAccount(String owner, int cents, int ratePercent, int bonus) {
        super(owner, cents, ratePercent);
        this.bonus = bonus;
    }

    // New query declared only on the premium subclass.
    int bonus() {
        return bonus;
    }
}
