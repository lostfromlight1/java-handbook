/**
 * Compile-fail demonstration: implements does not allow a second
 * superclass.
 *
 * Expected: javac reports '{' expected after the second class name
 * in the extends clause.
 */
public class BrokenSecondExtends {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

class Payment {
}

class ReceiptSource {
}

class CardPayment extends Payment, ReceiptSource implements Payable {
}

interface Payable {
    String kind();
}
