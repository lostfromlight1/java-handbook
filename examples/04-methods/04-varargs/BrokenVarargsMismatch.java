/**
 * Intentionally broken source for Module 04 Chapter 04.
 * Each varargs argument must fit the element type. 1.5 is a double,
 * and converting it to int would be a lossy narrowing.
 *
 *   javac BrokenVarargsMismatch.java
 */
public class BrokenVarargsMismatch {
    static int sum(int... values) {
        return 0;
    }

    public static void main(String[] args) {
        sum(1.5);
    }
}
