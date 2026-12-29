/**
 * Intentionally broken source for Module 03 Chapter 10.
 * case null requires a reference selector. A primitive int is never null.
 *
 *   javac BrokenNullOnInt.java
 */
public class BrokenNullOnInt {
    public static void main(String[] args) {
        int day = 3;
        String result = switch (day) {
            case null -> "none";
            default -> "day";
        };
        System.out.println(result);
    }
}
