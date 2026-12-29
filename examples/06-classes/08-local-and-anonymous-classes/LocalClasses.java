/**
 * Local and anonymous classes for Module 06 Chapter 08.
 *
 * A local class is a named class declared inside a block. An
 * anonymous class is declared and instantiated by one new
 * expression. Both can capture final or effectively final locals
 * from the enclosing block.
 *
 * Compile and run:
 *   javac LocalClasses.java
 *   java LocalClasses
 *
 * Target: Java 21.
 */
public class LocalClasses {

    public static void main(String[] args) {
        // percent is never reassigned, so it is effectively final.
        int percent = 20;

        // Local class: its name is visible only in this block.
        class Discount extends PriceRule {
            // Overrides apply and captures the local percent.
            int apply(int price) {
                return price - price * percent / 100;
            }
        }

        // A local class has a name, so several instances are easy.
        System.out.println("discount=" + new Discount().apply(1000));
        System.out.println("discountAgain=" + new Discount().apply(500));

        // Anonymous class: the body after new PriceRule() declares
        // an unnamed subclass and creates one instance of it.
        int fee = 50;
        PriceRule shipping = new PriceRule() {
            // fee is captured from main.
            int apply(int price) {
                return price + fee;
            }
        };
        System.out.println("shipping=" + shipping.apply(1000));

        // An anonymous subclass can pass arguments to the superclass constructor.
        PriceRule flat = new PriceRule("flat") {
            // No constructor can be declared here, so an instance
            // initializer block is the place for extra setup.
            {
                System.out.println("setup " + name());
            }

            // Always charges a flat amount.
            int apply(int price) {
                return 999;
            }
        };
        // name() was inherited unchanged from PriceRule.
        System.out.println(flat.name() + "=" + flat.apply(10));

        // var keeps the anonymous type itself, so members declared
        // only in the anonymous body stay visible on tally.
        var tally = new Object() {
            // Extra field of the anonymous class.
            int count = 0;

            // Extra method of the anonymous class.
            void tick() {
                count = count + 1;
            }
        };
        tally.tick();
        tally.tick();
        System.out.println("tally=" + tally.count);

        // A captured local can outlive the method call that created it.
        PriceRule later = capped(300);
        System.out.println("capped=" + later.apply(450));
        System.out.println("uncapped=" + later.apply(120));

        // An anonymous class created in an instance method also has
        // an enclosing instance.
        Store store = new Store("Corner Shop");
        System.out.println("store=" + store.rule().name());
    }

    // Returns an object whose class captured the parameter limit.
    // limit itself is gone after capped returns, but its value was kept.
    static PriceRule capped(int limit) {
        return new PriceRule("cap") {
            // Limits the price to the captured value.
            int apply(int price) {
                if (price > limit) {
                    return limit;
                }
                return price;
            }
        };
    }
}

// Superclass used for customization. Module 08 replaces this
// pattern with interfaces; here a regular class keeps the example
// within what has been taught.
class PriceRule {
    // A label for diagnostics.
    private final String name;

    // Default rule has a generic name.
    PriceRule() {
        this("rule");
    }

    // Subclasses, including anonymous ones, can call this constructor.
    PriceRule(String name) {
        this.name = name;
    }

    // Inherited accessor.
    String name() {
        return name;
    }

    // Default behavior leaves the price alone. Subclasses replace it.
    int apply(int price) {
        return price;
    }
}

// Enclosing class used to show this inside an anonymous class.
class Store {
    // Outer field.
    private final String label;

    // Saves the store label.
    Store(String label) {
        this.label = label;
    }

    // The anonymous object created here is tied to this Store.
    PriceRule rule() {
        return new PriceRule() {
            // this refers to the anonymous object. Store.this refers
            // to the enclosing Store.
            String name() {
                return Store.this.label;
            }
        };
    }
}
