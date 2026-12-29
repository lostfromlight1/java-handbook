/**
 * Intentionally broken source for Module 04 Chapter 01.
 * A call must name a method that exists.
 *
 *   javac BrokenUnknownCall.java
 */
public class BrokenUnknownCall {
    static void printBanner() {
        System.out.println("banner");
    }

    public static void main(String[] args) {
        // Misspelled: the declared name is printBanner.
        printBaner();
    }
}
