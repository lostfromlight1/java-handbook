/**
 * Intentionally broken source for Module 02 Chapter 10.
 * ++ assigns a new value, so it cannot be applied to a final variable.
 *
 *   javac BrokenFinalIncrement.java
 */
public class BrokenFinalIncrement {
    public static void main(String[] args) {
        final int n = 1;
        n++;
    }
}
