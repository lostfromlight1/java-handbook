/**
 * Why interfaces exist for Module 08 Chapter 01.
 *
 * An interface names a contract. Unrelated classes can implement the
 * same contract. Callers then use an interface-typed variable and let
 * dispatch choose the object's methods.
 *
 * Compile and run:
 *   javac WhyInterfaces.java
 *   java WhyInterfaces
 *
 * Target: Java 21.
 */
public class WhyInterfaces {

    public static void main(String[] args) {
        // Two classes share no superclass besides Object. Both can
        // still be used through the Payable contract.
        Payable card = new CardPayment("Ada", 250);
        Payable cash = new CashPayment("Lin", 80);

        System.out.println("-- contract calls --");
        System.out.println("cardKind=" + card.kind());
        System.out.println("cashKind=" + cash.kind());
        System.out.println("cardAmount=" + card.amount());
        System.out.println("cashAmount=" + cash.amount());

        System.out.println("-- one method, two implementations --");
        System.out.println("cardReceipt=" + receipt(card));
        System.out.println("cashReceipt=" + receipt(cash));

        System.out.println("-- multiple implementation --");
        // CardPayment is a payment and also a receipt source. Cash is
        // only a payment in this demo. The extra contract is optional.
        ReceiptSource source = new CardPayment("Sam", 40);
        System.out.println("sourceReceipt=" + source.receipt());
        System.out.println("cashIsReceipt=" + (cash instanceof ReceiptSource));
        System.out.println("cardIsPayable=" + (card instanceof Payable));
    }

    // The parameter type is the contract. Any Payable object is legal.
    static String receipt(Payable payment) {
        return payment.kind() + ":" + payment.amount();
    }
}

// Payable is a contract, not a class. It names the operations a
// payment must offer. It does not store owner or amount fields.
interface Payable {
    String kind();

    int amount();
}

// A second, independent contract. A class may implement both.
interface ReceiptSource {
    String receipt();
}

// CardPayment implements two interfaces. It is not a subclass of
// CashPayment. The shared idea is the contract, not a class hierarchy.
class CardPayment implements Payable, ReceiptSource {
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

// CashPayment implements only Payable. It still works with receipt().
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
