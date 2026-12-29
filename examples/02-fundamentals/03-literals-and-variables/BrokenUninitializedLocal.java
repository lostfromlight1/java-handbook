/**
 * Intentionally broken source for Module 02 Chapter 03.
 * A local variable does not receive a default value.
 *
 *   javac BrokenUninitializedLocal.java
 */
public class BrokenUninitializedLocal {
    public static void main(String[] args) {
        int count;
        System.out.println(count);
    }
}
