/**
 * Intentionally broken source for Module 04 Chapter 03.
 * show has String and int overloads. The argument 1.5 is a double,
 * which matches neither: double does not convert to String, and
 * converting double to int would be a lossy narrowing.
 *
 *   javac BrokenNoApplicable.java
 */
public class BrokenNoApplicable {
    static void show(String s) {
    }

    static void show(int n) {
    }

    public static void main(String[] args) {
        show(1.5);
    }
}
