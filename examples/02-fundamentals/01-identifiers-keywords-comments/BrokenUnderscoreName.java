/**
 * Intentionally broken source for Module 02 Chapter 01.
 * A lone underscore is a keyword in Java 9 and later.
 * Java 21 also mentions unnamed variables, which are a preview feature
 * and are disabled unless --enable-preview is passed.
 *
 *   javac BrokenUnderscoreName.java
 */
public class BrokenUnderscoreName {
    public static void main(String[] args) {
        int _ = 1;
        System.out.println(_);
    }
}
