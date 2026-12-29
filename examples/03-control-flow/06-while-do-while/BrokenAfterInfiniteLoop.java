/**
 * Intentionally broken source for Module 03 Chapter 06.
 * while (true) with no break cannot complete normally, so the next
 * statement is unreachable.
 *
 *   javac BrokenAfterInfiniteLoop.java
 */
public class BrokenAfterInfiniteLoop {
    public static void main(String[] args) {
        int count = 0;
        while (true) {
            count++;
        }
        // Unreachable: no path leaves the loop above.
        System.out.println(count);
    }
}
