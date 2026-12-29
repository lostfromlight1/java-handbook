/**
 * Intentionally broken source for Module 02 Chapter 11.
 * A local declared in a nested block is not visible after that block ends.
 *
 *   javac BrokenOutOfScope.java
 */
public class BrokenOutOfScope {
    public static void main(String[] args) {
        {
            int inner = 4;
            System.out.println(inner);
        }
        System.out.println(inner);
    }
}
