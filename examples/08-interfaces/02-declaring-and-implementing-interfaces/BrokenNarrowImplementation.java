/**
 * Compile-fail demonstration: an implementing method cannot reduce
 * the visibility of an interface method.
 *
 * Payable.kind() is public. CardPayment tries to implement it with
 * no access modifier.
 *
 * Expected: javac reports that kind() in CardPayment cannot implement
 * kind() in Payable, because attempting to assign weaker access
 * privileges was public.
 */
public class BrokenNarrowImplementation {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Payable {
    String kind();
}

class CardPayment implements Payable {
    @Override
    String kind() {
        return "card";
    }
}
