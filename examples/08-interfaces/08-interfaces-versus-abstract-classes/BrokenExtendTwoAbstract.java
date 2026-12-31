/**
 * Compile-fail demonstration: a class cannot extend two abstract
 * classes. A second capability belongs on an interface.
 *
 * Expected: javac reports '{' expected after the second class name.
 */
public class BrokenExtendTwoAbstract {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

abstract class Account {
}

abstract class Printable {
}

class SavingsAccount extends Account, Printable {
}
