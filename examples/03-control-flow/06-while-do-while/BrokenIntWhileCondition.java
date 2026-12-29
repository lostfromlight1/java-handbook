/**
 * Intentionally broken source for Module 03 Chapter 06.
 * A while condition must be boolean or Boolean. An int is rejected.
 *
 *   javac BrokenIntWhileCondition.java
 */
public class BrokenIntWhileCondition {
    public static void main(String[] args) {
        int n = 3;
        // Java has no truthiness for numbers. Write n > 0 instead.
        while (n) {
            n--;
        }
    }
}
