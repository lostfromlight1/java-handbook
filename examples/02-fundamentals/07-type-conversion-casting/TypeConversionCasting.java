/**
 * Widening, narrowing, casts, promotion, and parseInt for Module 02 Chapter 07.
 *
 * Widening converts to a type that can hold every source value.
 * It needs no cast. Some widenings, such as int to float, can still lose precision.
 *
 * Narrowing converts to a type that cannot hold every source value.
 * Assignment of a non-constant narrowing needs a cast.
 * A narrowing cast never throws. It may keep only the low bits, or truncate
 * a floating-point value toward zero.
 *
 * byte, short, and char arithmetic is promoted to int.
 * A compound assignment such as += includes an implicit cast back to the
 * variable type.
 *
 * Integer.parseInt reads decimal text and returns an int. That is a library
 * conversion, not a primitive cast. Bad text throws NumberFormatException.
 *
 * Compile and run:
 *   javac TypeConversionCasting.java
 *   java TypeConversionCasting
 *
 * Target: Java 21.
 */
public class TypeConversionCasting {

    public static void main(String[] args) {
        int count = 42;
        // Every int fits in a long. This widening assignment needs no cast.
        long widened = count;
        System.out.println("widened=" + widened);

        // int to float is widening, but float cannot keep every int exactly.
        int big = 1234567890;
        float approx = big;
        System.out.println("intToFloatLoss=" + (big - (int) approx));

        // Fitting int constants may narrow to byte without a cast.
        byte small = 100;
        System.out.println("smallByte=" + small);

        // 128 does not fit in a byte. The cast keeps the low 8 bits: 128 becomes -128.
        byte narrowed = (byte) 128;
        System.out.println("byte128=" + narrowed);
        System.out.println("byte255=" + (byte) 255);

        // double to int truncates toward zero. It does not round.
        System.out.println("doubleToInt=" + (int) 3.9);
        System.out.println("negDoubleToInt=" + (int) -3.9);

        // char widens to int by zero-extension. 'A' is 65.
        char letter = 'A';
        int letterCode = letter;
        System.out.println("letterCode=" + letterCode);

        // letter + 1 is an int. The cast stores the next code unit.
        char next = (char) (letter + 1);
        System.out.println("nextLetter=" + next);

        // Two bytes promote to int before +. The sum is an int.
        byte left = 10;
        byte right = 20;
        int byteSum = left + right;
        System.out.println("byteSum=" + byteSum);

        // += includes a hidden cast back to byte, so this compiles.
        left += 20;
        System.out.println("leftAfterPlusEquals=" + left);

        // parseInt converts decimal text to an int. "42" is not already an int.
        int parsed = Integer.parseInt("42");
        System.out.println("parsed=" + parsed);
        System.out.println("parsedPlusOne=" + (parsed + 1));
    }
}
