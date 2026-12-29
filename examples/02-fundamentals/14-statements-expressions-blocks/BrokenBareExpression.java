/**
 * Intentionally broken source for Module 02 Chapter 14.
 * count + 1 is an expression. It is not a legal statement expression.
 *
 *   javac BrokenBareExpression.java
 */
public class BrokenBareExpression {
    public static void main(String[] args) {
        int count = 1;
        count + 1;
        System.out.println(count);
    }
}
