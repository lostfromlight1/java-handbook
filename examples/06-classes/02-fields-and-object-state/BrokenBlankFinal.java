/**
 * Compile-fail demonstration for Module 06 Chapter 02.
 *
 * owner is a blank final field: it has no initializer. The
 * constructor never assigns it. javac must reject the class
 * because a final instance field must be assigned.
 *
 * Compile (expected to fail):
 *   javac BrokenBlankFinal.java
 *
 * Target: Java 21.
 */
public class BrokenBlankFinal {

    public static void main(String[] args) {
        Account ada = new Account();
        System.out.println(ada.owner);
    }
}

class Account {
    // Blank final: no initializer in the declaration.
    final String owner;

    Account() {
        // Missing assignment: this.owner = ...
        // The constructor ends without assigning owner.
    }
}
