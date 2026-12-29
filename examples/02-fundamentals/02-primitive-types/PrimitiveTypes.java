/**
 * Primitive types and assignment for Module 02 Chapter 02.
 *
 * This program:
 * - declares one local variable of each of the eight primitive types
 * - assigns values that fit those types
 * - copies an int into another int, then changes the original
 * - widens an int into a long by assignment
 * - prints named range and size constants from the wrapper helper classes
 *
 * Wrapper types and boxing are Chapter 13. Here Integer.MIN_VALUE and
 * Integer.BYTES are only named constants and size facts, not Integer objects
 * used as values.
 *
 * Compile and run:
 *   javac PrimitiveTypes.java
 *   java PrimitiveTypes
 *
 * Target: Java 21.
 */
public class PrimitiveTypes {

    public static void main(String[] args) {
        // byte: 8-bit signed integer, range -128 to 127.
        // The literal 100 has type int, but it fits in a byte, so assignment is legal.
        byte small = 100;

        // short: 16-bit signed integer. Underscores in 10_000 are only for readers.
        short medium = 10_000;

        // int: 32-bit signed integer. This is the ordinary whole-number type.
        int count = 42;

        // long: 64-bit signed integer. The L suffix makes the literal a long.
        // Without L, 3000000000 would be an int literal and would not compile.
        long big = 3_000_000_000L;

        // float: 32-bit IEEE 754 value. The f suffix is required here because
        // 3.14 without a suffix is a double literal.
        float ratio = 3.14f;

        // double: 64-bit IEEE 754 value. This is the ordinary decimal type.
        double precise = 3.141592653589793;

        // char: one UTF-16 code unit, written with single quotes.
        char letter = 'J';

        // boolean: only true or false. It is not a number.
        boolean ready = true;

        System.out.println("byte=" + small);
        System.out.println("short=" + medium);
        System.out.println("int=" + count);
        System.out.println("long=" + big);
        System.out.println("float=" + ratio);
        System.out.println("double=" + precise);
        System.out.println("char=" + letter);
        System.out.println("boolean=" + ready);

        // Assignment copies a primitive value. After copy = original, the two
        // variables hold independent copies of 5. Changing original does not
        // change copy.
        int original = 5;
        int copy = original;
        original = 9;
        System.out.println("original=" + original);
        System.out.println("copy=" + copy);

        // Widening assignment: every int value fits in a long, so no cast is needed.
        long widened = count;
        System.out.println("widened=" + widened);

        // Range and size constants on the helper classes Byte, Integer, Long,
        // Float, and Double. MIN_VALUE / MAX_VALUE are the JLS range ends.
        // BYTES is the width in 8-bit bytes: Integer.BYTES is 4, meaning 32 bits.
        // These names are constants, not Integer objects used as local values.
        System.out.println("byteMin=" + Byte.MIN_VALUE);
        System.out.println("byteMax=" + Byte.MAX_VALUE);
        System.out.println("intMin=" + Integer.MIN_VALUE);
        System.out.println("intMax=" + Integer.MAX_VALUE);
        System.out.println("longMin=" + Long.MIN_VALUE);
        System.out.println("longMax=" + Long.MAX_VALUE);
        System.out.println("intBytes=" + Integer.BYTES);
        System.out.println("longBytes=" + Long.BYTES);
        System.out.println("floatBytes=" + Float.BYTES);
        System.out.println("doubleBytes=" + Double.BYTES);
    }
}
