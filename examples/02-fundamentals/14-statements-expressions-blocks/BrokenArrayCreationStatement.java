/**
 * Intentionally broken source for Module 02 Chapter 14.
 * Array creation uses new, but it is not a class instance creation
 * expression, so it cannot stand as a statement.
 *
 *   javac BrokenArrayCreationStatement.java
 */
public class BrokenArrayCreationStatement {
    public static void main(String[] args) {
        new int[4];
    }
}
