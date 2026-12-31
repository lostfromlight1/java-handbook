/**
 * Compile-fail demonstration: a marker interface is still an
 * interface and cannot be constructed with new.
 *
 * Expected: javac reports that Audited is abstract; cannot be
 * instantiated.
 */
public class BrokenInstantiateMarker {
    public static void main(String[] args) {
        Audited audited = new Audited();
        System.out.println(audited);
    }
}

interface Audited {
}
