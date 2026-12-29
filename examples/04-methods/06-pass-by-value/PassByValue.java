/**
 * Pass-by-value for Module 04 Chapter 06.
 *
 * Java copies each argument value into a new parameter variable.
 * For a primitive, the copy is the number or boolean itself.
 * For an array or a String, the copy is the reference. Reassigning
 * the parameter never changes the caller's variable. Changing an
 * element of a shared array is visible to the caller.
 *
 * Compile and run:
 *   javac PassByValue.java
 *   java PassByValue
 *
 * Target: Java 21.
 */
public class PassByValue {

    // count starts as a copy of the caller's int. Adding 1 changes
    // only this parameter.
    static void bump(int count) {
        count = count + 1;
        System.out.println("insideBump=" + count);
    }

    // values receives a copy of the caller's reference. Writing an
    // element changes the array both variables refer to.
    static void fillFirst(int[] values) {
        values[0] = 9;
    }

    // Reassigning the parameter points values at a different array.
    // The caller's variable still refers to the original array.
    static void replace(int[] values) {
        values = new int[] {7, 7};
        System.out.println("insideReplace=" + values[0]);
    }

    // text receives a copy of the caller's String reference.
    // String objects are immutable, and this assignment changes only
    // the parameter.
    static void rename(String text) {
        text = "Lin";
        System.out.println("insideRename=" + text);
    }

    // Swapping the parameters swaps the copies. The caller's variables
    // stay as they were.
    static void swap(int left, int right) {
        int temp = left;
        left = right;
        right = temp;
        System.out.println("insideSwap=" + left + "," + right);
    }

    // Returning the new value lets the caller store it.
    static int bumped(int count) {
        return count + 1;
    }

    public static void main(String[] args) {
        int n = 1;
        bump(n);
        System.out.println("afterBump=" + n);

        int[] data = {1, 2};
        fillFirst(data);
        System.out.println("afterFill=" + data[0]);

        replace(data);
        System.out.println("afterReplace=" + data[0]);

        String name = "Ada";
        rename(name);
        System.out.println("afterRename=" + name);

        int a = 3;
        int b = 8;
        swap(a, b);
        System.out.println("afterSwap=" + a + "," + b);

        n = bumped(n);
        System.out.println("afterReturn=" + n);

        // Two variables can refer to one array. A write through either
        // name is visible through the other.
        int[] first = {4, 5};
        int[] second = first;
        second[0] = 6;
        System.out.println("alias=" + first[0]);
    }
}
