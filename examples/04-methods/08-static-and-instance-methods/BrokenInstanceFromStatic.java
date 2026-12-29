/**
 * Intentionally broken source for Module 04 Chapter 08.
 * greet is an instance method, so a static method cannot call it
 * by its bare name. There is no current object to receive the call.
 *
 *   javac BrokenInstanceFromStatic.java
 */
public class BrokenInstanceFromStatic {
    void greet() {
        System.out.println("hello");
    }

    static void run() {
        greet();
    }

    public static void main(String[] args) {
        run();
    }
}
