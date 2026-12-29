/**
 * Boolean conditions for Module 03 Chapter 01.
 *
 * A condition is a boolean or Boolean expression. Java does not treat 0, 1,
 * or a String as true or false. Write the comparison you mean, such as
 * count != 0, name != null, or text.equals("Ada").
 *
 * && and || short-circuit: the right operand is skipped when the left
 * operand already decides the result. Eager & and | always evaluate both
 * sides. Use short-circuit when the right side is unsafe or expensive
 * unless the left side succeeded.
 *
 * An if statement evaluates its condition, unboxes a Boolean if needed, and
 * runs the body only when the resulting value is true. if / else is
 * introduced here only as the two-path use of a condition. Nested chains
 * and dangling else are later chapters.
 *
 * Compile and run:
 *   javac BooleanConditions.java
 *   java BooleanConditions
 *   java BooleanConditions Ada
 *
 * Target: Java 21.
 */
public class BooleanConditions {

    /**
     * Marks that a condition operand actually ran, then returns value.
     * Used to show short-circuit versus eager evaluation.
     */
    static boolean mark(String label, boolean value) {
        System.out.println("ran=" + label);
        return value;
    }

    public static void main(String[] args) {
        int score = 85;
        // A comparison produces a boolean. That boolean is a legal condition.
        boolean passing = score >= 60;
        System.out.println("passing=" + passing);
        if (passing) {
            System.out.println("path=pass");
        }

        // Java has no truthy integers. Write the comparison explicitly.
        int remaining = 0;
        if (remaining != 0) {
            System.out.println("remaining=nonzero");
        } else {
            System.out.println("remaining=zero");
        }

        // Short-circuit protects a method call on a possibly missing string.
        // args[0] is read only when at least one argument exists.
        String name = null;
        if (args.length > 0) {
            name = args[0];
        }
        boolean namedAda = name != null && name.equals("Ada");
        System.out.println("namedAda=" + namedAda);
        if (namedAda) {
            System.out.println("greeting=Ada");
        } else {
            System.out.println("greeting=missing");
        }

        // == on String references tests identity. equals tests content.
        String left = new String("Java");
        String right = new String("Java");
        System.out.println("sameIdentity=" + (left == right));
        System.out.println("sameText=" + left.equals(right));
        if (left.equals(right)) {
            System.out.println("textMatch=yes");
        }

        // && binds tighter than ||. Parentheses show the other grouping.
        boolean orThenAnd = true || false && false;
        boolean parenFirst = (true || false) && false;
        System.out.println("orThenAnd=" + orThenAnd);
        System.out.println("parenFirst=" + parenFirst);

        // Exclusive or is true when the two boolean operands differ.
        boolean onlyOneReady = true ^ false;
        System.out.println("onlyOneReady=" + onlyOneReady);

        // NaN is not equal to itself. Double.isNaN is the test that works.
        double missingNumber = Double.NaN;
        System.out.println("nanEqNan=" + (missingNumber == missingNumber));
        System.out.println("nanIsNaN=" + Double.isNaN(missingNumber));
        if (Double.isNaN(missingNumber)) {
            System.out.println("number=missing");
        }

        // A Boolean condition is unboxed. TRUE becomes the primitive true.
        Boolean boxedReady = Boolean.TRUE;
        if (boxedReady) {
            System.out.println("boxedReady=yes");
        }

        // && skips the right mark when the left mark returns false.
        boolean andSkip = mark("andLeft", false) && mark("andRightSkipped", true);
        System.out.println("andSkip=" + andSkip);

        // || skips the right mark when the left mark returns true.
        boolean orSkip = mark("orLeft", true) || mark("orRightSkipped", false);
        System.out.println("orSkip=" + orSkip);

        // Eager & evaluates the right mark even when the left is false.
        boolean eagerAnd = mark("eagerLeft", false) & mark("eagerRight", true);
        System.out.println("eagerAnd=" + eagerAnd);

        // if (ready = true) assigns true, then tests that true. The body
        // always runs. Prefer == when you mean a comparison.
        boolean ready = false;
        if (ready = true) {
            System.out.println("assignAlways=yes");
        }
        System.out.println("readyAfterAssign=" + ready);
    }
}
