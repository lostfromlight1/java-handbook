/**
 * final classes and final methods for Module 07 Chapter 04.
 *
 * A final class cannot be subclassed. A final method cannot be
 * overridden or hidden. Other methods on an open class can still be
 * overridden, so a designer can close one operation and leave another
 * open.
 *
 * Compile and run:
 *   javac FinalExtension.java
 *   java FinalExtension
 *
 * Target: Java 21.
 */
public class FinalExtension {

    public static void main(String[] args) {
        System.out.println("-- open class, mixed methods --");
        Account plain = new Account("Ada", 125);
        Account savings = new SavingsAccount("Lin", 200, 10);
        // id() is final, so both objects use Account.id().
        System.out.println("plainId=" + plain.id());
        System.out.println("savingsId=" + savings.id());
        // label() is open, so the savings object uses its override.
        System.out.println("plainLabel=" + plain.label());
        System.out.println("savingsLabel=" + savings.label());
        // statement() is final. It calls label(), so the printed line
        // still follows the runtime type of label().
        System.out.println("plainStatement=" + plain.statement());
        System.out.println("savingsStatement=" + savings.statement());

        System.out.println("-- final class --");
        // ClosedToken cannot be subclassed. Callers use the class itself.
        ClosedToken token = new ClosedToken("pay-17");
        System.out.println("token=" + token.value());
        System.out.println("tokenText=" + token);
    }
}

// Open superclass. Subclasses may add behavior, but they cannot replace
// the identity method or the statement wrapper.
class Account {
    private final String owner;
    private final int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    String owner() {
        return owner;
    }

    int balance() {
        return cents;
    }

    // final: every account keeps this identity text. A subclass that
    // tried to override id() would fail to compile.
    final String id() {
        return owner + "#" + cents;
    }

    // Open instance method. SavingsAccount replaces it.
    String label() {
        return owner + ":" + cents;
    }

    // final wrapper. The algorithm stays here. The overridable label()
    // call still follows the runtime type.
    final String statement() {
        return "statement:" + label();
    }
}

class SavingsAccount extends Account {
    private final int ratePercent;

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    @Override
    String label() {
        return super.label() + ":savings:" + ratePercent;
    }
}

// final class: the definition is closed. No subclass can change value()
// or toString() by extension.
final class ClosedToken {
    private final String value;

    ClosedToken(String value) {
        this.value = value;
    }

    String value() {
        return value;
    }

    @Override
    public String toString() {
        return "ClosedToken(" + value + ")";
    }
}
