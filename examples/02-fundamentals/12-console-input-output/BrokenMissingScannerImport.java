/**
 * Intentionally broken source for Module 02 Chapter 12.
 * Scanner lives in java.util. Without an import, the simple name is unknown.
 *
 *   javac BrokenMissingScannerImport.java
 */
public class BrokenMissingScannerImport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(input.next());
    }
}
