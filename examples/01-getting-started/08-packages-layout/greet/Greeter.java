/**
 * Helper type in package greet.
 *
 * The package declaration must be the first statement (after optional comments).
 * The folder that contains this file must be named greet.
 *
 * Module 01 Chapter 08.
 */
package greet;

public class Greeter {

    // public so code in another package can call it.
    public static String greet(String name) {
        return "Hello, " + name + "!";
    }
}
