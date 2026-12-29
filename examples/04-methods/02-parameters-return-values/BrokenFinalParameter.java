/**
 * Intentionally broken source for Module 04 Chapter 02.
 * A final parameter cannot be reassigned in the method body.
 *
 *   javac BrokenFinalParameter.java
 */
public class BrokenFinalParameter {
    static int next(final int n) {
        n = n + 1;
        return n;
    }
}
