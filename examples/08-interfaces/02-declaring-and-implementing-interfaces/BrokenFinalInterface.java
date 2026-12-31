/**
 * Compile-fail demonstration: an interface cannot be final.
 *
 * Sealed is the modifier that closes an interface. final is illegal
 * on an interface declaration.
 *
 * Expected: javac reports illegal combination of modifiers:
 * interface and final.
 */
public class BrokenFinalInterface {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

final interface Result {
}
