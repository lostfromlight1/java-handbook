/**
 * Intentionally broken source for Module 04 Chapter 03.
 * mix(1, 2) can widen either argument. Each overload needs one widening,
 * so neither is more specific and the call is ambiguous.
 *
 *   javac BrokenAmbiguousMix.java
 */
public class BrokenAmbiguousMix {
    static void mix(int a, double b) {
    }

    static void mix(double a, int b) {
    }

    public static void main(String[] args) {
        mix(1, 2);
    }
}
