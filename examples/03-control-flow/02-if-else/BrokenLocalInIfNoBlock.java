/**
 * Intentionally broken source for Module 03 Chapter 02.
 * A local declaration statement needs a block. It cannot be the single
 * substatement of if.
 *
 *   javac BrokenLocalInIfNoBlock.java
 */
public class BrokenLocalInIfNoBlock {
    public static void main(String[] args) {
        boolean ready = true;
        if (ready)
            int bonus = 5;
        System.out.println(ready);
    }
}
