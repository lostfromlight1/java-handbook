/**
 * Local-variable type inference with var for Module 02 Chapter 09.
 *
 * var asks the compiler to infer the local's type from the initializer.
 * The variable is still statically typed. After inference, the type does
 * not change.
 *
 * var count = 42 infers int, so count + 1 is integer addition.
 * var language = "Java" infers String, so language + 1 concatenates text.
 *
 * Literal suffixes still matter. 42L infers long. 3.14 infers double.
 * 1.5f infers float. 100 without a suffix infers int, not byte.
 *
 * var needs an initializer. It is for locals, not fields or parameters.
 * Generic inference in depth is Module 13.
 *
 * Compile and run:
 *   javac VarTypeInference.java
 *   java VarTypeInference
 *
 * Target: Java 21.
 */
public class VarTypeInference {

    public static void main(String[] args) {
        // The initializer 42 has type int, so count is an int.
        var count = 42;
        System.out.println("count=" + count);
        System.out.println("countPlusOne=" + (count + 1));

        // 42L is a long literal, so amount is a long.
        var amount = 42L;
        System.out.println("amountPlusOne=" + (amount + 1L));

        // A fractional literal without f is double.
        var price = 3.14;
        System.out.println("price=" + price);

        // The f suffix makes the literal float, so ratio is float.
        var ratio = 1.5f;
        System.out.println("ratioTimesTwo=" + (ratio * 2));

        // A whole-number 100 is an int literal. small is int, not byte.
        var small = 100;
        System.out.println("smallPlusOne=" + (small + 1));
        small = 200;
        System.out.println("smallAfterAssign=" + small);

        // A character literal is char.
        var letter = 'A';
        System.out.println("letter=" + letter);

        // The initializer "Java" has type String.
        var language = "Java";
        System.out.println("language=" + language);
        System.out.println("languageLength=" + language.length());
        System.out.println("languagePlusOne=" + (language + 1));

        // A comparison initializer infers boolean.
        var ready = count > 5;
        System.out.println("ready=" + ready);
        System.out.println("notReady=" + (!ready));

        // After inference, count is still an int. Same-type assignment is legal.
        count = 43;
        System.out.println("countAfterAssign=" + count);

        // parseInt returns int, so parsed is an int.
        var parsed = Integer.parseInt("42");
        System.out.println("parsedPlusOne=" + (parsed + 1));

        // A typed null cast gives the compiler a reference type to infer.
        var missing = (String) null;
        System.out.println("missingIsNull=" + (missing == null));

        // Explicit types remain available and are clearer when the initializer
        // does not show the intended type by itself.
        String explicit = language;
        System.out.println("explicitEquals=" + explicit.equals(language));
    }
}
