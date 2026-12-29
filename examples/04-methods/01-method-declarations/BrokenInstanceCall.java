/**
 * Intentionally broken source for Module 04 Chapter 01.
 * Without static, greet is an instance method and needs an object.
 * main is static, so it cannot call greet by its bare name.
 *
 *   javac BrokenInstanceCall.java
 */
public class BrokenInstanceCall {
    void greet() {
        System.out.println("hello");
    }

    public static void main(String[] args) {
        greet();
    }
}
