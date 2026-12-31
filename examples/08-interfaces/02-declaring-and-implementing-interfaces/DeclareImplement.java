/**
 * Declaring and implementing interfaces for Module 08 Chapter 02.
 *
 * An interface declaration names a contract. A class implements that
 * contract with public methods. Interface fields are constants.
 * An interface can extend another interface. A sealed interface names
 * its permitted implementors.
 *
 * Compile and run:
 *   javac DeclareImplement.java
 *   java DeclareImplement
 *
 * Target: Java 21.
 */
public class DeclareImplement {

    public static void main(String[] args) {
        System.out.println("-- implement a declared contract --");
        Payable card = new CardPayment("Ada", 250);
        System.out.println("cardKind=" + card.kind());
        System.out.println("cardAmount=" + card.amount());
        System.out.println("currency=" + Payable.CURRENCY);

        System.out.println("-- interface inheritance --");
        // AuditablePayment extends Payable, so an implementor must
        // supply both the payment methods and auditId().
        AuditablePayment audited = new AuditedCard("Lin", 80, "aud-9");
        System.out.println("auditKind=" + audited.kind());
        System.out.println("auditId=" + audited.auditId());
        Payable asPayable = audited;
        System.out.println("asPayableAmount=" + asPayable.amount());

        System.out.println("-- abstract class as partial implementor --");
        Payable pending = new PendingCard("Sam", 40);
        System.out.println("pendingKind=" + pending.kind());
        System.out.println("pendingAmount=" + pending.amount());

        System.out.println("-- sealed interface --");
        Result approved = new Approved("pay-17");
        Result declined = new Declined("limit");
        System.out.println("approved=" + describe(approved));
        System.out.println("declined=" + describe(declined));
    }

    static String describe(Result result) {
        return switch (result) {
            case Approved approved -> "approved:" + approved.token();
            case Declined declined -> "declined:" + declined.reason();
        };
    }
}

// Interface declaration. Methods with no body are public and abstract.
// CURRENCY is a constant: public, static, and final.
interface Payable {
    String CURRENCY = "USD";

    String kind();

    int amount();
}

class CardPayment implements Payable {
    private final String owner;
    private final int cents;

    CardPayment(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // The implementing methods must be public. A package-private
    // method would not satisfy the contract.
    @Override
    public String kind() {
        return "card:" + owner;
    }

    @Override
    public int amount() {
        return cents;
    }
}

// An interface can extend another interface. AuditablePayment
// inherits kind() and amount() and adds auditId().
interface AuditablePayment extends Payable {
    String auditId();
}

class AuditedCard implements AuditablePayment {
    private final String owner;
    private final int cents;
    private final String auditId;

    AuditedCard(String owner, int cents, String auditId) {
        this.owner = owner;
        this.cents = cents;
        this.auditId = auditId;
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
    public String auditId() {
        return auditId;
    }
}

// An abstract class may implement an interface and leave some
// methods unfinished. A concrete subclass completes the type.
abstract class AbstractCard implements Payable {
    private final String owner;
    private final int cents;

    AbstractCard(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public int amount() {
        return cents;
    }

    String owner() {
        return owner;
    }
}

final class PendingCard extends AbstractCard {
    PendingCard(String owner, int cents) {
        super(owner, cents);
    }

    @Override
    public String kind() {
        return "pending:" + owner();
    }
}

// Sealed interface: only Approved and Declined may implement it
// directly. Each permitted class is final in this demo.
sealed interface Result permits Approved, Declined {
}

final class Approved implements Result {
    private final String token;

    Approved(String token) {
        this.token = token;
    }

    String token() {
        return token;
    }
}

final class Declined implements Result {
    private final String reason;

    Declined(String reason) {
        this.reason = reason;
    }

    String reason() {
        return reason;
    }
}
