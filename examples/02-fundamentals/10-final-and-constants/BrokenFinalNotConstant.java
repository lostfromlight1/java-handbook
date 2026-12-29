/**
 * Intentionally broken source for Module 02 Chapter 10.
 * max is final, but parseInt is not a constant expression, so max is not
 * a constant variable. A byte cannot take that int without a cast.
 *
 *   javac BrokenFinalNotConstant.java
 */
public class BrokenFinalNotConstant {
    public static void main(String[] args) {
        final int max = Integer.parseInt("100");
        byte small = max;
    }
}
