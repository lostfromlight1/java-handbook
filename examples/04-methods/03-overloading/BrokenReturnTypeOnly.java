/**
 * Intentionally broken source for Module 04 Chapter 03.
 * Changing only the return type does not create an overload. Both
 * methods have the signature value().
 *
 *   javac BrokenReturnTypeOnly.java
 */
public class BrokenReturnTypeOnly {
    static int value() {
        return 1;
    }

    static String value() {
        return "1";
    }
}
