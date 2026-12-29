/**
 * Extra console I/O probes for Module 02 Chapter 12.
 *
 * These cases are small enough to keep out of ConsoleIo, and they still need
 * recorded output. Each Scanner here reads a String, so the probe does not
 * wait for the keyboard.
 *
 * Extra printf arguments after the format specifiers are ignored.
 * InputMismatchException leaves the bad token unread.
 * next() stops at whitespace. nextLine() keeps leftover spaces on that line.
 * System.console() is often null when the process has no attached console.
 *
 * Compile and run:
 *   javac ConsoleIoProbes.java
 *   java ConsoleIoProbes
 *
 * Target: Java 21.
 */
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class ConsoleIoProbes {

    public static void main(String[] args) {
        // Formatter ignores arguments that have no matching specifier.
        System.out.printf("extraIgnored=%d%n", 1, 2);

        // After InputMismatchException, the bad token is still waiting.
        Scanner mismatch = new Scanner("nope 21");
        try {
            mismatch.nextInt();
        } catch (InputMismatchException ex) {
            System.out.println("mismatchCaught=true");
            System.out.println("afterMismatchNext=" + mismatch.next());
            System.out.println("afterMismatchInt=" + mismatch.nextInt());
        }

        // next() takes one whitespace-delimited token. nextLine() keeps the rest.
        Scanner nameSpace = new Scanner("Ada Lovelace\n");
        System.out.println("token=" + nameSpace.next());
        System.out.println("restOfLine=[" + nameSpace.nextLine() + "]");

        // nextLine() can read text that nextInt() would reject.
        Scanner badLine = new Scanner("nope\n");
        System.out.println("lineText=" + badLine.nextLine());

        // A redirected or IDE-less process often has no Console object.
        System.out.println("consoleNull=" + (System.console() == null));

        // This probe uses an explicit locale only to show the France separator
        // independently of ConsoleIo's default FORMAT locale.
        System.out.printf(Locale.FRANCE, "probeFrance=%.2f%n", 3.5);
    }
}
