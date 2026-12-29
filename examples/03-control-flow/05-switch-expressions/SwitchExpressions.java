/**
 * Switch expressions and arrow cases for Module 03 Chapter 05.
 *
 * A switch expression produces a value. Every possible selector value must
 * be handled. Arrow rules do not fall through: only the matching rule runs.
 *
 * A rule may be a single expression, a block that yields a value, or a
 * throw. yield sends a value out of a switch expression. It is not return.
 *
 * Arrow rules can also appear in a switch statement. In a statement, the
 * right-hand side is an action, and a produced value is discarded.
 *
 * A switch expression may also use colon groups, but then each path must
 * yield. This chapter prefers arrows.
 *
 * Compile and run:
 *   javac SwitchExpressions.java
 *   java SwitchExpressions
 *   java SwitchExpressions 6
 *   java SwitchExpressions 9
 *
 * Target: Java 21.
 */
public class SwitchExpressions {

    public static void main(String[] args) {
        int day = 3;
        // parseInt reads a day number from the first argument.
        if (args.length > 0) {
            day = Integer.parseInt(args[0]);
        }
        System.out.println("day=" + day);

        // Arrow switch expression: the matching rule's expression is the value.
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 3 -> "Wednesday";
            case 6, 7 -> "weekend";
            default -> "other";
        };
        System.out.println("dayName=" + dayName);

        // A block rule needs yield when the switch is an expression.
        String kind = switch (day) {
            case 6, 7 -> {
                System.out.println("yieldBlock=weekend");
                yield "rest";
            }
            default -> {
                yield "work";
            }
        };
        System.out.println("kind=" + kind);

        // Arrow switch statement: actions, no fall-through, no required value.
        switch (day) {
            case 3 -> System.out.println("arrowStmt=Wednesday");
            case 6, 7 -> System.out.println("arrowStmt=weekend");
            default -> System.out.println("arrowStmt=other");
        }

        // Colon switch expression: yield produces the value of each group.
        String colonName = switch (day) {
            case 3:
                yield "Wednesday";
            case 6:
            case 7:
                yield "weekend";
            default:
                yield "other";
        };
        System.out.println("colonName=" + colonName);
    }
}
