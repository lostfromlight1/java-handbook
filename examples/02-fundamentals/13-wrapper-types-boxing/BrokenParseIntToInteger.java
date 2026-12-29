/**
 * Intentionally broken source for Module 02 Chapter 13.
 * Integer.parseInt returns a primitive int. A primitive has no equals method.
 * Use Integer.valueOf when an Integer object is required.
 *
 *   javac BrokenParseIntToInteger.java
 */
public class BrokenParseIntToInteger {
    public static void main(String[] args) {
        int parsed = Integer.parseInt("42");
        System.out.println(parsed.equals(42));
    }
}
