/**
 * while and do-while loops for Module 03 Chapter 06.
 *
 * A loop repeats a body while a boolean condition stays true. Each pass
 * through the body is an iteration. while tests the condition before the
 * body, so the body may run zero times. do-while runs the body first and
 * tests afterward, so the body runs at least once.
 *
 * Compile and run:
 *   javac WhileDoWhile.java
 *   java WhileDoWhile
 *   java WhileDoWhile 0
 *   java WhileDoWhile 12
 *
 * Target: Java 21.
 */
public class WhileDoWhile {

    public static void main(String[] args) {
        int n = 3;
        // parseInt reads the demo input. A non-numeric argument fails at run time.
        if (args.length > 0) {
            n = Integer.parseInt(args[0]);
        }
        System.out.println("n=" + n);

        // Countdown. The condition is tested before every iteration.
        // When n is 0 or negative, the body never runs.
        int remaining = n;
        while (remaining > 0) {
            System.out.println("countdown=" + remaining);
            // Progress step: without this change the condition stays true forever.
            remaining--;
        }
        System.out.println("afterCountdown=" + remaining);

        // do-while runs the body before its first test.
        // Even when n is 0, this body prints once.
        // attempt < 2 caps the demo at two attempts.
        int attempt = 0;
        do {
            attempt++;
            System.out.println("attempt=" + attempt);
        } while (attempt < n && attempt < 2);
        // The semicolon after the do-while condition is required syntax.

        // Digit counting is a natural do-while: 0 still has one digit.
        // Math.abs turns a negative input into its positive magnitude.
        // (Integer.MIN_VALUE is the one int whose magnitude does not fit in int.)
        int value = Math.abs(n);
        int digits = 0;
        do {
            digits++;
            // Integer division by 10 drops the rightmost decimal digit.
            value = value / 10;
        } while (value > 0);
        System.out.println("digits=" + digits);

        // Accumulator pattern: total is declared outside the loop so it
        // survives each iteration and remains visible afterward.
        int total = 0;
        int i = 1;
        // Inclusive upper bound: 1 through n are all added.
        while (i <= n) {
            total += i;
            i++;
        }
        System.out.println("total=" + total);
        System.out.println("iAfter=" + i);

        // Off-by-one contrast: < stops one step earlier than <=.
        int exclusive = 0;
        int j = 1;
        while (j < n) {
            exclusive += j;
            j++;
        }
        System.out.println("exclusiveTotal=" + exclusive);

        // Walking a String by index. Valid indexes are 0 through length() - 1,
        // so the condition uses < rather than <=.
        String word = "loop";
        int index = 0;
        int oCount = 0;
        while (index < word.length()) {
            if (word.charAt(index) == 'o') {
                oCount++;
            }
            index++;
        }
        System.out.println("oCount=" + oCount);

        // Bounded retry: the loop ends on success or when attempts run out.
        // The simulated success on attempt 3 stands in for a real operation.
        int tries = 0;
        boolean connected = false;
        while (!connected && tries < 5) {
            tries++;
            connected = tries == 3;
            System.out.println("try=" + tries + " connected=" + connected);
        }

        // A deliberate while (true) loop needs an exit inside the body.
        // break leaves the loop immediately. Chapter 09 covers break in depth.
        int ticks = 0;
        while (true) {
            ticks++;
            if (ticks == 2) {
                break;
            }
        }
        System.out.println("ticks=" + ticks);
    }
}
