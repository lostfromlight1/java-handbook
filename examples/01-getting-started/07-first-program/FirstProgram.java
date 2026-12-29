/**
 * First complete Java program for Module 01 Chapter 07.
 *
 * Shape:
 * - public class name matches the file name FirstProgram.java
 * - main is the entry point the java launcher calls
 * - System.out.println writes one line to the console
 *
 * Compile and run:
 *   javac FirstProgram.java
 *   java FirstProgram
 *   java FirstProgram Ada
 *
 * Target: Java 21.
 */
public class FirstProgram {

    // main is the method the JVM looks for when you run: java FirstProgram
    // public  — the launcher must be allowed to call it
    // static  — the launcher calls it without creating a FirstProgram object
    // void    — main does not return a value to the launcher
    // String[] args — command-line arguments, possibly empty
    public static void main(String[] args) {
        // println prints its argument and then ends the line.
        System.out.println("Hello, Java!");

        // args.length is the number of command-line arguments.
        System.out.println("argCount=" + args.length);

        // Only read args[0] when at least one argument exists.
        // Reading a missing index would throw at run time.
        if (args.length > 0) {
            System.out.println("firstArg=" + args[0]);
        }
    }
}
