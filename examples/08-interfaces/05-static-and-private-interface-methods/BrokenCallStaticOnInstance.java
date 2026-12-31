/**
 * Compile-fail demonstration: a static interface method is not an
 * instance method and is not inherited by implementors.
 *
 * Expected: javac reports that currency() cannot be found, or that
 * the static method should be called on the interface name.
 */
public class BrokenCallStaticOnInstance {
    public static void main(String[] args) {
        Payable card = Payable.card("Ada", 250);
        System.out.println(card.currency());
    }
}

interface Payable {
    String kind();

    int amount();

    static Payable card(String owner, int cents) {
        return new CardPayment(owner, cents);
    }

    static String currency() {
        return "USD";
    }
}

class CardPayment implements Payable {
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
