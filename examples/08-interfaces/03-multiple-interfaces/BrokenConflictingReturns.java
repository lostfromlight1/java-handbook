/**
 * Compile-fail demonstration: two interfaces cannot both be
 * implemented when the same method name and parameters have
 * unrelated return types.
 *
 * Expected: javac reports that types Named and Coded are
 * incompatible; both define kind(), but with unrelated return types.
 */
public class BrokenConflictingReturns {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Named {
    String kind();
}

interface Coded {
    int kind();
}

class CardPayment implements Named, Coded {
    @Override
    public String kind() {
        return "card";
    }
}
