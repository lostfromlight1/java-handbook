/**
 * Runtime failure demo for Module 02 Chapter 07.
 *
 * Integer.parseInt requires the whole string to be a signed decimal int.
 * "12x" is not such text, so parseInt throws NumberFormatException.
 *
 * Compile and run:
 *   javac BadParseInt.java
 *   java BadParseInt
 */
public class BadParseInt {
    public static void main(String[] args) {
        // parseInt is a library conversion from decimal text to int.
        int parsed = Integer.parseInt("12x");
        System.out.println(parsed);
    }
}
