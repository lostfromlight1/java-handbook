/**
 * Strings as text for Module 02 Chapter 06.
 *
 * String is a reference type. A String object holds a constant sequence of
 * characters. Methods such as concat and strip return a new String; they do
 * not change the original.
 *
 * + concatenates when at least one operand is a String. + is left-associative,
 * so "n=" + 1 + 2 becomes "n=12", while 1 + 2 + "n" becomes "3n".
 *
 * == on two String references asks whether they are the same object.
 * equals asks whether the character sequences match. Use equals for content.
 *
 * String literals and constant expressions are interned, so two "Java"
 * literals refer to the same object. new String("Java") creates a distinct
 * object with the same characters. Pool mechanics in depth are Module 11.
 *
 * Compile and run:
 *   javac StringsIntroduction.java
 *   java StringsIntroduction
 *
 * Target: Java 21.
 */
public class StringsIntroduction {

    public static void main(String[] args) {
        // A string literal is a String object. length() counts UTF-16 code units.
        String language = "Java";
        System.out.println("language=" + language);
        System.out.println("length=" + language.length());
        System.out.println("isEmptyLiteral=" + "".isEmpty());
        System.out.println("charAt0=" + language.charAt(0));

        // concat returns a new string. language itself stays "Java".
        String exclaimed = language.concat("!");
        System.out.println("afterConcatOriginal=" + language);
        System.out.println("concatResult=" + exclaimed);

        // + builds text. Numbers are converted to strings when one side is a String.
        System.out.println("plusLiteral=" + language + " 21");
        System.out.println("plusRightNumbers=" + "n=" + 1 + 2);
        System.out.println("plusLeftNumbers=" + (1 + 2 + "n"));

        // substring(begin, end) includes begin and excludes end.
        System.out.println("substring13=" + language.substring(1, 3));
        System.out.println("indexOfVa=" + language.indexOf("va"));
        System.out.println("indexOfZ=" + language.indexOf("z"));
        System.out.println("containsav=" + language.contains("av"));
        System.out.println("startsWithJa=" + language.startsWith("Ja"));

        // strip removes leading and trailing Unicode whitespace and returns a new string.
        String padded = "  Java  ";
        System.out.println("stripped=" + padded.strip());
        System.out.println("paddedUnchanged=" + padded.equals("  Java  "));
        System.out.println("lower=" + language.toLowerCase());
        System.out.println("equalsIgnoreCase=" + language.equalsIgnoreCase("JAVA"));

        // Two identical literals share one interned object, so == is true here.
        String sameLiteral = "Java";
        System.out.println("literalIdentity=" + (language == sameLiteral));
        System.out.println("literalEquals=" + language.equals(sameLiteral));

        // new String(...) makes a distinct object even when the characters match.
        String constructed = new String("Java");
        System.out.println("constructedIdentity=" + (language == constructed));
        System.out.println("constructedEquals=" + language.equals(constructed));

        // A text block keeps real line breaks. startsWith avoids printing the raw lines.
        String block = """
                line-one
                line-two
                """;
        System.out.println("blockStarts=" + block.startsWith("line-one"));
        System.out.println("blockContainsTwo=" + block.contains("line-two"));

        // null means no object. An empty string is an object with length 0.
        String missing = null;
        String empty = "";
        System.out.println("missingIsNull=" + (missing == null));
        System.out.println("emptyLength=" + empty.length());
    }
}
