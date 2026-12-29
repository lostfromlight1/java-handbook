/**
 * Intentionally failing program for Module 03 Chapter 05.
 * A String switch expression with a null selector throws
 * NullPointerException when no case null label is present.
 *
 *   javac NullSwitchExpression.java
 *   java NullSwitchExpression
 */
public class NullSwitchExpression {
    public static void main(String[] args) {
        String command = null;
        String action = switch (command) {
            case "stop" -> "halt";
            default -> "other";
        };
        System.out.println(action);
    }
}
