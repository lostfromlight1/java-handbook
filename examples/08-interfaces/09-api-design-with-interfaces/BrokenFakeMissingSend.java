/**
 * Compile-fail demonstration: a fake is still an implementor. A
 * RecordingMailer that claims Mailer must supply send(String). Extra
 * methods such as last() do not replace the contract method.
 *
 * Expected: javac reports that RecordingMailer is not abstract and
 * does not override abstract method send(String) in Mailer.
 */
public class BrokenFakeMissingSend {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

interface Mailer {
    void send(String text);
}

class RecordingMailer implements Mailer {
    String last() {
        return "";
    }
    // send(String) is missing. Checkout could not call this object
    // through Mailer even if the class compiled.
}
