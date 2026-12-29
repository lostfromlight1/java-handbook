/**
 * Compile-fail demonstration for Module 06 Chapter 12.
 *
 * Object.clone is protected, so unrelated code cannot call it on
 * an ordinary object.
 *
 * Compile (expected to fail):
 *   javac BrokenCloneCall.java
 *
 * Target: Java 21.
 */
public class BrokenCloneCall {

    public static void main(String[] args) {
        // Item inherits the protected Object.clone method.
        Item item = new Item();
        Object copy = item.clone();
    }
}

// An ordinary class that declares no clone of its own.
class Item {
}
