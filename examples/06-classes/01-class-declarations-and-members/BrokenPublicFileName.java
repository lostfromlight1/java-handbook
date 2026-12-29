/**
 * Compile-fail demonstration for Module 06 Chapter 01.
 *
 * This file is named BrokenPublicFileName.java, but it declares
 * public class WrongName. On this file-system JDK, javac rejects
 * that mismatch for a public top-level class.
 *
 * Compile (expected to fail):
 *   javac BrokenPublicFileName.java
 *
 * Target: Java 21.
 */
public class WrongName {

    public static void main(String[] args) {
        // This body is unreachable as a compiled program because
        // the public class name does not match the file name.
        System.out.println("should-not-run");
    }
}
