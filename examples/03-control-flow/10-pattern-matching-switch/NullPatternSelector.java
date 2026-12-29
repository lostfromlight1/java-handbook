/**
 * Intentionally failing program for Module 03 Chapter 10.
 * Type patterns and default do not match null. Without case null, a null
 * selector throws NullPointerException.
 *
 *   javac NullPatternSelector.java
 *   java NullPatternSelector
 */
public class NullPatternSelector {
    public static void main(String[] args) {
        Object value = null;
        String result = switch (value) {
            case String s -> "text";
            default -> "other";
        };
        System.out.println(result);
    }
}
