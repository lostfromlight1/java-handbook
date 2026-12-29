/**
 * Intentionally broken source for Module 03 Chapter 06.
 * A do statement ends with a semicolon after its condition.
 *
 *   javac BrokenDoWhileSemicolon.java
 */
public class BrokenDoWhileSemicolon {
    public static void main(String[] args) {
        int count = 0;
        do {
            count++;
        } while (count < 3) // missing ;
        System.out.println(count);
    }
}
