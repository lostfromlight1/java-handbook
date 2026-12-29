/**
 * Intentionally broken source for Module 02 Chapter 09.
 * var needs an initializer so the compiler can infer a type.
 *
 *   javac BrokenVarNoInitializer.java
 */
public class BrokenVarNoInitializer {
    public static void main(String[] args) {
        var count;
        count = 42;
    }
}
