/**
 * Intentionally broken source for Module 02 Chapter 11.
 * A nested block cannot declare a local with the same name as an enclosing
 * local. Java forbids that shadowing.
 *
 *   javac BrokenRedeclareLocal.java
 */
public class BrokenRedeclareLocal {
    public static void main(String[] args) {
        int count = 1;
        {
            int count = 2;
            System.out.println(count);
        }
    }
}
