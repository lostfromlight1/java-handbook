/**
 * Intentionally broken source for Module 04 Chapter 01.
 * A void method produces no value, so its call cannot be assigned.
 *
 *   javac BrokenUseVoidResult.java
 */
public class BrokenUseVoidResult {
    static void greet() {
        System.out.println("hello");
    }

    public static void main(String[] args) {
        int value = greet();
    }
}
