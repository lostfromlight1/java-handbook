/**
 * Multiple interfaces for Module 08 Chapter 03.
 *
 * One class can implement several independent contracts. One method
 * body can satisfy the same signature on two interfaces. A class can
 * also extend one superclass and implement interfaces.
 *
 * Compile and run:
 *   javac MultipleInterfaces.java
 *   java MultipleInterfaces
 *
 * Target: Java 21.
 */
public class MultipleInterfaces {

    public static void main(String[] args) {
        System.out.println("-- two contracts, one class --");
        CardPayment card = new CardPayment("Ada", 250);
        Payable payable = card;
        ReceiptSource receipt = card;
        System.out.println("payableKind=" + payable.kind());
        System.out.println("receipt=" + receipt.receipt());

        System.out.println("-- one method, two contracts --");
        // Named.kind() and Payable.kind() share a signature. One
        // public kind() body satisfies both.
        Named named = card;
        System.out.println("namedKind=" + named.kind());
        System.out.println("sameKind=" + named.kind().equals(payable.kind()));

        System.out.println("-- extends plus implements --");
        AuditedCardPayment audited = new AuditedCardPayment("Lin", 80, "aud-9");
        System.out.println("superKind=" + audited.kind());
        System.out.println("auditId=" + audited.auditId());
        System.out.println("auditedReceipt=" + audited.receipt());

        System.out.println("-- interface extending two interfaces --");
        CompletePayment complete = audited;
        System.out.println("completeAmount=" + complete.amount());
        System.out.println("completeAudit=" + complete.auditId());
    }
}

interface Payable {
    String kind();

    int amount();
}

interface ReceiptSource {
    String receipt();
}

// Named is a second contract that happens to use the same kind()
// signature as Payable.
interface Named {
    String kind();
}

interface Auditable {
    String auditId();
}

// An interface may extend several interfaces.
interface CompletePayment extends Payable, Auditable {
}

class CardPayment implements Payable, ReceiptSource, Named {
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

    @Override
    public String receipt() {
        return kind() + ":" + amount();
    }
}

// One direct superclass, plus extra contracts.
class AuditedCardPayment extends CardPayment implements Auditable, CompletePayment {
    private final String auditId;

    AuditedCardPayment(String owner, int cents, String auditId) {
        super(owner, cents);
        this.auditId = auditId;
    }

    @Override
    public String auditId() {
        return auditId;
    }
}
