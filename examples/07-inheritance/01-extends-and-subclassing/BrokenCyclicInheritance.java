/**
 * Compile-fail demonstration for Module 07 Chapter 01.
 *
 * A class cannot be its own superclass, directly or through a chain.
 *
 * Compile (expected to fail):
 *   javac BrokenCyclicInheritance.java
 *
 * Target: Java 21.
 */
// A extends B and B extends A, so neither class has a real root.
class A extends B {
}

// The other half of the cycle.
class B extends A {
}
