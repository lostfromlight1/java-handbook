/**
 * Intentionally broken source for Module 03 Chapter 09.
 * A labeled break must name a label on an enclosing statement.
 *
 *   javac BrokenUndefinedLabel.java
 */
public class BrokenUndefinedLabel {
    public static void main(String[] args) {
        outer:
        for (int i = 0; i < 3; i++) {
            // The label is spelled outer, so outr is undefined.
            break outr;
        }
    }
}
