/**
 * Intentionally broken source for Module 02 Chapter 10.
 * A blank final instance field must be assigned by the end of every
 * constructor.
 *
 *   javac BrokenInstanceFinalUnassigned.java
 */
public class BrokenInstanceFinalUnassigned {
    static class Limit {
        final int max;

        Limit() {
        }
    }

    public static void main(String[] args) {
        Limit limit = new Limit();
        System.out.println(limit.max);
    }
}
