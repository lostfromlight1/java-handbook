/**
 * Recursion for Module 04 Chapter 05.
 *
 * A recursive method calls itself. Each call needs a base case that
 * returns without calling again, and a recursive case that moves toward
 * that base case. Each call keeps its own parameters until it returns.
 *
 * Compile and run:
 *   javac Recursion.java
 *   java Recursion
 *
 * Target: Java 21.
 */
public class Recursion {

    // Base case: 0! and 1! are 1. Recursive case: n * (n - 1)!.
    // n - 1 moves toward the base case. Callers pass n >= 0.
    static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // The same factorial written as a loop. The loop keeps one result
    // and does not grow a chain of unfinished calls.
    static long factorialLoop(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // sumTo(5) is 5 + sumTo(4). The base case sumTo(0) is 0.
    static int sumTo(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumTo(n - 1);
    }

    // Walk an array by index. The base case is the end of the array.
    static int sum(int[] values, int index) {
        if (index == values.length) {
            return 0;
        }
        return values[index] + sum(values, index + 1);
    }

    // A void recursive method still needs a base case. Here the base
    // case prints "go" and returns, which ends the chain.
    static void countdown(int n) {
        if (n <= 0) {
            System.out.println("go");
            return;
        }
        System.out.println(n);
        countdown(n - 1);
    }

    // Indirect recursion: even calls odd, and odd calls even.
    // Both stop at 0. even(0) is true, written here as 1.
    static int even(int n) {
        if (n == 0) {
            return 1;
        }
        return odd(n - 1);
    }

    static int odd(int n) {
        if (n == 0) {
            return 0;
        }
        return even(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("fact5=" + factorial(5));
        System.out.println("fact0=" + factorial(0));
        System.out.println("loop5=" + factorialLoop(5));
        System.out.println("sumTo5=" + sumTo(5));
        System.out.println("sumArr=" + sum(new int[] {4, 5, 6}, 0));
        countdown(3);
        System.out.println("even4=" + even(4));
        System.out.println("odd4=" + odd(4));
    }
}
