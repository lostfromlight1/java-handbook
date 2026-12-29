/**
 * Intentionally broken source for Module 02 Chapter 02.
 * A local variable must be assigned before it is read.
 *
 *   javac BrokenUnassignedLocal.java
 */
public class BrokenUnassignedLocal {
    public static void main(String[] args) {
        int n;
        System.out.println(n);
    }
}
