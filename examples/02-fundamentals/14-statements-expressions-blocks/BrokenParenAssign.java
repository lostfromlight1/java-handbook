/**
 * Intentionally broken source for Module 02 Chapter 14.
 * count = 2 is a statement expression. (count = 2) is a parenthesized
 * expression, and a parenthesized expression is not a legal statement.
 *
 *   javac BrokenParenAssign.java
 */
public class BrokenParenAssign {
    public static void main(String[] args) {
        int count = 1;
        (count = 2);
        System.out.println(count);
    }
}
