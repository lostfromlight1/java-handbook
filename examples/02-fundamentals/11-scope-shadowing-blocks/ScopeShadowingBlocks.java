/**
 * Block scope, shadowing, and definite assignment for Module 02 Chapter 11.
 *
 * A block is a sequence of statements inside { and }. A local declared in a
 * block is visible from its own initializer through the rest of that block,
 * including nested blocks.
 *
 * A local may shadow a field of the same name. A simple name then refers to
 * the local. The field can still be reached with the class name.
 *
 * Java does not allow a nested local to reuse the name of a local or
 * parameter that is already in scope. Sibling blocks may reuse a name.
 *
 * A local has no default value. Every path that reads it must already have
 * assigned it. A constant-true condition counts as a path that always runs.
 *
 * Compile and run:
 *   javac ScopeShadowingBlocks.java
 *   java ScopeShadowingBlocks
 *
 * Target: Java 21.
 */
public class ScopeShadowingBlocks {

    // A class field. Its scope is the whole class body. Locals may shadow it.
    static int count = 1;

    public static void main(String[] args) {
        // The local count shadows the field count. The simple name count
        // now means the local. ScopeShadowingBlocks.count still names the field.
        int count = 10;
        System.out.println("localCount=" + count);
        System.out.println("fieldCount=" + ScopeShadowingBlocks.count);

        // outer lives for the rest of main, including the nested block.
        int outer = 3;
        {
            // inner is visible only inside this nested block.
            int inner = 4;
            System.out.println("outerPlusInner=" + (outer + inner));
        }
        System.out.println("outerAfterBlock=" + outer);

        // Sibling blocks may reuse a name. The first temp is gone before
        // the second temp is declared.
        {
            int temp = 5;
            System.out.println("firstTemp=" + temp);
        }
        {
            int temp = 6;
            System.out.println("secondTemp=" + temp);
        }

        // Declare first, assign on every path, then read. A local has no
        // default value, so the assignment must happen before the print.
        int chosen;
        chosen = 7;
        System.out.println("chosen=" + chosen);

        // if (true) always runs its block. The compiler treats that as a
        // guaranteed assignment. Module 03 teaches if in depth.
        int always;
        if (true) {
            always = 8;
        }
        System.out.println("always=" + always);

        // Both branches assign ready, so the read after if/else is legal.
        int ready;
        if (args.length == 0) {
            ready = 9;
        } else {
            ready = 10;
        }
        System.out.println("ready=" + ready);

        // The parameter named value is in scope for the whole method body.
        printValue(count);
    }

    // A method parameter is a local-like name. Its scope is the method body.
    // This parameter shadows the field count only if it were named count.
    // Here it uses a different name so the call can pass the local count.
    static void printValue(int value) {
        System.out.println("paramValue=" + value);
        System.out.println("fieldStill=" + ScopeShadowingBlocks.count);
    }
}
