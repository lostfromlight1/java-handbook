/**
 * Intentionally broken source for Module 02 Chapter 11.
 * A local is not in scope before its declaration.
 *
 *   javac BrokenUseBeforeDeclare.java
 */
public class BrokenUseBeforeDeclare {
    public static void main(String[] args) {
        System.out.println(count);
        int count = 1;
    }
}
