/**
 * Prints facts that identify the Java platform running this program.
 *
 * Teaching goals for Module 01 Chapter 01:
 * - "Java" is both a language and a platform (runtime + libraries).
 * - A program can ask the runtime which specification version and VM it is on.
 * - The same source can be compiled once and run on a compatible JVM; the
 *   printed values still depend on *this* machine's JDK/JVM build.
 *
 * How to compile and run from this directory:
 *   javac WhatIsJavaPlatform.java
 *   java WhatIsJavaPlatform
 *
 * Target: Java 21. This file uses only stable APIs (no preview flags).
 */
public class WhatIsJavaPlatform {

    public static void main(String[] args) {
        // System.getProperty reads a named value from the running platform.
        // These keys are part of the documented Java SE system properties.
        // They are not Java language syntax; they are platform information.

        // The Java SE specification version this runtime claims to implement.
        // On a Java 21 runtime this should print 21.
        String specVersion = System.getProperty("java.specification.version");

        // The runtime's own version string (implementation detail of this JDK).
        // Example shape: 21.0.9 — vendor and patch level vary by distribution.
        String runtimeVersion = System.getProperty("java.version");

        // Human-readable JVM name. On Oracle/OpenJDK builds this is commonly
        // "Java HotSpot(TM) ..." or similar. HotSpot is one JVM implementation,
        // not the Java language itself.
        String vmName = System.getProperty("java.vm.name");

        // Who built this runtime (Oracle, Eclipse Adoptium, Amazon, ...).
        // Distributions can share the same Java SE version and still differ
        // in vendor, license, and support channel.
        String vendor = System.getProperty("java.vendor");

        // Operating system name as reported by this JVM. Portability means
        // the *bytecode* can run on another OS that has a compatible JVM;
        // the OS itself is still different, which is why this property changes.
        String osName = System.getProperty("os.name");

        // Runtime.version() is the modern API for the runtime version.
        // Runtime is a platform class in java.lang; no import is required.
        Runtime.Version version = Runtime.version();

        System.out.println("java.specification.version=" + specVersion);
        System.out.println("java.version=" + runtimeVersion);
        System.out.println("java.vm.name=" + vmName);
        System.out.println("java.vendor=" + vendor);
        System.out.println("os.name=" + osName);
        System.out.println("Runtime.version=" + version);

        // args is the command-line argument array. This demo does not need
        // arguments; the parameter exists because the Java launcher calls
        // main with that signature. Methods and arrays are taught later.
        if (args.length > 0) {
            System.out.println("firstArg=" + args[0]);
        }
    }
}
