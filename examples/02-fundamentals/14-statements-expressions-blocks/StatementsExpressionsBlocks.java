/**
 * Statements, expressions, and blocks for Module 02 Chapter 14.
 *
 * An expression produces a value. A statement performs an action. Only some
 * expressions may stand as statements: assignment, increment and decrement,
 * method invocation, and class instance creation. Array creation is not a
 * statement expression.
 *
 * An empty statement is a lone semicolon. It does nothing and completes
 * normally.
 *
 * A block groups statements in braces and is a scope boundary for locals.
 *
 * if (false) still compiles. The body is allowed for conditional compilation.
 * while (false) is different: its body is an unreachable-statement error.
 *
 * return; leaves main. A statement after that return in the same block would
 * be unreachable.
 *
 * Compile and run:
 *   javac StatementsExpressionsBlocks.java
 *   java StatementsExpressionsBlocks
 *   java StatementsExpressionsBlocks stop
 *
 * Target: Java 21.
 */
public class StatementsExpressionsBlocks {

    public static void main(String[] args) {
        int count = 1;

        // Assignment is an expression. Used as a statement, the value is discarded.
        count = count + 1;
        System.out.println("afterAssign=" + count);

        // Increment is also a statement expression. The produced value is discarded.
        count++;
        System.out.println("afterIncrement=" + count);

        // A method invocation may be a statement even when it returns a value.
        // println returns void, so there is no value to discard.
        System.out.println("printed=ok");

        // The empty statement does nothing.
        ;
        System.out.println("afterEmpty=ok");

        // A block groups statements. inner is visible only inside these braces.
        {
            int inner = 7;
            System.out.println("inner=" + inner);
        }

        // if (false) compiles. This body is skipped at run time.
        if (false) {
            System.out.println("ifFalseBody=ran");
        }
        System.out.println("afterIfFalse=ok");

        // A stray semicolon after if is an empty statement. The println is
        // not controlled by the if.
        boolean ready = false;
        if (ready)
            ;
        System.out.println("afterEmptyIf=always");

        // return; completes main abruptly. The later println runs only when
        // this early return is skipped.
        if (args.length > 0 && args[0].equals("stop")) {
            System.out.println("early=stop");
            return;
        }
        System.out.println("finished=ok");
    }
}
