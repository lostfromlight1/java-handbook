/**
 * Intentionally broken source for Module 04 Chapter 02.
 * A non-void method must return on every path. When n is 0 or less,
 * this body reaches its end without a value.
 *
 *   javac BrokenMissingReturn.java
 */
public class BrokenMissingReturn {
    static String sign(int n) {
        if (n > 0) {
            return "positive";
        }
    }
}
