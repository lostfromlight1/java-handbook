/**
 * Abstract classes and partial implementation for Module 07 Chapter 05.
 *
 * An abstract class can hold shared state and concrete methods, and it
 * can leave some methods for subclasses to complete. A concrete subclass
 * must implement every inherited abstract method. The abstract class
 * itself cannot be instantiated with new.
 *
 * Compile and run:
 *   javac AbstractAccounts.java
 *   java AbstractAccounts
 *
 * Target: Java 21.
 */
public class AbstractAccounts {

    public static void main(String[] args) {
        System.out.println("-- concrete subclasses --");
        // Account is abstract, so the variables hold subclass objects.
        Account savings = new SavingsAccount("Lin", 200, 10);
        Account checking = new CheckingAccount("Ada", 125);
        System.out.println("savingsKind=" + savings.kind());
        System.out.println("checkingKind=" + checking.kind());
        System.out.println("savingsLabel=" + savings.label());
        System.out.println("checkingLabel=" + checking.label());

        System.out.println("-- template method --");
        // statement() is concrete and final on Account. It calls kind()
        // and label(), so each subclass still shapes the printed line.
        System.out.println("savingsStatement=" + savings.statement());
        System.out.println("checkingStatement=" + checking.statement());

        System.out.println("-- abstract subclass --");
        // PremiumAccount is still abstract. VipAccount completes kind().
        Account vip = new VipAccount("Sam", 1000, 5);
        System.out.println("vipKind=" + vip.kind());
        System.out.println("vipLabel=" + vip.label());
        System.out.println("vipStatement=" + vip.statement());
    }
}

// Incomplete account type. It stores owner and balance, prints a label,
// and requires each concrete subclass to supply kind().
abstract class Account {
    private final String owner;
    private int cents;

    // Abstract classes still have constructors. A subclass constructor
    // chains here with super(...).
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

    // Abstract method: signature only. A concrete subclass must implement it.
    abstract String kind();

    // Concrete method shared by every account.
    String label() {
        return owner + ":" + cents + ":" + kind();
    }

    // Template method: the algorithm stays here. The abstract kind()
    // call and the overridable label() call follow the runtime type.
    final String statement() {
        return "statement:" + kind() + ":" + label();
    }
}

class SavingsAccount extends Account {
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

class CheckingAccount extends Account {
    CheckingAccount(String owner, int cents) {
        super(owner, cents);
    }

    @Override
    String kind() {
        return "checking";
    }
}

// Still abstract: it inherits unimplemented kind() from Account and
// adds unimplemented fee(). A concrete subclass must implement both.
abstract class PremiumAccount extends Account {
    PremiumAccount(String owner, int cents) {
        super(owner, cents);
    }

    abstract int fee();
}

class VipAccount extends PremiumAccount {
    private final int fee;

    VipAccount(String owner, int cents, int fee) {
        super(owner, cents);
        this.fee = fee;
    }

    @Override
    String kind() {
        return "vip";
    }

    @Override
    int fee() {
        return fee;
    }

    @Override
    String label() {
        return super.label() + ":fee:" + fee();
    }
}
