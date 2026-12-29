/**
 * Intentionally broken source for Module 02 Chapter 06.
 * A string literal cannot contain a raw line terminator. Use \n or a text block.
 *
 *   javac BrokenRawNewlineInString.java
 */
public class BrokenRawNewlineInString {
    public static void main(String[] args) {
        String broken = "line-one
line-two";
    }
}
