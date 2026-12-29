/**
 * Intentionally broken source for Module 02 Chapter 14.
 * A statement after return in the same block cannot be reached.
 *
 *   javac BrokenUnreachableAfterReturn.java
 */
public class BrokenUnreachableAfterReturn {
    public static void main(String[] args) {
        System.out.println("before=ok");
        return;
        System.out.println("after=never");
    }
}
