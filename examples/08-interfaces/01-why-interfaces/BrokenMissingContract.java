/**
 * Compile-fail demonstration: a concrete class must implement every
 * method of the interfaces it names.
 *
 * CashPayment implements Payable but leaves amount() unfinished.
 *
 * Expected: javac reports that CashPayment is not abstract and does
 * not override abstract method amount() in Payable.
 */
public class BrokenMissingContract {
    public static void main(String[] args) {
        Payable cash = new CashPayment("Lin", 80);
        System.out.println(cash.amount());
    }
}

interface Payable {
    String kind();

    int amount();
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
}
