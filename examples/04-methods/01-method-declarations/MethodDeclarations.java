/**
 * Method declarations for Module 04 Chapter 01.
 *
 * A method is a named block of code declared inside a class. Declaring a
 * method does not run it. The body runs only when the method is called.
 *
 * Every method here is static, so main can call it directly without
 * creating an object. Chapter 08 explains static and instance methods.
 *
 * Compile and run:
 *   javac MethodDeclarations.java
 *   java MethodDeclarations
 *   java MethodDeclarations Ada
 *
 * Target: Java 21.
 */
public class MethodDeclarations {

    // main is itself a method. The JVM calls it to start the program.
    // Methods may be declared in any order inside a class, so main can call
    // helpers that are declared below it.
    public static void main(String[] args) {
        String name = "Java";
        if (args.length > 0) {
            name = args[0];
        }

        System.out.println("main=start");

        // A call is the method name followed by parentheses.
        printBanner();

        // The same method can be called again.
        printBanner();

        // A static method can also be called through its class name.
        MethodDeclarations.printBanner();

        // Arguments go inside the parentheses, in parameter order.
        greet(name);

        // A method with a return type produces a value that the caller can use.
        int area = rectangleArea(3, 4);
        System.out.println("area=" + area);

        // Ignoring a returned value is legal, though usually pointless.
        rectangleArea(1, 1);

        // One method may call another. printReport calls rectangleArea.
        printReport(5, 2);

        // Calls can sit inside loops and expressions.
        for (int side = 1; side <= 2; side++) {
            System.out.println("square=" + rectangleArea(side, side));
        }

        System.out.println("main=end");
    }

    // void means this method performs an action and returns no value.
    // Empty parentheses mean it takes no parameters.
    static void printBanner() {
        System.out.println("banner=Methods");
    }

    // name is a parameter: a variable filled in by the caller's argument.
    static void greet(String name) {
        System.out.println("greet=Hello, " + name);
    }

    // int is the return type. return hands the computed value back to the caller.
    static int rectangleArea(int width, int height) {
        // This local exists only while this call runs.
        int result = width * height;
        return result;
    }

    // private limits this helper to code inside this class.
    private static void printReport(int width, int height) {
        System.out.println("report=begin");
        System.out.println("report=area " + rectangleArea(width, height));
        System.out.println("report=end");
    }

    // Declared but never called, so this body never runs.
    static void unused() {
        System.out.println("unused=never printed");
    }
}
