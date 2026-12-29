/**
 * Intentionally broken source for Module 03 Chapter 04.
 * Two case constants in one switch block may not have the same value.
 *
 *   javac BrokenDuplicateCase.java
 */
public class BrokenDuplicateCase {
    public static void main(String[] args) {
        int day = 3;
        switch (day) {
            case 3:
                System.out.println("first");
                break;
            case 3:
                System.out.println("second");
                break;
            default:
                break;
        }
    }
}
