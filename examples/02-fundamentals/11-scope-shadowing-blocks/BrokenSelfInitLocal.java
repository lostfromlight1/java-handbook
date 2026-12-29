/**
 * Intentionally broken source for Module 02 Chapter 11.
 * The initializer of a local is already inside that local's scope.
 * The field of the same name is shadowed, so x = x reads the unassigned local.
 *
 *   javac BrokenSelfInitLocal.java
 */
public class BrokenSelfInitLocal {
    static int x = 1;

    public static void main(String[] args) {
        int x = x;
    }
}
