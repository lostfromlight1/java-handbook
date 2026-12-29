/**
 * Small program compiled with javac and launched with java.
 *
 * Module 01 Chapter 06. JShell is demonstrated separately as a REPL;
 * this file is the compile-then-run path.
 *
 * Compile and run:
 *   javac CompileRunJshell.java
 *   java CompileRunJshell
 *
 * Target: Java 21.
 */
public class CompileRunJshell {

    public static void main(String[] args) {
        // After javac succeeds, this class file can be launched by name.
        // The .class extension is omitted in the java command.
        System.out.println("compiledThenLaunched=ok");
        System.out.println("className=CompileRunJshell");
    }
}
