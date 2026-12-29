# Assessment: Module 06 — Classes and Objects

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Prerequisites:** Rewritten Module 06 chapters 01–12  
> **Estimated time:** 100–130 minutes  
> **Solutions:** [06-classes-and-objects-assessment-solutions.md](06-classes-and-objects-assessment-solutions.md)

This assessment matches the rebuild curriculum. It covers class declarations, fields, `this`, constructors, initialization order, static members, nested classes, immutability, equality, `toString`, and copying.

## Instructions

- Work without looking at solutions first.
- Compile and run real Java on JDK 21 when a problem asks for implementation.
- Record `java -version` and `javac -version`.
- Use tools from Modules 01–06. Do not use records, interfaces, lambdas, collections, or `try`/`catch`.

## Part A — Conceptual Questions

1. Which declarations in a class body are members, and which are not?
2. What values do `int`, `boolean`, and `String` instance fields hold when no initializer is given?
3. Inside `void setSize(int size)`, what is the difference between `size` and `this.size`?
4. When does Java supply a default constructor?
5. What rules govern `this(...)` in a Java 21 constructor?
6. List the order of static initialization, constructor argument evaluation, instance field initialization, and the constructor body for the first `new` of a class.
7. Why does reading `Server.VERSION`, a `static final int` initialized with a literal, not initialize `Server`?
8. Give one good use of a `static` member and one risk of a mutable `static` field.
9. What is the difference between a static nested class and an inner member class?
10. What does `Outer.this` mean inside an inner class?
11. Why must captured local variables be final or effectively final?
12. Why does declaring every field `final` fail to guarantee immutability?
13. What problem does a builder solve for immutable classes?
14. State the `equals` contract and the main rule linking `equals` to `hashCode`.
15. What does the default `toString` produce, and why override it?
16. Compare shallow, deep, and defensive copies.

## Part B — Coding Challenges

### B1. Beginner

Write `SessionDemo.java`.

- Write class `Session` with a `private` field for the user and a `private` field for minutes.
- Provide `Session(String user, int minutes)` and `Session(String user)`. The shorter constructor must chain with `this(...)` and use `30` minutes.
- Add `Session extend(int extra)` that adds `extra` minutes and returns the same session.
- In `main`, create `Session ada = new Session("Ada");`, call `ada.extend(10).extend(5)`, and print `ada=` followed by `user:minutes`.
- Create `Session lin = new Session("Lin", 60)` and print `lin=` the same way.

### B2. Intermediate

Write `MoneyDemo.java`.

- Write an immutable final class `Money` holding `int amount` in cents and a `String currency`.
- `Money plus(int cents)` returns a new `Money` in the same currency.
- Override `equals`, `hashCode`, and `toString`. Use the text form `Money[500 USD]`.
- In `main`:
  - Create `a` as 500 USD and `b` as 500 USD.
  - Create `c = a.plus(250)`.
  - Print `identity=`, `equal=`, and `sameHash=` for `a` and `b`.
  - Print `a=` and `c=`.

### B3. Advanced

Write `PlaylistDemo.java`.

- Write an immutable final class `Playlist` with a `String title` and an array of track lengths.
- Build playlists with a static nested `Playlist.Builder`:
  - The builder constructor takes the title.
  - `tracks(int[] lengths)` stores a copy of the array and returns the builder.
  - The default tracks are an empty array.
  - `build()` returns a new `Playlist`.
- `Playlist` returns a copy from `tracks()` and computes `total()`.
- Its `toString` has the form `Playlist[title, total]`.
- Add a static method `int longest(int max, Playlist p)` in `PlaylistDemo` that declares a local class `Capped`. `Capped.value()` returns the playlist total capped at `max`.
- In `main`, pass `{120, 180}` to a builder for `"Mix"`, build, set both slots of the original array to `0`, and print the playlist. Then print `capped=` from `longest(200, playlist)`.

## Part C — Debugging Exercises

### C1. Self-assignment

```java
class Lamp {
    private int level;
    void setLevel(int level) { level = level; }
}
```

### C2. Missing constructor

```java
class Box {
    Box(int size) { }
}
// elsewhere
Box box = new Box();
```

### C3. Static from the wrong place

```java
class Registry {
    private int entries;
    static int count() { return entries; }
}
```

### C4. Inner class

```java
class Outer {
    class Inner { }
    public static void main(String[] args) {
        Inner inner = new Inner();
    }
}
```

### C5. Equality

```java
final class Code {
    private final String value;
    Code(String value) { this.value = value; }
    public boolean equals(Code other) { return value.equals(other.value); }
}
```

Name two problems.

### C6. Leaky immutable holder

```java
final class Snapshot {
    private final int[] data;
    Snapshot(int[] data) { this.data = data.clone(); }
    int[] data() { return data; }
}
```

## Part D — Advanced / Expert Problems

1. Predict the output:

```java
class Trace {
    static int s = log("S");
    int i = log("I");
    Trace() { this(1); log("T0"); }
    Trace(int n) { log("T1"); }
    static int log(String text) { System.out.print(text + " "); return 0; }
    public static void main(String[] args) {
        log("M");
        new Trace();
        new Trace(log("A"));
    }
}
```

2. An immutable `Report` holds a `Person[]`, and `Person` is mutable. The constructor does `this.people = people.clone()`. Is `Report` safe? Fix it if not.
3. A mutable `Key` class overrides `equals` and `hashCode` using its `id`, and has `setId`. Why is this risky for later use in hash-based collections?
4. A service stores `static String currentUser` for request handling. Explain the design problem and propose a replacement.
5. `Node` has a field `Node next` and `toString` returns `"Node(" + next + ")"`. Two nodes refer to each other. What happens and how do you fix it?

## Scoring Guide

| Part | Weight |
|------|--------|
| Conceptual | 30% |
| Coding | 35% |
| Debugging | 20% |
| Advanced | 15% |

## Related Materials

- [Module 06 index](../../06-classes-and-objects/README.md)
- [examples/06-classes/](../../examples/06-classes/)
- [01-class-declarations-and-members.md](../../06-classes-and-objects/01-class-declarations-and-members.md)
- [12-copying-and-defensive-copies.md](../../06-classes-and-objects/12-copying-and-defensive-copies.md)
