/**
 * Encapsulation introduction for Module 05 Chapter 05.
 *
 * Encapsulation hides an object's representation and exposes a
 * public surface of methods. Callers deposit and read a balance
 * through those methods. They cannot write the cents field
 * directly, so the account can refuse a non-positive deposit.
 *
 * Compile and run:
 *   javac Encapsulation.java
 *   java Encapsulation
 *
 * Target: Java 21.
 */
public class Encapsulation {

    public static void main(String[] args) {
        Account ada = new Account("Ada", 100);

        // Public queries: callers read state through methods.
        System.out.println("owner=" + ada.owner());
        System.out.println("start=" + ada.balance());

        // Public command: a positive deposit is accepted.
        boolean first = ada.deposit(25);
        System.out.println("deposit25=" + first);
        System.out.println("after25=" + ada.balance());

        // The same public command refuses a non-positive amount.
        // The hidden cents field stays unchanged.
        boolean zero = ada.deposit(0);
        boolean negative = ada.deposit(-10);
        System.out.println("deposit0=" + zero);
        System.out.println("depositNeg=" + negative);
        System.out.println("afterReject=" + ada.balance());

        // A second account still has its own hidden state.
        Account lin = new Account("Lin", 40);
        System.out.println("lin=" + lin.balance());
        System.out.println("adaStill=" + ada.balance());
    }
}

class Account {
    // Private fields: callers outside this class cannot name
    // owner or cents. The representation is hidden.
    private String owner;
    private int cents;

    // Public constructor: the only way for another class to
    // create an Account with a starting owner and balance.
    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Public query: the published way to read the owner.
    public String owner() {
        return owner;
    }

    // Public query: the published way to read the balance.
    public int balance() {
        return cents;
    }

    // Public command: the published way to add money. The
    // method enforces a simple rule: amount must be positive.
    // A rejected deposit returns false and leaves cents alone.
    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }
}
