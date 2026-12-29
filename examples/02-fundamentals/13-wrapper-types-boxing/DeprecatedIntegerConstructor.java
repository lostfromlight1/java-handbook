/**
 * Deprecated constructor demo for Module 02 Chapter 13.
 * Integer(int) still compiles on Java 21, and javac warns that it is
 * deprecated for removal. Prefer Integer.valueOf.
 *
 *   javac -Xlint:removal DeprecatedIntegerConstructor.java
 *   java DeprecatedIntegerConstructor
 */
public class DeprecatedIntegerConstructor {
    public static void main(String[] args) {
        Integer constructed = new Integer(42);
        System.out.println("constructed=" + constructed);
    }
}
