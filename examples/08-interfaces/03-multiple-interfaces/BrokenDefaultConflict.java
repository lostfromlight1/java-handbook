/**
 * Compile-fail preview: two inherited default methods with the same
 * signature conflict unless the class overrides the method.
 *
 * Default methods are taught in Chapter 04. This file only shows the
 * conflict that multiple interfaces can create.
 *
 * Expected: javac reports that CardPayment inherits unrelated
 * defaults for label() from types Left and Right.
 */
public class BrokenDefaultConflict {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Left {
    default String label() {
        return "left";
    }
}

interface Right {
    default String label() {
        return "right";
    }
}

class CardPayment implements Left, Right {
}
