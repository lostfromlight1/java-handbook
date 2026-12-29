/**
 * Intentionally broken source for Module 03 Chapter 08.
 * String is neither an array nor an Iterable, so for-each cannot walk it.
 * Use text.toCharArray() or an index loop with charAt.
 *
 *   javac BrokenForEachString.java
 */
public class BrokenForEachString {
    public static void main(String[] args) {
        for (char c : "abc") {
            System.out.println(c);
        }
    }
}
