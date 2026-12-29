/**
 * Intentionally broken source for Module 03 Chapter 01.
 * An if condition must be boolean or Boolean. An int is not a condition.
 *
 *   javac BrokenIntCondition.java
 */
public class BrokenIntCondition {
    public static void main(String[] args) {
        if (1) {
            System.out.println("truthy");
        }
    }
}
