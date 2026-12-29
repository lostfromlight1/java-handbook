/**
 * Runtime failure for Module 04 Chapter 07.
 *
 * Each call to dive creates another frame. There is no base case, so
 * the calls continue until a new frame cannot be created. The JVM
 * then throws StackOverflowError.
 *
 *   javac Overflow.java
 *   java Overflow
 */
public class Overflow {
    // Recursive call with no stopping point. Each dive waits for the
    // next dive, so frames keep accumulating on the stack.
    static void dive() {
        dive();
    }

    public static void main(String[] args) {
        // try runs the overflowing calls. catch handles the error so
        // the program can print one teaching line instead of a full
        // stack trace. Module 14 covers try and catch in full.
        // Catching is a demo shortcut. The useful fix is to stop the
        // unbounded calls.
        try {
            dive();
        } catch (StackOverflowError e) {
            // getSimpleName returns StackOverflowError without the
            // java.lang package prefix.
            System.out.println("overflow=" + e.getClass().getSimpleName());
        }
    }
}
