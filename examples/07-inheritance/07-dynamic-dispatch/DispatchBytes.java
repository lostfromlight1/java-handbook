/**
 * Small class used only for a javap listing in Module 07 Chapter 07.
 *
 * The methods avoid string concatenation so the listing stays on
 * invoke instructions. Compile, then inspect:
 *   javac DispatchBytes.java
 *   javap -c DispatchBytes
 *
 * Target: Java 21.
 */
class DispatchBytes {
    // Ordinary instance call. Typical javac output uses invokevirtual.
    String read(Account account) {
        return account.label();
    }

    // super call. Typical javac output uses invokespecial.
    String readSuper() {
        return super.toString();
    }

    // static call. Typical javac output uses invokestatic.
    String readStatic() {
        return Account.greeting();
    }
}
