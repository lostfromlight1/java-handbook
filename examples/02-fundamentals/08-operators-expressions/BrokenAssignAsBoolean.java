/**
 * Intentionally broken source for Module 02 Chapter 08.
 *
 * count == 5 is a boolean comparison.
 * count = 5 is an int assignment. A boolean variable cannot store an int.
 *
 *   javac BrokenAssignAsBoolean.java
 */
public class BrokenAssignAsBoolean {
    public static void main(String[] args) {
        int count = 5;
        boolean same = count = 5;
    }
}
