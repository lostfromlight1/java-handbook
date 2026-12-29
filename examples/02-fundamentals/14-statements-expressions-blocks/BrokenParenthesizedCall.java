/**
 * Intentionally broken source for Module 02 Chapter 14.
 * A parenthesized method call is an expression, not a statement expression.
 *
 *   javac BrokenParenthesizedCall.java
 */
public class BrokenParenthesizedCall {
    public static void main(String[] args) {
        (System.out.println("Hello"));
    }
}
