/**
 * Intentionally broken source for Module 02 Chapter 10.
 * A final local may be assigned only once.
 *
 *   javac BrokenFinalReassign.java
 */
public class BrokenFinalReassign {
    public static void main(String[] args) {
        final int max = 3;
        max = 4;
    }
}
