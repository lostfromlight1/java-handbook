/**
 * Application entry point in package app.
 *
 * import greet.Greeter lets this file use the short name Greeter.
 * import does not copy code; it only shortens the name.
 *
 * Compile from packages-layout:
 *   javac -d out app/App.java greet/Greeter.java
 * Run:
 *   java -cp out app.App
 *   java -cp out app.App Ada
 *
 * Module 01 Chapter 08. Target: Java 21.
 */
package app;

import greet.Greeter;

public class App {

    public static void main(String[] args) {
        // Default name when the launcher received no extra argument.
        String name = "world";

        // Chapter 07 already taught this guard: read args[0] only when it exists.
        if (args.length > 0) {
            name = args[0];
        }

        // Call the helper in package greet. greet is static, so the call uses
        // the class name Greeter rather than a Greeter object. static is
        // deepened in Module 06; methods are deepened in Module 04.
        System.out.println(Greeter.greet(name));
    }
}
