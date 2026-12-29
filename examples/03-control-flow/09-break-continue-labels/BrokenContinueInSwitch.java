/**
 * Intentionally broken source for Module 03 Chapter 09.
 * continue needs an enclosing loop. A switch statement alone is not enough.
 *
 *   javac BrokenContinueInSwitch.java
 */
public class BrokenContinueInSwitch {
    public static void main(String[] args) {
        switch (args.length) {
            case 0:
                continue;
            default:
                System.out.println("args");
        }
    }
}
