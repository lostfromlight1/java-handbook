/**
 * Names, keywords, and comments for Module 02 Chapter 01.
 *
 * This program uses only ideas this chapter teaches:
 * - identifiers are case-sensitive names
 * - comments are ignored by the compiler
 * - a few identifiers are legal even when they look unusual
 * - Character methods report whether a character may start or continue a name
 *
 * Types such as int and String are used lightly here and taught in Chapters 02–03 and 06.
 * The contextual keyword var is Chapter 09; this file only shows that a local variable
 * may still be named var.
 *
 * Compile and run:
 *   javac IdentifiersKeywordsComments.java
 *   java IdentifiersKeywordsComments
 *
 * If the source is saved as UTF-8, this command is safer on some machines:
 *   javac -encoding UTF-8 IdentifiersKeywordsComments.java
 *
 * Target: Java 21.
 */
public class IdentifiersKeywordsComments {

    public static void main(String[] args) {
        // End-of-line comments run to the end of the line. The compiler ignores them.

        /*
         * A traditional comment can span lines.
         * The text // inside this block is not a second comment form.
         */

        // Java names are case-sensitive: these are two different identifiers.
        int lessonCount = 1;
        int LessonCount = 2;

        // Digits are allowed after the first character. Underscores are allowed
        // inside names with two or more characters. A lone _ is a keyword.
        int maxItems = 21;
        int __ok = 1;

        // A string is quoted text. Characters that look like comments stay text
        // when they appear inside the quotes.
        String notAComment = "// still text";

        // var is a contextual keyword (Chapter 09). It is not a reserved keyword,
        // so a local variable may be named var. A class may not be named var.
        int var = 9;

        // record is also contextual. A local variable may be named record.
        // Declaring a record type is Module 15.
        int record = 3;

        // Identifiers may use Unicode letters. This Greek name is legal Java.
        // Prefer readable ASCII names in shared handbook examples; this line
        // exists to show the language rule, not a naming recommendation.
        int αρετη = 7;

        System.out.println("lessonCount=" + lessonCount);
        System.out.println("LessonCount=" + LessonCount);
        System.out.println("sameSpellingDifferentCase=" + (lessonCount == LessonCount));
        System.out.println("maxItems=" + maxItems);
        System.out.println("doubleUnderscore=" + __ok);
        System.out.println("notAComment=" + notAComment);
        System.out.println("localNameVar=" + var);
        System.out.println("recordAsLocalName=" + record);
        System.out.println("greekName=" + αρετη);

        // A character literal uses single quotes: 'A' is one character.
        // That is different from a String, which uses double quotes.
        // Chapter 05 teaches the char type in depth. Here the literals
        // only feed the identifier-character tests below.

        // Character.isJavaIdentifierStart(c) asks: may this character start a name?
        // Character.isJavaIdentifierPart(c) asks: may this character appear later in a name?
        // Both methods return true or false. They do not reject keywords such as _.
        System.out.println("startLetterA=" + Character.isJavaIdentifierStart('A'));
        System.out.println("startDigit1=" + Character.isJavaIdentifierStart('1'));
        System.out.println("partDigit1=" + Character.isJavaIdentifierPart('1'));
        System.out.println("startDollar=" + Character.isJavaIdentifierStart('$'));
        System.out.println("startUnderscore=" + Character.isJavaIdentifierStart('_'));
        System.out.println("startHyphen=" + Character.isJavaIdentifierStart('-'));

        // Look-alike letters from different scripts are different characters,
        // so names built from them are different identifiers.
        // 'A' is LATIN CAPITAL LETTER A.
        // '\u0391' is GREEK CAPITAL LETTER ALPHA, written with a Unicode escape.
        System.out.println("latinAEqualsGreekAlpha=" + ('A' == '\u0391'));

        System.out.println("commentsAreIgnored=ok");
    }
}
