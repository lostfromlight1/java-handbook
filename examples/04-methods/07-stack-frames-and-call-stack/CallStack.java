/**
 * Call stack and frames for Module 04 Chapter 07.
 *
 * Each method call creates a frame. The frame holds that call's
 * parameters and local variables, and it stays on the call stack
 * until the method returns. A nested call's frame becomes current.
 * The caller's frame stays on the stack and waits.
 *
 * Compile and run:
 *   javac CallStack.java
 *   java CallStack
 *
 * Target: Java 21.
 */
public class CallStack {

    // c is called from b. While c runs, the frames for main, a, b,
    // and c are all on the stack. Only c's frame is current until
    // c calls printHere. c returns first, then the callers resume.
    static void c() {
        int local = 3;
        System.out.println("enter=c local=" + local);
        printHere();
        System.out.println("exit=c");
    }

    static void b() {
        int local = 2;
        System.out.println("enter=b local=" + local);
        c();
        // b resumes only after c has returned and c's frame is gone.
        // local still belongs to b's frame, so the printed value is 2.
        System.out.println("resume=b local=" + local);
        System.out.println("exit=b");
    }

    static void a() {
        int local = 1;
        System.out.println("enter=a local=" + local);
        b();
        System.out.println("exit=a");
    }

    // Thread.currentThread() returns the thread that is running now.
    // getStackTrace returns an array of StackTraceElement values.
    // Each element describes one frame that is on the stack now.
    // Index 0 is the most recent invocation. Later indexes are callers.
    // On this program, index 0 is getStackTrace itself, because that
    // method is running when the array is built.
    static void printHere() {
        StackTraceElement[] frames = Thread.currentThread().getStackTrace();
        for (int i = 0; i < frames.length; i++) {
            StackTraceElement frame = frames[i];
            // getMethodName reports the method stored in that frame.
            System.out.println("frame=" + i + " " + frame.getMethodName());
        }
    }

    public static void main(String[] args) {
        System.out.println("enter=main");
        a();
        System.out.println("exit=main");
    }
}
