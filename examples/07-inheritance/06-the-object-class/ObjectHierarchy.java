/**
 * Object as the root type, and equals/hashCode/toString on hierarchies,
 * for Module 07 Chapter 06.
 *
 * Every class has Object as a superclass. Object declares equals,
 * hashCode, and toString for every object, including arrays. A
 * subclass that adds state must keep those methods consistent across
 * the hierarchy. A mixed instanceof check that ignores subclass fields
 * can break symmetry. Comparing runtime classes, or keeping value
 * classes final, avoids that mix.
 *
 * Compile and run:
 *   javac ObjectHierarchy.java
 *   java ObjectHierarchy
 *
 * Target: Java 21.
 */
public class ObjectHierarchy {

    public static void main(String[] args) {
        System.out.println("-- root type --");
        Account account = new Account("Lin", 200);
        // Object is a legal declared type for any class instance.
        Object asObject = account;
        System.out.println("sameObject=" + (asObject == account));
        System.out.println("accountClass=" + asObject.getClass().getSimpleName());
        // Arrays are objects too. They inherit Object methods.
        int[] balances = {200, 125};
        Object arrayAsObject = balances;
        System.out.println("arrayClass=" + arrayAsObject.getClass().getName());

        System.out.println("-- default Object methods --");
        PlainToken token = new PlainToken();
        // PlainToken does not override equals, so equality is identity.
        System.out.println("plainIdentity=" + token.equals(token));
        System.out.println("plainOther=" + token.equals(new PlainToken()));
        // Default toString starts with the runtime class name.
        System.out.println("plainToStringStarts="
                + token.toString().startsWith("PlainToken@"));

        System.out.println("-- broken hierarchy equals --");
        LooseAccount plain = new LooseAccount("Lin", 200);
        BrokenSavings broken = new BrokenSavings("Lin", 200, 10);
        // LooseAccount.equals accepts any LooseAccount, including a subclass.
        // BrokenSavings.equals requires a BrokenSavings. Symmetry fails.
        System.out.println("accountEqualsBroken=" + plain.equals(broken));
        System.out.println("brokenEqualsAccount=" + broken.equals(plain));

        System.out.println("-- same-class hierarchy equals --");
        Account first = new Account("Lin", 200);
        Account second = new Account("Lin", 200);
        SavingsAccount savings = new SavingsAccount("Lin", 200, 10);
        SavingsAccount sameSavings = new SavingsAccount("Lin", 200, 10);
        SavingsAccount otherRate = new SavingsAccount("Lin", 200, 5);
        System.out.println("accountsEqual=" + first.equals(second));
        System.out.println("accountHashMatch=" + (first.hashCode() == second.hashCode()));
        System.out.println("accountEqualsSavings=" + first.equals(savings));
        System.out.println("savingsEqualsAccount=" + savings.equals(first));
        System.out.println("savingsEqual=" + savings.equals(sameSavings));
        System.out.println("savingsHashMatch="
                + (savings.hashCode() == sameSavings.hashCode()));
        System.out.println("savingsDifferentRate=" + savings.equals(otherRate));

        System.out.println("-- toString on the hierarchy --");
        System.out.println("accountText=" + first);
        System.out.println("savingsText=" + savings);
        Object savingsAsObject = savings;
        System.out.println("objectText=" + savingsAsObject);
    }
}

// No equals, hashCode, or toString override. Object's identity rules apply.
class PlainToken {
}

// Value-style account. Equality requires the same runtime class, so a
// subclass object is not equal to a plain Account.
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

    int cents() {
        return cents;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Account that = (Account) other;
        return cents == that.cents && owner.equals(that.owner);
    }

    @Override
    public int hashCode() {
        return 31 * owner.hashCode() + cents;
    }

    @Override
    public String toString() {
        return "Account(" + owner + "," + cents + ")";
    }
}

class SavingsAccount extends Account {
    private final int ratePercent;

    SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    @Override
    public boolean equals(Object other) {
        // super.equals already requires the same runtime class and
        // compares owner and cents.
        if (!super.equals(other)) {
            return false;
        }
        SavingsAccount that = (SavingsAccount) other;
        return ratePercent == that.ratePercent;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + ratePercent;
    }

    @Override
    public String toString() {
        return super.toString() + ":savings:" + ratePercent;
    }
}

// Broken design: Account.equals uses instanceof, so a subclass with the
// same owner and cents looks equal from the Account side. This subclass
// equals requires a BrokenSavings, so the reverse call is false.
class LooseAccount {
    private final String owner;
    private final int cents;

    LooseAccount(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof LooseAccount that)) {
            return false;
        }
        return cents == that.cents && owner.equals(that.owner);
    }

    @Override
    public int hashCode() {
        return 31 * owner.hashCode() + cents;
    }
}

// Adds a rate and requires the other object to be a BrokenSavings.
// Combined with LooseAccount.equals, the two directions disagree.
class BrokenSavings extends LooseAccount {
    private final int ratePercent;

    BrokenSavings(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof BrokenSavings that)) {
            return false;
        }
        return super.equals(that) && ratePercent == that.ratePercent;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + ratePercent;
    }
}
