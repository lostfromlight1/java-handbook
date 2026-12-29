/**
 * Instance methods and this for Module 06 Chapter 03.
 *
 * An instance method runs on a receiver object. this is a
 * reference to that receiver. A parameter with the same name as
 * a field shadows the field, so the method uses this.field to
 * reach the object's state.
 *
 * Compile and run:
 *   javac ThisDemo.java
 *   java ThisDemo
 *
 * Target: Java 21.
 */
public class ThisDemo {

    public static void main(String[] args) {
        // Two thermostats. Each call below binds this to one of them.
        Thermostat hall = new Thermostat("hall", 18);
        Thermostat kitchen = new Thermostat("kitchen", 20);

        // Parameter shadowing handled correctly with this.target.
        hall.setTarget(21);
        System.out.println("hall=" + hall.describe());

        // Deliberate bug: the method assigns the parameter to
        // itself, so the field keeps its old value.
        kitchen.setTargetBroken(25);
        System.out.println("kitchenAfterBug=" + kitchen.target());

        // Returning this lets several commands chain on one object.
        kitchen.warmer().warmer().cooler();
        System.out.println("kitchenChained=" + kitchen.target());
        System.out.println("chainIsSame=" + (kitchen.warmer() == kitchen));
        System.out.println("kitchenFinal=" + kitchen.target());

        // Comparing this object's field with another object's field.
        System.out.println("kitchenWarmerThanHall=" + kitchen.warmerThan(hall));

        // Passing this to a collaborator.
        Monitor monitor = new Monitor();
        hall.report(monitor);
        System.out.println("monitor=" + monitor.last());
    }
}

// A thermostat holds a room name and a target temperature.
class Thermostat {
    // Instance fields: each thermostat has its own pair.
    private final String room;
    private int target;

    // this.room is the field; room is the parameter. The same
    // shadowing rule applies inside instance methods.
    Thermostat(String room, int target) {
        this.room = room;
        this.target = target;
    }

    // Query with an implicit this: target means this.target here,
    // because no parameter or local has that name.
    int target() {
        return target;
    }

    // The parameter target shadows the field target. Without the
    // qualifier, the simple name target would mean the parameter.
    void setTarget(int target) {
        this.target = target;
    }

    // BROKEN ON PURPOSE. Both sides of this assignment name the
    // parameter. javac accepts it, and the field is never written.
    void setTargetBroken(int target) {
        target = target;
    }

    // Returning this gives the caller the same receiver back.
    Thermostat warmer() {
        target = target + 1;
        return this;
    }

    // cooler also returns this so it can sit in the same chain.
    Thermostat cooler() {
        target = target - 1;
        return this;
    }

    // An instance method can read the private fields of another
    // object of the same class. other.target is that object's field.
    boolean warmerThan(Thermostat other) {
        return this.target > other.target;
    }

    // Passing this as an argument lets another object call back
    // into the current receiver.
    void report(Monitor monitor) {
        monitor.record(this);
    }

    // One instance method can call another on the same receiver.
    // describe() calls target(); that is the same as this.target().
    String describe() {
        return room + ":" + target();
    }
}

// Collaborator that remembers the last thermostat reported to it.
class Monitor {
    // Starts null by field default until record is called.
    private Thermostat latest;

    // Stores the reference that report passed as this.
    void record(Thermostat source) {
        latest = source;
    }

    // Calls back into the stored thermostat.
    String last() {
        return latest.describe();
    }
}
