/**
 * Intentionally broken source for Module 02 Chapter 10.
 * A blank final local must be assigned before it is read.
 *
 *   javac BrokenBlankFinalUnassigned.java
 */
public class BrokenBlankFinalUnassigned {
    public static void main(String[] args) {
        final int chosen;
        System.out.println(chosen);
    }
}
