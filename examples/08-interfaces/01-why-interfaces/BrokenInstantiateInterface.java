/**
 * Compile-fail demonstration: an interface cannot be constructed.
 *
 * Payable is a contract. There is no Payable object to create with new.
 *
 * Expected: javac reports that Payable is abstract; cannot be instantiated.
 */
public class BrokenInstantiateInterface {
    public static void main(String[] args) {
        Payable payment = new Payable();
        System.out.println(payment.kind());
    }
}

interface Payable {
    String kind();

    int amount();
}
