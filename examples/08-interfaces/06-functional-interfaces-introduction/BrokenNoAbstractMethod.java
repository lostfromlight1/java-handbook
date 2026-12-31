/**
 * Compile-fail demonstration: @FunctionalInterface requires one
 * abstract method.
 *
 * Expected: javac reports that MarkerRule is not a functional
 * interface; no abstract method found.
 */
public class BrokenNoAbstractMethod {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

@FunctionalInterface
interface MarkerRule {
    default boolean accept(int cents) {
        return cents > 0;
    }
}
