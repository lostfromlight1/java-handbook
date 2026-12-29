/**
 * Intentionally broken source for Module 03 Chapter 07.
 * for (;;) with no break cannot complete normally, so the next statement
 * is unreachable.
 *
 *   javac BrokenAfterForever.java
 */
public class BrokenAfterForever {
    public static void main(String[] args) {
        for (;;) {
            System.out.println("again");
        }
        System.out.println("done");
    }
}
