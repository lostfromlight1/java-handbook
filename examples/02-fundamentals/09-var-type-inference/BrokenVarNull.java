/**
 * Intentionally broken source for Module 02 Chapter 09.
 * null has no class type, so var cannot infer a useful type from it.
 *
 *   javac BrokenVarNull.java
 */
public class BrokenVarNull {
    public static void main(String[] args) {
        var missing = null;
    }
}
