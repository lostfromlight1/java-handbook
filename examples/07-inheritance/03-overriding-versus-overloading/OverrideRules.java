/**
 * Override rules, @Override, and hiding for Module 07 Chapter 03.
 *
 * Overloading chooses a method from the compile-time argument types.
 * Overriding replaces an inherited instance method. A call through a
 * superclass variable still runs the subclass body when the object is
 * a subclass instance.
 *
 * Hiding is different. A subclass field or static method with the same
 * name does not replace the superclass member for every caller. The
 * compile-time type of the variable or class name decides which one
 * is used.
 *
 * Compile and run:
 *   javac OverrideRules.java
 *   java OverrideRules
 *
 * Target: Java 21.
 */
public class OverrideRules {

    public static void main(String[] args) {
        System.out.println("-- override --");
        Account plain = new Account("Ada", 125);
        // The variable type is Account. The object is a SavingsAccount.
        Account savingsAsAccount = new SavingsAccount("Lin", 200, 10);
        System.out.println("plainLabel=" + plain.label());
        System.out.println("savingsLabel=" + savingsAsAccount.label());
        // super.label() is reached only from inside the subclass method.
        System.out.println("accountCall=" + ((SavingsAccount) savingsAsAccount).accountLabel());
        // A cast back to Account does not recover Account.label().
        // Overridden instance methods still follow the runtime type.
        System.out.println("castKeepsOverride=" + ((Account) savingsAsAccount).label());

        System.out.println("-- overload and override --");
        // label(String) is an overload. Its body calls label(), so a
        // savings object still uses the overridden no-argument label.
        System.out.println("plainPrefixed=" + plain.label("acct"));
        System.out.println("savingsPrefixed=" + savingsAsAccount.label("acct"));
        SavingsAccount savings = (SavingsAccount) savingsAsAccount;
        // This overload exists only on SavingsAccount.
        System.out.println("savingsRateLabel=" + savings.label(true));

        System.out.println("-- accidental overload --");
        AlmostSavings almost = new AlmostSavings("Bea", 50);
        Account almostAsAccount = almost;
        // almost.label(int) does not override label(). The Account call
        // still uses Account.label().
        System.out.println("almostAsAccount=" + almostAsAccount.label());
        System.out.println("almostInt=" + almost.label(1));

        System.out.println("-- static hiding --");
        // greeting() is static, so the compile-time type chooses the method.
        System.out.println("accountGreeting=" + savingsAsAccount.greeting());
        System.out.println("savingsGreeting=" + SavingsAccount.greeting());

        System.out.println("-- field hiding --");
        // tag is a field, so the compile-time type chooses the field.
        System.out.println("accountTag=" + savingsAsAccount.tag);
        System.out.println("savingsTag=" + savings.tag);
        System.out.println("superTag=" + savings.accountTag());

        System.out.println("-- private is not overridden --");
        // stampedLabel() calls Account's private stamp(). The subclass
        // stamp() is a different method and is not used by that call.
        System.out.println("stamped=" + savings.stampedLabel());
        System.out.println("savingsStamp=" + savings.stamp());

        System.out.println("-- covariant return --");
        // snapshot() is overridden with a narrower return type.
        Account copy = savingsAsAccount.snapshot();
        SavingsAccount savingsCopy = savings.snapshot();
        System.out.println("copyLabel=" + copy.label());
        System.out.println("savingsCopyRate=" + savingsCopy.ratePercent());
    }
}

// Superclass for the account examples. Methods here can be inherited,
// overloaded, or overridden by a subclass.
class Account {
    // Package-visible so the chapter can show field hiding. Production
    // account state would stay private and be reached through methods.
    String tag = "account";

    private final String owner;
    private int cents;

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

    // Instance method. A subclass may override this exact signature.
    String label() {
        return owner + ":" + cents;
    }

    // Overload of label. The parameter list is different, so this is a
    // second method, not a replacement for label().
    String label(String prefix) {
        return prefix + ":" + label();
    }

    // static methods belong to the class. A subclass static method with
    // the same signature hides this one; it does not override it.
    static String greeting() {
        return "account-desk";
    }

    // private methods are not inherited, so a subclass cannot override them.
    private String stamp() {
        return "account-stamp";
    }

    String stampedLabel() {
        return stamp() + ":" + label();
    }

    // Return type Account. An override may return a subclass type.
    Account snapshot() {
        return new Account(owner, cents);
    }
}

class SavingsAccount extends Account {
    String tag = "savings";

    private final int ratePercent;

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    int ratePercent() {
        return ratePercent;
    }

    // @Override asks javac to check that this really overrides Account.label().
    @Override
    String label() {
        return super.label() + ":savings:" + ratePercent;
    }

    String accountLabel() {
        return super.label();
    }

    // New overload. Account has no label(boolean), so this is not an override.
    String label(boolean withRate) {
        if (withRate) {
            return label();
        }
        return super.label();
    }

    // Hides Account.greeting(). Callers that name SavingsAccount see this method.
    static String greeting() {
        return "savings-desk";
    }

    // Same name as Account.stamp(), but Account.stamp() is private, so
    // this declaration does not override it.
    String stamp() {
        return "savings-stamp";
    }

    // Covariant return: SavingsAccount is a subtype of Account.
    @Override
    SavingsAccount snapshot() {
        return new SavingsAccount(owner(), balance(), ratePercent);
    }

    String accountTag() {
        return super.tag;
    }
}

// Declares label(int) and never declares label(). That is an overload,
// so Account.label() is still the method inherited by this class.
class AlmostSavings extends Account {
    AlmostSavings(String owner, int cents) {
        super(owner, cents);
    }

    String label(int ignored) {
        return "almost:" + ignored;
    }
}
