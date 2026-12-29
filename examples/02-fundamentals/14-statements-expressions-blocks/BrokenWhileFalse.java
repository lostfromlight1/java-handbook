/**
 * Intentionally broken source for Module 02 Chapter 14.
 * while (false) makes the body unreachable. if (false) does not.
 *
 *   javac BrokenWhileFalse.java
 */
public class BrokenWhileFalse {
    public static void main(String[] args) {
        while (false) {
            System.out.println("never");
        }
    }
}
