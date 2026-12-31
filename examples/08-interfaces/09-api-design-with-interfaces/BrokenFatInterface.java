/**
 * Compile-fail demonstration: a fat interface forces every claimed
 * implementor to supply every method. PriceOnly can name an item and
 * a price. It cannot send mail or issue a receipt, so it must not
 * claim ShopDesk.
 *
 * Expected: javac reports that PriceOnly is not abstract and does not
 * override the remaining ShopDesk methods.
 */
public class BrokenFatInterface {
    public static void main(String[] args) {
        System.out.println("unreachable");
    }
}

// ShopDesk mixes naming, pricing, mailing, and issuing. A type that
// can do only the first two jobs still has to implement all four.
interface ShopDesk {
    String name();

    int cents();

    void send(String text);

    String issue();
}

class PriceOnly implements ShopDesk {
    public String name() {
        return "card";
    }

    public int cents() {
        return 250;
    }
    // send and issue are missing, so this concrete class cannot compile.
}
