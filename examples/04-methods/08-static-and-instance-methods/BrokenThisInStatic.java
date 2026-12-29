/**
 * Intentionally broken source for Module 04 Chapter 08.
 * A static method has no current object, so this and instance
 * fields cannot be used there.
 *
 *   javac BrokenThisInStatic.java
 */
public class BrokenThisInStatic {
    int n = 1;

    static int read() {
        return this.n;
    }

    public static void main(String[] args) {
        System.out.println(read());
    }
}
