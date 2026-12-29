/**
 * Compile-and-run contrast for Module 02 Chapter 14.
 * if (false) { ... } compiles. The body is skipped at run time.
 *
 *   javac IfFalseCompiles.java
 *   java IfFalseCompiles
 */
public class IfFalseCompiles {
    public static void main(String[] args) {
        if (false) {
            System.out.println("body=ran");
        }
        System.out.println("after=ok");
    }
}
