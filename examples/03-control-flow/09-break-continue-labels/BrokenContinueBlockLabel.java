/**
 * Intentionally broken source for Module 03 Chapter 09.
 * A labeled continue must target a loop. A labeled plain block is rejected.
 *
 *   javac BrokenContinueBlockLabel.java
 */
public class BrokenContinueBlockLabel {
    public static void main(String[] args) {
        block:
        {
            for (int i = 0; i < 3; i++) {
                continue block;
            }
        }
    }
}
