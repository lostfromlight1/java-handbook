/**
 * Intentionally broken source for Module 03 Chapter 08.
 * Each element must be assignable to the loop variable.
 *
 *   javac BrokenForEachType.java
 */
public class BrokenForEachType {
    public static void main(String[] args) {
        String[] names = {"Ada", "Grace"};
        // A String cannot be stored in an int.
        for (int name : names) {
            System.out.println(name);
        }
    }
}
