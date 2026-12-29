/**
 * Intentionally broken source for Module 02 Chapter 09.
 * var count = 42 infers int. A later assignment cannot change that type.
 *
 *   javac BrokenVarReassign.java
 */
public class BrokenVarReassign {
    public static void main(String[] args) {
        var count = 42;
        count = "43";
    }
}
