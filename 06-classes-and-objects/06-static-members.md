# Static Members

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 06 — Static Members  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/06-static-members/StaticMembers.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenStaticAccess.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain what a `static` field shares and what a `static` method can reach.
- Access static members through the class name and explain access through a reference.
- Use `static final` constants, static factory methods, and utility classes.
- Recognize how mutable static state couples unrelated callers.
- Choose between static and instance members for a given responsibility.

## 2. Prerequisites

- [05-initialization-order.md](05-initialization-order.md) — static initialization
- [04-constructors.md](04-constructors.md) — private constructors and factories
- [03-instance-methods-and-this.md](03-instance-methods-and-this.md) — receivers and `this`
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — static and instance methods

Refreshers used here:

- Static setup of a class runs once, on first active use.
- `this` is unavailable in a static context.
- A `private` constructor keeps direct instantiation inside the class.

## 3. Why This Concept Exists

Some facts belong to the whole type. `Ticket.MIN_PRICE` is the same for every ticket, so storing a copy in each ticket wastes space and invites inconsistency. `Math.max(3, 7)` needs no `Math` object either, because its result depends only on its arguments.

`static` moves a member from the object to the class. The same mechanism lets every caller in a program share one mutable variable. That power is convenient in a small demo and dangerous in a large system, so this chapter covers both sides.

## 4. Conceptual Explanation

### 4.1 Static fields are class variables

A field declared `static` is a **class variable**. There is exactly one incarnation of it, no matter how many instances exist (JLS §8.3.1.1).

```java
private static int nextId = 0;
```

Each `Ticket` construction increments `nextId` and stores the result in the ticket's own `id`. The first two tickets got `1` and `2`. `Ticket.created()` reported `0` before any ticket existed and `3` after three had been built.

A static field lives as long as the class stays loaded. Objects reachable only from a static field stay alive with it.

### 4.2 Constants

`static final int MIN_PRICE = 100;` declares one shared value that cannot be reassigned. Java convention writes constants in `UPPER_SNAKE_CASE`.

`final` freezes only the variable. A `static final` array still has mutable slots, so publishing a mutable object as a constant leaks shared state. Chapters 09 and 12 cover how to protect it.

### 4.3 Static methods

A `static` method is a class method invoked without reference to a particular object (JLS §8.4.3.2).

| From inside | Static member | Instance member |
|-------------|---------------|-----------------|
| Static method | Direct access | Only through an explicit object reference |
| Instance method | Direct access | Direct access on `this` |

`atMinimum()` is an instance method reading the static `MIN_PRICE`. The reverse direction fails:

```java
class Holder {
    private int count;

    static int readCount() {
        return count; // does not compile
    }
}
```

`javac` rejects `count` because there is no receiver. The repair is either to make `readCount` an instance method or to pass an object in, as Section 8.1 shows.

Static methods cannot be overridden. A subclass can declare a static method with the same signature and **hide** the superclass one. Module 07 covers overriding and hiding.

### 4.4 Access through the class name

Write `Ticket.created()`. Java also accepts `someTicket.created()`, but it still binds the call to the declared type of `someTicket`. Evaluating that expression and discarding its value is all the reference contributes.

`missing.created()` worked with `missing == null` and printed `viaNull=3`. No null check is performed for a static member. Calling through a reference misleads readers into thinking an object is involved, so many style guides and IDEs flag it.

### 4.5 Good uses of static

**Constants.** One immutable definition shared by all callers.

**Utility methods.** Stateless operations such as `MathTools.clamp(150, 0, 100)`.

```java
final class MathTools {
    private MathTools() { }

    static int clamp(int value, int low, int high) {
        if (value < low) return low;
        if (value > high) return high;
        return value;
    }
}
```

The private constructor stops callers from creating pointless instances. `final` on the class prevents subclassing.

**Static factory methods.** Named ways to obtain instances.

`Money.ofDollars(3)` and `Money.ofCents(250)` both take an `int`. Two constructors could not both have that signature. Each factory's name tells the reader what the number means.

**Private static helpers.** A private method that does not use instance state can be `static`. That signals independence from the receiver.

### 4.6 The risk of shared mutable state

```java
Discount.setPercent(10);
int checkoutA = Discount.apply(1000);
Discount.setPercent(50);
int checkoutAAgain = Discount.apply(1000);
```

The same call produced `900` and then `500`. The method signature shows only `amount`, but the result also depends on a global value that any other code may have changed a moment earlier.

Problems that follow from mutable static state:

- **Hidden coupling.** Unrelated code interferes without passing anything to each other.
- **Order-dependent tests.** A test that changes the value affects later tests in the same JVM.
- **No substitutes.** You cannot give one caller a different configuration.
- **Long lifetimes.** A static cache that only grows keeps objects in memory indefinitely.
- **Thread interference.** Concurrent updates to a plain static field are unsafe. Module 24 covers concurrency.

`Sale` moves the discount into an instance field. `morning` and `evening` coexist with different percentages, and each result is predictable from the object alone.

### 4.7 When mutable static state is acceptable

Some shared state is genuinely process-wide. A debug counter, a carefully designed cache of immutable values, or a single shared constant instance can be reasonable. Keep such a field `private`, limit who writes it, and document its lifetime.

An instance counter like `Ticket.nextId` is a common textbook example. In production, identifiers usually come from a database or an injected generator so that numbering survives restarts and spans several processes.

### 4.8 Why `main` is static

The JVM launcher invokes `main` without creating an instance of the class. From `main`, create the objects your program needs and call their instance methods.

## 5. Mechanism and Execution Flow

Trace of `new Ticket(500)` after the class is initialized:

1. `nextId` is `0` in the class's shared storage.
2. A new `Ticket` object is allocated.
3. The constructor writes `1` into the shared `nextId`.
4. The constructor copies `1` into this object's `id`.
5. A later `Ticket.created()` reads the shared `nextId` directly.

```mermaid
flowchart LR
  subgraph cls["Ticket class"]
    c["shared nextId"]
    m["constant MIN_PRICE"]
  end
  subgraph o1["First object"]
    a["id = 1"]
  end
  subgraph o2["Second object"]
    b["id = 2"]
  end
  c -->|"copied at creation"| a
  c -->|"copied at creation"| b
  m -->|"read by"| o1
  m -->|"read by"| o2
```

The class holds one copy of each static field. Each object's constructor reads or updates that copy and fills in its own instance fields.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Class variable** | A `static` field with one copy for the class |
| **Class method** | A `static` method invoked without a receiver |
| **Constant** | A `static final` field holding a fixed shared value |
| **Static factory method** | Static method that returns an instance, usually of its own class |
| **Utility class** | Class of static helpers that is never instantiated |
| **Global mutable state** | Changeable data reachable from across the program |

## 7. Syntax and Language Rules

- `static` fields and methods belong to the class (JLS §8.3.1.1, §8.4.3.2).
- A static context cannot use `this`, `super`, or unqualified instance members of that class.
- Accessing a static member through a primary expression is resolved by the expression's compile-time type (JLS §15.11.1, §15.12.4.4).
- A static method cannot declare itself `abstract`.
- A class's type parameters cannot be used by its static members. Generics are taught in Module 13.

## 8. Step-by-Step Examples

### 8.1 Static context with an explicit object (Illustrative)

```java
class Holder {
    private int count = 4;

    static int readCount(Holder holder) {
        return holder.count;
    }
}
```

Static code may touch instance members once it is told which object to use.

### 8.2 Test leakage (Illustrative)

```java
void firstTest() {
    Discount.setPercent(20);
    // expects 800 for amount 1000
}

void secondTest() {
    // Whatever Discount holds here depends on whether firstTest ran.
    int result = Discount.apply(1000);
}
```

Moving the value into a new `Sale` inside each test removes that dependency.

### 8.3 Verified program

File: [`examples/06-classes/06-static-members/StaticMembers.java`](../examples/06-classes/06-static-members/StaticMembers.java)

An Illustrative excerpt:

```java
class Ticket {
    static final int MIN_PRICE = 100;
    private static int nextId = 0;
    private final int id;
    private final int price;

    Ticket(int price) {
        nextId = nextId + 1;
        this.id = nextId;
        if (price < MIN_PRICE) { this.price = MIN_PRICE; } else { this.price = price; }
    }

    static int created() { return nextId; }
    int id() { return id; }
    boolean atMinimum() { return price == MIN_PRICE; }
}

Ticket missing = null;
int viaNull = missing.created();

Money dollars = Money.ofDollars(3);
Money cents = Money.ofCents(250);
Sale morning = new Sale(10);
Sale evening = new Sale(50);
```

```bash
javac StaticMembers.java
java StaticMembers
```

**Verified output:**

```text
created=0
minPrice=100
first=1
second=2
cheapAtMinimum=true
created=3
viaNull=3
dollars=300
cents=250
clamped=100
discountBefore=900
discountAfter=500
morning=900
evening=500
```

- `created` changes as tickets are built, and each ticket keeps its own `id`.
- `cheapAtMinimum=true` shows an instance method reading the static constant.
- `viaNull=3` shows static calls ignore the receiver value.
- `dollars=300` and `cents=250` show two factories with the same parameter type.
- `discountBefore` and `discountAfter` show global interference.
- `morning` and `evening` show independent instance state.

### 8.4 Compile-fail: instance field from a static method

File: [`examples/06-classes/06-static-members/BrokenStaticAccess.java`](../examples/06-classes/06-static-members/BrokenStaticAccess.java)

**Verified `javac` result:**

```text
BrokenStaticAccess.java:19: error: non-static variable count cannot be referenced from a static context
        return count;
               ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Marking an instance field `static` to silence a compile error in `main` | Every object now shares one value | Create an instance in `main` |
| Accessing static members through a reference | Looks like an instance operation | Use the class name |
| Exposing a public mutable static field | Any code can change it for everyone | Make it instance state or encapsulate it |
| Treating `static final` arrays as immutable | Slots remain writable | Keep the array private or use an immutable collection |
| Putting business logic in static utilities that read global state | Hard to vary and test | Use instance methods on objects that hold their dependencies |

## 10. Edge Cases and Limitations

- A static field is unique per class as loaded in one JVM. Two running processes each have their own copy.
- Instance fields of one static object are shared indirectly whenever several callers reach that object.
- A static method of a class can access private instance members of any object of that class given to it.
- `static` is meaningful on fields, methods, initializer blocks, and member classes. Local variables cannot be `static`.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Static utility | Simple call, no object to create | Cannot be substituted in tests |
| Instance service | Replaceable and configurable | Must be created and passed around |
| Shared static counter | Easy coordination | Global coupling and thread safety concerns |
| Static factory | Descriptive name and flexible creation | Less discoverable than a constructor |

## 12. Real-World Use Cases

`java.util.Collections` and `java.lang.Math` are utility classes made of static methods.

`Integer.valueOf(int)` is a static factory that may return a cached `Integer`.

A web server that stores the current user's name in a static field mixes up users as soon as two requests overlap. Request data belongs in per-request objects.

## 13. Revision and Mastery

- A static field has one copy per class.
- Static methods have no `this` and need an object reference for instance members.
- Prefer class-name access.
- Constants, utilities, and factories are sound static uses.
- Mutable static state is global state and hides dependencies.

## 14. Exercises

1. How many copies of `Ticket.nextId` exist after creating ten tickets?
2. Why does `missing.created()` succeed when `missing` is `null`?
3. Rewrite this so the second method compiles: `class Counter { int n; static void bump() { n++; } }`.
4. Explain why `Money` uses factories instead of two constructors.
5. What is wrong with `public static final int[] LIMITS = {1, 2};` as a constant?
6. Convert `class Settings { static String theme = "light"; }` into an instance-based design that allows two windows to have different themes.
7. Why does `MathTools` have a private constructor?
8. Name two risks of keeping a shopping cart in a static field in a server.

## 15. Exercise Solutions

1. One. The counter belongs to the class.
2. Static calls are selected by declared type, and the reference value is discarded.
3. Make it an instance method: `void bump() { n++; }`, or pass the object: `static void bump(Counter c) { c.n++; }`.
4. Both inputs are `int`, so two constructors would have the same signature. The names also state the unit.
5. Callers can change `LIMITS[0]` and every other reader sees the change.
6. ```java
   class Settings {
       private String theme = "light";

       String theme() { return theme; }
       void setTheme(String theme) { this.theme = theme; }
   }
   ```
   Each window holds its own `Settings`.
7. It prevents anyone from instantiating a class that has no per-object state.
8. Different users would share one cart, and concurrent requests would interfere.

## 16. Interview Questions

1. What is the difference between a static and an instance field?
2. Can a static method access instance variables?
3. Can static methods be overridden?
4. Why can global static state be a problem?

## 17. Interview Question Solutions

1. A static field exists once per class. An instance field exists once per object.
2. Only through a reference to an object.
3. No. A subclass static method with the same signature hides the original.
4. It creates hidden dependencies, makes tests order-dependent, and needs care in multithreaded code.

## 18. Chapter Summary

- Static members belong to the class and are shared by all uses of it.
- Static code has no receiver.
- Constants, utility methods, and factories are natural static designs.
- Mutable static fields are global state. Instance fields are the safer default for changeable data.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Static nested classes | Chapter 07 (`07-nested-and-inner-classes.md`) |
| Hiding versus overriding | Module 07 |
| Packages and importing members | Module 09 |
| Thread-safe shared state | Module 24 |

Next: Chapter 07 (`07-nested-and-inner-classes.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.3.1.1 `static` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.1)
- [JLS §8.4.3.2 `static` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.2)
- [JLS §15.11.1 Field Access Using a Primary](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.11.1)
- [JLS §15.12.4.4 Locate Method to Invoke](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.4)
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

- Performance → the difference between static and instance dispatch is a JIT topic in Module 28.
- Security → mutable shared state is discussed as a design risk here.
- Internal behavior → where HotSpot stores static fields belongs to Module 26.
- Language comparisons → package-level functions in other languages are outside this chapter.
