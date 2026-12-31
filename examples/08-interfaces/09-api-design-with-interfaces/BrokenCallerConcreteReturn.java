/**
 * Compile-fail demonstration: a method that returns ReceiptView gives
 * the caller only the ReceiptView members. paperStock() exists on
 * PaperReceipt and is invisible through the interface type.
 *
 * Expected: javac reports that it cannot find symbol paperStock().
 */
public class BrokenCallerConcreteReturn {
    public static void main(String[] args) {
        ReceiptDesk desk = new PaperReceiptDesk();
        ReceiptView view = desk.issue("card", 250);
        // The runtime object is a PaperReceipt. The compile-time type
        // is ReceiptView, so paperStock() is not a legal call here.
        System.out.println(view.paperStock());
    }
}

interface ReceiptView {
    String line();
}

class PaperReceipt implements ReceiptView {
    public String line() {
        return "receipt:card:250";
    }

    String paperStock() {
        return "white";
    }
}

interface ReceiptDesk {
    ReceiptView issue(String itemName, int cents);
}

class PaperReceiptDesk implements ReceiptDesk {
    public ReceiptView issue(String itemName, int cents) {
        return new PaperReceipt();
    }
}
