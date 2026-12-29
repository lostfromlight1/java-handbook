// Arrays.toString formats an array's elements for display.
import java.util.Arrays;
// Objects.toString turns a possibly null reference into text safely.
import java.util.Objects;

/**
 * toString and a preview of Object's methods for Module 06 Chapter 11.
 *
 * Every class inherits from Object. Overriding toString gives the
 * objects of a class a readable text form wherever Java turns them
 * into a string.
 *
 * Compile and run:
 *   javac ObjectMethods.java
 *   java ObjectMethods
 *
 * Target: Java 21.
 */
public class ObjectMethods {

    public static void main(String[] args) {
        // Default toString is ClassName@hexHashCode.
        Plain plain = new Plain();
        String expected = "Plain@" + Integer.toHexString(plain.hashCode());
        System.out.println("defaultFormat=" + plain.toString().equals(expected));

        // An overridden toString is used by concatenation and println.
        Order order = new Order(17, "Ada", new int[] {2, 5}, "tok-123");
        System.out.println(order);
        System.out.println("concat=" + order);
        System.out.println("valueOf=" + String.valueOf(order));

        // Arrays keep Object.toString, which shows only [I@ and a hash.
        int[] numbers = {2, 5};
        System.out.println("arrayDefault=" + numbers.toString().startsWith("[I@"));
        System.out.println("arrayNice=" + Arrays.toString(numbers));

        // Concatenation accepts null references. A direct call would fail.
        Order missing = null;
        System.out.println("nullConcat=" + missing);
        System.out.println("fallback=" + Objects.toString(missing, "none"));

        // Any class's object can be held by an Object variable.
        Object anything = order;
        // getClass reports the runtime class of the object.
        System.out.println("runtimeClass=" + anything.getClass().getSimpleName());

        // A subclass can extend its superclass's text form.
        Order express = new ExpressOrder(18, "Lin", 2);
        System.out.println("subclass=" + express);

        // Fields hidden from toString are still reachable through accessors.
        System.out.println("owner=" + order.owner());
    }
}

// Inherits every Object method unchanged.
class Plain {
}

// Order with a readable toString.
class Order {
    // Details that are useful to see when debugging.
    private final int id;
    private final String owner;
    private final int[] quantities;
    // A secret that must not leak into logs.
    private final String token;

    // Copies the array so callers cannot change it later.
    Order(int id, String owner, int[] quantities, String token) {
        this.id = id;
        this.owner = owner;
        this.quantities = quantities.clone();
        this.token = token;
    }

    // toString output is for people. Keep accessors for programs.
    String owner() {
        return owner;
    }

    // Uses the token internally without printing it.
    boolean hasToken() {
        return token != null;
    }

    // public is required because Object.toString is public.
    @Override
    public String toString() {
        return getClass().getSimpleName() + "[id=" + id
                + ", owner=" + owner
                + ", quantities=" + Arrays.toString(quantities)
                + ", hasToken=" + hasToken() + "]";
    }
}

// Subclass that adds one field to the inherited text.
class ExpressOrder extends Order {
    // Days until delivery.
    private final int days;

    // Initializes the inherited Order state first.
    ExpressOrder(int id, String owner, int days) {
        super(id, owner, new int[] {1}, null);
        this.days = days;
    }

    // Reuses Order.toString through super.
    @Override
    public String toString() {
        return super.toString() + "(days=" + days + ")";
    }
}
