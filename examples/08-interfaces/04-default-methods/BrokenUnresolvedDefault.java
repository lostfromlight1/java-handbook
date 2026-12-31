/**
 * Compile-fail demonstration: unrelated default methods conflict
 * unless the class overrides the method.
 *
 * Expected: javac reports that ChosenCard inherits unrelated
 * defaults for receipt() from types LeftReceipt and RightReceipt.
 */
public class BrokenUnresolvedDefault {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface LeftReceipt {
    default String receipt() {
        return "left";
    }
}

interface RightReceipt {
    default String receipt() {
        return "right";
    }
}

class ChosenCard implements LeftReceipt, RightReceipt {
}
