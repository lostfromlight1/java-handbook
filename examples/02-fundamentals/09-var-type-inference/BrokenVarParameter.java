/**
 * Intentionally broken source for Module 02 Chapter 09.
 * var is for local variables. Method parameters must declare a type.
 *
 *   javac BrokenVarParameter.java
 */
public class BrokenVarParameter {
    public static void show(var count) {
        System.out.println(count);
    }

    public static void main(String[] args) {
        show(42);
    }
}
