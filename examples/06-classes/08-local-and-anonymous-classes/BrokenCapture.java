/**
 * Compile-fail demonstration for Module 06 Chapter 08.
 *
 * Local and anonymous classes may capture only final or
 * effectively final local variables and parameters.
 *
 * Compile (expected to fail):
 *   javac BrokenCapture.java
 *
 * Target: Java 21.
 */
public class BrokenCapture {

    public static void main(String[] args) {
        // bonus is reassigned later, so it is not effectively final.
        int bonus = 5;

        // Local class that tries to capture bonus.
        class Reward {
            int amount() { // reads the captured local
                return bonus;
            }
        }

        // This reassignment makes bonus ineligible for capture.
        bonus = 10;
        System.out.println(new Reward().amount());
    }
}
