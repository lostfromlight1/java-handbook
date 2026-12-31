/**
 * Compile-fail demonstration: an interface field is a constant, not
 * per-object state. Shared changing state belongs on a class.
 *
 * Expected: javac reports that cents cannot be assigned because it
 * is final. The field is also static, so it is not instance state.
 */
public class BrokenInterfaceFieldState {
    public static void main(String[] args) {
        Printable.cents = 40;
    }
}

interface Printable {
    int cents = 0;

    String printLine();
}
