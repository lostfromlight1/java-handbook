/**
 * Marker interfaces for Module 08 Chapter 07.
 *
 * A marker interface declares no methods. Implementing it tags the
 * type. Callers can test the tag with instanceof. The marker is also
 * a type, so a method can require it.
 *
 * Compile and run:
 *   javac MarkerInterfaces.java
 *   java MarkerInterfaces
 *
 * Target: Java 21.
 */
public class MarkerInterfaces {

    public static void main(String[] args) {
        CardPayment card = new CardPayment("Ada", 250);
        CashPayment cash = new CashPayment("Lin", 80);

        System.out.println("-- instanceof on a marker --");
        System.out.println("cardAudited=" + (card instanceof Audited));
        System.out.println("cashAudited=" + (cash instanceof Audited));

        System.out.println("-- marker checked before extra handling --");
        System.out.println("cardAudit=" + auditLabel(card));
        System.out.println("cashAudit=" + auditLabel(cash));
    }

    // The marker adds no methods. The payment operations still come
    // from Payable. instanceof asks whether this object also carries
    // the Audited tag.
    static String auditLabel(Payable payment) {
        if (payment instanceof Audited) {
            return "audited:" + payment.kind() + ":" + payment.amount();
        }
        return "plain:" + payment.kind();
    }
}

interface Payable {
    String kind();

    int amount();
}

// Marker: no methods. Implementing it is the whole claim.
interface Audited {
}

class CardPayment implements Payable, Audited {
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
}
