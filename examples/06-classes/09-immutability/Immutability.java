/**
 * Immutable objects and builders for Module 06 Chapter 09.
 *
 * An immutable object's observable state never changes after
 * construction. Operations that "change" it return a new object.
 * A builder collects configuration for an immutable class with
 * several optional fields.
 *
 * Compile and run:
 *   javac Immutability.java
 *   java Immutability
 *
 * Target: Java 21.
 */
public class Immutability {

    public static void main(String[] args) {
        // Point is a value object. Two variables can share it safely.
        Point origin = new Point(1, 2);
        Point shared = origin;

        // translate returns a new Point and leaves origin alone.
        Point moved = origin.translate(10, 20);
        System.out.println("origin=" + origin.describe());
        System.out.println("shared=" + shared.describe());
        System.out.println("moved=" + moved.describe());
        System.out.println("movedSum=" + (moved.x() + moved.y()));

        // Ignoring the result of an immutable "update" does nothing.
        origin.translate(100, 100);
        System.out.println("ignored=" + origin.describe());

        // A final field holding a mutable array is not enough.
        int[] raw = {70, 80};
        LeakyScores leaky = new LeakyScores(raw);
        raw[0] = 0;
        System.out.println("leaky=" + leaky.first());

        // Scores copies the array on the way in and on the way out.
        int[] input = {70, 80};
        Scores scores = new Scores(input);
        input[0] = 0;
        int[] copy = scores.values();
        copy[1] = 0;
        System.out.println("scores=" + scores.describe());

        // Builder: set only the options you care about, then build.
        Server server = new Server.Builder("localhost")
                .port(9090)
                .secure(true)
                .build();
        System.out.println("server=" + server.describe());

        // Unset options keep the builder's defaults.
        Server plain = new Server.Builder("example.org").build();
        System.out.println("plain=" + plain.describe());
    }
}

// final class: no subclass can override behavior and break immutability.
final class Point {
    // All fields are private and final.
    private final int x;
    private final int y;

    // Every field is established during construction.
    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Returns a different Point that reflects the requested change.
    Point translate(int dx, int dy) {
        return new Point(x + dx, y + dy);
    }

    // Read-only access to the components.
    int x() {
        return x;
    }

    int y() {
        return y;
    }

    String describe() {
        return "(" + x + ", " + y + ")";
    }
}

// BROKEN DESIGN ON PURPOSE. The field is final, but it refers to
// the caller's own array, so the caller can still change the contents.
final class LeakyScores {
    // final only stops this reference from being replaced.
    private final int[] values;

    // Stores the caller's reference directly.
    LeakyScores(int[] values) {
        this.values = values;
    }

    int first() {
        return values[0];
    }
}

// Immutable wrapper around an array, protected by copying.
final class Scores {
    // An array owned only by this object.
    private final int[] values;

    // Copy on input so later changes by the caller do not leak in.
    Scores(int[] values) {
        this.values = copyOf(values);
    }

    // Copy on output so callers cannot modify the stored array.
    int[] values() {
        return copyOf(values);
    }

    // Formats the stored values.
    String describe() {
        String text = "";
        for (int value : values) {
            text = text + value + " ";
        }
        return text.trim();
    }

    // Hand-written array copy. Chapter 12 covers copying in depth.
    private static int[] copyOf(int[] source) {
        int[] result = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            result[i] = source[i];
        }
        return result;
    }
}

// Immutable configuration object with several settings.
final class Server {
    // Every setting is fixed once build() returns.
    private final String host;
    private final int port;
    private final int timeoutSeconds;
    private final boolean secure;

    // Private: only Builder creates Server objects.
    private Server(Builder builder) {
        this.host = builder.host;
        this.port = builder.port;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.secure = builder.secure;
    }

    String describe() {
        return host + ":" + port + " timeout=" + timeoutSeconds + " secure=" + secure;
    }

    // A static nested builder is mutable while the caller configures it.
    static final class Builder {
        // Required value, taken by the builder's constructor.
        private final String host;

        // Optional values with their defaults.
        private int port = 8080;
        private int timeoutSeconds = 30;
        private boolean secure = false;

        // Required settings go through the builder constructor.
        Builder(String host) {
            this.host = host;
        }

        // Each setter returns this so calls can be chained.
        Builder port(int port) {
            this.port = port;
            return this;
        }

        Builder timeoutSeconds(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }

        Builder secure(boolean secure) {
            this.secure = secure;
            return this;
        }

        // Produces an immutable Server from the collected values.
        Server build() {
            return new Server(this);
        }
    }
}
