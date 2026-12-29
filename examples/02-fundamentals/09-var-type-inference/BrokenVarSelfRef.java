/**
 * Intentionally broken source for Module 02 Chapter 09.
 * The initializer must not refer to the variable being declared.
 *
 *   javac BrokenVarSelfRef.java
 */
public class BrokenVarSelfRef {
    public static void main(String[] args) {
        var count = (count = 7);
    }
}
