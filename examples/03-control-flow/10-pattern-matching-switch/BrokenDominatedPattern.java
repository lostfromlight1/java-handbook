/**
 * Intentionally broken source for Module 03 Chapter 10.
 * Object o matches every non-null value, so a later String s can never be
 * reached. Put the more specific pattern first.
 *
 *   javac BrokenDominatedPattern.java
 */
public class BrokenDominatedPattern {
    public static void main(String[] args) {
        Object value = "Java";
        String result = switch (value) {
            case Object o -> "object";
            case String s -> "text";
        };
        System.out.println(result);
    }
}
