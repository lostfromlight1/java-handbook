/**
 * Compile-fail demonstration: an interface field is a constant.
 *
 * Payable.CURRENCY is implicitly public, static, and final.
 *
 * Expected: javac reports that CURRENCY cannot be assigned because
 * it is final.
 */
public class BrokenAssignInterfaceConstant {
    public static void main(String[] args) {
        Payable.CURRENCY = "EUR";
    }
}

interface Payable {
    String CURRENCY = "USD";

    String kind();
}
