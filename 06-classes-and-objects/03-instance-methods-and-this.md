# Instance Methods and `this`

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 03 — Instance Methods and `this`  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/03-instance-methods-and-this/ThisDemo.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenAssignThis.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain how one instance method body works on many different objects.
- Say where `this` is available and where it is rejected.
- Recognize when a parameter or local variable **shadows** a field.
- Use `this.field` to reach a shadowed field, and fix the silent `x = x` bug.
- Return `this` to support method chaining, and pass `this` to a collaborator.
- Explain why an instance method may read another object's private fields when both objects share the class.

## 2. Prerequisites

- [02-fields-and-object-state.md](02-fields-and-object-state.md) — instance fields
- [../05-object-oriented-programming/04-messages-and-method-calls-on-objects.md](../05-object-oriented-programming/04-messages-and-method-calls-on-objects.md) — receivers
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — static versus instance
- [../02-java-fundamentals/11-scope-shadowing-and-blocks.md](../02-java-fundamentals/11-scope-shadowing-and-blocks.md) — scope and shadowing

Refreshers used here:

- An instance field belongs to one object.
- The receiver is the object an instance method runs on.
- A static method has no receiver, so `this` is illegal there.
- A nearer declaration can shadow a farther one with the same name.
- `==` on references asks whether both name the same object.

## 3. Why This Concept Exists

`Thermostat` has one `setTarget` body. `main` calls it on the hall thermostat and could call it on the kitchen thermostat. The body needs a way to say "the thermostat this call is about." Java supplies that reference automatically under the name `this`.

`this` also settles name clashes. Methods and constructors often take parameters named after the fields they fill. Those parameters hide the fields from ordinary name lookup, and `this.field` reaches the field again.

## 4. Conceptual Explanation

### 4.1 Every instance method is tied to a receiver

An **instance method** is a method declared without `static`. Each call to it has a receiver. JLS §15.12.4.4: the target object of an instance-method invocation is used as the value of `this` in the invoked method.

```java
hall.setTarget(21);
kitchen.setTarget(23);
```

Both calls run the same body. During the first call `this` is the hall object. During the second call `this` is the kitchen object.

Inside an ordinary instance method, the type of `this` is the class that declares the method (JLS §15.8.3). You can use `this` anywhere an expression of that type fits.

### 4.2 Implicit `this`

Most code does not write `this`. When an instance method names an instance field and nothing nearer has that name, Java reads the receiver's field.

```java
int target() {
    return target;
}
```

Here `target` means `this.target`. Writing `this.` on every access is legal but usually adds noise. Most Java styles use `this.` when a name needs disambiguation.

The same applies to calls. Inside `describe()`, the call `target()` runs on the same receiver.

### 4.3 Shadowing a field

A parameter or local variable **shadows** a field when it has the same name (JLS §6.4.1). Within the scope of that parameter or local, the simple name refers to the nearer variable.

```java
void setTarget(int target) {
    this.target = target;
}
```

| Expression | Meaning inside `setTarget` |
|------------|----------------------------|
| `target` | The parameter holding the argument |
| `this.target` | The receiver's field |

`hall.setTarget(21)` stored `21`, and the run printed `hall=hall:21`.

A local variable declared in the method body shadows a field in the same way, from its declaration to the end of its block.

### 4.4 The silent self-assignment bug

Leaving out `this.` produces code that compiles and does nothing useful:

```java
void setTargetBroken(int target) {
    target = target;
}
```

Both sides name the parameter. The parameter is copied into itself. On the Verified run, `kitchen.setTargetBroken(25)` left the field at `20`, and the program printed `kitchenAfterBug=20`.

`javac` accepts this assignment. IDEs and static analyzers often flag it. There are two common fixes:

1. Qualify the field: `this.target = target;`
2. Rename the parameter, for example `newTarget`, and write `target = newTarget;`

When the field is `final` and the slip happens in a constructor, `javac` catches it indirectly, because the blank `final` field is left unassigned.

### 4.5 Returning `this` and chaining

A method can return `this`. The caller then holds the same receiver and can call another method on it immediately.

```java
Thermostat warmer() {
    target = target + 1;
    return this;
}
```

`kitchen.warmer().warmer().cooler()` ran three commands on the kitchen object. Starting from `20`, the result was `kitchenChained=21`. The next line printed `chainIsSame=true`, which confirms that `warmer()` returned the receiver itself.

Chaining suits configuration-style APIs such as `StringBuilder.append`. Chapter 09 uses it for builders. Do not return `this` from every method by habit. A `void` command is easier to read when no chain is intended.

### 4.6 Passing `this` to a collaborator

`report` hands the current thermostat to a monitor:

```java
void report(Monitor monitor) {
    monitor.record(this);
}
```

The monitor stores that reference and later calls `describe()` on it. The run printed `monitor=hall:21`. Passing `this` is how an object registers itself with another object. It also means the collaborator can now reach every accessible method of that object.

### 4.7 `this` and another object of the same class

```java
boolean warmerThan(Thermostat other) {
    return this.target > other.target;
}
```

`other.target` reads a private field of a different object. That is allowed because `private` is scoped to the class body. Access control works per class (and per top-level class when nesting is involved), so code inside `Thermostat` can use private members of any `Thermostat`.

### 4.8 Where `this` exists and where it does not

| Location | `this` available? |
|----------|-------------------|
| Instance method body | Yes |
| Constructor body | Yes, except during an explicit `this(...)` or `super(...)` invocation |
| Instance field initializer and instance initializer block | Yes |
| Static method | No |
| Static field initializer and static initializer block | No |

Chapter 02's constructor use of `this.owner` is the same idea: inside a constructor, `this` is the object being constructed.

`this` is read-only. JLS §15.8.3 says the expression names the current instance, and Java does not allow assigning to `this`. A method cannot swap its receiver.

### 4.9 `this` compared with `this(...)`

`this.field` and `return this` use the current object as an expression. `this(...)` is a different construct: one constructor calling another constructor of the same class. Chapter 04 teaches that form.

## 5. Mechanism and Execution Flow

Trace of `kitchen.warmer().warmer().cooler()`:

1. Evaluate `kitchen`. It refers to the kitchen thermostat.
2. Run `warmer()` with `this` set to that thermostat. `target` becomes `21`. The method returns `this`.
3. The returned reference is the receiver of the second `warmer()`. `target` becomes `22`.
4. That returned reference is the receiver of `cooler()`. `target` becomes `21`.

```mermaid
flowchart LR
  call["hall.setTarget(21)"] --> bind["this = hall, target = 21"]
  bind --> read["Read parameter target"]
  read --> write["Write this.target on hall"]
```

The arrows follow one shadowed assignment. The receiver becomes `this`, the argument becomes the parameter, and only the qualified write reaches the field.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Instance method** | A method declared without `static`, invoked on a receiver |
| **`this`** | Reference to the current receiver or object being constructed |
| **Shadowing** | A nearer declaration hides a farther declaration of the same name |
| **Qualified field access** | Field access through an expression, such as `this.target` |
| **Method chaining** | Calling the next method on the reference returned by the previous call |
| **Static context** | Code with no current instance, where `this` is illegal |

## 7. Syntax and Language Rules

- `this` denotes the current instance in instance methods, constructors, and instance initializers (JLS §15.8.3).
- `this.field` accesses the field even when a parameter or local shadows it (JLS §15.11.1).
- A shadowed name is resolved to the nearer declaration.
- Assigning to `this` is a compile-time error.
- `this` is never `null` inside an instance method body, because a `null` target fails before the body starts (JLS §15.12.4.4).

## 8. Step-by-Step Examples

### 8.1 A local that shadows a field (Illustrative)

```java
class Thermostat {
    private int target = 18;

    int preview() {
        int target = 30;
        return target + this.target;
    }
}
```

`preview()` returns `48`. The local `target` is `30`, and `this.target` is the field `18`.

### 8.2 Verified program

File: [`examples/06-classes/03-instance-methods-and-this/ThisDemo.java`](../examples/06-classes/03-instance-methods-and-this/ThisDemo.java)

An Illustrative excerpt of the teaching types and calls:

```java
class Thermostat {
    private final String room;
    private int target;

    Thermostat(String room, int target) {
        this.room = room;
        this.target = target;
    }

    int target() { return target; }
    void setTarget(int target) { this.target = target; }
    void setTargetBroken(int target) { target = target; }
    Thermostat warmer() { target = target + 1; return this; }
    Thermostat cooler() { target = target - 1; return this; }
    boolean warmerThan(Thermostat other) { return this.target > other.target; }
    void report(Monitor monitor) { monitor.record(this); }
    String describe() { return room + ":" + target(); }
}

class Monitor {
    private Thermostat latest;
    void record(Thermostat source) { latest = source; }
    String last() { return latest.describe(); }
}

Thermostat hall = new Thermostat("hall", 18);
Thermostat kitchen = new Thermostat("kitchen", 20);
hall.setTarget(21);
kitchen.setTargetBroken(25);
kitchen.warmer().warmer().cooler();
boolean same = kitchen.warmer() == kitchen;
hall.report(monitor);
```

The excerpt gathers the methods in one place. Each method shows one use of `this`: field disambiguation, chaining, comparison with another object, and passing the receiver onward.

```bash
javac ThisDemo.java
java ThisDemo
```

**Verified output:**

```text
hall=hall:21
kitchenAfterBug=20
kitchenChained=21
chainIsSame=true
kitchenFinal=22
kitchenWarmerThanHall=true
monitor=hall:21
```

- `hall=hall:21` shows the correct qualified assignment.
- `kitchenAfterBug=20` shows the self-assignment that never touched the field.
- `kitchenChained=21` is `20 + 1 + 1 - 1` across three chained calls.
- `chainIsSame=true` and `kitchenFinal=22` come from the identity check `kitchen.warmer() == kitchen`, which also raised the target once more.
- `kitchenWarmerThanHall=true` compares `22` with `21` across two objects.
- `monitor=hall:21` shows the monitor calling back into the object passed as `this`.

### 8.3 Compile-fail: assigning to `this`

File: [`examples/06-classes/03-instance-methods-and-this/BrokenAssignThis.java`](../examples/06-classes/03-instance-methods-and-this/BrokenAssignThis.java)

**Verified `javac` result:**

```text
BrokenAssignThis.java:16: error: cannot assign to 'this'
        this = other;
        ^
1 error
```

### 8.4 A safer parameter name (Illustrative)

```java
void setTarget(int newTarget) {
    target = newTarget;
}
```

Distinct names remove the need to qualify the field. Both styles are common in Java. Pick one and use it consistently.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| `target = target;` | Both sides are the parameter | `this.target = target;` |
| Expecting `private` to block `other.target` inside `Thermostat` | Private access is per class | Remember same-class code can read private members |
| Writing `this` in a static method | No receiver exists | Pass an object explicitly |
| Chaining every method | Hides which methods are meant to chain | Chain only where it reads naturally |
| Passing `this` everywhere | More objects can now reach this one | Pass only what the collaborator needs |
| Confusing `this` with `this(...)` | One is a reference, the other a constructor call | See Chapter 04 for constructor calls |

## 10. Edge Cases and Limitations

- A chained method that might return `null` breaks the chain with `NullPointerException`. Keep chained mutators returning `this`.
- In an inner class, `this` is the inner object. Chapter 07 shows `Outer.this` for the enclosing object.
- Shadowing only hides the simple name. The field is still reachable through `this`.
- A method cannot have two locals with the same name in overlapping block scopes.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Parameter named after the field | Reads like the field it fills | Requires `this.`; easy to slip |
| Distinct parameter name | No qualification needed | More names to invent |
| Always writing `this.` | Receiver is explicit | Visual noise |
| Returning `this` | Fluent chains | Mutators now have a return value to document |

## 12. Real-World Use Cases

`StringBuilder.append` returns the same builder, so `builder.append("a").append("b")` builds one buffer.

A user-interface component passes `this` when it registers itself as a listener.

A comparison method such as `compareTo` reads fields from `this` and from the other object.

## 13. Revision and Mastery

- `this` is the current receiver, supplied by the call.
- Unqualified instance field access implies `this`.
- A parameter or local can shadow a field; `this.field` reaches it.
- `x = x` compiles and leaves the field untouched.
- Returning or passing `this` exposes the receiver to other code.

## 14. Exercises

1. Explain what `this` refers to during `hall.setTarget(21)`.
2. In `setTarget(int target)`, what do `target` and `this.target` each name?
3. Predict the output of `Thermostat t = new Thermostat("lab", 10); t.cooler().warmer().warmer(); System.out.println(t.target());`.
4. Why does `setTargetBroken(25)` compile while leaving the field unchanged?
5. Rewrite `setTarget` so it does not need `this.`.
6. Why can `warmerThan` read `other.target`?
7. A constructor is `Book(String title) { title = title; }` and `title` is a non-final field. What is the field's value afterward?
8. Why is `this` never `null` inside an instance method body?

## 15. Exercise Solutions

1. The thermostat object that `hall` refers to when the call is evaluated.
2. `target` is the parameter. `this.target` is the receiver's field.
3. `11`. The calls go `10 → 9 → 10 → 11` on the same object.
4. Assigning a parameter to itself is legal Java. The simple name on the left is the parameter, so the field is skipped.
5. `void setTarget(int newTarget) { target = newTarget; }` — distinct names remove the shadowing.
6. The method is inside `Thermostat`, and private members are accessible throughout that class.
7. `null`, the default for a reference field, because the field was never written.
8. Java throws `NullPointerException` before entering the body if the target is `null`.

## 16. Interview Questions

1. What is `this`?
2. Can `this` be used in a static method?
3. What is field shadowing?
4. How does method chaining work?

## 17. Interview Question Solutions

1. A reference to the object on which the current instance method or constructor is running.
2. No. A static method has no current instance.
3. A parameter or local with the same name as a field takes over the simple name.
4. Each method returns a reference, often `this`, that becomes the next receiver.

## 18. Chapter Summary

- Instance methods run on a receiver named `this`.
- Unqualified field access usually implies `this`.
- Shadowing requires `this.field` to reach the field.
- Returning and passing `this` enable chaining and collaboration.
- `this` is read-only and absent from static contexts.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `this(...)` constructor calls | Chapter 04 (`04-constructors.md`) |
| `Outer.this` in inner classes | Chapter 07 |
| Builders that chain | Chapter 09 |

Next: Chapter 04 (`04-constructors.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §15.8.3 `this`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.8.3)
- [JLS §6.4.1 Shadowing](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.4.1)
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

- Performance → implicit and explicit `this` compile to the same access.
- Security → passing `this` is noted as an exposure trade-off.
- Internal behavior → the JVM stack slot for `this` belongs to Module 26.
- Language comparisons → `self` in other languages is outside this chapter.
