/**
 * Intentionally broken source for Module 03 Chapter 03.
 * else if still needs parentheses around the second condition.
 *
 *   javac BrokenElseIfMissingParen.java
 */
public class BrokenElseIfMissingParen {
    public static void main(String[] args) {
        int score = 85;
        if (score >= 90) {
            System.out.println("A");
        } else if score >= 60 {
            System.out.println("pass");
        }
    }
}
