# Static and Instance Methods

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 08 — Static and Instance Methods  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/08-static-and-instance-methods/StaticAndInstance.java` compiled and ran. `BrokenThisInStatic.java`, `BrokenInstanceFromStatic.java`, and `BrokenInstanceFieldFromStatic.java` produced the recorded `javac` errors. Those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Distinguish a **static method** from an **instance method**.
- Call a static method through the class name, and call an instance method on an object.
- Explain why classic `main` is `static`.
- Use `this` as the current object inside an instance method.
- Predict the compile errors from using `this`, an instance field, or an instance method in a static context.
- Predict `NullPointerException` when an instance method is called on `null`.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — declaring and calling a method
- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — parameters and `return`
- [../01-java-getting-started/07-first-program-and-main.md](../01-java-getting-started/07-first-program-and-main.md) — classic `main`
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — objects, references, and `null`

Refreshers used here:

- A method is a named block of code. A call runs that block.
- `main` is the classic entry point: `public static void main(String[] args)`.
- A reference variable holds a reference to an object, or `null`.
- A method call on a `String` that is `null` throws `NullPointerException`.
- Earlier Module 04 helpers were `static` so `main` could call them by name.

## 3. Why This Concept Exists

Some operations belong to one value or one object. `"Ada".length()` asks that string for its length. `left.increment()` asks one counter to add one. Those are **instance methods**. The call needs a receiver: the object the method runs on.

Other operations belong to the class as a named toolbox. `Math.max(3, 8)` needs two numbers and the `Math` class. It does not need a `Math` object. Those are **static methods**, also called class methods.

Java uses that split for the entry point as well. The launcher calls `main` on the class. It does not first construct an object of that class. That is why classic `main` is `static`.

If every helper were an instance method, `main` could not call it by a bare name. Chapter 01 already recorded that compile error. This chapter explains the rule behind it and shows the legal calls.

## 4. Conceptual Explanation

### 4.1 Classes, objects, and fields

A **class** is a named type that can declare fields and methods. An **object** is one instance of a class. `new Counter(1)` creates a `Counter` object.

A **field** is a variable declared in the class body.

JLS §8.3.1.1: a field that is not `static` is an **instance variable**. Each new instance receives its own copy of every instance variable. A **static field**, also called a class variable, exists once for the class. A numeric field with no initializer starts at `0`.

In the Verified program, `left` and `right` are two `Counter` objects. After `left.increment()`, the run printed `left=2` and `right=10`. The two objects kept separate `value` fields.

The same program printed `created=2`. `created` is a static field of `StaticAndInstance`. Both constructors incremented that one shared variable.

This chapter uses fields only as far as methods need them. Modules 05 and 06 teach the object model, classes, constructors, and identity in depth. The usable rule now is: an instance field lives on one object; a static field lives on the class.

### 4.2 A constructor prepares a new object

A **constructor** looks like a method with the class name and no return type. It runs when `new` creates the object.

```java
Counter(int start) {
    this.value = start;
}
```

The constructor stores the starting value in that new object's `value` field. `this` names the object being constructed; section 4.5 defines it. Modules 05 and 06 cover the object model, constructors, and identity in depth. This chapter needs `new` and a simple constructor so instance methods have objects to run on.

If a class declares no constructor, the compiler supplies a default constructor with no parameters (JLS §8.8.9). `new Counter()` would then be legal only when that default constructor exists. The Verified `Counter` declares `Counter(int start)`, so `new Counter(1)` is the matching creation form.

### 4.3 A static method is invoked on the class

JLS §8.4.3.2: a method declared `static` is a class method. A class method is always invoked without reference to a particular object.

Legal calls:

```java
int limited = StaticAndInstance.clamp(12, 9);
int limitedAgain = clamp(12, 9); // inside StaticAndInstance
int bigger = Math.max(3, 8);
```

Inside the same class, the bare name is enough. From another class, use the class name. The Verified program printed `clamp=9` and `max=8`.

A static method may use:

- its parameters
- local variables
- static fields of its class
- other static methods

A static method has no current object. JLS §8.4.3.2: the declaration introduces a **static context**. In that context, `this` is prohibited, and unqualified references to instance variables and instance methods are prohibited.

The Verified compile of `BrokenThisInStatic.java` reported:

```text
error: non-static variable this cannot be referenced from a static context
```

### 4.4 An instance method is invoked on an object

JLS §8.4.3.2: a method that is not declared `static` is an instance method. An instance method is always invoked with respect to an object. That object becomes the current object, and `this` refers to it while the body runs.

```java
left.increment();
int now = left.value();
```

The receiver is written before the dot. `left.increment()` runs `increment` on the object `left` refers to. After that call, `left.value()` returned `2`.

Inside `increment`, `this.value` is the `value` field of that same object. The bare name `value` means the same field when no local variable hides it. The Verified `value()` method returns `value` with the bare name.

An instance method may use instance fields, other instance methods, static fields, and static methods. It has a current object, so `this` is legal.

### 4.5 `this` names the current object

`this` is a reference to the object that received the instance call. It is available in instance methods and constructors. It is unavailable in static methods.

```java
void increment() {
    this.value = this.value + 1;
}
```

`this.value` selects the field of the receiver. If a parameter were also named `value`, `this.value` would still mean the field. That disambiguation is a common constructor pattern: `this.value = value`.

`this` is a reference. It can be passed or returned. Beginners usually need it first to name the current object's fields.

### 4.6 Calling rules from `main` and other static methods

`main` is static, so its body is a static context.

| Call you want | Legal form from `main` |
|---------------|------------------------|
| Static method of the same class | `clamp(12, 9)` or `StaticAndInstance.clamp(12, 9)` |
| Static method of another class | `Math.max(3, 8)` |
| Instance method | `left.increment()`, where `left` refers to a `Counter` |
| Instance method by bare name | Compile error: there is no current object |

`BrokenInstanceFromStatic.java` called `greet()` from a static method. `javac` reported:

```text
error: non-static method greet() cannot be referenced from a static context
```

The fix is to declare `greet` `static` when it needs no object, or to create an object and call `object.greet()`.

`BrokenInstanceFieldFromStatic.java` assigned to instance field `count` from `bump`. `javac` reported `non-static variable count cannot be referenced from a static context` twice, once for each use of `count`.

### 4.7 Why classic `main` is static

The launcher starts the program by calling `main` on the class. Module 01 Chapter 07 stated the usable fact: `static` means the launcher calls `main` without constructing an object of that class.

That design lets a program start before any application object exists. `main` can then create the objects the program needs, as the Verified program creates two `Counter` objects.

Java 21 also has preview unnamed classes and instance `main` methods. Those remain preview features in 21. This handbook's default stays the classic static `main`.

Because `main` is static, every helper that `main` calls by a bare name in earlier chapters was also static. That was a calling-rule choice, and those helpers needed no object.

### 4.8 A null receiver fails an instance call

JLS §15.12 and §15.12.4.1: an instance invocation computes a target reference. If that target is `null`, the invocation throws `NullPointerException`.

The Verified program set `Counter missing = null` and called `missing.increment()`. The method body did not run. There was no object to be `this`. Without handling, the program would abort and print a stack trace, as Module 02 showed for a `null` string. This demo uses `try` and `catch` so the run can print one line, `nullInstance=NullPointerException`, and continue. `getSimpleName()` is the exception's class name without the `java.lang` prefix. Module 14 teaches `try` and `catch` in full.

`String` methods follow the same rule. Module 02 already recorded `NullPointerException` for a call on a `null` string.

### 4.9 A static call can be written with a null qualifier

JLS §15.12.3 chooses the invocation mode. JLS §15.12.4.1: if the invocation mode is `static`, there is no target reference. When the call is written with a primary expression, that expression is evaluated and the result is discarded. The discarded reference is not examined to see whether it is `null`.

The Verified program called `missing.kind()`. `kind` is a static method of `Counter`. The run printed `staticOnNull=Counter`.

Prefer `Counter.kind()`. The class-name form shows that the call is static. The null-qualifier form is legal and easy to misread as an instance call.

### 4.10 Instance methods still have frames

Chapter 07 still applies. `left.increment()` creates a frame. That frame holds the parameters, if any, and the locals. For an instance method, the invocation also has a current object, available as `this`.

A static call creates a frame too. That frame has no current object.

Pass-by-value still applies. The receiver is the object the method runs on. The arguments are still copied into parameters.

### 4.11 Choose static or instance by what the method needs

Use an instance method when the operation depends on one object's fields, or when the method's job is to act on that object.

Use a static method when the operation depends only on its arguments, or on class-level data, and no current object is required.

`Math.max` is static because the larger of two numbers does not belong to a `Math` object. `left.increment()` is an instance method because the count being changed belongs to `left`.

A static method that takes an object as a parameter can still read that object's public members. The object is then an ordinary argument, and `this` still refers to nothing. Instance methods remain the usual way to put behavior next to the object's own fields.

## 5. Mechanism and Execution Flow

For `left.increment()` in the Verified program:

1. `main` evaluates `left` and obtains a reference to the first `Counter`.
2. The invocation mode is instance, so that reference is the target.
3. The JVM checks that the target is not `null`.
4. A frame is created. `this` refers to that `Counter`.
5. `this.value = this.value + 1` updates that object's field from `1` to `2`.
6. The frame ends. `main` continues.

For `clamp(12, 9)`:

1. The invocation mode is static. There is no target reference.
2. The argument values `12` and `9` initialize the parameters.
3. A frame is created with no current object.
4. The method returns `9`.

```mermaid
flowchart TD
  call["A method call is compiled"] --> kind{"Is the method static?"}
  kind -->|yes| staticCall["No current object; this is illegal in the body"]
  kind -->|no| instanceCall["A receiver object is required"]
  instanceCall --> nullCheck{"Is the receiver null?"}
  nullCheck -->|yes| npe["Throw NullPointerException"]
  nullCheck -->|no| thisObj["this refers to the receiver; instance fields are in scope"]
  staticCall --> frame["Create a frame and run the body"]
  thisObj --> frame
```

Follow the arrows from the top. The compiler first decides whether the method is static. A static body cannot use `this` or bare instance members. An instance call needs a receiver, and a `null` receiver fails at run time before the body runs.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Class** | A named type that can declare fields and methods |
| **Object** | One instance of a class, created with `new` |
| **Instance field** | A field that each object owns separately |
| **Static field** | A field that exists once for the class |
| **Static method** | A class method, invoked without a current object |
| **Instance method** | A method invoked on a particular object |
| **Receiver** | The object an instance method runs on |
| **`this`** | A reference to the current object in an instance method or constructor |
| **Static context** | A region, such as a static method body, where `this` and bare instance members are illegal |
| **Constructor** | A class initializer that runs when `new` creates an object |

## 7. Syntax and Language Rules

- `static` on a method declares a class method (JLS §8.4.3.2).
- A method without `static` is an instance method.
- A static method is invoked without a current object.
- An instance method is invoked with respect to an object.
- `this` and bare instance members are illegal in a static context.
- Classic `main` is `static`, so its body is a static context.
- An instance call on a `null` receiver throws `NullPointerException`.
- A static call written with a qualifier evaluates that qualifier and discards it, even if it is `null`.
- Each object has its own instance fields. A static field is shared by the class.

## 8. Step-by-Step Examples

### 8.1 Two counters and a static helper (Verified program)

File: [`examples/04-methods/08-static-and-instance-methods/StaticAndInstance.java`](../examples/04-methods/08-static-and-instance-methods/StaticAndInstance.java)

```bash
javac StaticAndInstance.java
java StaticAndInstance
```

**Verified output:**

```text
left=2
right=10
clamp=9
max=8
created=2
staticOnNull=Counter
nullInstance=NullPointerException
```

Reading the important results:

- `left=2` and `right=10` show that `increment` changed only the receiver. `right` kept its own field.
- `clamp=9` shows a static call with no `Counter` object.
- `max=8` shows the same calling style for `Math.max`.
- `created=2` shows one static field updated by both constructors.
- `staticOnNull=Counter` shows a static call whose qualifier was `null`.
- `nullInstance=NullPointerException` shows an instance call on `null`. The program caught that exception and printed the simple class name so the teaching output stays one line.

The source file declares `Counter` beside `StaticAndInstance`. Only one class in a file can be `public`. The file name matches the public class.

### 8.2 Verified compile failure: `this` in a static method

File: [`examples/04-methods/08-static-and-instance-methods/BrokenThisInStatic.java`](../examples/04-methods/08-static-and-instance-methods/BrokenThisInStatic.java)

```text
BrokenThisInStatic.java:12: error: non-static variable this cannot be referenced from a static context
        return this.n;
               ^
1 error
```

`read` is static, so there is no current object for `this` to name.

### 8.3 Verified compile failure: instance method called from a static method

File: [`examples/04-methods/08-static-and-instance-methods/BrokenInstanceFromStatic.java`](../examples/04-methods/08-static-and-instance-methods/BrokenInstanceFromStatic.java)

```text
BrokenInstanceFromStatic.java:14: error: non-static method greet() cannot be referenced from a static context
        greet();
        ^
1 error
```

`greet()` needs a receiver. `run` is static and has none.

### 8.4 Verified compile failure: instance field used from a static method

File: [`examples/04-methods/08-static-and-instance-methods/BrokenInstanceFieldFromStatic.java`](../examples/04-methods/08-static-and-instance-methods/BrokenInstanceFieldFromStatic.java)

```text
BrokenInstanceFieldFromStatic.java:12: error: non-static variable count cannot be referenced from a static context
        count = count + 1;
        ^
BrokenInstanceFieldFromStatic.java:12: error: non-static variable count cannot be referenced from a static context
        count = count + 1;
                ^
2 errors
```

`count` belongs to an object. `bump` is static, so the bare field name has no object to select.

### 8.5 A legal instance call from `main` (Illustrative)

```java
Counter c = new Counter(4);
c.increment();
```

`main` may call `increment` when it names the receiver. The bare call `increment()` would fail in `main` for the same reason as section 8.3.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Calling an instance method from `main` by its bare name | `javac` reports a static-context error |
| Using `this` in a static method | `this` is illegal there |
| Expecting two objects to share one instance field | Each object has its own instance fields |
| Expecting two objects to have separate static fields | The class has one static field |
| Calling an instance method on `null` | The JVM throws `NullPointerException` |
| Writing `missing.kind()` and assuming it is an instance call | If `kind` is static, the call still runs |
| Making every method static to avoid objects | Behavior that belongs to one object's state is clearer as an instance method |

## 10. Edge Cases and Limitations

- A static method can read a static field and call other static methods. It can also use an object that it receives as a parameter or local variable.
- An instance method can call a static method of the same class by the bare name.
- Accessing a static member through an object reference is legal and can hide the fact that the member is static. Prefer the class name.
- If evaluating the qualifier of a static call throws, the static method does not run. The qualifier is evaluated even though its value is discarded.
- Constructors are not methods. They have no return type, and they run as part of `new`.
- Nested classes, inheritance, and `super` change some of these rules. Modules 06 and 07 teach those forms.
- Preview instance `main` methods in Java 21 are outside this handbook's default.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Static helper on arguments only | Callable from `main`; easy to test with inputs and outputs | A poor fit for behavior that changes one object's fields |
| Instance method | The receiver names the object whose state matters | Callers must have an object |
| Static field for a shared count | One value for the class | Shared mutable state is easy to change from many places |
| Class-name call for static methods | The call site shows that no object is required | Longer than a bare name |

Prefer instance methods for behavior of one object. Prefer static methods for operations that need no current object.

## 12. Language Comparisons

| Language | Similar idea |
|----------|----------------|
| Java | `static` methods belong to the class. Instance methods need a receiver. `this` is the current object. |
| Python | A function defined in a class and called on an instance receives `self`. A `@staticmethod` receives no instance. |
| JavaScript | A function called as `obj.method()` sets `this` to `obj` in ordinary functions. The rules differ from Java's compile-time static context. |

Java decides static versus instance from the declaration. The call site then has to match that declaration.

## 13. Real-World Use Cases

- `Math.max`, `Integer.parseInt`, and other library operations that need no receiver object
- `text.length()` and other behavior that belongs to one object
- Classic `main` as a static entry point that then creates application objects
- Keeping earlier textbook helpers `static` until a type owns the behavior

## 14. Revision and Mastery

Track B recap:

- A static method belongs to the class and has no current object.
- An instance method runs on a receiver. `this` is that receiver.
- Each object has its own instance fields. A static field exists once.
- `main` is static, so it calls instance methods only through an object.
- An instance call on `null` throws `NullPointerException`.

Mastery checks:

1. Why did `left.increment()` leave `right` at `10`?
2. Why is `this` illegal in `clamp`?
3. Why did `missing.kind()` print `Counter` while `missing.increment()` threw?

## 15. Exercises

### Beginner

1. Which keyword declares a class method?
2. How do you call `increment` on a `Counter` named `left`?
3. Why is classic `main` declared `static`?
4. What does `this` refer to inside `left.increment()`?

### Intermediate

5. After the Verified run's `left.increment()`, why is `right.value()` still `10`?
6. Why does `BrokenInstanceFromStatic.java` fail to compile?
7. Why did the Verified program print `created=2` after two `Counter` objects were created?
8. What happens at run time if `left` is `null` and the program calls `left.increment()`?

### Advanced

9. Why can `missing.kind()` succeed when `missing` is `null`?
10. A static method receives a `Counter` parameter named `c` and calls `c.increment()`. Why is that legal even though the method is static?
11. Why is `Counter.kind()` clearer than `missing.kind()`?

## 16. Interview Questions

1. **What is a static method?** A class method, invoked without a current object.
2. **What is an instance method?** A method invoked on a particular object. That object is `this` during the call.
3. **Why can't a static method use `this`?** A static method has no current object.
4. **Why is `main` static?** The launcher calls it on the class, without constructing an object of that class.
5. **What happens when an instance method is called on `null`?** The invocation throws `NullPointerException`.

## 17. Solutions and Discussion

1. `static`.
2. `left.increment();`
3. The launcher calls `main` without constructing an object of the class.
4. The `Counter` object that `left` refers to.
5. `value` is an instance field. `increment` updated only the receiver `left`.
6. `greet` is an instance method, and `run` is static, so the bare call has no receiver.
7. `created` is a static field. Each constructor added one to that shared field.
8. The JVM throws `NullPointerException` before `increment` runs.
9. `kind` is static. The qualifier is evaluated and discarded, so `null` does not become a receiver.
10. The static method has an object in `c`. `c.increment()` names that receiver. The static method itself still has no `this`.
11. The class-name form shows that `kind` is a class method and does not depend on the `missing` reference.

## 18. Chapter Summary

- A static method belongs to the class and is invoked without a current object.
- An instance method is invoked on a receiver. `this` is that object.
- Instance fields belong to one object. Static fields belong to the class.
- A static context cannot use `this` or bare instance members.
- Classic `main` is static.
- An instance call on `null` throws `NullPointerException`.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Method contracts and Javadoc | Chapter 09 (`09-method-contracts-and-javadoc.md`) |
| Classes, constructors, and identity | Modules 05 and 06 |
| Inheritance and `super` | Module 07 |
| Access modifiers | Module 09 |

Next: Chapter 09 (`09-method-contracts-and-javadoc.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.3.2 `static` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.2)
- [JLS §8.3.1.1 `static` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.1)
- [JLS §8.8 Constructor Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8)
- [JLS §15.12 Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12)
- [JLS §15.12.3 Compile-Time Step 3: Is the Chosen Method Appropriate?](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.3)
- [JLS §15.12.4.1 Compute Target Reference](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.1)
- [Module 04 Chapter 01 — Method Declarations](01-method-declarations.md)
- [Module 04 index](README.md)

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

- Performance → static versus instance dispatch cost is a JVM topic, deferred with later internals.
- Security → public instance fields are noted as a later encapsulation topic in Module 09.
- Internal behavior → invocation bytecode is deferred to Module 26; this chapter uses JLS calling rules.
