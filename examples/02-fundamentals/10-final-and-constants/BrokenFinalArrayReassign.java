/**
 * Intentionally broken source for Module 02 Chapter 10.
 * final freezes the array reference. Replacing the array is illegal.
 * Changing a slot, such as scores[0] = 9, is still legal.
 *
 *   javac BrokenFinalArrayReassign.java
 */
public class BrokenFinalArrayReassign {
    public static void main(String[] args) {
        final int[] scores = new int[2];
        scores[0] = 9;
        scores = new int[3];
    }
}
