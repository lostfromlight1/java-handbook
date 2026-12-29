/**
 * Compile-fail demonstration for Module 06 Chapter 10.
 *
 * @Override catches an equals method whose parameter is not Object.
 *
 * Compile (expected to fail):
 *   javac BrokenEqualsOverride.java
 *
 * Target: Java 21.
 */
public class BrokenEqualsOverride {

    // The parameter type makes this an overload, so @Override fails.
    @Override
    public boolean equals(BrokenEqualsOverride other) {
        return other != null;
    }
}
