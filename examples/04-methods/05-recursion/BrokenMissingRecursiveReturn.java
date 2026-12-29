/**
 * Intentionally broken source for Module 04 Chapter 05.
 * The recursive call produces a value, but the method does not return
 * that value. A non-void method must return on the recursive path too.
 *
 *   javac BrokenMissingRecursiveReturn.java
 */
public class BrokenMissingRecursiveReturn {
    static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        factorial(n - 1);
    }
}
