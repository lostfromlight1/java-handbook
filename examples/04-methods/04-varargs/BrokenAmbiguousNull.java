/**
 * Intentionally broken source for Module 04 Chapter 04.
 * null can be one String or a String array. Neither words(String) nor
 * words(String...) is more specific, so the call is ambiguous.
 *
 *   javac BrokenAmbiguousNull.java
 */
public class BrokenAmbiguousNull {
    static void words(String value) {
    }

    static void words(String... values) {
    }

    public static void main(String[] args) {
        words(null);
    }
}
