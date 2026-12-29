/**
 * Object state, behavior, identity, and aliasing for Module 05 Chapter 02.
 *
 * State is the data an object currently holds. Behavior is the
 * operations that read or change that state. Two Counter objects
 * keep separate counts. Identity asks whether two references name
 * the same object. Values can match even when identity does not.
 *
 * Compile and run:
 *   javac ObjectState.java
 *   java ObjectState
 *
 * Target: Java 21.
 */
public class ObjectState {

    public static void main(String[] args) {
        // Two objects of the same class. Each starts with count 1.
        Counter first = new Counter(1);
        Counter second = new Counter(1);

        // At the start, the two objects hold the same count and are
        // still different objects. Values can match without identity.
        System.out.println("startSameCount=" + (first.count() == second.count()));
        System.out.println("startSameObject=" + (first == second));

        // Behavior on one object changes only that object's state.
        first.increment();
        System.out.println("first=" + first.count());
        System.out.println("second=" + second.count());

        // == on references is true only when both names refer to
        // the same object. first and second are different objects.
        System.out.println("sameObject=" + (first == second));

        // Values can still match. This compares the counts by hand.
        // Module 06 teaches equals for content comparison.
        System.out.println("sameCount=" + (first.count() == second.count()));

        // Assignment copies the reference, not the object. alias
        // and first now name one Counter.
        Counter alias = first;
        System.out.println("aliased=" + (first == alias));

        // A write through alias is visible through first, because
        // both names reach the same object.
        alias.increment();
        System.out.println("firstAfterAlias=" + first.count());
        System.out.println("alias=" + alias.count());
        System.out.println("secondStill=" + second.count());
    }
}

class Counter {
    // Instance field: each Counter object has its own count.
    int count;

    Counter(int start) {
        this.count = start;
    }

    // Command: changes this object's state.
    void increment() {
        count = count + 1;
    }

    // Query: reads this object's state and leaves it unchanged.
    int count() {
        return count;
    }
}
