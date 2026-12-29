/**
 * Runtime failure for Module 04 Chapter 05.
 * The base case is n == 0, but the recursive call passes n again.
 * The argument never moves toward 0, so the calls do not stop.
 *
 *   javac MissingProgress.java
 *   java MissingProgress
 */
public class MissingProgress {
    static int sumTo(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sumTo(n);
    }

    public static void main(String[] args) {
        System.out.println(sumTo(3));
    }
}
