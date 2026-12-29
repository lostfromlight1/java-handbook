/**
 * Intentionally broken source for Module 04 Chapter 03.
 * null can be a String or a StringBuilder. Neither type is more
 * specific than the other, so either(null) is ambiguous.
 *
 *   javac BrokenAmbiguousNull.java
 */
public class BrokenAmbiguousNull {
    static void either(String s) {
    }

    static void either(StringBuilder s) {
    }

    public static void main(String[] args) {
        either(null);
    }
}
