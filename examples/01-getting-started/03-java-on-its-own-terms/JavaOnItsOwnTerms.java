/**
 * A tiny Java program used to contrast Java with other languages.
 *
 * Teaching points for Module 01 Chapter 03:
 * - Java source is compiled, then launched.
 * - Types are declared (here: String and int).
 * - The entry point is a main method, not a free-floating script body.
 *
 * Compile and run:
 *   javac JavaOnItsOwnTerms.java
 *   java JavaOnItsOwnTerms
 *
 * Target: Java 21.
 */
public class JavaOnItsOwnTerms {

    public static void main(String[] args) {
        // String is a reference type from java.lang. The compiler knows
        // language is text; it will not silently treat it as a number.
        String language = "Java";

        // int is a primitive integer type. 21 is an int literal.
        int baseline = 21;

        System.out.println("language=" + language);
        System.out.println("baseline=" + baseline);
        System.out.println("typed=" + (baseline > 0));
    }
}
