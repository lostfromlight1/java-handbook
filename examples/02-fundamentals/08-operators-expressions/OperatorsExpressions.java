/**
 * Operators, precedence, and expressions for Module 02 Chapter 08.
 *
 * An expression produces a value. Operators combine operands into a new value.
 * Parentheses override precedence. * / % bind tighter than + -.
 *
 * Integer / truncates toward zero. % keeps a remainder with the dividend's sign.
 * Comparison operators produce boolean values.
 *
 * && and || short-circuit. & and | on booleans always evaluate both sides.
 * Assignment = is an expression: it stores a value and also yields that value.
 *
 * Prefix ++ yields the value after the increment.
 * Postfix ++ yields the value before the increment.
 *
 * The conditional operator condition ? a : b evaluates only the chosen branch.
 *
 * Compile and run:
 *   javac OperatorsExpressions.java
 *   java OperatorsExpressions
 *
 * Target: Java 21.
 */
public class OperatorsExpressions {

    public static void main(String[] args) {
        // * binds tighter than +, so 2 + 3 * 4 is 14, not 20.
        System.out.println("plusTimes=" + (2 + 3 * 4));
        System.out.println("parens=" + ((2 + 3) * 4));

        // Integer division truncates. Remainder has the dividend's sign.
        System.out.println("intDiv=" + (5 / 2));
        System.out.println("intRem=" + (5 % 2));
        System.out.println("negRem=" + (-5 % 2));

        int count = 7;
        System.out.println("countGt5=" + (count > 5));
        System.out.println("countEq7=" + (count == 7));
        System.out.println("countNe7=" + (count != 7));

        boolean ready = true;
        boolean done = false;
        System.out.println("and=" + (ready && done));
        System.out.println("or=" + (ready || done));
        System.out.println("notReady=" + (!ready));

        // && skips the right operand when the left operand is false.
        boolean rightRan = false;
        boolean skipped = false && (rightRan = true);
        System.out.println("shortCircuitAnd=" + skipped);
        System.out.println("rightRanAfterAnd=" + rightRan);

        // & on booleans always evaluates both sides, so the assignment runs.
        rightRan = false;
        boolean bothSides = false & (rightRan = true);
        System.out.println("eagerAnd=" + bothSides);
        System.out.println("rightRanAfterEager=" + rightRan);

        // = stores and also yields the stored value.
        int stored;
        int yielded = stored = 9;
        System.out.println("stored=" + stored);
        System.out.println("yielded=" + yielded);

        count += 3;
        System.out.println("afterPlusEquals=" + count);

        // Prefix yields the new value. Postfix yields the old value.
        int n = 1;
        System.out.println("prefix=" + (++n));
        System.out.println("afterPrefix=" + n);
        System.out.println("postfix=" + (n++));
        System.out.println("afterPostfix=" + n);

        // Only the chosen branch of ? : is evaluated.
        String label = (count > 5) ? "big" : "small";
        System.out.println("label=" + label);

        // + with a String concatenates, even after numeric grouping on the left.
        System.out.println("mixedPlus=" + (1 + 2 + " items"));
    }
}
