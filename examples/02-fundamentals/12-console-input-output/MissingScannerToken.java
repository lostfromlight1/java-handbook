/**
 * Intentionally failing program for Module 02 Chapter 12.
 * nextInt() throws NoSuchElementException when the input is exhausted.
 *
 *   javac MissingScannerToken.java
 *   java MissingScannerToken
 */
import java.util.Scanner;

public class MissingScannerToken {
    public static void main(String[] args) {
        Scanner input = new Scanner("");
        int age = input.nextInt();
        System.out.println(age);
    }
}
