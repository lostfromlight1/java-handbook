/**
 * Intentionally failing program for Module 02 Chapter 12.
 * %d expects an integer. Passing a String is a runtime format failure.
 *
 *   javac BadPrintfConversion.java
 *   java BadPrintfConversion
 */
public class BadPrintfConversion {
    public static void main(String[] args) {
        System.out.printf("%d%n", "42");
    }
}
