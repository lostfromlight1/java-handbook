/**
 * Intentionally broken source for Module 03 Chapter 04.
 * boolean is not a legal switch selector type. Use if / else.
 *
 *   javac BrokenBooleanSwitch.java
 */
public class BrokenBooleanSwitch {
    public static void main(String[] args) {
        boolean ready = true;
        switch (ready) {
            case true:
                System.out.println("ready");
                break;
            default:
                break;
        }
    }
}
