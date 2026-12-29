/**
 * Intentionally failing program for Module 02 Chapter 12.
 * nextInt() throws InputMismatchException when the next token is not an int.
 * The scanner does not consume that bad token.
 *
 *   javac BadScannerInt.java
 *   java BadScannerInt
 */
import java.util.Scanner;

public class BadScannerInt {
    public static void main(String[] args) {
        Scanner input = new Scanner("nope");
        int age = input.nextInt();
        System.out.println(age);
    }
}
