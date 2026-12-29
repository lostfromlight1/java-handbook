/**
 * Intentionally broken source for Module 03 Chapter 07.
 * var may declare one loop variable. A compound declaration with var is
 * rejected. Use an explicit type such as int for a pair.
 *
 *   javac BrokenVarPair.java
 */
public class BrokenVarPair {
    public static void main(String[] args) {
        for (var left = 0, right = 4; left < right; left++, right--) {
            System.out.println(left);
        }
    }
}
