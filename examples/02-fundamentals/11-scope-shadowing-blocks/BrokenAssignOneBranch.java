/**
 * Intentionally broken source for Module 02 Chapter 11.
 * The compiler does not assume a non-constant condition is true.
 * chosen might stay unassigned when ready is false.
 *
 *   javac BrokenAssignOneBranch.java
 */
public class BrokenAssignOneBranch {
    public static void main(String[] args) {
        boolean ready = args.length >= 0;
        int chosen;
        if (ready) {
            chosen = 7;
        }
        System.out.println(chosen);
    }
}
