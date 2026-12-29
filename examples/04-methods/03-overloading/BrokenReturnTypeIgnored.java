/**
 * Intentionally broken source for Module 04 Chapter 03.
 * Overload resolution ignores the return type. test("Ada") selects
 * test(String), whose result is an int, even though the caller asked
 * for a String and test(Object) would have returned one.
 *
 *   javac BrokenReturnTypeIgnored.java
 */
public class BrokenReturnTypeIgnored {
    static int test(String s) {
        return s.length();
    }

    static String test(Object o) {
        return "obj";
    }

    public static void main(String[] args) {
        String s = test("Ada");
        System.out.println(s);
    }
}
