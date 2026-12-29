/**
 * if / else for Module 03 Chapter 02.
 *
 * An if statement evaluates a boolean or Boolean condition. The then
 * substatement runs only when the condition is true. An else substatement
 * runs only when the condition is false. Exactly one of those two paths
 * runs in if-then-else.
 *
 * The body may be a single statement or a block. Indentation does not
 * group statements. A stray semicolon after if is an empty statement, so
 * the next line is outside the if.
 *
 * An else attaches to the innermost if that still needs an else. Braces
 * make the intended owner obvious. Locals declared in a branch stay in
 * that branch. A local assigned in only one branch of if-then is not
 * definitely assigned after the if.
 *
 * Compile and run:
 *   javac IfElse.java
 *   java IfElse
 *   java IfElse 55
 *
 * Target: Java 21.
 */
public class IfElse {

    /**
     * Prints the dangling-else binding for one pair of flags.
     * The unbraced else belongs to the inner if, not the outer if.
     */
    static void showUnbraced(boolean outer, boolean inner) {
        System.out.println("unbraced outer=" + outer + " inner=" + inner);
        // Misleading indent: else lines up with the outer if, but Java
        // binds it to the inner if.
        if (outer)
            if (inner)
                System.out.println("unbracedThen=both");
        else
            System.out.println("unbracedElse=innerFalse");
    }

    /**
     * Same flags, with braces so the else belongs to the outer if.
     */
    static void showBraced(boolean outer, boolean inner) {
        System.out.println("braced outer=" + outer + " inner=" + inner);
        if (outer) {
            if (inner) {
                System.out.println("bracedThen=both");
            }
        } else {
            System.out.println("bracedElse=outerFalse");
        }
    }

    public static void main(String[] args) {
        int score = 85;
        // parseInt reads decimal text. This chapter uses it only so one
        // run can take the failing path. NumberFormatException is Module 02.
        if (args.length > 0) {
            score = Integer.parseInt(args[0]);
        }
        System.out.println("score=" + score);

        // if-then: the body runs only when the condition is true.
        if (score >= 60) {
            System.out.println("then=pass");
        }
        System.out.println("afterThen=always");

        // if-then-else: exactly one path runs.
        if (score >= 60) {
            System.out.println("grade=pass");
        } else {
            System.out.println("grade=fail");
        }

        // A single statement without braces is legal. The next statement
        // after the if is not part of the body, even if it is indented.
        if (score >= 90)
            System.out.println("band=A");
        System.out.println("afterBand=always");

        // The semicolon is an empty statement. The println is not controlled
        // by the if.
        boolean ready = false;
        if (ready)
            ;
        System.out.println("emptyIfNext=always");

        // outer false: the inner if, including its else, is skipped.
        showUnbraced(false, true);
        // outer true, inner false: the unbraced else runs.
        showUnbraced(true, false);
        // Braces attach else to the outer if, so outer false takes that else.
        showBraced(false, true);

        // Both branches assign label, so the later read is legal.
        String label;
        if (score >= 60) {
            label = "ok";
        } else {
            label = "low";
        }
        System.out.println("label=" + label);

        // bonus is visible only inside this block.
        if (score >= 60) {
            int bonus = 5;
            System.out.println("bonus=" + bonus);
        }
    }
}
