/**
 * Functional interfaces introduction for Module 08 Chapter 06.
 *
 * A functional interface has one abstract method. A named class or an
 * anonymous class can implement it. Default, static, private, and
 * public Object methods do not count as extra abstract methods.
 * Lambdas wait for Module 16.
 *
 * Compile and run:
 *   javac FunctionalInterfaces.java
 *   java FunctionalInterfaces
 *
 * Target: Java 21.
 */
public class FunctionalInterfaces {

    public static void main(String[] args) {
        System.out.println("-- named implementor --");
        PaymentRule minimum = new MinimumAmount(100);
        System.out.println("namedAccept=" + minimum.accept(250));
        System.out.println("namedReject=" + minimum.accept(40));

        System.out.println("-- anonymous implementor --");
        // Anonymous class from Module 06. It implements the one
        // abstract method without a separate named class.
        PaymentRule positive = new PaymentRule() {
            @Override
            public boolean accept(int cents) {
                return cents > 0;
            }
        };
        System.out.println("anonAccept=" + positive.accept(1));
        System.out.println("anonReject=" + positive.accept(0));

        System.out.println("-- extra non-abstract members --");
        System.out.println("described=" + minimum.describe(250));
        System.out.println("limit=" + PaymentRule.DEFAULT_LIMIT);
        System.out.println("sameEquals=" + minimum.equals(minimum));
    }
}

// One abstract method. @FunctionalInterface asks the compiler to
// check that rule. Default, static, and Object methods may also appear.
@FunctionalInterface
interface PaymentRule {
    int DEFAULT_LIMIT = 0;

    boolean accept(int cents);

    default String describe(int cents) {
        return accept(cents) ? "accept:" + cents : "reject:" + cents;
    }

    static int defaultLimit() {
        return DEFAULT_LIMIT;
    }

    // Redeclaring a public Object method does not add a second
    // abstract method for the SAM count.
    @Override
    boolean equals(Object other);
}

final class MinimumAmount implements PaymentRule {
    private final int minimum;

    MinimumAmount(int minimum) {
        this.minimum = minimum;
    }

    @Override
    public boolean accept(int cents) {
        return cents >= minimum;
    }
}
