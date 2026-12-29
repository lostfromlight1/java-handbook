/**
 * Nested if and else-if chains for Module 03 Chapter 03.
 *
 * else if is else whose statement is another if. A chain tests conditions
 * in order and runs the first matching branch. Later tests are skipped.
 * Range chains therefore test the highest threshold first.
 *
 * Separate if statements are independent. More than one of them may run.
 *
 * Nested if means one if sits inside another. Combined tests can often be
 * written with &&. A guard clause handles an invalid or uninteresting case
 * first, then leaves the remaining path flatter.
 *
 * return value; finishes a method and yields that value to the caller.
 * return; finishes a void method such as main. Module 04 teaches methods
 * in depth. This file uses small helpers so a chain and a guard can be
 * named and reused.
 *
 * Compile and run:
 *   javac NestedElseIf.java
 *   java NestedElseIf
 *   java NestedElseIf 95
 *   java NestedElseIf 55
 *   java NestedElseIf 101
 *
 * Target: Java 21.
 */
public class NestedElseIf {

    /**
     * Letter grade for a score already known to be in 0..100.
     * Highest threshold is tested first so 95 becomes A, not a lower letter.
     */
    static String letter(int score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Same thresholds in the wrong order. A score of 95 matches >= 60 first
     * and never reaches the A test.
     */
    static String wrongOrderLetter(int score) {
        if (score >= 60) {
            return "pass-band";
        } else if (score >= 90) {
            return "A";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        int score = 85;
        // parseInt reads decimal text from the first argument so one program
        // can show several scores. NumberFormatException is Module 02.
        if (args.length > 0) {
            score = Integer.parseInt(args[0]);
        }
        System.out.println("score=" + score);

        // Guard: reject an out-of-range score before grading.
        if (score < 0 || score > 100) {
            System.out.println("range=invalid");
            return;
        }
        System.out.println("range=ok");

        System.out.println("letter=" + letter(score));
        System.out.println("wrongOrder=" + wrongOrderLetter(score));

        // Independent if statements. Both may run for a high score.
        if (score >= 60) {
            System.out.println("independentPass=yes");
        }
        if (score >= 90) {
            System.out.println("independentHonors=yes");
        } else {
            System.out.println("independentHonors=no");
        }

        // Nested if: the inner test runs only when the outer test succeeds.
        if (score >= 60) {
            if (score >= 90) {
                System.out.println("nested=honors");
            } else {
                System.out.println("nested=pass");
            }
        } else {
            System.out.println("nested=fail");
        }

        // && combines the two requirements into one condition.
        boolean honors = score >= 60 && score >= 90;
        System.out.println("andHonors=" + honors);
    }
}
