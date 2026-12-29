/**
 * Shows that the Java platform a program runs on has a version.
 *
 * Module 01 Chapter 02 uses this to connect "Java evolved" to a fact you
 * can print: the runtime that is executing *this* program.
 *
 * Compile and run from this directory:
 *   javac HistoryRuntime.java
 *   java HistoryRuntime
 *
 * Target: Java 21. Stable APIs only.
 */
public class HistoryRuntime {

    public static void main(String[] args) {
        // java.specification.version is the Java SE version this runtime implements.
        String spec = System.getProperty("java.specification.version");

        // Runtime.version() is the implementation version of this JDK build.
        Runtime.Version version = Runtime.version();

        System.out.println("handbookBaseline=21");
        System.out.println("java.specification.version=" + spec);
        System.out.println("Runtime.version=" + version);
        System.out.println("feature=" + version.feature());
    }
}
