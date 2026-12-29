# Immutability

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 09 — Immutability  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/09-immutability/Immutability.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenFinalMutation.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define an immutable object and a value object.
- Apply the recipe for an immutable class.
- Explain why `final` fields alone do not make an object immutable.
- Write operations that return new instances instead of mutating the receiver.
- Build an immutable object with optional settings through a builder.
- Weigh immutability against mutability.

## 2. Prerequisites

- [04-constructors.md](04-constructors.md) — invariants at construction
- [06-static-members.md](06-static-members.md) — shared state risk
- [07-nested-and-inner-classes.md](07-nested-and-inner-classes.md) — static nested classes
- [03-instance-methods-and-this.md](03-instance-methods-and-this.md) — chaining with `this`
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — immutable strings

Refreshers used here:

- A `final` field is assigned once.
- Arrays are mutable objects reached through references.
- A method that returns `this` supports chained calls.

## 3. Why This Concept Exists

When two parts of a program hold a reference to the same mutable object, a change made by one silently changes what the other sees. Tracking down who changed what gets harder as the program grows.

An immutable object removes that question. Once it is built, every holder sees the same state forever. That makes immutable objects safe to share, cache, and pass into methods you did not write. `String` is the best-known example in Java.

## 4. Conceptual Explanation

### 4.1 Immutable objects

An object is **immutable** when its observable state cannot change after construction. Its methods may read or derive information, and none of them alter it.

```java
final class Point {
    private final int x;
    private final int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    Point translate(int dx, int dy) {
        return new Point(x + dx, y + dy);
    }

    int x() { return x; }
    int y() { return y; }

    String describe() {
        return "(" + x + ", " + y + ")";
    }
}
```

`translate` does not move this point. It returns a new point at the new location. In `main`, `origin` is `(1, 2)` and `shared` refers to the same object. After `Point moved = origin.translate(10, 20);`, both still printed `(1, 2)`.

A caller who forgets to use the result gets no change at all. `origin.translate(100, 100);` on its own line left `ignored=(1, 2)`. The same mistake happens with `name.toUpperCase();`.

### 4.2 The recipe for an immutable class

1. **No mutators.** Provide no methods that modify the object's state.
2. **Prevent extension.** Declare the class `final`, or make all constructors private and offer static factories. Otherwise a subclass could override methods with mutable behavior.
3. **`private final` fields.** Outside code cannot assign them, and the class itself cannot reassign them after construction.
4. **Guard mutable components.** If a field refers to a mutable object, copy it when accepting it and never hand out the internal reference.
5. **Do not leak `this` during construction.** No other code should see the object before it is finished.

"Immutable class" is a design property. Java has no `immutable` keyword for classes.

### 4.3 Why `final` is not enough

```java
final class LeakyScores {
    private final int[] values;

    LeakyScores(int[] values) {
        this.values = values;
    }

    int first() { return values[0]; }
}
```

`final` fixes which array `values` refers to. The array itself remains the caller's array. When `main` passes in `raw` and then sets `raw[0] = 0`, `leaky.first()` returns `0`.

`Scores` fixes both directions by copying:

```java
final class Scores {
    private final int[] values;

    Scores(int[] values) {
        this.values = copyOf(values);
    }

    int[] values() {
        return copyOf(values);
    }

    private static int[] copyOf(int[] source) {
        int[] result = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            result[i] = source[i];
        }
        return result;
    }
    // describe() joins the stored numbers with spaces
}
```

`main` changes the original `input` array and the returned `copy` array. Neither change reaches `Scores`: `scores=70 80`. Chapter 12 studies defensive copying in detail.

Fields of immutable types such as `String` need no copying, because those objects cannot change either.

### 4.4 Value objects

A **value object** is defined by the values it holds rather than by which instance it is. A `Point(1, 2)` or a price of `300` cents is interchangeable with any other object holding the same values.

Value objects are usually immutable. Chapter 10 shows how to give them equality based on those values. Domain entities with a lifecycle, such as a user session, are more often tracked by identity.

### 4.5 Benefits of immutability

- **Safe sharing.** One instance can be reused anywhere.
- **Simpler reasoning.** State checked once stays valid.
- **Stable invariants.** The constructor validates once and the object stays valid.
- **Thread friendliness.** Immutable objects can be read concurrently without mutation races. Modules 24 and 25 explain the details.
- **Reliable keys.** Hash-based collections depend on keys not changing. Chapter 10 and Module 12 cover this.

### 4.6 Builders

Immutability requires every field at construction time. With several optional settings, constructors become hard to read: `new Server("localhost", 9090, 30, true)`.

A **builder** is a small mutable helper that gathers the settings and then produces the immutable result.

```java
Server server = new Server.Builder("localhost")
        .port(9090)
        .secure(true)
        .build();
```

The shape used here:

```java
final class Server {
    private final String host;
    private final int port;
    private final int timeoutSeconds;
    private final boolean secure;

    private Server(Builder builder) {
        this.host = builder.host;
        this.port = builder.port;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.secure = builder.secure;
    }

    static final class Builder {
        private final String host;
        private int port = 8080;
        private int timeoutSeconds = 30;
        private boolean secure = false;

        Builder(String host) { this.host = host; }

        Builder port(int port) { this.port = port; return this; }
        Builder timeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; return this; }
        Builder secure(boolean secure) { this.secure = secure; return this; }

        Server build() { return new Server(this); }
    }
    // describe() formats the four settings
}
```

- The required `host` is a parameter of the builder constructor.
- Optional settings have defaults and named setter-style methods returning `this`.
- `build()` creates the product.
- `Server`'s constructor copies primitives and a `String` out of the builder, so changing the builder later cannot affect an existing `Server`.

`server` kept the default `timeout=30`. `plain`, built with only a host, used every default.

Validate the finished product in the product's constructor so every path is checked.

### 4.7 Costs and judgment

Each derived value allocates a new object. Short-lived objects are usually cheap on modern JVMs, but a tight loop that rebuilds large objects can be wasteful. `StringBuilder` exists for that reason: build mutably in one place, then produce an immutable `String`.

A builder duplicates field declarations. For a class with two or three fields, a constructor or static factory is simpler.

## 5. Mechanism and Execution Flow

Trace of the `Server` builder:

1. `new Server.Builder("localhost")` creates a mutable builder with defaults.
2. `port(9090)` and `secure(true)` update that builder and return it.
3. `build()` calls `new Server(this)`.
4. `Server`'s constructor copies each value into its `final` fields.
5. The caller receives an immutable `Server`.

```mermaid
flowchart LR
  call["origin.translate(10, 20)"] --> read["Read origin x=1, y=2"]
  read --> make["new Point(11, 22)"]
  make --> ret["Return moved"]
  origin["origin still (1, 2)"]
  read -.-> origin
```

The derived object is new. The dotted line marks that the original is only read.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Immutable object** | Object whose observable state cannot change after construction |
| **Value object** | Object whose meaning comes from its values |
| **Mutator** | Method that changes an object's state |
| **Defensive copy** | Copy made to keep internal mutable state private |
| **Builder** | Mutable helper that assembles values and produces a finished object |
| **Wither** | Method such as `withPort(int)` that returns a modified copy |

## 7. Syntax and Language Rules

- `final class` prevents subclasses (JLS §8.1.1.2).
- A blank `final` instance field is assigned during construction and cannot be reassigned afterward (JLS §8.3.1.2).
- A `final` reference field does not freeze the object it refers to.
- Properly constructed objects publish their `final` fields safely to other threads (JLS §17.5), provided `this` does not escape during construction.

## 8. Step-by-Step Examples

### 8.1 A wither (Illustrative)

```java
final class Range {
    private final int low;
    private final int high;

    Range(int low, int high) {
        this.low = low;
        this.high = high;
    }

    Range withHigh(int newHigh) {
        return new Range(low, newHigh);
    }
}
```

### 8.2 Mutable building, immutable result (Illustrative)

```java
StringBuilder builder = new StringBuilder();
builder.append("id=").append(42);
String text = builder.toString();
builder.append("!");
```

`text` remains `id=42` after the later `append`. This is the builder idea in miniature.

### 8.3 Verified program

File: [`examples/06-classes/09-immutability/Immutability.java`](../examples/06-classes/09-immutability/Immutability.java)

An Illustrative excerpt of `main`, using the types declared in Section 4:

```java
Point origin = new Point(1, 2);
Point shared = origin;
Point moved = origin.translate(10, 20);
System.out.println("origin=" + origin.describe());
System.out.println("shared=" + shared.describe());
System.out.println("moved=" + moved.describe());
System.out.println("movedSum=" + (moved.x() + moved.y()));
origin.translate(100, 100);
System.out.println("ignored=" + origin.describe());

int[] raw = {70, 80};
LeakyScores leaky = new LeakyScores(raw);
raw[0] = 0;
System.out.println("leaky=" + leaky.first());

int[] input = {70, 80};
Scores scores = new Scores(input);
input[0] = 0;
int[] copy = scores.values();
copy[1] = 0;
System.out.println("scores=" + scores.describe());

Server server = new Server.Builder("localhost").port(9090).secure(true).build();
System.out.println("server=" + server.describe());
Server plain = new Server.Builder("example.org").build();
System.out.println("plain=" + plain.describe());
```

`Scores.describe()` joins its stored numbers, and `Server.describe()` prints `host:port timeout=... secure=...`.

```bash
javac Immutability.java
java Immutability
```

**Verified output:**

```text
origin=(1, 2)
shared=(1, 2)
moved=(11, 22)
movedSum=33
ignored=(1, 2)
leaky=0
scores=70 80
server=localhost:9090 timeout=30 secure=true
plain=example.org:8080 timeout=30 secure=false
```

### 8.4 Compile-fail: reassigning a `final` field

File: [`examples/06-classes/09-immutability/BrokenFinalMutation.java`](../examples/06-classes/09-immutability/BrokenFinalMutation.java)

**Verified `javac` result:**

```text
BrokenFinalMutation.java:23: error: cannot assign a value to final variable x
        x = x + dx;
        ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Calling an update-style method and ignoring its result | The original never changes | Assign the returned object |
| Storing a caller's array directly | The caller still controls it | Copy on input |
| Returning an internal array | The caller can modify it | Copy on output or expose elements individually |
| Leaving an immutable class open to subclassing | A subclass can break the guarantee | Make it `final` or hide constructors |
| A builder that passes its internal mutable array straight to the product | Later builder changes leak into the product | Copy mutable builder state during `build` |
| Writing a builder for every small class | Boilerplate without benefit | Use constructors for small classes |

## 10. Edge Cases and Limitations

- A class can cache a derived result in a non-final private field and still be observably immutable. `String` caches its hash code this way. Such internal caching needs thread-safety care.
- Reflection and unsafe APIs can bypass some protections. They are outside ordinary design and covered in Module 50.
- Copying an array of references copies the references. If the elements are mutable, they are still shared (Chapter 12).
- Immutability of the object does not stop a caller from reassigning its own variable to a different object.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Immutable class | Safe sharing and stable invariants | New allocation for each change |
| Mutable class | Cheap in-place updates | Aliasing hazards |
| Builder | Readable construction with options | Extra boilerplate class |
| Static factory | Named creation with little ceremony | Becomes awkward with many optional parameters |

## 12. Real-World Use Cases

`LocalDate.plusDays(1)` returns a new date, matching `Point.translate`.

`HttpRequest.newBuilder(uri).header("Accept", "application/json").build()` configures an HTTP request through a builder.

Money, identifiers, and configuration snapshots in server code are commonly immutable so they can be shared across requests.

## 13. Revision and Mastery

- Immutable objects do not change after construction.
- Use a final class, `private final` fields, no mutators, and guarded mutable components.
- Change is expressed by returning a new object.
- Builders make multi-option immutable objects readable to create.

## 14. Exercises

1. List the five rules of an immutable class.
2. Predict the value of `s` after `String s = "java"; s.toUpperCase();`.
3. Why does `leaky=0` appear?
4. Write an immutable `Money` holding `int cents` with a `plus(int amount)` method.
5. What would break if `Scores.values()` returned `values` directly?
6. Which settings did `plain` get, and from where?
7. If `Server.Builder` held an `int[]` and `Server` stored that same reference, what is the risk and the fix?
8. When would you skip a builder?

## 15. Exercise Solutions

1. No mutators, no overriding subclasses, `private final` fields, guarded mutable components, and no escape of `this` during construction.
2. `"java"`. The new string was discarded.
3. `LeakyScores` stored the same array that `raw` refers to, and `raw[0]` was changed to `0`.
4. ```java
   final class Money {
       private final int cents;
       Money(int cents) { this.cents = cents; }
       Money plus(int amount) { return new Money(cents + amount); }
       int cents() { return cents; }
   }
   ```
5. The caller could then change the stored scores through the returned array.
6. `port=8080`, `timeout=30`, and `secure=false`, from the builder's default field values.
7. Later changes through the builder would alter the `Server`. `Server` should store its own copy.
8. When a class has only a few required fields and a constructor call is already clear.

## 16. Interview Questions

1. How do you make a class immutable?
2. Does `final` make an object immutable?
3. Why is `String` immutable a useful property?
4. What problem does the builder pattern solve?

## 17. Interview Question Solutions

1. Final class, private final fields, no setters, defensive copies for mutable components, and complete construction.
2. No. It only prevents reassignment of that variable or field.
3. Strings can be shared, reused, and relied upon without unexpected changes.
4. It builds an object with many, often optional, parameters in readable named steps.

## 18. Chapter Summary

- Immutability makes shared objects predictable.
- The guarantee comes from class design, not from `final` alone.
- Operations on immutable objects return new instances.
- Builders collect configuration before creating the immutable object.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Value equality | Chapter 10 (`10-object-identity-equals-and-hashcode.md`) |
| Copying strategy | Chapter 12 |
| Records | Module 15 |
| Safe publication across threads | Module 25 |

Next: Chapter 10 (`10-object-identity-equals-and-hashcode.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.1.2 `final` Classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.2)
- [JLS §8.3.1.2 `final` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.2)
- [JLS §17.5 `final` Field Semantics](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html#jls-17.5)
- [`String` API, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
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

- Performance → allocation costs are discussed with garbage collection in Module 27.
- Security → guarding mutable inputs is part of the recipe here; broader input validation is in Module 43.
- Internal behavior → final-field memory semantics are deferred to Module 25.
- Language comparisons → immutability defaults in other languages are outside this chapter.
