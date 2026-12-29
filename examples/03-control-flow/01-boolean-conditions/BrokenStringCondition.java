/**
 * Intentionally broken source for Module 03 Chapter 01.
 * A String is not a condition. Test null or content explicitly.
 *
 *   javac BrokenStringCondition.java
 */
public class BrokenStringCondition {
    public static void main(String[] args) {
        String name = "Ada";
        if (name) {
            System.out.println("present");
        }
    }
}
