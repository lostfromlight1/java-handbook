/**
 * Intentionally broken source for Module 03 Chapter 02.
 * else is not a statement by itself. It must follow an if.
 *
 *   javac BrokenElseWithoutIf.java
 */
public class BrokenElseWithoutIf {
    public static void main(String[] args) {
        else {
            System.out.println("orphan");
        }
    }
}
