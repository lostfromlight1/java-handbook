/**
 * Compile-fail demonstration: a default method needs a body.
 *
 * Expected: javac reports that default methods must have a body,
 * or a similar missing-body error for receipt().
 */
public class BrokenDefaultWithoutBody {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Payable {
    default String receipt();
}
