/**
 * Method design for Module 04 Chapter 10.
 *
 * A query answers a question and leaves observable state unchanged.
 * A command changes state and usually returns no answer, or returns
 * only a status the caller already expects from that change.
 *
 * Small methods with verb names keep those jobs separate.
 *
 * Compile and run:
 *   javac MethodDesign.java
 *   java MethodDesign
 *
 * Target: Java 21.
 */
public class MethodDesign {

    /**
     * Returns the sum of {@code values}.
     * This query leaves {@code values} unchanged.
     *
     * @param values the numbers to add; must not be {@code null}
     * @return the total of every element
     */
    static int sum(int[] values) {
        // Query: read the array and return a total. Do not write elements.
        int total = 0;
        for (int value : values) {
            total = total + value;
        }
        return total;
    }

    /**
     * Returns {@code true} when {@code values} contains a negative number.
     *
     * @param values the numbers to inspect; must not be {@code null}
     * @return {@code true} if any element is less than 0
     */
    static boolean hasNegative(int[] values) {
        // Boolean queries often start with is, has, or can.
        // This query leaves values unchanged.
        for (int value : values) {
            if (value < 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * Replaces every element of {@code values} with {@code fillValue}.
     *
     * @param values the array to rewrite; must not be {@code null}
     * @param fillValue the value stored in every element
     */
    static void fill(int[] values, int fillValue) {
        // Command: rewrite the shared array. The caller sees the new
        // contents after the call. This method returns no total.
        for (int i = 0; i < values.length; i++) {
            values[i] = fillValue;
        }
    }

    /**
     * Returns the current id, then increments {@code issued[0]}.
     * The name mentions both jobs. Prefer {@link #currentId(int[])}
     * and {@link #advanceId(int[])} when a caller needs only one job.
     *
     * @param issued a one-element array holding the current id
     * @return the id before the increment
     */
    static int nextIdThenAdvance(int[] issued) {
        int id = issued[0];
        issued[0] = issued[0] + 1;
        return id;
    }

    /**
     * Returns the current id and leaves {@code issued} unchanged.
     *
     * @param issued a one-element array holding the current id
     * @return {@code issued[0]}
     */
    static int currentId(int[] issued) {
        return issued[0];
    }

    /**
     * Increments {@code issued[0]}.
     *
     * @param issued a one-element array holding the current id
     */
    static void advanceId(int[] issued) {
        issued[0] = issued[0] + 1;
    }

    public static void main(String[] args) {
        int[] readings = {4, -1, 7};

        System.out.println("sum=" + sum(readings));
        System.out.println("hasNegative=" + hasNegative(readings));
        // The queries left the original readings in place.
        System.out.println("afterQueries=" + readings[0] + "," + readings[1] + "," + readings[2]);

        fill(readings, 9);
        System.out.println("afterFill=" + readings[0] + "," + readings[1] + "," + readings[2]);
        System.out.println("sumAfterFill=" + sum(readings));

        int[] issued = {10};
        System.out.println("mixed=" + nextIdThenAdvance(issued));
        System.out.println("afterMixed=" + issued[0]);

        int[] split = {10};
        System.out.println("current=" + currentId(split));
        advanceId(split);
        System.out.println("afterAdvance=" + split[0]);
        System.out.println("currentAfter=" + currentId(split));
    }
}
