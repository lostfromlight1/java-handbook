/**
 * Prints facts that separate "I have a JDK", "a runtime is executing",
 * and "this JVM implementation".
 *
 * Module 01 Chapter 04. After compiling, inspect bytecode with:
 *   javap -c JdkRuntimeJvm
 *
 * Compile and run:
 *   javac JdkRuntimeJvm.java
 *   java JdkRuntimeJvm
 *
 * Target: Java 21.
 */
public class JdkRuntimeJvm {

    public static void main(String[] args) {
        // java.home is the runtime installation directory of *this* JVM.
        System.out.println("java.home=" + System.getProperty("java.home"));

        // Specification version answers "which Java SE is this?"
        System.out.println("java.specification.version="
                + System.getProperty("java.specification.version"));

        // VM name identifies the JVM implementation, not the language.
        System.out.println("java.vm.name=" + System.getProperty("java.vm.name"));

        // Runtime.getRuntime() returns the Runtime object for this JVM process.
        // freeMemory / totalMemory are heap snapshots; they change as the
        // program runs. GC may reclaim unused objects later. Do not treat
        // these numbers as a leak diagnosis.
        Runtime runtime = Runtime.getRuntime();
        System.out.println("availableProcessors=" + runtime.availableProcessors());
        System.out.println("memorySnapshot=printed");
        System.out.println("totalMemory>0=" + (runtime.totalMemory() > 0));
        System.out.println("freeMemory>=0=" + (runtime.freeMemory() >= 0));
    }
}
