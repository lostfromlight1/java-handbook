/**
 * Default methods for Module 08 Chapter 04.
 *
 * A default method gives an interface a body. Implementors may keep
 * that body or override it. A class method wins over an interface
 * default. A more specific interface default wins over a parent
 * default. Interface.super selects one inherited default.
 *
 * Compile and run:
 *   javac DefaultMethods.java
 *   java DefaultMethods
 *
 * Target: Java 21.
 */
public class DefaultMethods {

    public static void main(String[] args) {
        System.out.println("-- inherited default --");
        Payable card = new CardPayment("Ada", 250);
        System.out.println("cardReceipt=" + card.receipt());

        System.out.println("-- class override --");
        Payable cash = new CashPayment("Lin", 80);
        System.out.println("cashReceipt=" + cash.receipt());

        System.out.println("-- more specific interface --");
        Payable audited = new AuditedCard("Sam", 40);
        System.out.println("auditedReceipt=" + audited.receipt());

        System.out.println("-- class wins over default --");
        Payable described = new DescribedCard("Bea", 15);
        System.out.println("describedReceipt=" + described.receipt());

        System.out.println("-- Interface.super --");
        Payable chosen = new ChosenCard("Ned", 10);
        System.out.println("chosenReceipt=" + chosen.receipt());
    }
}

interface Payable {
    String kind();

    int amount();

    // Added later so existing implementors still compile.
    default String receipt() {
        return kind() + ":" + amount();
    }
}

class CardPayment implements Payable {
    private final String owner;
    private final int cents;

    CardPayment(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public String kind() {
        return "card:" + owner;
    }

    @Override
    public int amount() {
        return cents;
    }
}

class CashPayment implements Payable {
    private final String owner;
    private final int cents;

    CashPayment(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public String kind() {
        return "cash:" + owner;
    }

    @Override
    public int amount() {
        return cents;
    }

    @Override
    public String receipt() {
        return "cash-receipt:" + owner + ":" + cents;
    }
}

interface AuditablePayable extends Payable {
    @Override
    default String receipt() {
        return "audit:" + kind() + ":" + amount();
    }
}

class AuditedCard implements AuditablePayable {
    private final String owner;
    private final int cents;

    AuditedCard(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public String kind() {
        return "card:" + owner;
    }

    @Override
    public int amount() {
        return cents;
    }
}

class ReceiptBase {
    public String receipt() {
        return "class-receipt";
    }
}

class DescribedCard extends ReceiptBase implements Payable {
    private final String owner;
    private final int cents;

    DescribedCard(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public String kind() {
        return "card:" + owner;
    }

    @Override
    public int amount() {
        return cents;
    }
}

interface LeftReceipt {
    default String receipt() {
        return "left";
    }
}

interface RightReceipt {
    default String receipt() {
        return "right";
    }
}

class ChosenCard implements Payable, LeftReceipt, RightReceipt {
    private final String owner;
    private final int cents;

    ChosenCard(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public String kind() {
        return "card:" + owner;
    }

    @Override
    public int amount() {
        return cents;
    }

    @Override
    public String receipt() {
        return LeftReceipt.super.receipt();
    }
}
