/**
 * Literals, locals, and field defaults for Module 02 Chapter 03.
 *
 * Locals live inside main. Fields live on the class. These fields are
 * static so main can read them without constructing an object. Module 06
 * teaches fields in depth. This file only shows that omitted field
 * initializers receive default values, while locals must be initialized.
 *
 * Compile and run:
 *   javac LiteralsAndVariables.java
 *   java LiteralsAndVariables
 *
 * Target: Java 21.
 */
public class LiteralsAndVariables {

    // Class variables (static fields). No initializer is written, so Java
    // stores the default value for each type before main runs.
    static int defaultCount;
    static boolean defaultReady;
    static char defaultLetter;
    static String defaultLabel;

    public static void main(String[] args) {
        // Declaration plus initialization: the local starts with a value.
        int decimal = 42;

        // Integer literals may use other bases. 0x is hexadecimal, 0b is
        // binary, and a leading 0 with digits 0-7 is octal.
        int hex = 0xFF;
        int binary = 0b1010;
        int octal = 010;

        // Underscores group digits for readers. They are not part of the value.
        int grouped = 1_000_000;

        // A whole-number literal is an int unless it has an L suffix.
        long big = 3_000_000_000L;

        // A fractional literal is a double unless it has an f suffix.
        double ordinary = 3.14;
        float single = 3.14f;
        double scientific = 1.0e3;

        char letter = 'J';
        char newline = '\n';
        boolean ready = true;

        // A string literal uses double quotes. A text block uses three
        // double quotes and may contain real line breaks.
        String label = "Java";
        String block = """
                line-one
                line-two
                """;

        // Locals may be declared first and assigned later, but they must
        // be assigned before they are read.
        int later;
        later = 7;

        System.out.println("decimal=" + decimal);
        System.out.println("hex=" + hex);
        System.out.println("binary=" + binary);
        System.out.println("octal=" + octal);
        System.out.println("grouped=" + grouped);
        System.out.println("big=" + big);
        System.out.println("ordinary=" + ordinary);
        System.out.println("single=" + single);
        System.out.println("scientific=" + scientific);
        System.out.println("letter=" + letter);
        System.out.println("newlineIsChar=" + (newline == '\n'));
        System.out.println("ready=" + ready);
        System.out.println("label=" + label);
        System.out.println("blockStart");
        System.out.print(block);
        System.out.println("blockEnd");
        System.out.println("later=" + later);

        System.out.println("defaultCount=" + defaultCount);
        System.out.println("defaultReady=" + defaultReady);
        // A cast (int) converts the char default to its numeric code unit.
        // Chapter 02 introduced the cast spelling. The default char is 0.
        System.out.println("defaultLetterCode=" + (int) defaultLetter);
        System.out.println("defaultLabelIsNull=" + (defaultLabel == null));
    }
}
