/**
 * Compile-fail demonstration: @FunctionalInterface rejects an
 * interface with two abstract methods.
 *
 * Expected: javac reports that PaymentRule is not a functional
 * interface; multiple non-overriding abstract methods found.
 */
public class BrokenTwoAbstractMethods {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

@FunctionalInterface
interface PaymentRule {
    boolean accept(int cents);

    String label();
}
