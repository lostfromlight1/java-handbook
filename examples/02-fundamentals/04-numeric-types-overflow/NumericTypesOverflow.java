/**
 * Numeric types, overflow, division, and decimal sums for Module 02 Chapter 04.
 *
 * Arithmetic used here:
 * + - * / %     addition, subtraction, multiplication, division, remainder
 * Integer / truncates toward zero. 5 / 2 is 2.
 * If either division operand is a double, / is floating-point division.
 *
 * Integer overflow wraps. It does not throw.
 * Math.addExact throws ArithmeticException when the int result does not fit.
 *
 * try / catch is used only to show that addExact reports overflow.
 * Module 14 teaches exceptions in depth.
 *
 * BigDecimal stores decimal values. Build money-like values from strings,
 * not from double literals. java.math APIs in depth are Module 20.
 *
 * Compile and run:
 *   javac NumericTypesOverflow.java
 *   java NumericTypesOverflow
 *
 * Target: Java 21.
 */
import java.math.BigDecimal;

public class NumericTypesOverflow {

    public static void main(String[] args) {
        // Integer.MAX_VALUE is 2147483647. Adding 1 does not throw.
        // The 32-bit two's-complement result wraps to Integer.MIN_VALUE.
        int max = Integer.MAX_VALUE;
        System.out.println("intMax=" + max);
        System.out.println("intMaxPlusOne=" + (max + 1));
        System.out.println("intMinMinusOne=" + (Integer.MIN_VALUE - 1));

        // 1_000_000 * 1_000_000 is 1_000_000_000_000, which does not fit in an int.
        // The int multiplication keeps only the low 32 bits.
        int million = 1_000_000;
        System.out.println("millionSquaredInt=" + (million * million));

        // The same multiply in long precision fits, because long is 64-bit.
        long millionLong = million;
        System.out.println("millionSquaredLong=" + (millionLong * millionLong));

        // Both operands are int, so / is integer division and drops the fraction.
        System.out.println("intDiv=" + (5 / 2));
        System.out.println("negIntDiv=" + (-5 / 2));
        System.out.println("intRem=" + (5 % 2));

        // 2.0 is a double, so / keeps the fractional result.
        System.out.println("doubleDiv=" + (5 / 2.0));

        // 0.1 and 0.2 are not exact binary floating-point values.
        System.out.println("tenthPlusFifth=" + (0.1 + 0.2));
        System.out.println("tenthPlusFifthEq03=" + ((0.1 + 0.2) == 0.3));

        // Floating-point division by zero produces Infinity or NaN, not an exception.
        System.out.println("oneOverZeroDouble=" + (1.0 / 0.0));
        System.out.println("zeroOverZeroDouble=" + (0.0 / 0.0));
        System.out.println("nanEqNan=" + (Double.NaN == Double.NaN));

        // BigDecimal("0.1") reads the decimal text. Adding those values yields 0.3.
        BigDecimal tenth = new BigDecimal("0.1");
        BigDecimal fifth = new BigDecimal("0.2");
        System.out.println("bigDecimalSum=" + tenth.add(fifth));

        // addExact throws if the mathematical int result is out of range.
        try {
            int exact = Math.addExact(Integer.MAX_VALUE, 1);
            System.out.println("addExact=" + exact);
        } catch (ArithmeticException overflow) {
            System.out.println("addExactOverflow=true");
        }
    }
}
