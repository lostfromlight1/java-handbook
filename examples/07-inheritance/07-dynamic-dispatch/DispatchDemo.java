/**
 * Dynamic dispatch for Module 07 Chapter 07.
 *
 * The compiler chooses a method signature from the declared type and
 * the argument types. For an ordinary instance call, the runtime class
 * of the receiver chooses the override body. super and private calls
 * skip that override search. static calls do not use the object.
 *
 * A null instance receiver still evaluates arguments, then throws
 * NullPointerException.
 *
 * Compile and run:
 *   javac DispatchDemo.java
 *   java DispatchDemo
 *
 * Target: Java 21.
 */
public class DispatchDemo {

    public static void main(String[] args) {
        System.out.println("-- virtual dispatch --");
        Account plain = new Account("Ada", 125);
        Account savings = new SavingsAccount("Lin", 200, 10);
        // Both variables have declared type Account. The bodies differ
        // because the runtime classes differ.
        System.out.println("plainLabel=" + plain.label());
        System.out.println("savingsLabel=" + savings.label());
        printLabel("helper", savings);

        System.out.println("-- super and cast --");
        SavingsAccount concrete = (SavingsAccount) savings;
        System.out.println("superLabel=" + concrete.accountLabel());
        // A cast to Account does not select Account.label().
        System.out.println("castLabel=" + ((Account) concrete).label());

        System.out.println("-- not virtual --");
        // static selection uses the declared type Account.
        System.out.println("staticGreeting=" + savings.greeting());
        System.out.println("classGreeting=" + SavingsAccount.greeting());
        // stampedLabel calls Account's private stamp().
        System.out.println("stamped=" + savings.stampedLabel());

        System.out.println("-- null receiver --");
        Account missing = null;
        try {
            // The argument is evaluated before the null check.
            missing.label(trace("arg"));
            System.out.println("nullCall=no-exception");
        } catch (NullPointerException ex) {
            System.out.println("nullCall=NullPointerException");
        }
    }

    static void printLabel(String tag, Account account) {
        System.out.println(tag + "=" + account.label());
    }

    static String trace(String label) {
        System.out.println(label);
        return label;
    }
}

class Account {
    private final String owner;
    private final int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Open instance method. Runtime dispatch can select an override.
    String label() {
        return owner + ":" + cents;
    }

    // Overload used only to show that arguments run before a null check.
    String label(String prefix) {
        return prefix + ":" + label();
    }

    static String greeting() {
        return "account-desk";
    }

    private String stamp() {
        return "account-stamp";
    }

    String stampedLabel() {
        return stamp() + ":" + label();
    }
}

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

    String accountLabel() {
        return super.label();
    }

    static String greeting() {
        return "savings-desk";
    }
}
