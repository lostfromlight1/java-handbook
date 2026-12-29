/**
 * Intentionally broken source for Module 02 Chapter 07.
 *
 * left + right promotes both bytes to int. The int sum cannot be stored
 * in a byte without a cast.
 *
 *   javac BrokenBytePlusByte.java
 */
public class BrokenBytePlusByte {
    public static void main(String[] args) {
        byte left = 10;
        byte right = 20;
        byte sum = left + right;
    }
}
