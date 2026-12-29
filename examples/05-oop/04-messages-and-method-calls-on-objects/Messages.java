/**
 * Messages and method calls on objects, for Module 05 Chapter 04.
 *
 * A message is an instance method call on a receiver. The object
 * to the left of the dot is the receiver. Inside the method, this
 * is that same receiver. Two accounts can receive the same method
 * name and still use their own state.
 *
 * Compile and run:
 *   javac Messages.java
 *   java Messages
 *
 * Target: Java 21.
 */
public class Messages {

    public static void main(String[] args) {
        Account ada = new Account("Ada", 100);
        Account lin = new Account("Lin", 40);

        // ada.deposit(25) sends the deposit message to Ada's
        // account. The argument 25 is the amount. The receiver
        // is ada, not lin.
        ada.deposit(25);
        System.out.println("adaAfterDeposit=" + ada.balance());
        System.out.println("linUntouched=" + lin.balance());

        // The same method name on a different receiver uses that
        // receiver's state. lin.deposit does not change ada.
        lin.deposit(10);
        System.out.println("linAfterDeposit=" + lin.balance());
        System.out.println("adaStill=" + ada.balance());

        // A query message returns a value from the receiver.
        // owner() reads this account's owner field.
        System.out.println("adaOwner=" + ada.owner());
        System.out.println("linOwner=" + lin.owner());

        // whoAmI returns this, so the caller can see that the
        // method ran on the receiver object.
        System.out.println("adaSelf=" + (ada.whoAmI() == ada));
        System.out.println("linSelf=" + (lin.whoAmI() == lin));
        System.out.println("crossed=" + (ada.whoAmI() == lin));

        // A call on a null receiver fails at run time. The
        // teaching program catches the exception so the rest of
        // the output can still print.
        Account missing = null;
        try {
            missing.deposit(5);
            System.out.println("nullCall=ran");
        } catch (NullPointerException ex) {
            System.out.println("nullCall=NullPointerException");
        }
    }
}

class Account {
    // Instance fields: each account stores its own owner and cents.
    // The teaching type leaves them visible. Chapter 05 hides fields.
    String owner;
    int cents;

    // Constructor: stores the starting owner and cents on this
    // new object. this is the object being constructed.
    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    // Command message: changes the receiver's cents.
    // this.cents is the receiver's field. The parameter amount
    // is the value sent with the message.
    void deposit(int amount) {
        this.cents = this.cents + amount;
    }

    // Query message: returns the receiver's current cents and
    // leaves the field unchanged.
    int balance() {
        return this.cents;
    }

    // Query message: returns the receiver's owner. The method
    // name matches the field; parentheses mark the call.
    String owner() {
        return this.owner;
    }

    // Returns the receiver itself. whoAmI() == ada is true when
    // the message was sent to ada.
    Account whoAmI() {
        return this;
    }
}
