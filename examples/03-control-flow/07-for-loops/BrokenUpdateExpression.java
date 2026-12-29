/**
 * Intentionally broken source for Module 03 Chapter 07.
 * The update part must be a statement expression, such as an assignment
 * or an increment. i + 1 computes a value and stores nothing.
 *
 *   javac BrokenUpdateExpression.java
 */
public class BrokenUpdateExpression {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i + 1) {
            System.out.println(i);
        }
    }
}
