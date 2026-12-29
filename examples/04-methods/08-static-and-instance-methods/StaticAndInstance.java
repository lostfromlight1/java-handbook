/**
 * Static and instance methods for Module 04 Chapter 08.
 *
 * A static method belongs to the class. Call it with the class name
 * or, inside the same class, by its bare name. It has no current
 * object, so this is forbidden there.
 *
 * An instance method belongs to one object. Call it on that object.
 * Inside the method, this is that object, and instance fields of
 * this object are in scope.
 *
 * Compile and run:
 *   javac StaticAndInstance.java
 *   java StaticAndInstance
 *
 * Target: Java 21.
 */
public class StaticAndInstance {

    // A static field is one variable for the class, shared by every
    // use. Counter's constructor increments it so the run can show
    // how many Counter objects were created.
    static int created;

    // Static helper: the result depends only on the arguments.
    // Math.max is also a static method, called through the class name.
    static int clamp(int n, int max) {
        if (n > max) {
            return max;
        }
        return n;
    }

    public static void main(String[] args) {
        // new Counter(...) creates an object and runs the constructor.
        Counter left = new Counter(1);
        Counter right = new Counter(10);

        // Instance calls name the object first. Each Counter keeps
        // its own value field.
        left.increment();
        System.out.println("left=" + left.value());
        System.out.println("right=" + right.value());

        // Static calls do not need a Counter object.
        System.out.println("clamp=" + clamp(12, 9));
        System.out.println("max=" + Math.max(3, 8));
        System.out.println("created=" + created);

        // A static method can be written with an object reference.
        // The reference is evaluated and then discarded. A null
        // reference does not prevent the static call.
        Counter missing = null;
        System.out.println("staticOnNull=" + missing.kind());

        // An instance call needs a real object. A null receiver
        // throws NullPointerException. try/catch keeps this demo
        // to one line; Module 14 teaches the construct in full.
        try {
            missing.increment();
            System.out.println("nullInstance=no-error");
        } catch (NullPointerException e) {
            System.out.println("nullInstance=" + e.getClass().getSimpleName());
        }
    }
}

// A second class in the same file. It is not public, so the file
// name follows the public class StaticAndInstance.
class Counter {
    // Instance field: each Counter object has its own value.
    int value;

    // Constructor: same name as the class, no return type. It runs
    // when new creates the object and stores the starting value.
    Counter(int start) {
        this.value = start;
        StaticAndInstance.created = StaticAndInstance.created + 1;
    }

    // Instance method. this is the Counter that received the call.
    void increment() {
        this.value = this.value + 1;
    }

    int value() {
        return value;
    }

    // Static method on Counter, used to show a call through a
    // possibly null reference.
    static String kind() {
        return "Counter";
    }
}
