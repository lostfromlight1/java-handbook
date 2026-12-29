/**
 * Intentionally broken source for Module 03 Chapter 04.
 * long is not a legal switch selector type.
 *
 *   javac BrokenLongSwitch.java
 */
public class BrokenLongSwitch {
    public static void main(String[] args) {
        long day = 3L;
        switch (day) {
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                break;
        }
    }
}
