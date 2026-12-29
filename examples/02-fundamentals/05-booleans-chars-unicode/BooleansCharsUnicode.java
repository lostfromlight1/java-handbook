/**
 * Booleans, chars, and Unicode code units for Module 02 Chapter 05.
 *
 * boolean holds only true or false. Java does not treat 0 or 1 as boolean.
 * && is true only when both sides are true.
 * || is true when at least one side is true.
 * ! flips true and false.
 *
 * char is one UTF-16 code unit, not always one user-perceived character.
 * String.length() counts code units. A supplementary character such as
 * the grinning-face emoji uses two code units.
 *
 * Character helper methods classify one char. They do not replace a full
 * Unicode text library. Charsets and encoding are Module 11.
 *
 * Compile and run:
 *   javac -encoding UTF-8 BooleansCharsUnicode.java
 *   java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" BooleansCharsUnicode
 *
 * UTF-8 stdout helps a Windows console print glyphs such as Ω.
 * The numeric codes remain the reliable check if a console shows ?.
 *
 * Target: Java 21.
 */
public class BooleansCharsUnicode {

    public static void main(String[] args) {
        // true and false are the only boolean values. Printing writes those words.
        boolean ready = true;
        boolean done = false;
        System.out.println("ready=" + ready);
        System.out.println("done=" + done);
        // && is true only when both sides are true. || is true if either side is.
        // Both operators short-circuit, but these operands are plain variables.
        System.out.println("readyAndDone=" + (ready && done));
        System.out.println("readyOrDone=" + (ready || done));
        System.out.println("notReady=" + (!ready));
        // == compares boolean values. ready is already enough; this line shows ==.
        System.out.println("readyEqTrue=" + (ready == true));

        // 'A' is a char. Casting to int prints its UTF-16 code unit, 65.
        char letter = 'A';
        char omega = '\u03A9';
        System.out.println("letter=" + letter);
        System.out.println("letterCode=" + (int) letter);
        System.out.println("omega=" + omega);
        System.out.println("omegaCode=" + (int) omega);

        // letter + 1 promotes to int. The cast stores the next code unit.
        System.out.println("nextLetter=" + (char) (letter + 1));
        System.out.println("charMin=" + (int) Character.MIN_VALUE);
        System.out.println("charMax=" + (int) Character.MAX_VALUE);
        System.out.println("isLetterA=" + Character.isLetter('A'));
        System.out.println("isDigit9=" + Character.isDigit('9'));

        String ascii = "Java";
        String omegaText = "\u03A9";
        // U+1F600 GRINNING FACE is a supplementary character.
        String grin = "\uD83D\uDE00";
        System.out.println("asciiLength=" + ascii.length());
        System.out.println("omegaLength=" + omegaText.length());
        System.out.println("grinLength=" + grin.length());
        System.out.println("grinChar0=" + (int) grin.charAt(0));
        System.out.println("grinChar1=" + (int) grin.charAt(1));
        System.out.println("grinCodePoint=" + grin.codePointAt(0));
        System.out.println("grinCodePointCount=" + grin.codePointCount(0, grin.length()));
        System.out.println("isHighSurrogate=" + Character.isHighSurrogate(grin.charAt(0)));
        System.out.println("isLowSurrogate=" + Character.isLowSurrogate(grin.charAt(1)));
    }
}
