// Arrays.copyOf creates a new array with the same elements, and
// Arrays.toString formats arrays for display.
import java.util.Arrays;

/**
 * Shallow, deep, and defensive copies for Module 06 Chapter 12.
 *
 * Copying a reference shares one object. A shallow copy creates a
 * new outer object that still shares its inner objects. A deep copy
 * duplicates the inner mutable objects too. Defensive copies keep
 * a class's mutable internals private.
 *
 * Compile and run:
 *   javac Copying.java
 *   java Copying
 *
 * Target: Java 21.
 */
public class Copying {

    public static void main(String[] args) {
        // Assignment copies the reference only.
        int[] original = {1, 2, 3};
        int[] alias = original;
        alias[0] = 9;
        System.out.println("alias=" + Arrays.toString(original));

        // clone on an array creates a second array with the same slots.
        int[] duplicate = original.clone();
        duplicate[1] = 8;
        System.out.println("afterClone=" + Arrays.toString(original) + " " + Arrays.toString(duplicate));

        // Arrays.copyOf can also choose a new length; extra slots get defaults.
        int[] longer = Arrays.copyOf(original, 4);
        System.out.println("longer=" + Arrays.toString(longer));

        Team team = new Team("Core", new Person("Ada"));

        // Shallow copy: new Team, same Person.
        Team shallow = team.shallowCopy();
        shallow.team("Copy");
        shallow.lead().rename("Grace");
        System.out.println("original=" + team);
        System.out.println("shallow=" + shallow);
        System.out.println("sameLead=" + (team.lead() == shallow.lead()));

        // Deep copy: new Team and a new Person.
        Team deep = team.deepCopy();
        deep.lead().rename("Hopper");
        System.out.println("originalStill=" + team);
        System.out.println("deep=" + deep);

        // An array of references copies shallowly with clone.
        Person[] roster = {new Person("Lin")};
        Person[] rosterCopy = roster.clone();
        rosterCopy[0].rename("Kai");
        System.out.println("rosterShared=" + roster[0].name());

        // Defensive copies on input and output.
        int[] prices = {100, 200};
        Cart cart = new Cart(prices);
        prices[0] = 0;
        int[] returned = cart.prices();
        returned[1] = 0;
        System.out.println("cartTotal=" + cart.total());

        // Without the copies, the same caller code changes the cart.
        int[] rawPrices = {100, 200};
        OpenCart open = new OpenCart(rawPrices);
        rawPrices[0] = 0;
        open.prices()[1] = 0;
        System.out.println("openTotal=" + open.total());
    }
}

// Mutable component.
final class Person {
    // Mutable state that reveals sharing.
    private String name;

    // Creates a person with an initial name.
    Person(String name) {
        this.name = name;
    }

    // Copy constructor: a new Person with the same name.
    Person(Person other) {
        this.name = other.name;
    }

    String name() {
        return name;
    }

    // Mutation used to show whether objects are shared.
    void rename(String name) {
        this.name = name;
    }
}

// Holds one immutable String and one mutable Person.
final class Team {
    // Each Team has its own team reference; String values are immutable.
    private String team;
    // A reference to a mutable Person, shared or copied by the copy methods.
    private final Person lead;

    // Keeps the given Person reference for this demonstration.
    Team(String team, Person lead) {
        this.team = team;
        this.lead = lead;
    }

    // New Team object; lead is the very same Person.
    Team shallowCopy() {
        return new Team(team, lead);
    }

    // New Team object with its own copy of lead.
    // team is a String, which is immutable and safe to share.
    Team deepCopy() {
        return new Team(team, new Person(lead));
    }

    // Replaces this Team's name without affecting any other Team.
    void team(String team) {
        this.team = team;
    }

    // Deliberately returns the internal Person so sharing is visible.
    Person lead() {
        return lead;
    }

    // Shows the team name and the current name of its lead.
    @Override
    public String toString() {
        return team + ":" + lead.name();
    }
}

// Properly encapsulated holder of a mutable array.
final class Cart {
    // Owned exclusively by this Cart.
    private final int[] prices;

    // Copy before storing, so the caller's array is detached.
    Cart(int[] prices) {
        this.prices = Arrays.copyOf(prices, prices.length);
    }

    // Hand out a copy each time.
    int[] prices() {
        return Arrays.copyOf(prices, prices.length);
    }

    // Often better than returning a copy: answer the question directly.
    int total() {
        int sum = 0;
        for (int price : prices) {
            sum = sum + price;
        }
        return sum;
    }
}

// BROKEN ON PURPOSE. Shares one array with every caller.
final class OpenCart {
    // Aliased by outside code.
    private final int[] prices;

    // Input leak: stores the caller's array.
    OpenCart(int[] prices) {
        this.prices = prices;
    }

    // Output leak: returns the internal array.
    int[] prices() {
        return prices;
    }

    // Same calculation as Cart.total.
    int total() {
        int sum = 0;
        for (int price : prices) {
            sum = sum + price;
        }
        return sum;
    }
}
