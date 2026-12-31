/**
 * Static and private interface methods for Module 08 Chapter 05.
 *
 * A static interface method is a helper called on the interface name.
 * Implementors do not inherit it. Private methods share code inside
 * the interface and stay hidden from implementors and callers.
 *
 * Compile and run:
 *   javac StaticPrivateMethods.java
 *   java StaticPrivateMethods
 *
 * Target: Java 21.
 */
public class StaticPrivateMethods {

    public static void main(String[] args) {
        System.out.println("-- static helper --");
        Payable card = Payable.card("Ada", 250);
        System.out.println("cardKind=" + card.kind());
        System.out.println("cardReceipt=" + card.receipt());
        System.out.println("currency=" + Payable.currency());

        System.out.println("-- default uses private helper --");
        Payable cash = new CashPayment("Lin", 80);
        System.out.println("cashReceipt=" + cash.receipt());
        System.out.println("cashAudit=" + cash.auditLine());
    }
}

interface Payable {
    String CURRENCY = "USD";

    String kind();

    int amount();

    // Static helper. Callers write Payable.card(...), not card.card(...).
    static Payable card(String owner, int cents) {
        return new CardPayment(owner, cents);
    }

    static String currency() {
        return CURRENCY;
    }

    default String receipt() {
        return format(kind(), amount());
    }

    default String auditLine() {
        return "audit:" + format(kind(), amount());
    }

    // Private instance helper. Default methods may call it.
    // Implementors and outside callers cannot.
    private String format(String kind, int amount) {
        return kind + ":" + amount + ":" + currency();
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
}
