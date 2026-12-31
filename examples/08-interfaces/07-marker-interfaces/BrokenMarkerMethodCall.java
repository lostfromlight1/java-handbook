/**
 * Compile-fail demonstration: a marker interface declares no methods,
 * so a marker-typed variable cannot call a payment operation.
 *
 * Expected: javac reports that amount() cannot be found on Audited.
 */
public class BrokenMarkerMethodCall {
    public static void main(String[] args) {
        Audited audited = new CardPayment("Ada", 250);
        System.out.println(audited.amount());
    }
}

interface Payable {
    String kind();

    int amount();
}

interface Audited {
}

class CardPayment implements Payable, Audited {
    private final String owner;
    private final int cents;

    CardPayment(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String kind() {
        return "card:" + owner;
    }

    public int amount() {
        return cents;
    }
}
