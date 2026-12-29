/**
 * Intentionally broken source for Module 03 Chapter 03.
 * Java has no elseif keyword. The spelling is else if.
 *
 *   javac BrokenElseifKeyword.java
 */
public class BrokenElseifKeyword {
    public static void main(String[] args) {
        int score = 85;
        if (score >= 90) {
            System.out.println("A");
        } elseif (score >= 60) {
            System.out.println("pass");
        }
    }
}
