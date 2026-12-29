/**
 * Intentionally failing program for Module 03 Chapter 04.
 * A classic String switch with a null selector throws NullPointerException
 * when no case null label is present.
 *
 *   javac NullSwitchSelector.java
 *   java NullSwitchSelector
 */
public class NullSwitchSelector {
    public static void main(String[] args) {
        String command = null;
        switch (command) {
            case "stop":
                System.out.println("halt");
                break;
            default:
                System.out.println("other");
                break;
        }
    }
}
