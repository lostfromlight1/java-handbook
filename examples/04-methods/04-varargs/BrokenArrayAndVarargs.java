/**
 * Intentionally broken source for Module 04 Chapter 04.
 * int... and int[] are the same parameter type. A class cannot declare
 * both methods.
 *
 *   javac BrokenArrayAndVarargs.java
 */
public class BrokenArrayAndVarargs {
    static void show(int[] values) {
    }

    static void show(int... values) {
    }
}
