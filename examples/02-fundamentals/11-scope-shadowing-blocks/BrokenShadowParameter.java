/**
 * Intentionally broken source for Module 02 Chapter 11.
 * A method body cannot declare a local with the same name as a parameter.
 *
 *   javac BrokenShadowParameter.java
 */
public class BrokenShadowParameter {
    public static void main(String[] args) {
        int args = 1;
        System.out.println(args);
    }
}
