/**
 * Compile-fail demonstration: an abstract class cannot be
 * constructed, just as an interface cannot.
 *
 * Expected: javac reports that Account is abstract; cannot be
 * instantiated.
 */
public class BrokenInstantiateAbstract {
    public static void main(String[] args) {
        Account account = new Account("Ada", 100);
        System.out.println(account.kind());
    }
}

abstract class Account {
    Account(String owner, int cents) {
    }

    abstract String kind();
}
