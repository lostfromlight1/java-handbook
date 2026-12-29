/**
 * Surprising but legal source for Module 02 Chapter 01.
 *
 * The compiler translates Unicode escapes such as \u000a before it
 * recognizes comments. \u000a is a line feed, so the // comment ends
 * early and the leftover text becomes a real statement.
 *
 * Do not write comments this way. This file exists so the chapter can
 * show a real compiler result.
 *
 * Compile and run:
 *   javac UnicodeEscapeInComment.java
 *   java UnicodeEscapeInComment
 *
 * Target: Java 21.
 */
public class UnicodeEscapeInComment {
    public static void main(String[] args) {
        // this looks like a comment \u000a System.out.println("escaped-newline-ran");
        System.out.println("after-escape-comment");
    }
}
