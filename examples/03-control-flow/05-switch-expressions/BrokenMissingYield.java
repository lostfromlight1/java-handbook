/**
 * Intentionally broken source for Module 03 Chapter 05.
 * A block rule in a switch expression must yield a value. A lone string
 * expression is not a statement, and the block can complete normally.
 *
 *   javac BrokenMissingYield.java
 */
public class BrokenMissingYield {
    public static void main(String[] args) {
        int day = 3;
        String dayName = switch (day) {
            case 3 -> {
                "Wednesday";
            }
            default -> "other";
        };
        System.out.println(dayName);
    }
}
