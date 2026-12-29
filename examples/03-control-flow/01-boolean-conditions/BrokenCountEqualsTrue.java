/**
 * Intentionally broken source for Module 03 Chapter 01.
 * == cannot compare an int with a boolean.
 *
 *   javac BrokenCountEqualsTrue.java
 */
public class BrokenCountEqualsTrue {
    public static void main(String[] args) {
        int count = 1;
        if (count == true) {
            System.out.println("nonzero");
        }
    }
}
