/**
 * Intentionally broken source for Module 04 Chapter 02.
 * An argument must be compatible with its parameter type. A double does
 * not narrow to int automatically.
 *
 *   javac BrokenArgumentType.java
 */
public class BrokenArgumentType {
    static int twice(int n) {
        return n * 2;
    }

    public static void main(String[] args) {
        System.out.println(twice(2.5));
    }
}
