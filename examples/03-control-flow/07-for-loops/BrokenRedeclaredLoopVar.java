/**
 * Intentionally broken source for Module 03 Chapter 07.
 * A for-header local cannot reuse the name of a local already in scope.
 *
 *   javac BrokenRedeclaredLoopVar.java
 */
public class BrokenRedeclaredLoopVar {
    public static void main(String[] args) {
        int i = 10;
        // Use i = 0 without int, or pick another name.
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }
    }
}
