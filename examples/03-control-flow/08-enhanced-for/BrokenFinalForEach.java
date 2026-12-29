/**
 * Intentionally broken source for Module 03 Chapter 08.
 * A final for-each variable cannot be reassigned in the body.
 *
 *   javac BrokenFinalForEach.java
 */
public class BrokenFinalForEach {
    public static void main(String[] args) {
        int[] values = {1, 2};
        for (final int value : values) {
            value = 0;
        }
    }
}
