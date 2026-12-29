/**
 * Intentionally failing program for Module 03 Chapter 08.
 * for-each over a null array throws NullPointerException.
 *
 *   javac NullForEachArray.java
 *   java NullForEachArray
 */
public class NullForEachArray {
    public static void main(String[] args) {
        int[] values = null;
        // Reading the length of a null array fails before any iteration.
        for (int value : values) {
            System.out.println(value);
        }
    }
}
