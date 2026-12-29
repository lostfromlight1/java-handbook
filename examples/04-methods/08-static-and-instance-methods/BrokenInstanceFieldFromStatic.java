/**
 * Intentionally broken source for Module 04 Chapter 08.
 * count is an instance field. A static method cannot read it by
 * its bare name, because the field belongs to an object.
 *
 *   javac BrokenInstanceFieldFromStatic.java
 */
public class BrokenInstanceFieldFromStatic {
    int count;

    static void bump() {
        count = count + 1;
    }

    public static void main(String[] args) {
        bump();
    }
}
