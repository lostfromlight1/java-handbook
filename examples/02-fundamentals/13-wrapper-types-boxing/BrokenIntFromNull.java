/**
 * Intentionally broken source for Module 02 Chapter 13.
 * A primitive int cannot hold null. Only a reference type can.
 *
 *   javac BrokenIntFromNull.java
 */
public class BrokenIntFromNull {
    public static void main(String[] args) {
        int value = null;
        System.out.println(value);
    }
}
