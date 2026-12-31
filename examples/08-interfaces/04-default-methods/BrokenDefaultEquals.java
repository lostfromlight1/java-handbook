/**
 * Compile-fail demonstration: an interface cannot declare a default
 * method that overrides a public Object method such as equals.
 *
 * Expected: javac reports that default method equals in Payable
 * overrides a member of java.lang.Object.
 */
public class BrokenDefaultEquals {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Payable {
    default boolean equals(Object other) {
        return this == other;
    }
}
