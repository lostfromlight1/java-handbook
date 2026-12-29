/**
 * Intentionally broken source for Module 03 Chapter 05.
 * yield needs an enclosing switch expression.
 *
 *   javac BrokenYieldOutsideSwitch.java
 */
public class BrokenYieldOutsideSwitch {
    public static void main(String[] args) {
        yield "Wednesday";
    }
}
