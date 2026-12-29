/**
 * Confirms that the JDK used to compile and run is Java 21.
 *
 * Module 01 Chapter 05. Run after java -version and javac -version.
 *
 * Compile and run:
 *   javac InstallCheck.java
 *   java InstallCheck
 *
 * Target: Java 21.
 */
public class InstallCheck {

    public static void main(String[] args) {
        String spec = System.getProperty("java.specification.version");
        String home = System.getProperty("java.home");

        System.out.println("java.specification.version=" + spec);
        System.out.println("java.home=" + home);
        System.out.println("isJava21=" + "21".equals(spec));
    }
}
