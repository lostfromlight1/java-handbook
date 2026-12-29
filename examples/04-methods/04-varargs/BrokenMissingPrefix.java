/**
 * Intentionally broken source for Module 04 Chapter 04.
 * The varargs list may be empty, but a parameter written before it is
 * still required. join() supplies no separator.
 *
 *   javac BrokenMissingPrefix.java
 */
public class BrokenMissingPrefix {
    static void join(String separator, String... parts) {
    }

    public static void main(String[] args) {
        join();
    }
}
