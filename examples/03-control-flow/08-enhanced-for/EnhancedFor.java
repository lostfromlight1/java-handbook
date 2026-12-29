/**
 * Enhanced for loops for Module 03 Chapter 08.
 *
 * The enhanced for statement, often called for-each, visits every element
 * of an array or an Iterable in order. On each iteration the loop variable
 * receives a copy of the current element.
 *
 * Compile and run:
 *   javac EnhancedFor.java
 *   java EnhancedFor
 *   java EnhancedFor Ada Grace
 *
 * Target: Java 21.
 */
// List is a collection interface. Module 12 teaches collections; here it
// only shows that for-each also works on collections.
import java.util.List;

public class EnhancedFor {

    // Returns an array and reports that it was called. The for-each source
    // expression is evaluated only once.
    static int[] source() {
        System.out.println("source=called");
        return new int[] {1, 2};
    }

    public static void main(String[] args) {
        // An int array with three elements at indexes 0, 1, and 2.
        int[] scores = {70, 85, 90};

        // Read as "for each int score in scores".
        int total = 0;
        for (int score : scores) {
            System.out.println("score=" + score);
            total += score;
        }
        System.out.println("total=" + total);

        // Reassigning the loop variable changes only that local copy.
        for (int score : scores) {
            score = 0;
        }
        System.out.println("afterReassign=" + scores[0]);

        // To change array elements, use an index loop.
        for (int i = 0; i < scores.length; i++) {
            scores[i] += 5;
        }
        System.out.println("afterIndexUpdate=" + scores[0]);

        // var infers the element type, here int.
        int max = scores[0];
        for (var score : scores) {
            if (score > max) {
                max = score;
            }
        }
        System.out.println("max=" + max);

        // final forbids reassigning the loop variable inside the body.
        // Each iteration still gets a fresh value.
        // toCharArray() copies the String's characters into a new char[].
        for (final char letter : "abc".toCharArray()) {
            System.out.println("letter=" + letter);
        }

        // The loop variable type may be wider than the element type.
        long wide = 0;
        for (long value : scores) {
            wide += value;
        }
        System.out.println("wide=" + wide);

        // An empty array runs the body zero times.
        int[] empty = {};
        int visits = 0;
        for (int value : empty) {
            visits++;
        }
        System.out.println("emptyVisits=" + visits);

        // source() is called once, before the first iteration.
        for (int value : source()) {
            System.out.println("fromSource=" + value);
        }

        // args is a String array of command-line arguments.
        for (String arg : args) {
            System.out.println("arg=" + arg);
        }

        // An array of arrays: each row is itself an int[].
        int[][] grid = {{1, 2}, {3, 4}};
        for (int[] row : grid) {
            // Changing row[0] changes the shared row array inside grid.
            row[0] *= 10;
            for (int cell : row) {
                System.out.println("cell=" + cell);
            }
        }

        // List.of creates a small unmodifiable list. for-each walks it in order.
        List<String> names = List.of("Linus", "Margaret");
        for (String name : names) {
            System.out.println("name=" + name);
        }

        // Unboxing happens when an Integer element goes into an int variable.
        Integer[] boxed = {4, 5};
        int boxedSum = 0;
        for (int value : boxed) {
            boxedSum += value;
        }
        System.out.println("boxedSum=" + boxedSum);
    }
}
