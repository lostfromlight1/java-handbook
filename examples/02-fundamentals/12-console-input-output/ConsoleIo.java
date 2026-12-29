/**
 * Console output, command-line arguments, and Scanner input for Module 02
 * Chapter 12.
 *
 * System.out is the standard output stream. print writes text. println writes
 * text and ends the line. printf writes formatted text. System.err is the
 * standard error stream.
 *
 * args holds command-line argument strings. Check args.length before reading
 * args[0].
 *
 * A Scanner breaks input into tokens. The default delimiter is whitespace.
 * next() reads one token. nextInt() reads one int token. nextLine() reads the
 * rest of the current line, including leftover spaces, and does not include
 * the line separator.
 *
 * After nextInt(), a following nextLine() often returns an empty string,
 * because the newline after the number is still waiting.
 *
 * This program reads System.in so a Verified run can pipe known text.
 * Interactive typing uses the same methods. Closing a Scanner on System.in
 * also closes standard input, so this short demo leaves it open.
 *
 * Compile and run:
 *   javac ConsoleIo.java
 *   java ConsoleIo Ada
 *
 * Target: Java 21.
 */
import java.util.Locale;
import java.util.Scanner;

public class ConsoleIo {

    public static void main(String[] args) {
        // print does not end the line. println does.
        System.out.print("printSameLine=");
        System.out.println("done");

        // printf uses a format string. %s is text, %d is an integer,
        // %.2f is a floating-point value with two digits after the point.
        // %n is the platform line separator. Extra arguments are ignored;
        // a missing argument is a runtime failure.
        System.out.printf("language=%s%n", "Java");
        System.out.printf("count=%d%n", 42);
        System.out.printf(Locale.US, "priceUs=%.2f%n", 3.5);
        System.out.printf("priceDefault=%.2f%n", 3.5);
        // %.2f uses the locale's decimal separator. Locale.FRANCE uses a comma.
        System.out.printf(Locale.FRANCE, "priceFrance=%.2f%n", 3.5);
        System.out.println("formatLocale=" + Locale.getDefault(Locale.Category.FORMAT));

        // System.err is a separate stream, usually used for error messages.
        System.err.println("stderr=note");

        // Command-line arguments arrive as strings. Check the length first.
        System.out.println("argCount=" + args.length);
        if (args.length > 0) {
            System.out.println("firstArg=" + args[0]);
        } else {
            System.out.println("firstArg=missing");
        }

        // Scanner reads tokens from standard input.
        Scanner input = new Scanner(System.in);

        // next() skips leading whitespace and returns one token.
        String firstName = input.next();
        System.out.println("firstName=" + firstName);

        // nextInt() reads an int token. The leftover newline stays unread.
        int age = input.nextInt();
        System.out.println("age=" + age);
        System.out.println("agePlusOne=" + (age + 1));

        // This nextLine() consumes the rest of the age line, often empty.
        String afterAge = input.nextLine();
        System.out.println("afterAgeEmpty=" + afterAge.isEmpty());

        // The next nextLine() reads the following full line, spaces included.
        String slogan = input.nextLine();
        System.out.println("slogan=" + slogan);

        // parseInt is the Chapter 07 conversion. Scanner already produced an int.
        int parsed = Integer.parseInt("42");
        System.out.println("parsed=" + parsed);
    }
}
