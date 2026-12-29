/**
 * Intentionally broken source for Module 02 Chapter 02.
 * 128 is an int literal that does not fit in a byte, so the
 * special constant-narrowing assignment rule does not apply.
 *
 *   javac BrokenByteLiteral.java
 */
public class BrokenByteLiteral {
    public static void main(String[] args) {
        byte b = 128;
    }
}
