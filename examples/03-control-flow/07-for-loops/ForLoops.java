/**
 * Classic for loops for Module 03 Chapter 07.
 *
 * A basic for statement has three header parts separated by semicolons:
 * initialization, condition, and update. Initialization runs once. The
 * condition runs before each iteration. The update runs after each body.
 *
 * Compile and run:
 *   javac ForLoops.java
 *   java ForLoops
 *   java ForLoops 0
 *   java ForLoops 5
 *
 * Target: Java 21.
 */
public class ForLoops {

    // These helpers print when each header part runs, so the order is visible.
    static int start() {
        System.out.println("trace=init");
        return 0;
    }

    static boolean test(int i) {
        System.out.println("trace=test " + i);
        return i < 2;
    }

    static int next(int i) {
        System.out.println("trace=update " + i);
        return i + 1;
    }

    public static void main(String[] args) {
        int n = 3;
        // parseInt reads the demo input. A non-numeric argument fails at run time.
        if (args.length > 0) {
            n = Integer.parseInt(args[0]);
        }
        System.out.println("n=" + n);

        // Zero-based counting: i takes the values 0 through n - 1.
        // That is exactly n iterations when n is positive.
        for (int i = 0; i < n; i++) {
            System.out.println("i=" + i);
        }

        // i is out of scope here, so a later loop may reuse the name.
        // Counting down uses a decreasing update and a > or >= test.
        for (int i = n; i >= 1; i--) {
            System.out.println("down=" + i);
        }

        // A step other than one uses a compound assignment in the update.
        for (int even = 0; even <= 6; even += 2) {
            System.out.println("even=" + even);
        }

        // The accumulator lives outside the loop so it survives afterward.
        int sum = 0;
        for (int k = 1; k <= n; k++) {
            sum += k;
        }
        System.out.println("sum=" + sum);

        // Execution order: init once, then test, body, update, test, ...
        for (int t = start(); test(t); t = next(t)) {
            System.out.println("trace=body " + t);
        }

        // Two counters declared together must share one type.
        // The update part may hold several comma-separated expressions.
        for (int left = 0, right = 4; left < right; left++, right--) {
            System.out.println("pair=" + left + "," + right);
        }

        // To keep the counter after the loop, declare it before the header
        // and leave the initialization part empty.
        String word = "banana";
        int index = 0;
        for (; index < word.length(); index++) {
            if (word.charAt(index) == 'n') {
                // break leaves the loop before the update runs.
                break;
            }
        }
        System.out.println("firstN=" + index);

        // Nested loops: the inner loop runs completely for each outer pass.
        for (int row = 1; row <= 2; row++) {
            String line = "";
            for (int col = 1; col <= 3; col++) {
                line += (row * col) + " ";
            }
            // trim() removes the trailing space. Building strings with += in a
            // loop is fine for a tiny demo; StringBuilder suits larger work.
            System.out.println("row" + row + "=" + line.trim());
        }

        // var infers int for the loop variable.
        int count = 0;
        for (var v = 0; v < 4; v++) {
            count++;
        }
        System.out.println("varCount=" + count);

        // for (;;) has no condition, which behaves like true.
        // It needs a break or another exit inside the body.
        int spins = 0;
        for (;;) {
            spins++;
            if (spins == 3) {
                break;
            }
        }
        System.out.println("spins=" + spins);
    }
}
