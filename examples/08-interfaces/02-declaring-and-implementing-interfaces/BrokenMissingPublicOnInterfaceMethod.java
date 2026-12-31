/**
 * Compile-fail demonstration: a concrete class that implements an
 * interface must supply every unfinished method.
 *
 * AuditablePayment requires kind(), amount(), and auditId().
 * AuditedCard implements the payment methods and omits auditId().
 *
 * Expected: javac reports that AuditedCard is not abstract and does
 * not override abstract method auditId() in AuditablePayment.
 */
public class BrokenMissingPublicOnInterfaceMethod {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Payable {
    String kind();

    int amount();
}

interface AuditablePayment extends Payable {
    String auditId();
}

class AuditedCard implements AuditablePayment {
    @Override
    public String kind() {
        return "card";
    }

    @Override
    public int amount() {
        return 80;
    }
}
