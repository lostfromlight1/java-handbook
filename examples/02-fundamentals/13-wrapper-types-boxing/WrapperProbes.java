/**
 * Extra wrapper identity and conversion probes for Module 02 Chapter 13.
 *
 * Integer.valueOf caches -128..127, so two valueOf calls for a runtime 127
 * share identity. valueOf(128) does not have to share identity.
 * new Integer(128) always allocates a distinct object.
 *
 * Boolean boxing uses Boolean.TRUE / Boolean.FALSE, so two boxed trues
 * share identity. Character boxing of a constant in '\u0000'..'\u007f'
 * must share identity. A char outside that range, such as 200, is not
 * required to share identity.
 *
 * Integer.parseInt returns int. Assigning that int to Integer boxes it.
 *
 * Compile and run:
 *   javac WrapperProbes.java
 *   java WrapperProbes
 *
 * Target: Java 21.
 */
public class WrapperProbes {

    public static void main(String[] args) {
        int n = 127;
        Integer a = Integer.valueOf(n);
        Integer b = Integer.valueOf(n);
        System.out.println("runtime127Same=" + (a == b));

        int m = 128;
        Integer c = Integer.valueOf(m);
        Integer d = Integer.valueOf(m);
        System.out.println("runtime128Same=" + (c == d));

        Integer fromValueOf = Integer.valueOf(128);
        // new Integer is deprecated for removal. This probe uses it only to
        // show that a freshly constructed Integer is a distinct object.
        Integer constructed = new Integer(128);
        System.out.println("valueOfVsNew=" + (fromValueOf == constructed));
        System.out.println("valueOfVsNewEquals=" + fromValueOf.equals(constructed));

        Boolean t1 = true;
        Boolean t2 = true;
        System.out.println("booleanSame=" + (t1 == t2));

        Character letterA1 = 'A';
        Character letterA2 = 'A';
        System.out.println("charASame=" + (letterA1 == letterA2));

        Character wide1 = (char) 200;
        Character wide2 = (char) 200;
        System.out.println("char200Same=" + (wide1 == wide2));

        Integer parsedBox = Integer.parseInt("42");
        System.out.println("parsedBox=" + parsedBox);
    }
}
