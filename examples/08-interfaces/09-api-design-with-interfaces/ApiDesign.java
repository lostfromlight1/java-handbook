/**
 * API design with interfaces for Module 08 Chapter 09.
 *
 * Three design habits appear here:
 * 1. Small interfaces: a caller depends only on the capability it needs.
 * 2. Interface return types: a factory or desk hands back a contract, so
 *    the caller never names the concrete receipt class.
 * 3. A testing seam: Checkout takes a Mailer through its constructor.
 *    Production code can pass a ConsoleMailer. A check can pass a
 *    RecordingMailer that remembers the last message.
 *
 * This file is one compilation unit. Nested types keep the demo in one
 * place. A production layout would usually put public API types in
 * their own files.
 *
 * Compile and run:
 *   javac ApiDesign.java
 *   java ApiDesign
 *
 * Target: Java 21.
 */
public class ApiDesign {

    public static void main(String[] args) {
        ShopItem item = new ShopItem("card", 250);

        System.out.println("-- small interfaces --");
        // TillLabel needs only a name. PriceTag needs only a price.
        // ShopItem can be passed to both because it implements both
        // small contracts.
        System.out.println(TillLabel.describe(item));
        System.out.println(PriceTag.describe(item));

        System.out.println("-- interface return type --");
        // ReceiptDesk.issue returns ReceiptView. The caller uses
        // line() and never names PaperReceipt.
        ReceiptDesk desk = new PaperReceiptDesk();
        ReceiptView view = desk.issue(item, item);
        System.out.println("viewLine=" + view.line());

        System.out.println("-- production mailer --");
        // Checkout depends on Mailer. The production object is a
        // ConsoleMailer, which prints the message.
        Checkout live = new Checkout(new ConsoleMailer());
        System.out.println("liveResult=" + live.complete(item, item));

        System.out.println("-- testing seam with a fake --");
        // RecordingMailer is a fake: it implements Mailer and stores
        // what was sent, without printing a live mail line.
        RecordingMailer fake = new RecordingMailer();
        Checkout checked = new Checkout(fake);
        System.out.println("fakeResult=" + checked.complete(item, item));
        System.out.println("fakeLast=" + fake.last());
        System.out.println("fakeCount=" + fake.count());
        // This if is a teaching check inside main. Module 30
        // introduces dedicated test tools. The idea here is the seam:
        // the fake stood in for Mailer, so the check can inspect it.
        if (fake.count() == 1 && fake.last().equals("bought:card:250")) {
            System.out.println("check=passed");
        } else {
            System.out.println("check=failed");
        }

        System.out.println("-- no seam --");
        // TightCheckout constructs ConsoleMailer itself. A caller
        // cannot substitute RecordingMailer.
        TightCheckout tight = new TightCheckout();
        System.out.println("tightResult=" + tight.complete(item, item));
    }

    // Named is a small contract: one question, "what is the name?"
    interface Named {
        String name();
    }

    // Priced is a second small contract: one question, "how many cents?"
    interface Priced {
        int cents();
    }

    // ShopItem is a shop object that honors both small contracts.
    // shelfCode() is a class-only helper. Callers that hold Named or
    // Priced cannot see it, which is the point of the interface type.
    static final class ShopItem implements Named, Priced {
        private final String name;
        private final int cents;

        ShopItem(String name, int cents) {
            this.name = name;
            this.cents = cents;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public int cents() {
            return cents;
        }

        String shelfCode() {
            return "shelf:" + name;
        }
    }

    // TillLabel is written against Named. It does not need cents().
    static final class TillLabel {
        static String describe(Named named) {
            return "item:" + named.name();
        }
    }

    // PriceTag is written against Priced. It does not need name().
    static final class PriceTag {
        static String describe(Priced priced) {
            return "price:" + priced.cents();
        }
    }

    // ReceiptView is the caller-facing receipt contract.
    interface ReceiptView {
        String line();
    }

    // PaperReceipt is one implementor. paperStock() is extra and stays
    // off the published ReceiptView contract.
    static final class PaperReceipt implements ReceiptView {
        private final String line;

        PaperReceipt(String itemName, int cents) {
            this.line = "receipt:" + itemName + ":" + cents;
        }

        @Override
        public String line() {
            return line;
        }

        String paperStock() {
            return "white";
        }
    }

    // ReceiptDesk.issue returns the interface type ReceiptView.
    // Named and Priced are the parameters, so the desk can print any
    // named, priced object.
    interface ReceiptDesk {
        ReceiptView issue(Named named, Priced priced);
    }

    // The implementing method may return PaperReceipt, a subtype of
    // ReceiptView. That narrower return is a covariant return. Callers
    // of ReceiptDesk still see ReceiptView.
    static final class PaperReceiptDesk implements ReceiptDesk {
        @Override
        public PaperReceipt issue(Named named, Priced priced) {
            return new PaperReceipt(named.name(), priced.cents());
        }
    }

    // Mailer is the collaborator contract. Checkout depends on this
    // type, not on ConsoleMailer.
    interface Mailer {
        void send(String text);
    }

    // ConsoleMailer is the production implementor for this demo. It
    // prints, which is enough to show that Checkout called send.
    static final class ConsoleMailer implements Mailer {
        @Override
        public void send(String text) {
            System.out.println("mailed=" + text);
        }
    }

    // RecordingMailer is a fake implementor for the check. last() and
    // count() are extra methods used by the check, not by Checkout.
    static final class RecordingMailer implements Mailer {
        private String last = "";
        private int count;

        @Override
        public void send(String text) {
            last = text;
            count = count + 1;
        }

        String last() {
            return last;
        }

        int count() {
            return count;
        }
    }

    // Checkout has a testing seam: the constructor accepts any Mailer.
    // complete() talks only to that Mailer. It does not construct one.
    static final class Checkout {
        private final Mailer mailer;

        Checkout(Mailer mailer) {
            this.mailer = mailer;
        }

        String complete(Named named, Priced priced) {
            String text = "bought:" + named.name() + ":" + priced.cents();
            mailer.send(text);
            return "ok:" + text;
        }
    }

    // TightCheckout has no seam. It chooses ConsoleMailer internally,
    // so a check cannot pass a fake.
    static final class TightCheckout {
        String complete(Named named, Priced priced) {
            Mailer mailer = new ConsoleMailer();
            String text = "bought:" + named.name() + ":" + priced.cents();
            mailer.send(text);
            return "ok:" + text;
        }
    }
}
