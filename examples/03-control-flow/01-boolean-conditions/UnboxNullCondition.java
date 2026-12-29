/**
 * Intentionally failing program for Module 03 Chapter 01.
 * An if condition of type Boolean is unboxed. Unboxing null throws
 * NullPointerException.
 *
 *   javac UnboxNullCondition.java
 *   java UnboxNullCondition
 */
public class UnboxNullCondition {
    public static void main(String[] args) {
        Boolean flag = null;
        if (flag) {
            System.out.println("yes");
        }
    }
}
