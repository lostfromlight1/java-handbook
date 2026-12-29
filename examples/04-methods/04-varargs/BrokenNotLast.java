/**
 * Intentionally broken source for Module 04 Chapter 04.
 * A varargs parameter must be the last parameter, so the compiler can
 * tell where the variable-length list begins.
 *
 *   javac BrokenNotLast.java
 */
public class BrokenNotLast {
    static void show(int... values, String label) {
    }
}
