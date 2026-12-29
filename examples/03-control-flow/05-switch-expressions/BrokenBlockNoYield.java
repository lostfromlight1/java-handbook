/**
 * Intentionally broken source for Module 03 Chapter 05.
 * A switch-expression block rule that can finish without yield is illegal.
 *
 *   javac BrokenBlockNoYield.java
 */
public class BrokenBlockNoYield {
    public static void main(String[] args) {
        int day = 3;
        String dayName = switch (day) {
            case 3 -> {
                System.out.println("Wednesday");
            }
            default -> "other";
        };
        System.out.println(dayName);
    }
}
