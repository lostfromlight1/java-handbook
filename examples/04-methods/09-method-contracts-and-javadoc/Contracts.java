/**
 * Method contracts and Javadoc for Module 04 Chapter 09.
 *
 * A contract says what a caller must provide and what the method
 * promises in return. The Javadoc comment immediately above the
 * method is the written form of that contract. The checks in the
 * body enforce the preconditions the method can test.
 *
 * Compile and run:
 *   javac Contracts.java
 *   java Contracts
 *
 * Generate HTML documentation into a folder named docs:
 *   javadoc -d docs Contracts.java
 *
 * Target: Java 21.
 */
// Objects.requireNonNull checks that a required reference is not null.
import java.util.Objects;

/**
 * Teaching program that enforces a few method contracts and prints
 * the results of legal calls and rejected calls.
 */
public class Contracts {

    /**
     * Returns {@code n} limited to the closed range from 0 through {@code max}.
     *
     * @param n the value to limit
     * @param max the inclusive upper bound; must be greater than or equal to 0
     * @return 0 if {@code n} is negative, {@code max} if {@code n} is greater
     *         than {@code max}, otherwise {@code n}
     * @throws IllegalArgumentException if {@code max} is negative
     */
    public static int clamp(int n, int max) {
        // Precondition: max must be a usable upper bound.
        // throw ends this call immediately and reports the failure
        // to the caller. The rest of clamp does not run.
        if (max < 0) {
            throw new IllegalArgumentException("max must be >= 0");
        }
        if (n < 0) {
            return 0;
        }
        if (n > max) {
            return max;
        }
        // Postcondition after a normal return: the result is
        // between 0 and max, inclusive.
        return n;
    }

    /**
     * Returns the length of {@code text}.
     *
     * @param text the string to measure; must not be {@code null}
     * @return the number of UTF-16 code units in {@code text}
     * @throws NullPointerException if {@code text} is {@code null}
     */
    public static int lengthOf(String text) {
        // requireNonNull throws NullPointerException when text is
        // null, and otherwise returns the same reference.
        String present = Objects.requireNonNull(text, "text");
        return present.length();
    }

    /**
     * Runs the contract demos and prints one labeled line per result.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("clampMid=" + clamp(5, 10));
        System.out.println("clampLow=" + clamp(-3, 10));
        System.out.println("clampHigh=" + clamp(15, 10));

        // try runs a call that is expected to fail the precondition.
        // catch handles the exception so this demo can print one line
        // and continue. Module 14 teaches try and catch in full.
        try {
            clamp(1, -1);
            System.out.println("badMax=no-error");
        } catch (IllegalArgumentException e) {
            // getMessage returns the detail string passed to the
            // IllegalArgumentException constructor.
            System.out.println("badMax=" + e.getClass().getSimpleName()
                    + ":" + e.getMessage());
        }

        System.out.println("length=" + lengthOf("Ada"));

        try {
            lengthOf(null);
            System.out.println("nullText=no-error");
        } catch (NullPointerException e) {
            System.out.println("nullText=" + e.getClass().getSimpleName());
        }
    }
}
