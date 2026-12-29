/**
 * Runtime failure demo for Module 02 Chapter 06.
 *
 * missing is null, so it does not refer to a String object.
 * Calling a method on null throws NullPointerException.
 *
 * Compile and run:
 *   javac NullStringCall.java
 *   java NullStringCall
 */
public class NullStringCall {
    public static void main(String[] args) {
        String missing = null;
        // missing does not refer to a String object, so length() cannot run.
        System.out.println(missing.length());
    }
}
