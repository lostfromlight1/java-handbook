/**
 * Intentionally broken source for Module 02 Chapter 11.
 * A local must be definitely assigned before it is read.
 *
 *   javac BrokenUnassignedLocal.java
 */
public class BrokenUnassignedLocal {
    public static void main(String[] args) {
        int count;
        System.out.println(count);
    }
}
