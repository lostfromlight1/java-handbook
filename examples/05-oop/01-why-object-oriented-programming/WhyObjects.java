/**
 * Why objects exist, for Module 05 Chapter 01.
 *
 * The same two accounts are modeled twice.
 *
 * First, names and balances live in parallel arrays. A static helper
 * must receive the arrays and an index, because the data and the
 * operation are stored separately.
 *
 * Second, each Account object keeps its own name and balance, and
 * deposit is an instance method on that object. The caller names
 * the account, and the account uses its own state.
 *
 * Compile and run:
 *   javac WhyObjects.java
 *   java WhyObjects
 *
 * Target: Java 21.
 */
public class WhyObjects {

    // Static helper: the balances live outside the method. The
    // caller must pass the array and the index of the account.
    // If the index and the name array ever drift apart, this
    // method cannot notice.
    static void deposit(int[] balances, int index, int cents) {
        balances[index] = balances[index] + cents;
    }

    public static void main(String[] args) {
        // Parallel arrays: names[i] and balances[i] are meant to
        // describe the same account. Nothing in the language ties
        // those two slots together except the shared index.
        String[] names = {"Ada", "Lin"};
        int[] balances = {100, 40};

        deposit(balances, 0, 25);
        System.out.println("arrayAda=" + names[0] + ":" + balances[0]);
        System.out.println("arrayLin=" + names[1] + ":" + balances[1]);

        // Two Account objects. Each object holds its own name and
        // balance. new creates the object and runs the constructor.
        Account ada = new Account("Ada", 100);
        Account lin = new Account("Lin", 40);

        // Instance call: ada is the receiver. deposit uses ada's
        // balance, so the caller does not pass an index.
        ada.deposit(25);
        System.out.println("objectAda=" + ada.label());
        System.out.println("objectLin=" + lin.label());

        // Math.max is a static helper that needs no account object.
        // A pure calculation can stay a static method.
        System.out.println("larger=" + Math.max(ada.balance(), lin.balance()));
    }
}

// One account: state (owner and cents) plus behavior (deposit,
// balance, label). The fields are visible in this chapter so the
// structure is easy to see. Chapter 05 hides fields.
class Account {
    String owner;
    int cents;

    // Constructor: prepares a new Account with a starting owner
    // and balance. this.owner is the field of the object being built.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Command: changes this account's balance.
    void deposit(int amount) {
        cents = cents + amount;
    }

    // Query: returns this account's balance and leaves it unchanged.
    int balance() {
        return cents;
    }

    // Query: builds a printable owner:cents label from this
    // account's current state. It does not change the account.
    String label() {
        return owner + ":" + cents;
    }
}
