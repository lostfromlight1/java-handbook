/**
 * Intentionally broken source for Module 03 Chapter 09.
 * An unlabeled break needs an enclosing loop or switch statement.
 * An if statement is not a break target.
 *
 *   javac BrokenBreakOutside.java
 */
public class BrokenBreakOutside {
    public static void main(String[] args) {
        if (args.length == 0) {
            break;
        }
    }
}
