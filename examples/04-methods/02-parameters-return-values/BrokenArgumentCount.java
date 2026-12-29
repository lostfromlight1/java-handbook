/**
 * Intentionally broken source for Module 04 Chapter 02.
 * A call must pass one argument for each parameter.
 *
 *   javac BrokenArgumentCount.java
 */
public class BrokenArgumentCount {
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(add(1));
    }
}
