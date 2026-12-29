/**
 * Pattern matching in switch for Module 03 Chapter 10.
 *
 * Java 21 lets a case label hold a type pattern such as String s.
 * When the selector is a String, the label matches and s refers to that
 * value with type String. case null handles a null selector.
 *
 * Compile and run:
 *   javac PatternMatchingSwitch.java
 *   java PatternMatchingSwitch
 *   java PatternMatchingSwitch hello
 *
 * Target: Java 21.
 */
public class PatternMatchingSwitch {

    // Object is the root of all reference types, so an Object parameter can
    // hold a String, an Integer, an array, or null.
    static String describe(Object value) {
        return switch (value) {
            // Only case null (or case null, default) matches a null selector.
            case null -> "nothing";
            // A guard adds a condition. s is in scope inside the guard.
            case String s when s.isEmpty() -> "empty text";
            // The unguarded String pattern follows the guarded one.
            case String s -> "text of length " + s.length();
            // i is an Integer here, so arithmetic unboxes it.
            case Integer i -> "integer plus one is " + (i + 1);
            // Array types work as type patterns too.
            case int[] numbers -> "int array of length " + numbers.length;
            // default covers every other non-null value.
            default -> "something else";
        };
    }

    public static void main(String[] args) {
        // An Object array can mix different kinds of values.
        // 41 is boxed into an Integer and 2.5 into a Double.
        Object[] samples = {"Java", "", 41, new int[] {1, 2, 3}, 2.5, null};
        for (Object sample : samples) {
            System.out.println("describe=" + describe(sample));
        }

        // A command-line argument is a String stored in an Object variable.
        if (args.length > 0) {
            Object arg = args[0];
            System.out.println("arg=" + describe(arg));
        }

        // The older instanceof form does the same test for one type.
        Object value = "Ada";
        if (value instanceof String s) {
            System.out.println("instanceof=" + s.toUpperCase());
        }

        // Constants can come before a pattern on the same selector type.
        String command = "stop";
        String action = switch (command) {
            case null -> "no command";
            case "stop" -> "halt";
            case String other -> "run " + other;
        };
        System.out.println("action=" + action);

        // case null, default handles null and every leftover value together.
        // It must be the last label.
        Object missing = null;
        String kind = switch (missing) {
            case Integer i -> "integer";
            case null, default -> "other or null";
        };
        System.out.println("kind=" + kind);

        // An enhanced switch statement must be exhaustive.
        // An empty default block satisfies that when nothing else should happen.
        Object item = 7;
        switch (item) {
            case Integer i -> System.out.println("statement=integer " + i);
            default -> { }
        }

        // Number is a common parent type of Integer and Double.
        // Put the more specific types first.
        Number number = 3.5;
        String family = switch (number) {
            case Integer i -> "whole";
            case Double d -> "decimal";
            case Number n -> "other number";
        };
        System.out.println("family=" + family);
    }
}
