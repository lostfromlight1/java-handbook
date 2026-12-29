/**
 * Static members and shared state for Module 06 Chapter 06.
 *
 * A static member belongs to the class. One static field is shared
 * by every use of that class. That sharing is useful for constants
 * and risky for mutable state that unrelated callers can change.
 *
 * Compile and run:
 *   javac StaticMembers.java
 *   java StaticMembers
 *
 * Target: Java 21.
 */
public class StaticMembers {

    public static void main(String[] args) {
        // Static members are read through the class name.
        System.out.println("created=" + Ticket.created());
        System.out.println("minPrice=" + Ticket.MIN_PRICE);

        // Each new Ticket advances the one shared counter.
        Ticket first = new Ticket(500);
        Ticket second = new Ticket(800);
        System.out.println("first=" + first.id());
        System.out.println("second=" + second.id());
        System.out.println("cheapAtMinimum=" + new Ticket(20).atMinimum());
        System.out.println("created=" + Ticket.created());

        // Java allows static access through a reference. The
        // compiler resolves it by the declared type Ticket, so even
        // a null reference works. Prefer the class name for clarity.
        Ticket missing = null;
        System.out.println("viaNull=" + missing.created());

        // Static factory methods name the kind of object they build.
        Money dollars = Money.ofDollars(3);
        Money cents = Money.ofCents(250);
        System.out.println("dollars=" + dollars.cents());
        System.out.println("cents=" + cents.cents());

        // A utility method needs no state of its own.
        System.out.println("clamped=" + MathTools.clamp(150, 0, 100));

        // Shared mutable state: one caller's change reaches another.
        Discount.setPercent(10);
        int checkoutA = Discount.apply(1000);
        Discount.setPercent(50); // pretend another part of the program did this
        int checkoutAAgain = Discount.apply(1000);
        System.out.println("discountBefore=" + checkoutA);
        System.out.println("discountAfter=" + checkoutAAgain);

        // Instance state keeps each checkout's discount separate.
        Sale morning = new Sale(10);
        Sale evening = new Sale(50);
        System.out.println("morning=" + morning.apply(1000));
        System.out.println("evening=" + evening.apply(1000));
    }
}

// Uses a private static counter to number its instances.
class Ticket {
    // Public constant: static final, named in UPPER_SNAKE_CASE.
    static final int MIN_PRICE = 100;

    // One shared class variable for all Ticket instances.
    // Private so outside code cannot rewrite the numbering.
    private static int nextId = 0;

    // Per-instance fields.
    private final int id;
    private final int price;

    // Each construction updates the shared counter and copies the
    // new value into this object's own id.
    Ticket(int price) {
        nextId = nextId + 1;
        this.id = nextId;
        if (price < MIN_PRICE) {
            this.price = MIN_PRICE;
        } else {
            this.price = price;
        }
    }

    // Static query. No Ticket object is required to answer it.
    static int created() {
        return nextId;
    }

    // Instance query for this ticket's own number.
    int id() {
        return id;
    }

    // Instance methods may read static members directly.
    boolean atMinimum() {
        return price == MIN_PRICE;
    }
}

// Hides construction behind named static factories.
class Money {
    // Stored in the smallest unit so both factories share one path.
    private final int cents;

    // Private constructor: outside code uses the factories.
    private Money(int cents) {
        this.cents = cents;
    }

    // Factory that converts whole dollars into cents.
    static Money ofDollars(int dollars) {
        return new Money(dollars * 100);
    }

    // Factory whose name explains an otherwise identical int input.
    static Money ofCents(int cents) {
        return new Money(cents);
    }

    // Returns the amount held by this Money object.
    int cents() {
        return cents;
    }
}

// Utility class: holds only static helpers and has no instances.
final class MathTools {
    // Prevents the compiler from adding a usable default constructor.
    private MathTools() {
    }

    // Pure function of its arguments.
    static int clamp(int value, int low, int high) {
        if (value < low) {
            return low;
        }
        if (value > high) {
            return high;
        }
        return value;
    }
}

// RISKY DESIGN ON PURPOSE. The discount lives in one global slot.
final class Discount {
    private Discount() {
    }

    // Mutable static state visible to every caller in the program.
    private static int percent;

    // Any caller can change the discount for everyone else.
    static void setPercent(int newPercent) {
        percent = newPercent;
    }

    // Result depends on hidden global state as well as its argument.
    static int apply(int amount) {
        return amount - amount * percent / 100;
    }
}

// The same behavior with per-object state.
class Sale {
    // Each Sale carries its own percentage.
    private final int percent;

    // The discount is chosen when this Sale is created.
    Sale(int percent) {
        this.percent = percent;
    }

    // Depends only on this object's state and its argument.
    int apply(int amount) {
        return amount - amount * percent / 100;
    }
}
