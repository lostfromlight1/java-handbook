/**
 * Intentionally broken source for Module 02 Chapter 10.
 * A blank final static field must be assigned by a static initializer.
 *
 *   javac BrokenStaticFinalUnassigned.java
 */
public class BrokenStaticFinalUnassigned {
    static final int LIMIT;

    public static void main(String[] args) {
        System.out.println(LIMIT);
    }
}
