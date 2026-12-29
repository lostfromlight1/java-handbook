/**
 * Intentionally broken source for Module 02 Chapter 02.
 * 3.14 is a double literal. Assigning it to float may lose information,
 * so the compiler rejects the assignment unless the literal is 3.14f.
 *
 *   javac BrokenFloatLiteral.java
 */
public class BrokenFloatLiteral {
    public static void main(String[] args) {
        float f = 3.14;
    }
}
