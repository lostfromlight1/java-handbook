/**
 * Intentionally broken source for Module 03 Chapter 09.
 * A statement directly after break in the same block is unreachable.
 *
 *   javac BrokenAfterBreak.java
 */
public class BrokenAfterBreak {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            break;
            // break always leaves the loop, so this line can never run.
            System.out.println(i);
        }
    }
}
