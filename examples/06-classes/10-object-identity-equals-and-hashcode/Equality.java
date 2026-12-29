// Objects provides helpers: Objects.equals handles null safely,
// and Objects.hash combines several values into one hash code.
import java.util.Objects;

/**
 * Identity, equals, and hashCode for Module 06 Chapter 10.
 *
 * == compares references. equals compares whatever a class says
 * matters. Any class that overrides equals must also override
 * hashCode so that equal objects return the same hash code.
 *
 * Compile and run:
 *   javac Equality.java
 *   java Equality
 *
 * Target: Java 21.
 */
public class Equality {

    public static void main(String[] args) {
        // Two separate objects with the same contents.
        Sku a = new Sku("A-1", "US");
        Sku b = new Sku("A-1", "US");
        Sku alias = a;

        // == asks whether both references name one object.
        System.out.println("aliasIdentity=" + (a == alias));
        System.out.println("identity=" + (a == b));

        // equals asks the class's own question about logical equality.
        System.out.println("equals=" + a.equals(b));
        System.out.println("symmetric=" + b.equals(a));

        // equals must return false for null and for unrelated types.
        System.out.println("nullEquals=" + a.equals(null));
        System.out.println("otherType=" + a.equals("A-1"));

        // Equal objects must have equal hash codes.
        System.out.println("sameHash=" + (a.hashCode() == b.hashCode()));

        // A different code is a different Sku.
        Sku c = new Sku("A-2", "US");
        System.out.println("differentEquals=" + a.equals(c));

        // Objects.equals treats two null regions as equal.
        System.out.println("nullRegions=" + new Sku("B", null).equals(new Sku("B", null)));

        // Without an override, equals falls back to identity.
        PlainSku p1 = new PlainSku("A-1");
        PlainSku p2 = new PlainSku("A-1");
        System.out.println("plainEquals=" + p1.equals(p2));

        // An overloaded equals(OverloadedSku) is skipped when the argument is
        // typed as Object, which is how libraries call equals.
        OverloadedSku o1 = new OverloadedSku("A-1");
        OverloadedSku o2 = new OverloadedSku("A-1");
        Object asObject = o2;
        System.out.println("overloadDirect=" + o1.equals(o2));
        System.out.println("overloadViaObject=" + o1.equals(asObject));

        // Collisions are allowed: these two Strings share a hash code.
        System.out.println("collision=" + ("Aa".hashCode() == "BB".hashCode()));

        // MissingHashSku overrides equals only. Its hash codes come
        // from Object and are not guaranteed to agree for equal objects.
        MissingHashSku m = new MissingHashSku("A-1");
        // System.identityHashCode reports the hash code Object would use.
        System.out.println("identityHashUsed=" + (m.hashCode() == System.identityHashCode(m)));
    }
}

// Value object identified by its code and region.
final class Sku {
    // Both components take part in equality. region may be null.
    private final String code;
    private final String region;

    // Stores the components.
    Sku(String code, String region) {
        this.code = code;
        this.region = region;
    }

    // @Override asks javac to confirm that this method really
    // replaces a superclass method. equals(Object) comes from Object.
    @Override
    public boolean equals(Object other) {
        // Fast path: an object always equals itself.
        if (this == other) {
            return true;
        }
        // Reject null and other types. The pattern binds sku on success.
        if (!(other instanceof Sku sku)) {
            return false;
        }
        // Compare every component that defines the value.
        return Objects.equals(code, sku.code) && Objects.equals(region, sku.region);
    }

    // Uses the same components as equals, in a fixed order.
    @Override
    public int hashCode() {
        return Objects.hash(code, region);
    }
}

// Inherits Object.equals, which behaves like ==.
class PlainSku {
    // Never compared, because equals is not overridden.
    private final String code;

    // Keeps the code for the object.
    PlainSku(String code) {
        this.code = code;
    }
}

// BROKEN ON PURPOSE. equals(OverloadedSku) is a new overload.
class OverloadedSku {
    // Compared only by the overload.
    private final String code;

    // Expects a non-null code.
    OverloadedSku(String code) {
        this.code = code;
    }

    // Adding @Override here would make javac report the mistake.
    boolean equals(OverloadedSku other) {
        return other != null && code.equals(other.code);
    }
}

// BROKEN ON PURPOSE. Equal instances may have different hash codes.
final class MissingHashSku {
    // The only component of equality.
    private final String code;

    // Expects a non-null code.
    MissingHashSku(String code) {
        this.code = code;
    }

    // equals is consistent on its own; the missing hashCode is the defect.
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof MissingHashSku that)) {
            return false;
        }
        return code.equals(that.code);
    }
}
