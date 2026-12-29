/**
 * Intentionally broken source for Module 03 Chapter 02.
 * if without else may skip the assignment, so a later read is not
 * definitely assigned.
 *
 *   javac BrokenOneBranchUnassigned.java
 */
public class BrokenOneBranchUnassigned {
    public static void main(String[] args) {
        int score = 85;
        String label;
        if (score >= 60) {
            label = "ok";
        }
        System.out.println(label);
    }
}
