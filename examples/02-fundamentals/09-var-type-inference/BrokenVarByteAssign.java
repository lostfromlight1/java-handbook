/**
 * Intentionally broken source for Module 02 Chapter 09.
 * 100 is an int literal, so var small = 100 infers int.
 * An int variable cannot be assigned to a byte without a cast.
 *
 *   javac BrokenVarByteAssign.java
 */
public class BrokenVarByteAssign {
    public static void main(String[] args) {
        var small = 100;
        byte narrowed = small;
    }
}
