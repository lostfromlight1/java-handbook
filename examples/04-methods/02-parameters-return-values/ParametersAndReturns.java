/**
 * Parameters and return values for Module 04 Chapter 02.
 *
 * Parameters are the variables a method declares to receive input.
 * Arguments are the values a caller passes. return ends the method and,
 * for a non-void method, hands one value back to the caller.
 *
 * Compile and run:
 *   javac ParametersAndReturns.java
 *   java ParametersAndReturns
 *   java ParametersAndReturns 15
 *
 * Target: Java 21.
 */
public class ParametersAndReturns {

    // Arguments are matched to parameters by position.
    static int subtract(int left, int right) {
        return left - right;
    }

    // Prints when it is evaluated, to show left-to-right argument order.
    static int trace(String label, int value) {
        System.out.println("eval=" + label);
        return value;
    }

    // A double parameter accepts an int argument through widening.
    static double half(double value) {
        return value / 2;
    }

    // An int result widens to the declared long return type.
    static long widen(int value) {
        return value;
    }

    // Early return: invalid input leaves before the main work.
    static String ticket(int age) {
        if (age < 0) {
            return "invalid";
        }
        if (age < 18) {
            return "child";
        }
        return "adult";
    }

    // A void method may use a bare return to stop early.
    static void announce(String message) {
        if (message.isEmpty()) {
            return;
        }
        System.out.println("announce=" + message);
    }

    // return inside a loop ends the whole method.
    static int indexOf(int[] values, int target) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // A boolean method can return the condition itself.
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // Reassigning a parameter changes only this call's copy.
    // Chapter 06 explains pass-by-value in full.
    static void bump(int count) {
        count++;
        System.out.println("insideBump=" + count);
    }

    // final forbids reassigning the parameter inside the body.
    static int clamp(final int value, int low, int high) {
        if (value < low) {
            return low;
        }
        if (value > high) {
            return high;
        }
        return value;
    }

    // A method returns one value. An array can carry several related numbers.
    static int[] minMax(int[] values) {
        int min = values[0];
        int max = values[0];
        for (int v : values) {
            if (v < min) {
                min = v;
            }
            if (v > max) {
                max = v;
            }
        }
        // new int[] {...} creates the array that is returned.
        return new int[] {min, max};
    }

    public static void main(String[] args) {
        int age = 30;
        // parseInt reads the demo input. A non-numeric argument fails at run time.
        if (args.length > 0) {
            age = Integer.parseInt(args[0]);
        }

        // Position matters: swapping the arguments changes the result.
        System.out.println("subtract=" + subtract(10, 3));
        System.out.println("swapped=" + subtract(3, 10));

        // Arguments are evaluated left to right before subtract runs.
        int traced = subtract(trace("left", 8), trace("right", 2));
        System.out.println("traced=" + traced);

        System.out.println("half=" + half(5));
        System.out.println("widen=" + widen(7));

        System.out.println("ticket=" + ticket(age));
        System.out.println("badTicket=" + ticket(-1));

        announce("");
        announce("ready");

        int[] scores = {40, 75, 90};
        System.out.println("indexOf=" + indexOf(scores, 75));
        System.out.println("missing=" + indexOf(scores, 10));

        // A returned boolean can be used directly as a condition.
        if (isEven(age)) {
            System.out.println("age=even");
        } else {
            System.out.println("age=odd");
        }

        int count = 1;
        bump(count);
        System.out.println("afterBump=" + count);

        System.out.println("clamp=" + clamp(120, 0, 100));

        // The result of one call can be the argument of another.
        System.out.println("nested=" + subtract(clamp(50, 0, 40), 5));

        int[] range = minMax(scores);
        System.out.println("range=" + range[0] + ".." + range[1]);
    }
}
