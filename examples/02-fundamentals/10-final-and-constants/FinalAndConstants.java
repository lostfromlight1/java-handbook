/**
 * final locals, final fields, and named constants for Module 02 Chapter 10.
 *
 * A final variable may be assigned only once. After that assignment, the
 * variable always holds the same value. If that value is a reference, the
 * object or array it points to may still change.
 *
 * A constant variable is a final primitive or String initialized with a
 * constant expression. Named class constants are usually static final and
 * written in UPPER_SNAKE_CASE by convention.
 *
 * A blank final has no initializer in the declaration. A blank final local
 * must be assigned once before it is read. A blank final static field must
 * be assigned in a static initializer. A blank final instance field must be
 * assigned by the end of every constructor.
 *
 * Compile and run:
 *   javac FinalAndConstants.java
 *   java FinalAndConstants
 *
 * Target: Java 21.
 */
public class FinalAndConstants {

    // A named class constant: static, final, and initialized with a constant
    // expression. UPPER_SNAKE_CASE is a convention, not a compiler rule.
    static final int MAX_ATTEMPTS = 3;

    // Another constant variable. String constants may use a string literal.
    static final String LANGUAGE = "Java";

    // This initializer uses another constant variable, so DOUBLE_MAX is also
    // a constant expression.
    static final int DOUBLE_MAX = MAX_ATTEMPTS * 2;

    // A blank final static field. The declaration has no initializer.
    static final int TIMEOUT_SECONDS;

    // A static initializer runs when the class is initialized, before main.
    // It is the place to assign a blank final static field that needs setup.
    static {
        TIMEOUT_SECONDS = 30;
    }

    public static void main(String[] args) {
        System.out.println("maxAttempts=" + MAX_ATTEMPTS);
        System.out.println("language=" + LANGUAGE);
        System.out.println("doubleMax=" + DOUBLE_MAX);
        System.out.println("timeoutSeconds=" + TIMEOUT_SECONDS);

        // A final local is assigned once, here in the declaration.
        final int max = 10;
        System.out.println("max=" + max);

        // A constant-variable local may be assigned to byte when the value fits.
        // Chapter 07 taught that a fitting int constant may narrow to byte.
        byte small = max;
        System.out.println("small=" + small);

        // A blank final local is declared first and assigned once later.
        final int chosen;
        chosen = 7;
        System.out.println("chosen=" + chosen);

        // final freezes the local. var still infers the type from 100.
        final var limit = 100;
        System.out.println("limit=" + limit);

        // The String local is final, so languageName cannot be pointed at
        // another String. The String object itself was already immutable.
        final String languageName = LANGUAGE;
        System.out.println("languageName=" + languageName);

        // The array reference is final. The slots inside the array may change.
        final int[] scores = new int[2];
        scores[0] = 9;
        scores[1] = 4;
        System.out.println("score0=" + scores[0]);
        System.out.println("score1=" + scores[1]);

        // StringBuilder is a growable text object. append changes that object.
        // The final local still refers to the same StringBuilder.
        final StringBuilder builder = new StringBuilder("Ja");
        builder.append("va");
        System.out.println("builder=" + builder);

        // new Limit(10) constructs a Limit. The constructor assigns the
        // blank final instance field max.
        Limit first = new Limit(10);
        Limit second = new Limit(20);
        System.out.println("firstMax=" + first.max);
        System.out.println("secondMax=" + second.max);
    }

    /**
     * A tiny teaching type for instance final fields.
     * Each Limit object stores its own max. Module 06 teaches classes
     * and constructors in depth.
     */
    static class Limit {
        // Blank final instance field: every constructor must assign it once.
        final int max;

        // A constructor has the class name and no return type. new Limit(10)
        // runs this body. this.max is this object's max field.
        Limit(int max) {
            this.max = max;
        }
    }
}
