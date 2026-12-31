/**
 * Compile-fail demonstration: the return type is not part of a method
 * signature. count() returning int and count() returning String are
 * the same signature, count(). An interface cannot declare both.
 *
 * Expected: javac reports that count() is already defined in Desk.
 */
public class BrokenReturnTypeOverload {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Desk {
    int count();

    // Same name and no parameters: this is the same signature as
    // int count(), even though the return type differs.
    String count();
}
