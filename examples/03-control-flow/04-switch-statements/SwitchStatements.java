/**
 * Classic switch statements for Module 03 Chapter 04.
 *
 * A switch statement evaluates a selector, then transfers control to a
 * matching case label or to default. Classic case labels use a colon and
 * a statement group. Without break, execution falls through into the next
 * group, including later case labels.
 *
 * The selector may be char, byte, short, int, their wrappers, or String.
 * Primitive long, boolean, float, and double are not switch selector types. Case
 * constants must be constant expressions. String cases match with equals.
 *
 * Arrow rules, yield, and pattern / null cases are later chapters.
 *
 * Compile and run:
 *   javac SwitchStatements.java
 *   java SwitchStatements
 *   java SwitchStatements 6
 *   java SwitchStatements stop
 *
 * Target: Java 21.
 */
public class SwitchStatements {

    // Constant variable: legal as a case label because 3 is a constant
    // expression. A parseInt local would not be legal in a case label.
    static final int WEDNESDAY = 3;

    /**
     * JLS fall-through demo. Missing break lets case 2 continue into case 3.
     */
    static void howMany(int k) {
        System.out.println("howMany k=" + k);
        switch (k) {
            case 1:
                System.out.print("one ");
            case 2:
                System.out.print("too ");
            case 3:
                System.out.println("many");
        }
    }

    public static void main(String[] args) {
        int day = 3;
        String command = "go";
        // "stop" selects the String switch. Any other argument is parsed as
        // a day number. parseInt can throw; that failure is Module 02.
        if (args.length > 0) {
            if (args[0].equals("stop")) {
                command = "stop";
            } else {
                day = Integer.parseInt(args[0]);
            }
        }
        System.out.println("day=" + day);
        System.out.println("command=" + command);

        // Colon cases with break. WEDNESDAY is the constant 3.
        switch (day) {
            case 1:
                System.out.println("dayName=Monday");
                break;
            case WEDNESDAY:
                System.out.println("dayName=Wednesday");
                break;
            case 6:
            case 7:
                // Stacked labels share one group: Saturday or Sunday.
                System.out.println("dayName=weekend");
                break;
            default:
                System.out.println("dayName=other");
                break;
        }

        // Comma-separated constants are another way to share a group.
        switch (day) {
            case 6, 7:
                System.out.println("commaWeekend=yes");
                break;
            default:
                System.out.println("commaWeekend=no");
                break;
        }

        // String switch compares with equals, not ==.
        switch (command) {
            case "stop":
                System.out.println("action=halt");
                break;
            case "go":
                System.out.println("action=start");
                break;
            default:
                System.out.println("action=unknown");
                break;
        }

        char grade = 'B';
        switch (grade) {
            case 'A', 'B':
                System.out.println("gradeBand=pass");
                break;
            default:
                System.out.println("gradeBand=other");
                break;
        }

        howMany(2);

        // Integer selector is unboxed, then matched like int.
        Integer boxedDay = day;
        switch (boxedDay) {
            case 3:
                System.out.println("boxed=Wednesday");
                break;
            case 6, 7:
                System.out.println("boxed=weekend");
                break;
            default:
                System.out.println("boxed=other");
                break;
        }
    }
}
