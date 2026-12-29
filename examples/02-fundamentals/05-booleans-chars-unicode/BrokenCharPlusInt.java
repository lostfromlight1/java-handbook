/**
 * Intentionally broken source for Module 02 Chapter 05.
 *
 * char is an integral type. Adding 1 promotes the char to int.
 * The int result cannot be stored in a char without a cast.
 *
 *   javac BrokenCharPlusInt.java
 */
public class BrokenCharPlusInt {
    public static void main(String[] args) {
        char letter = 'A';
        char next = letter + 1;
    }
}
