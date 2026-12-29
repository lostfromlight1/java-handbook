/**
 * Intentionally broken source for Module 03 Chapter 07.
 * A variable declared in the for header is scoped to that for statement.
 *
 *   javac BrokenLoopVarScope.java
 */
public class BrokenLoopVarScope {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }
        // Declare i before the loop if it is needed afterward.
        System.out.println(i);
    }
}
