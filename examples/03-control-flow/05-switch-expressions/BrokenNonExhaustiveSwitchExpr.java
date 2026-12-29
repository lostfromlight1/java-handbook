/**
 * Intentionally broken source for Module 03 Chapter 05.
 * A switch expression must cover every possible selector value.
 *
 *   javac BrokenNonExhaustiveSwitchExpr.java
 */
public class BrokenNonExhaustiveSwitchExpr {
    public static void main(String[] args) {
        int day = 3;
        String dayName = switch (day) {
            case 3 -> "Wednesday";
        };
        System.out.println(dayName);
    }
}
