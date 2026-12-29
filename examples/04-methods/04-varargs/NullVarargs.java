/**
 * Runtime failure for Module 04 Chapter 04.
 * Passing null to int... compiles. The method then receives a null array,
 * and reading values.length throws NullPointerException.
 *
 *   javac NullVarargs.java
 *   java NullVarargs
 */
public class NullVarargs {
    static int lengthOf(int... values) {
        return values.length;
    }

    public static void main(String[] args) {
        System.out.println(lengthOf(null));
    }
}
