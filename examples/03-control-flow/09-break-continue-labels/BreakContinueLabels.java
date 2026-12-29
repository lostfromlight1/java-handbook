/**
 * break, continue, and labels for Module 03 Chapter 09.
 *
 * break ends the innermost enclosing loop or switch statement.
 * continue ends the current iteration and moves to the next one.
 * A labeled break or continue targets a named enclosing statement.
 *
 * Compile and run:
 *   javac BreakContinueLabels.java
 *   java BreakContinueLabels
 *   java BreakContinueLabels 99
 *
 * Target: Java 21.
 */
public class BreakContinueLabels {

    // A helper method is often clearer than a labeled break. return leaves
    // both loops and the method at once.
    static int findInGrid(int[][] grid, int target) {
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == target) {
                    return cell;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int target = 5;
        // parseInt reads the search target. A non-numeric argument fails at run time.
        if (args.length > 0) {
            target = Integer.parseInt(args[0]);
        }
        System.out.println("target=" + target);

        // break stops a search at the first match.
        int[] values = {3, 5, 7, 5};
        int found = -1;
        for (int i = 0; i < values.length; i++) {
            System.out.println("check=" + i);
            if (values[i] == target) {
                found = i;
                break;
            }
        }
        System.out.println("found=" + found);

        // continue skips the rest of this iteration.
        // In a for loop, the update i++ still runs after continue.
        int positiveSum = 0;
        int[] readings = {4, -2, 6, 0, 3};
        for (int i = 0; i < readings.length; i++) {
            if (readings[i] <= 0) {
                continue;
            }
            positiveSum += readings[i];
        }
        System.out.println("positiveSum=" + positiveSum);

        // In a while loop, continue jumps straight to the condition.
        // The update must happen before continue, or the loop never advances.
        int k = 0;
        int oddCount = 0;
        while (k < 6) {
            k++;
            if (k % 2 == 0) {
                continue;
            }
            oddCount++;
        }
        System.out.println("oddCount=" + oddCount);

        // Unlabeled break leaves only the innermost loop.
        for (int outer = 1; outer <= 2; outer++) {
            for (int inner = 1; inner <= 3; inner++) {
                if (inner == 2) {
                    break;
                }
                System.out.println("innerOnly=" + outer + "," + inner);
            }
        }

        // Inside a colon switch, break ends the switch and the loop goes on.
        for (int code = 0; code < 3; code++) {
            switch (code) {
                case 1:
                    System.out.println("switch=one");
                    break;
                default:
                    System.out.println("switch=other " + code);
                    break;
            }
        }

        // A label names an enclosing statement. break search ends both loops.
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int rowFound = -1;
        search:
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (grid[r][c] == target) {
                    rowFound = r;
                    break search;
                }
            }
        }
        System.out.println("rowFound=" + rowFound);

        // continue rows abandons the current row and starts the next one.
        rows:
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 5) {
                    continue rows;
                }
            }
            System.out.println("cleanRow=" + row[0]);
        }

        // The same search expressed with a helper method and return.
        System.out.println("methodFound=" + findInGrid(grid, target));

        // A flag is another way to stop nested loops without a label.
        boolean done = false;
        for (int r = 0; r < grid.length && !done; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (grid[r][c] == target) {
                    done = true;
                    break;
                }
            }
        }
        System.out.println("flagDone=" + done);
    }
}
