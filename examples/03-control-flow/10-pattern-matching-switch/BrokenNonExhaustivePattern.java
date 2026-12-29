/**
 * Intentionally broken source for Module 03 Chapter 10.
 * A switch statement with a pattern is an enhanced switch statement and
 * must be exhaustive. Add default.
 *
 *   javac BrokenNonExhaustivePattern.java
 */
public class BrokenNonExhaustivePattern {
    public static void main(String[] args) {
        Object value = "Java";
        switch (value) {
            case String s -> System.out.println(s);
        }
    }
}
