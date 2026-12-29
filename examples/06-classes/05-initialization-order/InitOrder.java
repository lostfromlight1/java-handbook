/**
 * Initialization order for Module 06 Chapter 05.
 *
 * Static initializers run once, when the class is initialized.
 * Instance initializers run for every new object, in the order
 * they appear in the source, and before the constructor body.
 *
 * Compile and run:
 *   javac InitOrder.java
 *   java InitOrder
 *
 * Target: Java 21.
 */
public class InitOrder {

    public static void main(String[] args) {
        System.out.println("main start");

        // Reading a compile-time constant does not initialize Server.
        // javac substitutes the constant's value at the use site.
        System.out.println("constant=" + Server.VERSION);

        // Creating the first instance initializes the class. The
        // argument expression is evaluated before instance setup.
        System.out.println("-- first --");
        new Server(trace("argument", 8080));

        // The class is already initialized, so only instance setup runs.
        System.out.println("-- second --");
        new Server();

        // A separate class to show what a use without new does.
        System.out.println("-- static access --");
        Config.touch();

        // Lookahead reads a later field through a method and sees its default.
        System.out.println("-- lookahead --");
        new Lookahead();
    }

    // Prints a label and returns the value, which makes evaluation
    // order visible from inside field initializers.
    static int trace(String label, int value) {
        System.out.println(label);
        return value;
    }
}

// Shows static and instance initialization interleaved in source.
class Server {
    // Compile-time constant: a static final primitive initialized
    // with a constant expression. Its value is inlined at compile time.
    static final int VERSION = 2;

    // Instance field initializer. Even though it is written before
    // the static setup, it runs later, once an object is created.
    private int port = InitOrder.trace("instance field", 80);

    // Static field initializer: runs once during class initialization.
    private static int created = InitOrder.trace("static field", 0);

    // Instance initializer block. It runs for every new object,
    // in textual order alongside the instance field initializers.
    {
        created = created + 1;
        System.out.println("instance block #" + created + " port=" + port);
    }

    // Static initializer block: useful when class setup needs several statements.
    static {
        System.out.println("static block");
    }

    // Forwards to Server(int). Forwarding does not repeat instance setup.
    Server() {
        this(9090);
        System.out.println("Server() resumes port=" + port);
    }

    // The end of the chain. Instance setup has already happened
    // by the time this body runs.
    Server(int port) {
        this.port = port;
        System.out.println("Server(int) port=" + port);
    }
}

// Initialized by a static method call, with no object involved.
class Config {
    // Runs the first time Config is actively used.
    static {
        System.out.println("Config static block");
    }

    // Calling this static method triggers class initialization.
    static void touch() {
        System.out.println("Config.touch");
    }
}

// Demonstrates the default value visible before a later initializer runs.
class Lookahead {
    // Calling a method is allowed here, but later still holds 0.
    private int early = readLater();

    // Initialized only after early.
    private int later = 5;

    // Reports the mismatch once construction finishes.
    Lookahead() {
        System.out.println("early=" + early + " later=" + later);
    }

    // Methods may refer to any field of the class. Going through a
    // method hides the forward reference from the compiler's check.
    private int readLater() {
        return later;
    }
}
