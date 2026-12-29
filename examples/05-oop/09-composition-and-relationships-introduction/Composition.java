/**
 * Composition and relationships introduction, Module 05 Chapter 09.
 *
 * Composition is a has-a relationship: one object holds another
 * object and uses that object's operations. A Customer has an
 * Account. A StatementPrinter has an Account. Neither printer nor
 * customer is an account, so they do not extend Account.
 *
 * Compile and run:
 *   javac Composition.java
 *   java Composition
 *
 * Target: Java 21.
 */
public class Composition {

    public static void main(String[] args) {
        Account adaAccount = new Account("Ada", 100);
        Customer ada = new Customer("Ada", adaAccount);

        // The customer is not an account. The customer has an
        // account and forwards deposit to that part.
        ada.deposit(25);
        System.out.println("customer=" + ada.name());
        System.out.println("balance=" + ada.balance());

        // The printer also has an account. It uses label() and
        // does not inherit Account.
        StatementPrinter printer = new StatementPrinter(adaAccount);
        System.out.println("statement=" + printer.statement());

        // Two customers can hold two accounts. Each customer
        // changes only the account it holds.
        Account linAccount = new Account("Lin", 40);
        Customer lin = new Customer("Lin", linAccount);
        lin.deposit(10);
        System.out.println("linBalance=" + lin.balance());
        System.out.println("adaStill=" + ada.balance());

        // The same account object can be held by the customer
        // and by the printer. A deposit through the customer is
        // visible to the printer, because both hold one account.
        ada.deposit(5);
        System.out.println("sharedStatement=" + printer.statement());
        System.out.println("sameAccount=" + (ada.account() == adaAccount));
    }
}

class Account {
    // Account remains the type that owns owner and cents.
    private final String owner;
    private int cents;

    // Constructor: store owner and opening cents on this account.
    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Query used by Customer.balance and by callers of the account.
    public int balance() {
        return cents;
    }

    // Command used by Customer.deposit. The money lives here.
    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }

    // Query used by StatementPrinter.statement.
    public String label() {
        return owner + ":" + cents;
    }
}

class Customer {
    // Has-a: a customer has a name and an account. Customer does
    // not extend Account, because a customer is not an account.
    private final String name;
    private final Account account;

    // The customer receives an existing account. Construction
    // does not create a second account.
    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public String name() {
        return name;
    }

    // Forward the command to the held account. The customer
    // does not store a second cents field.
    public boolean deposit(int amount) {
        return account.deposit(amount);
    }

    // Forward the query to the held account.
    public int balance() {
        return account.balance();
    }

    // Teaching query that returns the held account. Production
    // code would think carefully before exposing the part.
    public Account account() {
        return account;
    }
}

class StatementPrinter {
    // Has-a collaborator: the printer uses an account. It is not
    // an account, so it does not extend Account.
    private final Account account;

    public StatementPrinter(Account account) {
        this.account = account;
    }

    // Uses the held account's label. The printer does not store
    // its own copy of owner and cents.
    public String statement() {
        return "Statement " + account.label();
    }
}
