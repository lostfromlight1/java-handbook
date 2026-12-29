# Constructors

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 04 — Constructors  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/04-constructors/Constructors.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenMissingConstructor.java` and `BrokenLateThis.java` produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a constructor and explain how it differs from a method.
- Say when Java supplies a default constructor and when it does not.
- Overload constructors and predict which overload a `new` expression selects.
- Chain constructors in one class with `this(...)`.
- Centralize setup and invariants in one constructor.
- Control who may create objects through constructor access.

## 2. Prerequisites

- [03-instance-methods-and-this.md](03-instance-methods-and-this.md) — `this` and shadowing
- [02-fields-and-object-state.md](02-fields-and-object-state.md) — fields, `final`, invariants
- [../04-methods-and-functions/03-overloading.md](../04-methods-and-functions/03-overloading.md) — overloading

Refreshers used here:

- A method is overloaded when another declaration has the same name and a different parameter list.
- A blank `final` instance field must be definitely assigned by the end of construction.
- Constructors are part of the class body and are excluded from the set of members.

## 3. Why This Concept Exists

An `Account` with a `null` owner is an invalid account. If callers had to call `new Account()` and then remember to fill in `owner`, some caller would forget. A constructor moves that setup into object creation itself. Java runs the constructor before `new` hands the object back, so the caller receives an object that has already been through its setup code.

Real callers also create objects in different situations. One caller knows the owner, balance, and currency. Another knows only the owner. Overloaded constructors give each caller a fitting entry point, and `this(...)` keeps the actual setup in one place.

## 4. Conceptual Explanation

### 4.1 What a constructor is

A **constructor** is a declaration inside a class body that is used to initialize a newly created instance (JLS §8.8). Its name is the simple name of the class, and it has no return type.

```java
class Account {
    private final String owner;

    Account(String owner) {
        this.owner = owner;
    }
}
```

`new Account("Ada")` creates the object and runs this body with `this` bound to the new object.

| Aspect | Constructor | Method |
|--------|-------------|--------|
| Name | Exactly the class name | Chosen by the author |
| Return type | None | Required, possibly `void` |
| How it runs | During `new`, or through `this(...)` / `super(...)` | Called by an invocation expression |
| Member of the class | No | Yes |
| Allowed modifiers | `public`, `protected`, `private`, annotations | Access plus `static`, `final`, and others |

### 4.2 A return type turns it into a method

`void Oops()` looks like a constructor, but `void` is a return type. Java treats that declaration as a method named `Oops`.

Because `Oops` then has no constructor declaration, Java supplies a default constructor. `new Oops()` never runs the method body. The Verified run printed `oopsBefore=0`. Only an explicit method call `oops.Oops()` changed the value to `7`.

### 4.3 The default constructor

If a class declares **no** constructors, Java implicitly declares a default constructor (JLS §8.8.9):

- It takes no parameters for an ordinary class.
- It has the same access as the class.
- It does not add its own field assignments. Fields keep their declared initializers or language defaults.

`Empty` declares no constructor, so `new Empty()` compiles and `value` is `0`.

Declining to write any constructor is different from writing an empty `Account() {}`. The empty one you write is an explicit no-argument constructor. Its access is whatever you give it, and omitting a modifier gives it package access.

### 4.4 Declaring one constructor removes the default

As soon as a class declares any constructor, the default constructor is gone. If `Account` declares only `Account(String owner)`, then `new Account()` fails to compile.

This is a deliberate consequence: a class that requires an owner cannot be created without one.

### 4.5 Overloading constructors

A class may declare several constructors as long as their parameter lists differ. Overload resolution works as it does for methods. `javac` chooses the best matching constructor from the compile-time types of the arguments.

```java
Account full = new Account("Ada", 100, "USD");
Account twoArgs = new Account("Lin", 40);
Account oneArg = new Account("Sam");
Account none = new Account();
```

Each expression selects a different constructor of `Account`.

Two constructors with the same parameter types, even with different parameter names, are a compile-time error (JLS §8.8.2). If you need `Money` from `cents` and `Money` from `dollars` and both take an `int`, use named static factory methods instead. Chapter 06 returns to static methods.

### 4.6 Constructor chaining with `this(...)`

`this(...)` inside a constructor invokes another constructor of the same class on the object being built. JLS §8.8.7.1 calls this an **alternate constructor invocation**.

```java
Account() {
    this("guest");
}

Account(String owner) {
    this(owner, 0);
}

Account(String owner, int cents) {
    this(owner, cents, "USD");
}

Account(String owner, int cents, String currency) {
    this.owner = owner;
    this.cents = cents < 0 ? 0 : cents;
    this.currency = currency;
}
```

The shorter overloads only supply defaults. The fullest overload assigns the fields and enforces the rule that a balance cannot be negative. `new Account("Kai", -5)` produced `negative=Kai:0:USD`.

Rules for Java 21:

- `this(...)` must be the first statement of the constructor body.
- At most one explicit constructor invocation is allowed per constructor.
- The arguments to `this(...)` are evaluated in a static context. They may use parameters and static members. They may not use `this`, instance fields, or instance methods of the new object.
- A chain that eventually calls back into itself is a compile-time error (`recursive constructor invocation`).
- After the forwarded constructor finishes, the rest of the caller constructor runs.

Every chain ends in a constructor that does not start with `this(...)`. That constructor implicitly begins by calling its superclass constructor. Module 07 covers `super(...)`.

### 4.7 Protecting invariants at creation

Put every requirement for a valid object in the constructor that assigns the fields. If each overload repeats those assignments, one of them will eventually drift out of step.

This chapter normalizes a negative balance to `0` so the example stays within the material taught so far. Production code more often rejects invalid input by throwing an exception. Module 14 teaches that.

Keep constructors short. Avoid doing slow network work or passing `this` out to other objects before every field is assigned, because those collaborators could observe a half-built object.

### 4.8 Copy constructors

```java
Account(Account other) {
    this(other.owner, other.cents, other.currency);
}
```

A copy constructor builds a second object from an existing one. Changing the copy leaves the original alone: `original=Ada:100:USD` and `copy=Ada:105:USD`. Chapter 12 explains what happens when the copied fields refer to mutable objects.

### 4.9 Constructor access

A declared constructor without a modifier has package access (JLS §8.8.3). A public class whose objects other packages should create normally declares its constructors `public`.

A `private` constructor can be used only inside the class. A class whose constructors are all private cannot be instantiated directly from outside. Utility classes and classes that hand out objects through static factory methods use this.

## 5. Mechanism and Execution Flow

At compile time, `javac` selects `Account(String)` for `new Account("Sam")`. At runtime the expression proceeds as follows (JLS §15.9.4):

1. Memory for a new `Account` is allocated and its fields hold their default values.
2. `"Sam"` is evaluated and `Account(String)` is invoked.
3. Its arguments to `this(owner, 0)` are evaluated, and the call forwards to `Account(String, int)`.
4. That forwards to `Account(String, int, String)`.
5. The fullest constructor assigns `owner`, `cents`, and `currency`.
6. Control unwinds back through the forwarding constructors.
7. `new` yields the reference to the finished object.

```mermaid
flowchart TD
  a["new Account with owner Sam"] --> b["Account(String)"]
  b -->|this| c["Account(String, int)"]
  c -->|this| d["Account(String, int, String)"]
  d --> e["Fields assigned"]
  e --> f["new returns the reference"]
```

Each `this` arrow is an alternate constructor invocation. The fields are assigned once, at the end of the chain.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Constructor** | Declaration that initializes a new instance |
| **Default constructor** | No-argument constructor supplied when a class declares none |
| **Overloaded constructors** | Constructors of one class with different parameter lists |
| **Alternate constructor invocation** | `this(...)` calling another constructor of the same class |
| **Constructor chaining** | Using `this(...)` to share setup across constructors |
| **Copy constructor** | Constructor that initializes a new object from an existing one |
| **Telescoping constructors** | A growing series of overloads with more and more parameters |

## 7. Syntax and Language Rules

- A constructor's name is the class's simple name, and it has no return type.
- `static`, `final`, `abstract`, and `synchronized` are not allowed on constructors (JLS §8.8.3).
- A constructor may contain a bare `return;` but cannot return a value (JLS §8.8.7).
- In Java 21, an explicit constructor invocation is the first statement if it is present.
- Constructors are not inherited (JLS §8.2).
- A class with no constructor declarations gets a default constructor (JLS §8.8.9).

## 8. Step-by-Step Examples

### 8.1 Code after `this(...)` (Illustrative)

```java
class Counter {
    private int count;

    Counter() {
        this(1);
        count = count * 10;
    }

    Counter(int start) {
        count = start;
    }
}
```

`new Counter()` first sets `count` to `1` in `Counter(int)`, then `Counter()` resumes and sets it to `10`.

### 8.2 Private constructor behind a factory (Illustrative)

```java
class Ticket {
    private final int number;

    private Ticket(int number) {
        this.number = number;
    }

    static Ticket of(int number) {
        return new Ticket(number);
    }
}
```

Outside code writes `Ticket.of(12)`. The factory has a descriptive name and can choose how the object is produced.

### 8.3 Verified program

File: [`examples/06-classes/04-constructors/Constructors.java`](../examples/06-classes/04-constructors/Constructors.java)

An Illustrative excerpt of the remaining types and calls:

```java
class Empty {
    private int value;
    int value() { return value; }
}

class Oops {
    private int value;
    void Oops() { value = 7; }
    int value() { return value; }
}

Account negative = new Account("Kai", -5);
Account copy = new Account(full);
copy.deposit(5);
Oops oops = new Oops();
oops.Oops();
```

```bash
javac Constructors.java
java Constructors
```

**Verified output:**

```text
full=Ada:100:USD
twoArgs=Lin:40:USD
oneArg=Sam:0:USD
none=guest:0:USD
negative=Kai:0:USD
original=Ada:100:USD
copy=Ada:105:USD
empty=0
oopsBefore=0
oopsAfter=7
```

- `full`, `twoArgs`, `oneArg`, and `none` show overload selection and the defaults each link of the chain supplies.
- `negative` shows the single normalization rule catching a bad balance.
- `original` and `copy` show that the copy constructor produced an independent object.
- `empty` shows the implicit default constructor.
- `oopsBefore` and `oopsAfter` show that `void Oops()` is a method.

### 8.4 Compile-fail demonstrations

File: [`examples/06-classes/04-constructors/BrokenMissingConstructor.java`](../examples/06-classes/04-constructors/BrokenMissingConstructor.java)

**Verified `javac` result:**

```text
BrokenMissingConstructor.java:16: error: constructor Account in class Account cannot be applied to given types;
        Account account = new Account();
                          ^
  required: String
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```

File: [`examples/06-classes/04-constructors/BrokenLateThis.java`](../examples/06-classes/04-constructors/BrokenLateThis.java)

**Verified `javac` result:**

```text
BrokenLateThis.java:19: error: call to this must be first statement in constructor
        this(0);
            ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Writing `void Account()` | Declares a method | Drop the return type |
| Expecting `new Account()` after adding `Account(String)` | The default constructor disappears | Add an explicit no-arg constructor if one makes sense |
| Preparing arguments in a statement before `this(...)` | Illegal in Java 21 | Compute the value inside the argument expression or in a static helper |
| Duplicating field assignments in every overload | Invariants drift | Chain to one full constructor |
| Using an instance field as an argument to `this(...)` | That context is static | Use a parameter, a literal, or a static member |
| Forgetting `public` on a constructor of an exported class | Other packages cannot call it | Mark the intended constructors `public` |

## 10. Edge Cases and Limitations

- `this(...)` arguments are evaluated left to right, as for methods.
- A blank `final` field does not need an assignment in a constructor that forwards with `this(...)`. The constructor at the end of the chain is responsible.
- Overloads such as `(String)` and `(int[])` are ambiguous for a bare `null` argument. Prefer clearly distinct parameter lists.
- Later Java releases allow some statements before `this(...)`. This handbook targets Java 21, where `this(...)` comes first.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| One required constructor | Every object starts valid | Callers must provide everything |
| Convenience overloads | Short call sites for common cases | Hard to read once there are many parameters |
| Private constructor plus static factory | Named creation and room for reuse | Extra indirection |
| Builder (Chapter 09) | Handles many optional fields | Another type to maintain |
| Clamping invalid input | Construction always succeeds | Hides caller bugs |

## 12. Real-World Use Cases

`java.util.ArrayList` offers `new ArrayList()`, `new ArrayList(16)`, and `new ArrayList(other)` so callers can choose defaults, an initial capacity, or a copy.

A service class receives its repository through its constructor, which guarantees the dependency is present from the start.

`java.time.LocalDate.of(2026, 12, 29)` is a static factory. `LocalDate` keeps construction behind named methods.

## 13. Revision and Mastery

- Constructors share the class name and have no return type.
- A default constructor exists only when none is declared.
- Overloads differ by parameter list.
- `this(...)` is the first statement in Java 21 and cannot recurse.
- Route every path through one constructor that enforces invariants.

## 14. Exercises

1. What does `new Account()` produce in `Constructors`, and which constructors run?
2. A class declares only `Box(int size)`. Can a caller write `new Box()`?
3. Fix `Point() { x = 1; this(x, 2); }` for Java 21, assuming `Point(int x, int y)` exists.
4. Why is `void Lamp()` a bug when it was meant to initialize a `Lamp`?
5. Write a `Rect` class with `width` and `height` where `Rect(int side)` builds a square through `this(...)`.
6. Can `Money(int cents)` and `Money(int dollars)` coexist?
7. What is printed by an object whose constructor is `Box() { this(2); System.out.print("A"); }` forwarding to `Box(int n) { System.out.print("B"); }`?
8. When would you make a constructor `private`?

## 15. Exercise Solutions

1. `guest:0:USD`. The chain is `Account()`, `Account(String)`, `Account(String, int)`, `Account(String, int, String)`.
2. No. The declared constructor prevents a default constructor.
3. `Point() { this(1, 2); }` passes the starting values directly as arguments.
4. `void` makes it a method, so `new Lamp()` does not run that body.
5. ```java
   class Rect {
       private final int width;
       private final int height;

       Rect(int side) {
           this(side, side);
       }

       Rect(int width, int height) {
           this.width = width;
           this.height = height;
       }
   }
   ```
6. No. Only parameter types matter for the signature. Use factories such as `Money.ofCents(100)` and `Money.ofDollars(1)`.
7. `BA`. The forwarded constructor runs before the rest of the caller constructor.
8. When outside code should create instances only through a factory, or should never create instances, as with a utility class.

## 16. Interview Questions

1. Does a constructor return anything?
2. What is the difference between a default constructor and a no-arg constructor?
3. Why use `this(...)`?
4. Can a constructor be `private`?

## 17. Interview Question Solutions

1. A constructor has no return type. The `new` expression yields the new reference.
2. The default constructor is the compiler-supplied one. A no-arg constructor is one the author declares.
3. To reuse one constructor's initialization logic from another.
4. Yes. It restricts instantiation to code inside the class.

## 18. Chapter Summary

- Constructors establish an object's initial state during `new`.
- Java supplies a default constructor only for classes with none declared.
- Overloading gives callers several entry points.
- `this(...)` chains those entry points to one setup path in Java 21.
- Access modifiers on constructors decide who can create objects.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Field initializers and initialization order | Chapter 05 (`05-initialization-order.md`) |
| `super(...)` | Module 07 |
| Rejecting input with exceptions | Module 14 |
| Record constructors | Module 15 |

Next: Chapter 05 (`05-initialization-order.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.8 Constructor Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8)
- [JLS §8.8.7 Constructor Body](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7)
- [JLS §8.8.7.1 Explicit Constructor Invocations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7.1)
- [JLS §8.8.9 Default Constructor](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.9)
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

- Performance → forwarding through `this(...)` is negligible in ordinary programs.
- Security → rejecting invalid input properly depends on Module 14 exceptions.
- Internal behavior → the bytecode `<init>` method belongs to Module 26.
- Language comparisons → other languages' constructor rules are outside this chapter.
