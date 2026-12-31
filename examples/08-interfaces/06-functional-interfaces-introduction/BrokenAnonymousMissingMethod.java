/**
 * Compile-fail demonstration: an anonymous implementor must supply
 * the functional interface's abstract method.
 *
 * Expected: javac reports that the anonymous class is not abstract
 * and does not override accept(int).
 */
public class BrokenAnonymousMissingMethod {
    public static void main(String[] args) {
        PaymentRule rule = new PaymentRule() {
        };
        System.out.println(rule.accept(10));
    }
}

interface PaymentRule {
    boolean accept(int cents);
}
