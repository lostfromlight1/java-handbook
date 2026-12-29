/**
 * Intentionally broken source for Module 03 Chapter 06.
 * A while body may run zero times, so an assignment inside it does not
 * definitely assign the local after the loop.
 *
 *   javac BrokenUnassignedAfterWhile.java
 */
public class BrokenUnassignedAfterWhile {
    public static void main(String[] args) {
        int result;
        int n = args.length;
        while (n > 0) {
            result = n;
            n--;
        }
        // The compiler cannot prove result was assigned.
        System.out.println(result);
    }
}
