/**
 * Intentionally broken source for Module 02 Chapter 09.
 * A lambda needs a target type. var treats the initializer as a standalone
 * expression, so the lambda has no target type here.
 *
 *   javac BrokenVarLambda.java
 */
public class BrokenVarLambda {
    public static void main(String[] args) {
        var greeting = () -> "hello";
    }
}
