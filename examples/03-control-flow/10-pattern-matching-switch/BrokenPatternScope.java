/**
 * Intentionally broken source for Module 03 Chapter 10.
 * A pattern variable is in scope only where its pattern matched.
 *
 *   javac BrokenPatternScope.java
 */
public class BrokenPatternScope {
    public static void main(String[] args) {
        Object value = "Java";
        switch (value) {
            case String s -> System.out.println(s);
            default -> System.out.println("other");
        }
        // s does not exist outside its case.
        System.out.println(s);
    }
}
