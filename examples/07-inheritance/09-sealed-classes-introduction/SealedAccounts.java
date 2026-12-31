/**
 * Sealed classes introduction for Module 07 Chapter 09.
 *
 * A sealed class names its direct subclasses. Those subclasses must be
 * final, sealed, or non-sealed. Callers can then treat the hierarchy as
 * a closed set of kinds.
 *
 * Compile and run:
 *   javac SealedAccounts.java
 *   java SealedAccounts
 *
 * Target: Java 21.
 */
public class SealedAccounts {

    public static void main(String[] args) {
        System.out.println("-- closed kinds --");
        Account savings = new SavingsAccount("Lin", 200, 10);
        Account checking = new CheckingAccount("Ada", 125);
        System.out.println("savingsKind=" + savings.kind());
        System.out.println("checkingKind=" + checking.kind());
        System.out.println("savingsLabel=" + describe(savings));
        System.out.println("checkingLabel=" + describe(checking));

        System.out.println("-- non-sealed branch --");
        // OpenAccount is non-sealed, so ExtraAccount may extend it.
        Account extra = new ExtraAccount("Sam", 50);
        System.out.println("extraKind=" + extra.kind());
        System.out.println("extraLabel=" + describe(extra));
    }

    // The sealed set is Account's direct subclasses. A switch that
    // covers those direct kinds is exhaustive for this hierarchy.
    static String describe(Account account) {
        return switch (account) {
            case SavingsAccount savings -> savings.label();
            case CheckingAccount checking -> checking.label();
            case OpenAccount open -> open.label();
        };
    }
}

// Sealed abstract account. Only the permitted classes may extend it
// directly. The class is abstract because kind() is incomplete.
sealed abstract class Account permits SavingsAccount, CheckingAccount, OpenAccount {
    private final String owner;
    private final int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    String owner() {
        return owner;
    }

    int balance() {
        return cents;
    }

    abstract String kind();

    String label() {
        return owner + ":" + cents + ":" + kind();
    }
}

// final leaf: no further subclasses.
final class SavingsAccount extends Account {
    private final int ratePercent;

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    @Override
    String kind() {
        return "savings:" + ratePercent;
    }
}

final class CheckingAccount extends Account {
    CheckingAccount(String owner, int cents) {
        super(owner, cents);
    }

    @Override
    String kind() {
        return "checking";
    }
}

// non-sealed: this permitted subclass reopens extension.
non-sealed class OpenAccount extends Account {
    OpenAccount(String owner, int cents) {
        super(owner, cents);
    }

    @Override
    String kind() {
        return "open";
    }
}

// Legal because OpenAccount is non-sealed. ExtraAccount is not a
// direct subclass of Account.
final class ExtraAccount extends OpenAccount {
    ExtraAccount(String owner, int cents) {
        super(owner, cents);
    }

    @Override
    String kind() {
        return "extra";
    }
}
