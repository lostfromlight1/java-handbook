/**
 * Intentionally broken source for Module 02 Chapter 09.
 * C-style brackets on the name are illegal with var.
 * The array type must come from the initializer, such as new int[4].
 *
 *   javac BrokenVarExtraBrackets.java
 */
public class BrokenVarExtraBrackets {
    public static void main(String[] args) {
        var values[] = new int[4];
    }
}
