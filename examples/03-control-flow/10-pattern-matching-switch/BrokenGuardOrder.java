/**
 * Intentionally broken source for Module 03 Chapter 10.
 * An unguarded pattern dominates a later guarded pattern of the same type.
 * Put the guarded case first.
 *
 *   javac BrokenGuardOrder.java
 */
public class BrokenGuardOrder {
    public static void main(String[] args) {
        Object value = "";
        String result = switch (value) {
            case String s -> "text";
            case String s when s.isEmpty() -> "empty";
            default -> "other";
        };
        System.out.println(result);
    }
}
