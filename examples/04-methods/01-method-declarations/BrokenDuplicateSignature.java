/**
 * Intentionally broken source for Module 04 Chapter 01.
 * A signature is the method name plus its parameter types. Changing only
 * the return type or the parameter names does not make a new signature.
 *
 *   javac BrokenDuplicateSignature.java
 */
public class BrokenDuplicateSignature {
    static int twice(int n) {
        return n * 2;
    }

    static long twice(int value) {
        return value * 2L;
    }
}
