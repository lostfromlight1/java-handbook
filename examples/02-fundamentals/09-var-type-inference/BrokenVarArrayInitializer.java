/**
 * Intentionally broken source for Module 02 Chapter 09.
 * { 6 } is an array initializer. It needs a known array type.
 * var cannot infer that type from the braces alone.
 *
 *   javac BrokenVarArrayInitializer.java
 */
public class BrokenVarArrayInitializer {
    public static void main(String[] args) {
        var values = { 6 };
    }
}
