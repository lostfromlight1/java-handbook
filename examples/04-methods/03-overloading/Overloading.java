/**
 * Overloading for Module 04 Chapter 03.
 *
 * Overloading means several methods share a name and differ in their
 * parameter lists. The compiler chooses one method from the compile-time
 * types of the arguments. That choice happens before the program runs.
 *
 * Compile and run:
 *   javac Overloading.java
 *   java Overloading
 *
 * Target: Java 21.
 */
public class Overloading {

    // Same name, same parameter count, different parameter types.
    // max(3, 9) selects the int version. max(3, 9.5) widens 3 to 3.0
    // and selects the double version.
    static int max(int left, int right) {
        return left > right ? left : right;
    }

    static double max(double left, double right) {
        return left > right ? left : right;
    }

    // A different number of parameters is also a different signature.
    static String describe() {
        return "none";
    }

    static String describe(String name) {
        return name;
    }

    // Parameter order matters when the types differ.
    // pair(3, "Ada") and pair("Ada", 3) select different methods.
    static String pair(int count, String name) {
        return count + ":" + name;
    }

    static String pair(String name, int count) {
        return name + ":" + count;
    }

    // 'A' is a char literal, so kind('A') selects kind(char).
    // 65 is an int literal, so kind(65) selects kind(int).
    static String kind(char value) {
        return "char:" + value;
    }

    static String kind(int value) {
        return "int:" + value;
    }

    // Four overloads of numeric. The compiler picks the most specific
    // match. Widening happens before boxing: numeric(1) selects int,
    // not Integer. A char widens to int. A double has no primitive
    // overload here, so it boxes to Double and then matches Object.
    // null matches the most specific reference overload, which is Integer.
    static String numeric(int value) {
        return "int";
    }

    static String numeric(long value) {
        return "long";
    }

    static String numeric(Integer value) {
        return "Integer";
    }

    static String numeric(Object value) {
        return "Object";
    }

    // Phase 1 of overload resolution does not use boxing.
    // The int argument 1 widens to long, so preferWiden(1) selects long.
    static String preferWiden(long value) {
        return "long";
    }

    static String preferWiden(Integer value) {
        return "Integer";
    }

    // String is more specific than Object, so a String literal and null
    // both select text(String). A variable declared as Object selects
    // text(Object), even when that variable currently holds a String.
    static String text(String value) {
        return "String";
    }

    static String text(Object value) {
        return "Object";
    }

    // The one-argument overload supplies a default range by calling
    // the three-argument overload. Java has no default parameter values.
    static int clamp(int value, int low, int high) {
        if (value < low) {
            return low;
        }
        if (value > high) {
            return high;
        }
        return value;
    }

    static int clamp(int value) {
        return clamp(value, 0, 100);
    }

    public static void main(String[] args) {
        System.out.println("maxInt=" + max(3, 9));
        System.out.println("maxDouble=" + max(3.0, 9.5));
        System.out.println("maxWiden=" + max(3, 9.5));
        System.out.println("none=" + describe());
        System.out.println("named=" + describe("Ada"));
        System.out.println("countFirst=" + pair(3, "Ada"));
        System.out.println("nameFirst=" + pair("Ada", 3));
        System.out.println("letter=" + kind('A'));
        System.out.println("code=" + kind(65));
        System.out.println("intArg=" + numeric(1));
        System.out.println("longArg=" + numeric(1L));
        System.out.println("boxed=" + numeric(Integer.valueOf(1)));
        System.out.println("charWidens=" + numeric('A'));
        System.out.println("nullArg=" + numeric(null));
        System.out.println("decimal=" + numeric(1.5));
        System.out.println("widenBeatsBox=" + preferWiden(1));
        System.out.println("text=" + text("Ada"));
        System.out.println("textNull=" + text(null));
        Object stored = "Ada";
        System.out.println("declaredObject=" + text(stored));
        System.out.println("defaultClamp=" + clamp(150));
        System.out.println("rangeClamp=" + clamp(-4, 0, 10));
    }
}
