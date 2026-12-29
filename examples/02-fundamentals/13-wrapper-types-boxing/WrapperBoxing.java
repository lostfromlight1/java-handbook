/**
 * Wrapper types and boxing for Module 02 Chapter 13.
 *
 * A primitive such as int holds a value. The matching wrapper class, Integer,
 * holds that value in an object. Some APIs need an object, so Java can box an
 * int into an Integer and later unbox it back to int.
 *
 * Integer.valueOf is the usual way to obtain an Integer. parseInt returns a
 * primitive int. The constructors Integer(int) and Integer(String) are
 * deprecated for removal.
 *
 * JLS 5.1.7 requires that boxing two equal constant int values in -128..127
 * yields the same object identity. Larger values are not required to share
 * identity. equals compares the wrapped values.
 *
 * A wrapper local may be null. A primitive int cannot be null.
 *
 * Compile and run:
 *   javac WrapperBoxing.java
 *   java WrapperBoxing
 *
 * Target: Java 21.
 */
public class WrapperBoxing {

    public static void main(String[] args) {
        int primitive = 42;

        // Boxing conversion: int to Integer. The compiler inserts this when
        // an Integer is required and an int is supplied.
        Integer boxed = primitive;
        System.out.println("primitive=" + primitive);
        System.out.println("boxed=" + boxed);

        // Unboxing conversion: Integer to int.
        int unboxed = boxed;
        System.out.println("unboxed=" + unboxed);

        // Object needs a reference. The int is boxed, then the Integer
        // reference is treated as an Object.
        Object asObject = primitive;
        System.out.println("asObject=" + asObject);

        // valueOf returns an Integer. parseInt returns an int.
        Integer fromValueOf = Integer.valueOf(42);
        Integer fromText = Integer.valueOf("42");
        int parsed = Integer.parseInt("42");
        System.out.println("fromValueOf=" + fromValueOf);
        System.out.println("fromText=" + fromText);
        System.out.println("parsed=" + parsed);

        // Arithmetic unboxes the Integer, adds, and stores an int.
        int plus = boxed + 1;
        System.out.println("plus=" + plus);
        System.out.println("intValue=" + boxed.intValue());

        // Constant boxing in -128..127 must share identity (JLS 5.1.7).
        Integer cacheA = 127;
        Integer cacheB = 127;
        System.out.println("cacheSame=" + (cacheA == cacheB));

        // 128 is outside that required range. Identity is not promised.
        // equals still compares the wrapped ints.
        Integer farA = 128;
        Integer farB = 128;
        System.out.println("farSame=" + (farA == farB));
        System.out.println("farEquals=" + farA.equals(farB));

        Boolean flag = true;
        Character wrappedLetter = 'A';
        Long wide = 42L;
        Double price = 3.5;
        System.out.println("flag=" + flag);
        System.out.println("letter=" + wrappedLetter);
        System.out.println("wide=" + wide);
        System.out.println("price=" + price);

        // null means no Integer object. Test with == before unboxing.
        Integer missing = null;
        System.out.println("missingIsNull=" + (missing == null));
    }
}
