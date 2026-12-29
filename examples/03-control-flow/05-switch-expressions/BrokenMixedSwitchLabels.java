/**
 * Intentionally broken source for Module 03 Chapter 05.
 * One switch block may use arrow rules or colon groups, not both.
 *
 *   javac BrokenMixedSwitchLabels.java
 */
public class BrokenMixedSwitchLabels {
    public static void main(String[] args) {
        int day = 3;
        String dayName = switch (day) {
            case 3 -> "Wednesday";
            default:
                yield "other";
        };
        System.out.println(dayName);
    }
}
