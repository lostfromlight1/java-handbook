/**
 * Intentionally broken source for Module 02 Chapter 07.
 *
 * 100 fits in a byte, but value is an int variable, not a constant.
 * The compiler will not narrow a variable without a cast.
 *
 *   javac BrokenIntVariableToByte.java
 */
public class BrokenIntVariableToByte {
    public static void main(String[] args) {
        int value = 100;
        byte small = value;
    }
}
