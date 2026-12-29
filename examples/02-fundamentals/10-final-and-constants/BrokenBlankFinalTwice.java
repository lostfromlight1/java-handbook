/**
 * Intentionally broken source for Module 02 Chapter 10.
 * A blank final local may be assigned once. The second assignment is illegal.
 *
 *   javac BrokenBlankFinalTwice.java
 */
public class BrokenBlankFinalTwice {
    public static void main(String[] args) {
        final int chosen;
        chosen = 7;
        chosen = 8;
    }
}
