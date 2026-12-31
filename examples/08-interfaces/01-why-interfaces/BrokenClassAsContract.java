/**
 * Compile-fail demonstration: a class cannot extend two classes.
 *
 * Multiple contracts belong on implements. Multiple class inheritance
 * is illegal.
 *
 * Expected: javac reports '{' expected after CardPayment, because a
 * class may name only one superclass.
 */
public class BrokenClassAsContract {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

class Payment {
}

class ReceiptSource {
}

class CardPayment extends Payment, ReceiptSource {
}
