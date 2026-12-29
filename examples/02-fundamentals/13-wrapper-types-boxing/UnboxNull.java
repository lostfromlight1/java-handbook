/**
 * Intentionally failing program for Module 02 Chapter 13.
 * Unboxing a null Integer throws NullPointerException.
 *
 *   javac UnboxNull.java
 *   java UnboxNull
 */
public class UnboxNull {
    public static void main(String[] args) {
        Integer missing = null;
        int value = missing;
        System.out.println(value);
    }
}
