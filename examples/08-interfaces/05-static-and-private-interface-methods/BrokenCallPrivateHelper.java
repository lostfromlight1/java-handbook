/**
 * Compile-fail demonstration: a private interface method is not
 * visible to an implementing class.
 *
 * Expected: javac reports that format(String,int) cannot be found in
 * CardPayment, because the private interface helper is not inherited.
 */
public class BrokenCallPrivateHelper {
    public static void main(String[] args) {
        System.out.println(new CardPayment("Ada", 250).receipt());
    }
}

interface Payable {
    String kind();

    int amount();

    default String receipt() {
        return format(kind(), amount());
    }

    private String format(String kind, int amount) {
        return kind + ":" + amount;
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

    public String receipt() {
        return format(kind(), amount());
    }
}
