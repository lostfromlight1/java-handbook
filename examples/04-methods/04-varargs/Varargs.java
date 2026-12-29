/**
 * Varargs for Module 04 Chapter 04.
 *
 * A varargs parameter, written Type... name, lets a caller pass zero or
 * more arguments. Inside the method the parameter is an array. A fixed
 * parameter before the varargs parameter is still required.
 *
 * Compile and run:
 *   javac Varargs.java
 *   java Varargs
 *
 * Target: Java 21.
 */
public class Varargs {

    // The caller may pass no ints, several ints, or an existing int array.
    // In every case, values is an int[]. An empty call supplies length 0.
    static int sum(int... values) {
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }

    // separator is a normal required parameter. parts may be empty.
    static String join(String separator, String... parts) {
        String result = "";
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                result += separator;
            }
            result += parts[i];
        }
        return result;
    }

    // When both overloads exist, one int argument selects the fixed method.
    // Zero arguments, two arguments, or an int array select the varargs method.
    static String kind(int value) {
        return "fixed:" + value;
    }

    static String kind(int... values) {
        return "varargs:" + values.length;
    }

    // text(null) is a varargs call: null is passed as the array itself.
    // text((Object) null) selects the fixed Object overload instead.
    static String text(Object value) {
        return "object";
    }

    static String text(Object... values) {
        return values == null ? "objects:null" : "objects:" + values.length;
    }

    static String words(String value) {
        return "one";
    }

    static String words(String... values) {
        return "many:" + values.length;
    }

    // If the caller passes an existing array, values is that same array.
    // Writing values[0] changes the caller's array.
    // If the caller passes separate arguments, Java builds a new array,
    // so changing values[0] does not change the caller's variables.
    static void bump(int... values) {
        if (values.length > 0) {
            values[0] = 99;
        }
    }

    public static void main(String[] args) {
        System.out.println("empty=" + sum());
        System.out.println("three=" + sum(4, 5, 6));
        int[] data = {1, 2, 3};
        System.out.println("array=" + sum(data));
        System.out.println("joinNone=" + join("-"));
        System.out.println("joinTwo=" + join("-", "A", "B"));
        System.out.println("fixed=" + kind(7));
        System.out.println("none=" + kind());
        System.out.println("two=" + kind(7, 8));
        System.out.println("arrayKind=" + kind(data));
        System.out.println("textOne=" + text("Ada"));
        System.out.println("textNone=" + text());
        System.out.println("textNull=" + text(null));
        System.out.println("textCast=" + text((Object) null));
        System.out.println("wordsOne=" + words("Ada"));
        System.out.println("wordsNone=" + words());
        bump(data);
        System.out.println("afterBump=" + data[0]);
        int first = 9;
        bump(first, 2);
        System.out.println("afterValues=" + first);
        // String.format is a library varargs method. The format string is required;
        // the remaining arguments fill the % placeholders.
        System.out.println("printf=" + String.format("%s=%d", "n", 3));
    }
}
