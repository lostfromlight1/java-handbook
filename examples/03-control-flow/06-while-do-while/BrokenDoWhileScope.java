/**
 * Intentionally broken source for Module 03 Chapter 06.
 * A local declared inside the do block is out of scope in the condition.
 *
 *   javac BrokenDoWhileScope.java
 */
public class BrokenDoWhileScope {
    public static void main(String[] args) {
        do {
            // Declare count before the do statement so the condition can see it.
            int count = 1;
            System.out.println(count);
        } while (count < 3);
    }
}
