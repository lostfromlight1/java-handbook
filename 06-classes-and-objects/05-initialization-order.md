# Initialization Order

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 05 — Initialization Order  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/05-initialization-order/InitOrder.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenForwardReference.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Distinguish static initialization of a class from instance initialization of an object.
- Name the events that cause a class to be initialized.
- Use field initializers, static initializer blocks, and instance initializer blocks.
- Predict the order of static setup, constructor arguments, instance setup, and constructor bodies.
- Explain why forwarding with `this(...)` does not repeat instance setup.
- Recognize illegal forward references and hidden early reads of fields.

## 2. Prerequisites

- [02-fields-and-object-state.md](02-fields-and-object-state.md) — fields and default values
- [04-constructors.md](04-constructors.md) — constructors and `this(...)`
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — static context
- [../02-java-fundamentals/10-final-and-constants.md](../02-java-fundamentals/10-final-and-constants.md) — constants

Refreshers used here:

- Fields start at language defaults such as `0` or `null`.
- Static code has no `this`.
- A constructor that forwards with `this(...)` runs the forwarded constructor before the rest of its own body.

## 3. Why This Concept Exists

A class can set values in several places: on field declarations, in initializer blocks, and in constructors. If one of those values depends on another, the program is only correct when they run in a known order.

Java fixes that order in the language specification. The class itself is prepared once. Each object is then prepared every time one is created. Keeping those two phases apart lets shared class data be ready before any instance needs it.

## 4. Conceptual Explanation

### 4.1 Two phases of initialization

| Phase | Happens | Includes |
|-------|---------|----------|
| **Class initialization** | Once per class | Static field initializers and static initializer blocks |
| **Instance initialization** | Once per new object | Instance field initializers, instance initializer blocks, and constructor bodies |

Class initialization starts before any object of that class is created, and it normally finishes first. The exception is an object created while that class's own static initialization is still in progress (see Section 10).

### 4.2 Static initialization

A static field initializer runs exactly once, when the class is initialized (JLS §8.3.2).

```java
private static int created = InitOrder.trace("static field", 0);

static {
    System.out.println("static block");
}
```

`static { ... }` is a **static initializer** block (JLS §8.7). Static field initializers and static blocks of a class execute in textual order. Write `return` in neither kind of initializer block.

Java initializes a class lazily, on its first active use (JLS §12.4.1). The common triggers are:

- creating an instance with `new`,
- invoking a static method declared by the class,
- assigning to or reading a non-constant static field declared by the class,
- initializing one of its subclasses.

`Server.VERSION` is a **constant variable**: a `static final` primitive initialized with a constant expression. Reading it does not initialize `Server`. The Verified output shows `constant=2` and `-- first --` before any `Server` setup runs.

`Config.touch()` initializes `Config` without creating any object. The static block printed before `Config.touch`.

### 4.3 Instance initialization

```java
private int port = InitOrder.trace("instance field", 80);

{
    created = created + 1;
    System.out.println("instance block #" + created + " port=" + port);
}
```

The bare block in the class body is an **instance initializer** (JLS §8.6). Instance field initializers and instance initializer blocks run in textual order each time an object is created. They can use `this` and they can read static fields, since class initialization has normally already run.

Instance initializer blocks are rare in ordinary classes. A field initializer or a constructor usually says the same thing more clearly. They become useful in anonymous classes (Chapter 08), which cannot declare a constructor.

### 4.4 Where the constructor fits

Constructor arguments are evaluated **before** instance initializers run. The Verified trace shows `argument` ahead of `instance field`.

The constructor body runs **after** instance initializers. `port` became `80` in the field initializer, and `Server(int)` then overwrote it with `8080`.

Source order does not move a constructor body ahead of field initialization:

```java
class Box {
    Box() {
        size = size + 1;
    }

    private int size = 10;
}
```

`new Box()` has `size` equal to `11`. The field initializer runs first even though it is written below the constructor.

### 4.5 Chained constructors initialize fields once

JLS §8.8.7.1 attaches instance initialization to the superclass constructor invocation. In a `this(...)` chain, only the last constructor makes that invocation, so instance field initializers and blocks run once per object.

The second object in the trace printed `instance field` once, then `Server(int)`, then `Server() resumes`.

### 4.6 Forward references

An instance field initializer cannot read a later instance field by its simple name (JLS §8.3.3). The same rule applies inside instance blocks, and between static initializers and later static fields.

```java
private int early = later;
private int later = 5;
```

`javac` rejects this with `illegal forward reference`. Simple-name self-references such as `int x = x;` are rejected too.

The restriction is narrow. Reading the later field through a method call or a qualified access such as `this.later` compiles and observes the field's current value. `Lookahead` printed `early=0 later=5` because `later` still held its default when `early` was computed.

The forward-reference check applies only between initializers and fields of the same kind, so an instance initializer may name a static field declared later.

### 4.7 Methods called during setup

If a field initializer or constructor calls an instance method, that method runs on an object that may be only partly initialized. Keep such methods `private` and simple. Calling an overridable method from a constructor is a well-known source of bugs once subclasses exist. Module 07 returns to overriding.

### 4.8 A preview of inheritance

When a class extends another, the superclass is initialized before the subclass. For each object, the superclass portion is set up before the subclass's own instance initializers run. Module 07 develops this sequence.

## 5. Mechanism and Execution Flow

Trace of the first `new Server(trace("argument", 8080))`:

1. `Server` is initialized. `created` is set, then the static block runs.
2. Storage for the object is allocated with default field values.
3. The argument `trace("argument", 8080)` is evaluated.
4. `Server(int)` begins with the implicit superclass constructor call.
5. The instance field initializer sets `port` to `80`, and the instance block runs.
6. The body of `Server(int)` sets `port` to `8080`.

```mermaid
flowchart TD
  use["First active use of class"] --> st["Static initializers once, in source order"]
  st --> nw["new allocates object"]
  nw --> args["Evaluate constructor arguments"]
  args --> sup["Superclass constructor"]
  sup --> inst["Instance initializers in source order"]
  inst --> body["Constructor body"]
```

The static step is skipped for later objects. Everything from `new` onward repeats for each instance.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Class initialization** | One-time execution of a class's static setup |
| **Field initializer** | Expression on a field declaration that assigns its first value |
| **Static initializer** | `static { }` block run during class initialization |
| **Instance initializer** | Bare `{ }` block run while each object is created |
| **Textual order** | The order declarations appear in the source file |
| **Constant variable** | `final` primitive or `String` initialized with a constant expression |
| **Forward reference** | Reference to a field declared later in the source |

## 7. Syntax and Language Rules

- Static field initializers run once per class; instance field initializers run once per instance (JLS §8.3.2).
- Within each kind, field initializers and blocks run in textual order.
- Initializer blocks cannot contain `return` and must be able to complete normally (JLS §8.6, §8.7).
- Class initialization is triggered on first active use (JLS §12.4.1).
- Constant variables are set before other static fields (JLS §12.4.2).
- Instance initializers run after the superclass constructor and before the remaining constructor statements (JLS §12.5).

## 8. Step-by-Step Examples

### 8.1 A static block that needs a loop (Illustrative)

```java
class Squares {
    static final int[] TABLE = new int[4];

    static {
        for (int i = 0; i < TABLE.length; i++) {
            TABLE[i] = i * i;
        }
    }
}
```

A single field expression cannot hold a `for` loop, so a static block fills the table. A static helper method would also work: `static final int[] TABLE = buildTable();`.

### 8.2 Textual order inside one phase (Illustrative)

```java
class Pair {
    private int a = 3;
    private int b = a * 2;

    {
        b = b + 1;
    }
}
```

A new `Pair` has `a` equal to `3` and `b` equal to `7`.

### 8.3 Verified program

File: [`examples/06-classes/05-initialization-order/InitOrder.java`](../examples/06-classes/05-initialization-order/InitOrder.java)

An Illustrative excerpt:

```java
class Server {
    static final int VERSION = 2;
    private int port = InitOrder.trace("instance field", 80);
    private static int created = InitOrder.trace("static field", 0);
    { created = created + 1; /* prints instance block */ }
    static { /* prints static block */ }

    Server() {
        this(9090);
        // prints Server() resumes
    }

    Server(int port) {
        this.port = port;
        // prints Server(int)
    }
}

class Lookahead {
    private int early = readLater();
    private int later = 5;
    private int readLater() { return later; }
}

System.out.println("constant=" + Server.VERSION);
new Server(trace("argument", 8080));
new Server();
Config.touch();
new Lookahead();
```

```bash
javac InitOrder.java
java InitOrder
```

**Verified output:**

```text
main start
constant=2
-- first --
static field
static block
argument
instance field
instance block #1 port=80
Server(int) port=8080
-- second --
instance field
instance block #2 port=80
Server(int) port=9090
Server() resumes port=9090
-- static access --
Config static block
Config.touch
-- lookahead --
early=0 later=5
```

- Static setup happens once, before the first object's instance setup.
- The argument is evaluated before instance initializers.
- The constructor body runs last.
- The chained second object performs instance setup only once.
- A static call initializes `Config`.
- `Lookahead` reads a later field before it has been initialized.

### 8.4 Compile-fail: forward reference

File: [`examples/06-classes/05-initialization-order/BrokenForwardReference.java`](../examples/06-classes/05-initialization-order/BrokenForwardReference.java)

**Verified `javac` result:**

```text
BrokenForwardReference.java:15: error: illegal forward reference
    private int early = later;
                        ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Assuming all initializers run top to bottom together | Static and instance phases are separate | Trace static first, then instance |
| Expecting static blocks on every `new` | Class initialization happens once | Put per-object work in instance setup |
| Calling methods from field initializers | Later fields may hold defaults | Declare dependencies above their users |
| Putting expensive or failing work in static blocks | Startup work happens at an implicit time | Compute on demand or in an explicit setup method |
| Relying on order across unrelated classes | Each class initializes on its own first use | Pass dependencies in explicitly |

## 10. Edge Cases and Limitations

- If a class creates an instance of itself during its own static initialization, that instance can observe static fields that are still at their defaults.
- Declaring a variable of type `Server` does not initialize `Server`. An active use does.
- An initializer block may assign to a later field by simple name. That value is overwritten if the later declaration has its own initializer.
- Failure during class initialization is reported as an error and leaves the class unusable. Exceptions are covered in Module 14.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Field initializer | Default is visible at the declaration | Cannot use constructor parameters |
| Constructor assignment | Can validate caller input | Default is farther from the field |
| Static block | Supports multi-step class setup | Hidden timing, harder to test |
| Instance initializer block | Shared by every constructor without chaining | Unusual and easy to overlook |

## 12. Real-World Use Cases

A lookup table of HTTP status names can be built once in a static initializer and reused by every request.

Logging frameworks often hold one `static final` logger per class, initialized when the class is first used.

Frameworks that scan and initialize many classes at startup make static initialization failures appear as application startup failures.

## 13. Revision and Mastery

- Static initialization runs once per class, on first active use.
- Constructor arguments are evaluated before instance initializers.
- Instance field initializers and blocks run in source order before the constructor body.
- A `this(...)` chain performs instance initialization once.
- Simple-name forward reads are compile errors; indirect reads see defaults.

## 14. Exercises

1. Why does `constant=2` print before any `Server` setup?
2. Predict `x` after `new A()`: `class A { int x = 1; { x += 2; } A() { x *= 3; } }`.
3. How many times does `Server`'s instance field initializer run if three `Server` objects are created with `new Server()`?
4. What runs when nobody creates an instance and code only calls `Config.touch()`?
5. Fix `int width = height / 2; int height = 10;`.
6. Why does `Lookahead` print `early=0`?
7. Does `Server s = null;` initialize `Server`?
8. Give one reason to prefer a private static helper method over a long static block.

## 15. Exercise Solutions

1. `VERSION` is a constant variable. Its value is substituted at compile time, so reading it is not an active use of `Server`.
2. `9`. The sequence is `1`, then `3`, then `9`.
3. Three times. Chaining with `this(...)` does not repeat instance initialization.
4. `Config`'s static initializers run, then the body of `touch`.
5. Move `int height = 10;` above `width` so the dependency is declared first.
6. `readLater()` is called while evaluating `early`, before `later = 5` runs.
7. No. Declaring a variable and assigning `null` does not actively use the class.
8. The helper gets a descriptive name and can be called and tested separately.

## 16. Interview Questions

1. When does a static initializer run?
2. Which runs first, an instance field initializer or the constructor body?
3. Can a constructor call another constructor and cause fields to be initialized twice?
4. What happens if a field initializer reads a later field through a method?

## 17. Interview Question Solutions

1. Once, when the class is first actively used.
2. The instance field initializer runs first.
3. No. Instance initialization is tied to the end of the `this(...)` chain.
4. It observes the later field's default value, unless something assigned it earlier.

## 18. Chapter Summary

- Java separates one-time class initialization from per-object instance initialization.
- Within each phase, initializers follow textual order.
- The runtime sequence is static setup, allocation, arguments, instance setup, and constructor body.
- Initializers that reach later fields can observe default values.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Using static members well | Chapter 06 (`06-static-members.md`) |
| Initialization across superclasses | Module 07 |
| Failures during initialization | Module 14 |
| Class loading | Module 26 |

Next: Chapter 06 (`06-static-members.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.3.2 Field Initialization](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.2)
- [JLS §8.3.3 Restrictions on Field References in Initializers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.3)
- [JLS §8.6 Instance Initializers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.6)
- [JLS §8.7 Static Initializers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.7)
- [JLS §12.4 Initialization of Classes and Interfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.4)
- [JLS §12.5 Creation of New Class Instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.5)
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

- Performance → class initialization cost is discussed with class loading in Module 26.
- Security → no trust boundary is introduced here.
- Internal behavior → `<clinit>` bytecode and the initialization lock belong to Module 26 and Module 25.
- Language comparisons → static constructor rules in other languages are outside this chapter.
