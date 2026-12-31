/**
 * Compile-fail demonstration for Module 07 Chapter 04.
 *
 * java.lang.String is a final class in the Java API. Application code
 * cannot subclass it.
 *
 * Compile (expected to fail):
 *   javac BrokenExtendString.java
 *
 * Target: Java 21.
 */
class FancyText extends String {
}
