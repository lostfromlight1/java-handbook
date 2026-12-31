/**
 * Compile-fail demonstration: a sealed interface rejects an
 * implementor that is not listed in permits.
 *
 * Expected: javac reports that the class is not allowed to implement
 * sealed interface Result.
 */
public class BrokenUnpermittedImplementor {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

sealed interface Result permits Approved {
}

final class Approved implements Result {
}

final class Declined implements Result {
}
