/**
 * Intentionally broken source for Module 04 Chapter 01.
 * A method is declared in a class body. It cannot be declared inside
 * another method.
 *
 *   javac BrokenNestedMethod.java
 */
public class BrokenNestedMethod {
    public static void main(String[] args) {
        // Move this declaration out of main and into the class body.
        static void helper() {
            System.out.println("help");
        }
    }
}
