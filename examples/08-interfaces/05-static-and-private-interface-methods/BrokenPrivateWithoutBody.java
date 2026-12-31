/**
 * Compile-fail demonstration: a private interface method needs a body.
 *
 * Expected: javac reports a missing method body for format().
 */
public class BrokenPrivateWithoutBody {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Payable {
    private String format(String kind, int amount);
}
