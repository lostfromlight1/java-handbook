# Nested and Inner Classes

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 07 — Nested and Inner Classes  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/07-nested-and-inner-classes/NestedClasses.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenInnerFromStatic.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a member class inside another class.
- Distinguish a static nested class from an inner class.
- Explain the enclosing instance of an inner object and create one from inside or outside the outer class.
- Use `Outer.this` to reach the enclosing instance.
- Describe how `private` access works across a nested family of classes.
- Choose whether a helper class should be static, inner, or top-level.

## 2. Prerequisites

- [06-static-members.md](06-static-members.md) — static context
- [03-instance-methods-and-this.md](03-instance-methods-and-this.md) — `this`
- [01-class-declarations-and-members.md](01-class-declarations-and-members.md) — member classes
- [../05-object-oriented-programming/09-composition-and-relationships-introduction.md](../05-object-oriented-programming/09-composition-and-relationships-introduction.md) — object relationships

Refreshers used here:

- A class declared directly in another class body is one of that class's members.
- Static code has no `this`.
- Top-level classes cannot be `private` or `static`.

## 3. Why This Concept Exists

`Playlist` needs a `Song` type and a `Cursor` that walks through one playlist. Making both top-level classes spreads closely related pieces across files and forces `Cursor` to go through `Playlist`'s public API even though it is part of `Playlist`'s implementation.

Nesting keeps such helpers next to the class they serve. The two kinds of member class cover two relationships:

- `Song` is data that makes sense on its own, so it is a static nested class.
- `Cursor` exists to operate on one particular playlist, so it is an inner class bound to that playlist.

## 4. Conceptual Explanation

### 4.1 The family of nested classes

A **nested class** is any class declared inside another class or interface. A **member class** is declared directly in the body of another type (JLS §8.5).

| Kind | Declared | Chapter |
|------|----------|---------|
| Static nested class | `static class` in a class body | This chapter |
| Inner member class | `class` without `static` in a class body | This chapter |
| Local class | Inside a block | Chapter 08 |
| Anonymous class | In a `new` expression | Chapter 08 |

Member classes may carry any access modifier, including `private`. A private helper class is invisible to code outside the enclosing top-level class.

Member records, member enums, and nested interfaces are implicitly static (JLS §8.1.3). Those types are taught in Modules 08 and 15.

### 4.2 Static nested classes

```java
static class Song {
    private final String title;
    private final int seconds;
    // ...
}
```

A static nested class behaves much like a top-level class declared in the outer class's namespace. Outside the outer class you write `Playlist.Song`:

```java
Playlist.Song theme = new Playlist.Song("Theme", 180);
```

The word `static` says nothing about singletons. You can create as many `Song` objects as you want. It means the nested class has no enclosing instance.

A static nested class can directly use the outer class's static members, including private ones such as `LONG_SONG_SECONDS`. It can reach outer instance members only through an explicit outer reference. Because static nested classes are in a static context, they also cannot use type parameters of the outer class.

### 4.3 Inner classes and the enclosing instance

An **inner class** is a nested class that is not explicitly or implicitly static (JLS §8.1.3). Each object of an inner member class is associated with one object of the outer class, its **enclosing instance**.

```java
class Cursor {
    private int index;

    String next() {
        if (index >= size) {
            return "end";
        }
        Song song = songs[index];
        index = index + 1;
        return song.title;
    }
}
```

`index` belongs to the `Cursor`. `size` and `songs` belong to the enclosing `Playlist`. Two cursors on different playlists see different arrays: `first=Intro` came from the morning playlist and `night=Lullaby` from the night playlist.

### 4.4 Creating inner objects

Inside an instance method of `Playlist`, `new Cursor()` uses `this` as the enclosing instance:

```java
Cursor cursor() {
    return new Cursor();
}
```

From anywhere else, supply the outer object with the qualified instance-creation form:

```java
Playlist.Cursor nightCursor = night.new Cursor();
```

If the outer reference is `null`, that expression throws `NullPointerException` (JLS §15.9.4).

In a static method, a plain `new Inner()` has no enclosing instance to use and fails to compile. The three usual repairs are to declare the nested class `static`, write `outer.new Inner()`, or let an outer instance method create it.

The type name `Playlist.Cursor` is fine in a static context. Only creating an instance requires an enclosing object.

### 4.5 `this` and `Outer.this`

Inside an inner class, `this` is the inner object. `Playlist.this` is the enclosing playlist (JLS §15.8.4).

```java
String names() {
    return this.label + " of " + Playlist.this.label;
}
```

`Cursor`'s own `label` shadows `Playlist.label` within `Cursor`. The qualified form distinguishes them, and the run printed `names=cursor of night`.

### 4.6 Shared private access

Private access extends through the whole top-level class that encloses a declaration (JLS §6.6.1):

- `Cursor` reads `Playlist`'s private fields.
- `Cursor` reads the private `title` of a `Song`, its sibling class.
- `Playlist` could read `Cursor`'s private `index`.

So member classes trade some internal encapsulation for convenience. Keep the outer boundary encapsulated from the rest of the program.

### 4.7 Static members inside inner classes

Since Java 16, an inner class may declare its own static fields, static methods, and static initializer blocks. A static method of an inner class has no enclosing instance, so it cannot use the outer class's instance members. Tutorials written for older JDKs often still say inner classes cannot have ordinary static members.

### 4.8 Choosing the shape

Prefer a **static nested class** unless the helper genuinely needs the enclosing instance.

An inner class that uses its enclosing object holds a reference to it. If that inner object outlives the outer object's intended use, for example because it was stored somewhere long-lived, the outer object stays in memory too.

Move a nested class to its own top-level file when other unrelated parts of the program start needing it or when it grows large.

## 5. Mechanism and Execution Flow

Trace of `night.new Cursor()` followed by `next()`:

1. `night` is evaluated and checked for `null`.
2. A new `Cursor` is created with `night` as its enclosing instance.
3. Inside `next()`, `index` reads the cursor's own field.
4. `songs` and `size` read the fields of `night`.
5. `song.title` reads the private field of that `Song`.

```mermaid
flowchart LR
  cur["Cursor inner object"] -->|"enclosing instance"| outer["night Playlist"]
  outer --> arr["songs array"]
  arr --> s["Song static nested object"]
  lone["Standalone Song"]
```

The inner `Cursor` points back to its playlist. `Song` objects have no such back reference, so `Song` can exist independently of any playlist.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Nested class** | A class declared inside another type |
| **Member class** | A class declared directly in another type's body |
| **Static nested class** | A static member class with no enclosing instance |
| **Inner class** | A non-static nested class |
| **Enclosing instance** | The outer object associated with an inner object |
| **Qualified this** | `Outer.this`, naming an enclosing instance |
| **Qualified instance creation** | `outer.new Inner()` |

## 7. Syntax and Language Rules

- Member classes are members of the enclosing type, and a member class of a class may use the same access modifiers as its other members (JLS §8.5).
- An inner class is a nested class that is neither explicitly nor implicitly static (JLS §8.1.3).
- Creating an inner member object requires an enclosing instance (JLS §15.9.2).
- If the outer expression of `outer.new Inner()` is `null`, a `NullPointerException` is thrown (JLS §15.9.4).
- Inner classes in Java 21 may declare static members (JLS §8.1.3).

## 8. Step-by-Step Examples

### 8.1 A static nested class given an outer object (Illustrative)

```java
class Bank {
    private int cash = 500;

    static class Audit {
        int check(Bank bank) {
            return bank.cash;
        }
    }
}
```

`Audit` reaches `cash` through the explicit parameter. The private field is accessible because `Audit` is nested inside `Bank`.

### 8.2 Repairing the compile error (Illustrative)

```java
class App {
    class Job { }

    public static void main(String[] args) {
        App app = new App();
        Job job = app.new Job();
    }
}
```

### 8.3 Verified program

File: [`examples/06-classes/07-nested-and-inner-classes/NestedClasses.java`](../examples/06-classes/07-nested-and-inner-classes/NestedClasses.java)

An Illustrative excerpt of `main`:

```java
Playlist.Song theme = new Playlist.Song("Theme", 180);
Playlist morning = new Playlist("morning");
morning.add(intro);
morning.add(theme);
Playlist night = new Playlist("night");
night.add(new Playlist.Song("Lullaby", 120));

Playlist.Cursor cursor = morning.cursor();
Playlist.Cursor nightCursor = night.new Cursor();
```

```bash
javac NestedClasses.java
java NestedClasses
```

**Verified output:**

```text
song=Theme (long)
first=Intro
second=Theme
night=Lullaby
names=cursor of night
```

- `song=Theme (long)` comes from an independent static nested object.
- `first` and `second` walk the morning playlist through its cursor.
- `night=Lullaby` walks a different playlist through another cursor.
- `names` shows `this.label` and `Playlist.this.label` side by side.

Compilation produced separate class files `Playlist$Song.class` and `Playlist$Cursor.class`.

### 8.4 Compile-fail: inner object from a static method

File: [`examples/06-classes/07-nested-and-inner-classes/BrokenInnerFromStatic.java`](../examples/06-classes/07-nested-and-inner-classes/BrokenInnerFromStatic.java)

**Verified `javac` result:**

```text
BrokenInnerFromStatic.java:20: error: non-static variable this cannot be referenced from a static context
        Inner inner = new Inner();
                      ^
1 error
```

The message mentions `this` because Java treats the plain `new Inner()` as `this.new Inner()`.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Leaving out `static` on a helper that does not use the outer object | Adds a needless enclosing instance | Mark it `static` |
| `new Inner()` in `main` | No enclosing instance | `outer.new Inner()` or make it `static` |
| Reading `static class` as "one object" | Static nested classes are ordinary classes | Create as many instances as needed |
| Expecting `this` to be the outer object | `this` is the innermost object | Use `Outer.this` |
| Nesting many levels deep | Names and lifetimes become hard to follow | Keep nesting shallow |
| Using outer instance fields from a static nested class | It is a static context | Pass the outer object in |

## 10. Edge Cases and Limitations

- A static method inside an inner class cannot use the enclosing object's fields.
- If a superclass declares an inner member class and a subclass's instance method writes `new Inner()`, the subclass object serves as the enclosing instance.
- Inner classes nested two levels deep have enclosing instances for both levels.
- A private nested class cannot be named outside its top-level class.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Static nested class | Groups related types without a hidden link | Still lengthens the outer file |
| Inner class | Direct access to one outer object | Tighter coupling and possible memory retention |
| Top-level class | Reusable and independently testable | Outer class must expose what the helper needs |
| Private nested class | Hides implementation details | Cannot be referenced by outside code |

## 12. Real-World Use Cases

`Map.Entry` is a nested type declared inside `Map`, grouping the entry concept with the map concept.

Collection iterators are often inner classes that track a position inside one particular collection.

Builders are commonly static nested classes. For example, callers write `new Locale.Builder()` without already having a `Locale`. Chapter 09 builds one.

## 13. Revision and Mastery

- Member classes live inside another class body.
- Static nested classes have no enclosing instance.
- Inner objects are bound to an enclosing instance.
- Use `outer.new Inner()` outside the outer class and `Outer.this` inside the inner class.
- Default to `static` for nested helper classes.

## 14. Exercises

1. Which of `Song` and `Cursor` can be created without a `Playlist`?
2. Why does `first=Intro` differ from `night=Lullaby`?
3. Write an expression that creates an inner `Cursor` for a `Playlist` named `mix` from `main`.
4. What does `Playlist.this.label` refer to inside `Cursor`?
5. Why can `Song` read the private static field `LONG_SONG_SECONDS`?
6. `class Graph { class Edge { int from, to; } }`. `Edge` never uses a `Graph`. What would you change?
7. Predict what happens when `Playlist p = null; Playlist.Cursor c = p.new Cursor();` runs.
8. Can an inner class declare `static int count;` in Java 21?

## 15. Exercise Solutions

1. `Song`, because it is a static nested class.
2. Each cursor reads the `songs` array of its own enclosing playlist.
3. `mix.new Cursor()`.
4. The `label` field of the enclosing `Playlist` object.
5. Classes nested in the same top-level class can access each other's private members, and a static field needs no instance.
6. Declare `static class Edge` so an `Edge` does not require an enclosing `Graph`.
7. A `NullPointerException` is thrown.
8. Yes. Inner classes may declare static members since Java 16.

## 16. Interview Questions

1. What is the difference between a static nested class and an inner class?
2. How do you instantiate an inner class from a static method?
3. Why prefer static nested classes?
4. Can an outer class access private members of its nested class?

## 17. Interview Question Solutions

1. An inner object has an enclosing outer instance. A static nested object does not.
2. `outer.new Inner()`, or call an instance method on `outer` that creates it.
3. They avoid an unnecessary link to an outer object and are simpler to create and reason about.
4. Yes. Private access is shared across the top-level class.

## 18. Chapter Summary

- Nested classes group closely related types.
- Static nested classes stand alone; inner classes belong to an enclosing instance.
- Qualified creation and qualified `this` make the enclosing instance explicit.
- Private access is shared within one top-level class.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Local and anonymous classes | Chapter 08 (`08-local-and-anonymous-classes.md`) |
| Builders | Chapter 09 |
| Lambdas | Module 16 |
| Nested types in the JVM | Module 26 |

Next: Chapter 08 (`08-local-and-anonymous-classes.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.3 Inner Classes and Enclosing Instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.3)
- [JLS §8.5 Member Class and Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.5)
- [JLS §15.8.4 Qualified `this`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.8.4)
- [JLS §15.9.2 Determining Enclosing Instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.9.2)
- [JLS §6.6.1 Determining Accessibility](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.6.1)
- [Module 06 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 2–3 drafted for a Technical chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → the cost of an enclosing reference is minor for typical programs.
- Security → shared private access is covered as a design concern.
- Internal behavior → nestmates and generated fields for the enclosing instance belong to Module 26.
- Language comparisons → nested scopes in other languages are outside this chapter.
