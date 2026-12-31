/**
 * Interfaces versus abstract classes for Module 08 Chapter 08.
 *
 * An abstract class shares state and a partial implementation in one
 * hierarchy. An interface names a capability that unrelated classes
 * can implement. A class can use both: extend the abstract class and
 * implement an extra interface.
 *
 * Compile and run:
 *   javac InterfacesVsAbstract.java
 *   java InterfacesVsAbstract
 *
 * Target: Java 21.
 */
public class InterfacesVsAbstract {

    public static void main(String[] args) {
        System.out.println("-- abstract class shares state --");
        Account savings = new SavingsAccount("Lin", 200, 10);
        Account checking = new CheckingAccount("Ada", 125);
        System.out.println("savingsLabel=" + savings.label());
        System.out.println("checkingLabel=" + checking.label());

        System.out.println("-- interface shares a capability --");
        Printable card = new CardSlip("Sam", 40);
        Printable receipt = savings;
        System.out.println("cardPrint=" + card.printLine());
        System.out.println("savingsPrint=" + receipt.printLine());

        System.out.println("-- both tools together --");
        SavingsAccount audited = new SavingsAccount("Bea", 90, 5);
        System.out.println("bothLabel=" + audited.label());
        System.out.println("bothPrint=" + audited.printLine());
    }
}

// Abstract class: one hierarchy, shared fields, constructor, and a
// template label(). Subclasses supply kind().
abstract class Account implements Printable {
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

    @Override
    public String printLine() {
        return "print:" + label();
    }
}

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

// Interface: a capability. CardSlip is not an Account.
interface Printable {
    String printLine();
}

final class CardSlip implements Printable {
    private final String owner;
    private final int cents;

    CardSlip(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public String printLine() {
        return "print:card:" + owner + ":" + cents;
    }
}
