/**
 * Runtime failure for Module 04 Chapter 05.
 * The recursive call is the last action of count, but Java does not
 * promise to replace that call with a loop. A depth of 100000 still
 * overflows the stack on this run.
 *
 *   javac DeepTailCall.java
 *   java DeepTailCall
 */
public class DeepTailCall {
    static int count(int n) {
        if (n == 0) {
            return 0;
        }
        return count(n - 1);
    }

    public static void main(String[] args) {
        try {
            System.out.println(count(100000));
        } catch (StackOverflowError e) {
            // Catching keeps the teaching output to one line.
            // Production code should not use recursion this deep.
            System.out.println("tailOverflow=" + e.getClass().getSimpleName());
        }
    }
}
