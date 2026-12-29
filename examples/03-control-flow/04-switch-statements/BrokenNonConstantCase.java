/**
 * Intentionally broken source for Module 03 Chapter 04.
 * A case constant must be a constant expression. A non-final local is not.
 *
 *   javac BrokenNonConstantCase.java
 */
public class BrokenNonConstantCase {
    public static void main(String[] args) {
        int day = 3;
        int match = 3;
        switch (day) {
            case match:
                System.out.println("match");
                break;
            default:
                break;
        }
    }
}
