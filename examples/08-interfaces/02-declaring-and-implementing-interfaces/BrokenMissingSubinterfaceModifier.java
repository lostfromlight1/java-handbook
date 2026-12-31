/**
 * Compile-fail demonstration: a direct subinterface of a sealed
 * interface must be sealed or non-sealed.
 *
 * ExtraResult extends Result and declares neither modifier.
 *
 * Expected: javac reports sealed or non-sealed modifiers expected.
 */
public class BrokenMissingSubinterfaceModifier {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

sealed interface Result permits ExtraResult {
}

interface ExtraResult extends Result {
}
