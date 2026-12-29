/**
 * Intentionally broken source for Module 02 Chapter 14.
 * if (false) compiles, but definite assignment still knows the body does not
 * run. chosen is not assigned on the path that reads it.
 *
 *   javac BrokenIfFalseUnassigned.java
 */
public class BrokenIfFalseUnassigned {
    public static void main(String[] args) {
        int chosen;
        if (false) {
            chosen = 7;
        }
        System.out.println(chosen);
    }
}
