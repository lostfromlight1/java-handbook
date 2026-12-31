/**
 * Compile-fail demonstration: an implementing method must return a
 * type that is substitutable for the interface return type. ReceiptDesk
 * promises ReceiptView. TextDesk tries to return String.
 *
 * Expected: javac reports that issue in TextDesk cannot implement
 * issue in ReceiptDesk because the return types are incompatible.
 */
public class BrokenIncompatibleReturn {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface ReceiptView {
    String line();
}

interface ReceiptDesk {
    ReceiptView issue();
}

class TextDesk implements ReceiptDesk {
    // String is not a ReceiptView, so this return type cannot stand
    // in for the contract's ReceiptView.
    public String issue() {
        return "receipt:card:250";
    }
}
