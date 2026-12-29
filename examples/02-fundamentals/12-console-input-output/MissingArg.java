/**
 * Intentionally failing program for Module 02 Chapter 12.
 * args[0] does not exist when the program is launched with no arguments.
 *
 *   javac MissingArg.java
 *   java MissingArg
 */
public class MissingArg {
    public static void main(String[] args) {
        System.out.println(args[0]);
    }
}
