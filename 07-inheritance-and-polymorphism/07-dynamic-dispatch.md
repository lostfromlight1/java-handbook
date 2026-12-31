# Dynamic Dispatch

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 07 — Dynamic Dispatch  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/07-dynamic-dispatch/DispatchDemo.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. `javap -c DispatchBytes` was recorded on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Separate compile-time signature selection from runtime override selection.
- Trace an ordinary instance call from receiver evaluation to the override body.
- Explain why `super.method()` and a `private` method skip override lookup.
- Explain why a `static` call does not use the receiver object.
- Predict the order of argument evaluation and a `null` receiver failure.
- Read a simple `javap` listing that shows `invokevirtual`, `invokespecial`, and `invokestatic`, and label that listing as compiler output rather than JLS law.

## 2. Prerequisites

- [06-the-object-class.md](06-the-object-class.md) — overridden `equals` and `toString`
- [03-overriding-versus-overloading.md](03-overriding-versus-overloading.md) — overriding, hiding, and compile-time overload choice
- [02-super-and-constructor-chaining.md](02-super-and-constructor-chaining.md) — `super.method()` and overridable calls during construction
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — declared type versus runtime type

Refreshers used here:

- The declared type of a variable decides which calls the compiler allows.
- The runtime type is the class of the object the reference names.
- Overload resolution uses compile-time argument types.
- An overridden instance method follows the runtime type.
- A `static` method or a field follows the compile-time type.

## 3. Why This Concept Exists

Module 05 recorded the observable rule: `account.label()` can print different text because the object is a savings account. Chapter 03 stated when a method overrides another method. Callers still need the mechanism that connects those facts.

**Dynamic dispatch** is the runtime selection of an instance method body from the receiver object's class. The call site stays the same. The body can change with the object.

Without that mechanism, every helper would inspect types by hand. With it, a printer can call `account.label()` and receive the subclass text. The same mechanism also explains the exceptions: `super.label()` skips the subclass body, a `private` method is not overridden, and a `static` method never looks at the object.

## 4. Conceptual Explanation

### 4.1 Compile time chooses the signature

JLS §15.12 compiles a method call in steps. The compiler uses the compile-time type of the receiver, or the class named in the call, to find candidate methods. It then uses the compile-time types of the arguments to choose one signature. That chosen method is the **compile-time declaration**.

The compiler also records an invocation mode: `static`, `super`, `interface`, or ordinary instance (`virtual`). This chapter uses class types. Interface invocation is Module 08.

For `savings.label()` when `savings` has declared type `Account`, the compile-time declaration is `Account.label()`. The compiler does not replace that declaration with `SavingsAccount.label()` merely because the programmer knows the object is a savings account.

### 4.2 Runtime dispatch chooses the override

At run time, an ordinary instance call uses the runtime class of the receiver (JLS §15.12.4.4). If that class, or a superclass of that class, overrides the compile-time declaration, the override body runs.

The Verified program stored a plain account and a savings account in `Account` variables. It printed `plainLabel=Ada:125` and `savingsLabel=Lin:200:savings:10`. The helper `printLabel("helper", savings)` printed `helper=Lin:200:savings:10`. The parameter type is `Account`. The argument still names the savings object, so the override runs.

That is dynamic dispatch: the signature is known at compile time, and the body is selected from the object at run time.

### 4.3 A cast does not undo dispatch

`((Account) concrete).label()` printed `castLabel=Lin:200:savings:10`. The cast changes the declared type. The object is still a `SavingsAccount`, so the override still runs (JLS §8.4.8.1).

`super.label()` is the way to call the superclass body on the current object. `concrete.accountLabel()` printed `superLabel=Lin:200`.

### 4.4 super, private, static, and final calls

Not every method call uses override lookup.

| Call | What is selected |
|------|------------------|
| Ordinary instance call to an overridable method | Override from the receiver's runtime class |
| `super.method(...)` | The superclass method; the override is skipped; the receiver is still `this` |
| Call to a `private` method | That private method; no override search |
| `static` method | The method chosen from the compile-time class or declared type |
| `final` instance method | The one inherited body; there is no subclass override to find |

The Verified run printed `staticGreeting=account-desk` for `savings.greeting()` and `classGreeting=savings-desk` for `SavingsAccount.greeting()`. `stamped=account-stamp:Lin:200:savings:10` shows `Account.stampedLabel()` calling `Account`'s private `stamp()`, then calling the overridden `label()`.

A `final` instance method is still an instance call. A `null` receiver still fails. Arguments are still evaluated first. Chapter 04 already closed overriding of `final` methods.

### 4.5 Evaluation order and a null receiver

An instance call evaluates the receiver expression, then the arguments from left to right (JLS §15.12.4). If the receiver is `null`, the call throws `NullPointerException`. The method body does not start.

The Verified program set `missing` to `null` and called `missing.label(trace("arg"))`. The run printed `arg` and then `nullCall=NullPointerException`. The argument method ran. The null check happened afterward.

A `static` call written as `reference.staticMethod()` evaluates the reference and does not use it as a receiver. This chapter's null demo uses an instance method, where the null check applies.

### 4.6 Late binding of calls inside a method

When `Account.statement()` or `Account.label()` calls another instance method on `this`, that inner call is also dispatched. If `this` is a `SavingsAccount`, the subclass override can run even though the outer method is declared on `Account`.

Chapter 02 used that rule as a construction hazard. The mechanism is the same: the receiver of the inner call is the current object, and the runtime class selects the body.

### 4.7 Bytecode shows the invocation modes

The Java Virtual Machine Specification names invocation instructions. They are the usual bytecode form of the JLS modes. The JLS itself does not require a particular opcode. `javac` on this JDK produced the following listing.

File: [`examples/07-inheritance/07-dynamic-dispatch/DispatchBytes.java`](../examples/07-inheritance/07-dynamic-dispatch/DispatchBytes.java)

```bash
javac DispatchDemo.java DispatchBytes.java
javap -c DispatchBytes
```

**Verified `javap` excerpt:**

```text
  java.lang.String read(Account);
    Code:
       0: aload_1
       1: invokevirtual #7                  // Method Account.label:()Ljava/lang/String;
       4: areturn

  java.lang.String readSuper();
    Code:
       0: aload_0
       1: invokespecial #13                 // Method java/lang/Object.toString:()Ljava/lang/String;
       4: areturn

  java.lang.String readStatic();
    Code:
       0: invokestatic  #16                 // Method Account.greeting:()Ljava/lang/String;
       3: areturn
```

- `invokevirtual` is the ordinary instance call. The JVM selects the method from the runtime class of the receiver (JVMS §6.5 `invokevirtual`).
- `invokespecial` is used here for `super.toString()`. It is also used for constructors.
- `invokestatic` calls the static method. There is no receiver object on that instruction.

On Java 21, a private instance call is not required by the language to use one fixed opcode. Do not treat this listing as a rule that every private call is `invokespecial`. The listing shows what this `javac` emitted for these three methods.

`invokeinterface` is the interface form. Module 08 teaches interfaces. `invokedynamic` is a different call-site mechanism, deferred to Module 50.

### 4.8 Dispatch tables are a common implementation

JLS §15.12.4.4 describes dynamic lookup and then says the process is often implemented implicitly, for example with per-class method dispatch tables. That sentence allows an implementation. It does not define a table layout.

A conforming JVM must produce the JLS result. HotSpot may use tables, caches, or later optimization that turns a virtual call into a direct call, as long as the observable behavior stays the same, including a `NullPointerException` for a `null` receiver. This chapter does not require a particular HotSpot structure. Module 26 returns to JVM execution.

## 5. Mechanism and Execution Flow

For `printLabel("helper", savings)` when `savings` names a `SavingsAccount`:

1. The argument reference is copied into parameter `account` of declared type `Account`.
2. The compiler already chose `Account.label()`.
3. At run time, the receiver is the savings object.
4. Lookup starts at `SavingsAccount` and finds `SavingsAccount.label()`.
5. That body calls `super.label()`, which runs `Account.label()` without override search.
6. The savings body returns the combined text.

For `missing.label(trace("arg"))` when `missing` is `null`:

1. The receiver expression yields `null`.
2. `trace("arg")` runs and prints `arg`.
3. The instance call sees a null receiver and throws `NullPointerException`.

```mermaid
flowchart TD
  call["Instance call account.label()"] --> compile["Compile time: declared type chooses Account.label()"]
  compile --> eval["Run time: evaluate receiver and arguments"]
  eval --> nullCheck{"Is the receiver null?"}
  nullCheck -->|yes| npe["Throw NullPointerException"]
  nullCheck -->|no| runtime["Start at the receiver's runtime class"]
  runtime --> override{"Does that class override label()?"}
  override -->|yes| sub["Run the override"]
  override -->|no| inherit["Run the inherited body"]
```

Compile time chooses `label()`. Run time chooses the body from the object, unless the call is `super`, `private`, or `static`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Dynamic dispatch** | Runtime selection of an instance method body from the receiver's class |
| **Compile-time declaration** | The method signature chosen by the compiler |
| **Invocation mode** | How the call is classified: static, super, interface, or ordinary instance |
| **Receiver** | The object an instance method runs on |
| **`invokevirtual`** | JVM instruction for an ordinary instance call |
| **`invokespecial`** | JVM instruction used for `super` calls and constructors |
| **`invokestatic`** | JVM instruction for a static call |

## 7. Syntax and Language Rules

- The compiler selects a signature from the compile-time receiver type and argument types (JLS §15.12).
- An ordinary instance call selects the override from the receiver's runtime class (JLS §15.12.4.4).
- `super.method(...)` skips override lookup.
- A `private` method is not overridden.
- A `static` call does not dispatch on an object.
- A `null` instance receiver throws `NullPointerException` after arguments are evaluated.
- A superclass cast does not select the superclass override body.
- `invokedynamic` is Module 50. Interface dispatch details are Module 08.

## 8. Step-by-Step Examples

### 8.1 One helper, two runtime types (Illustrative)

```java
static void printLabel(Account account) {
    System.out.println(account.label());
}
```

The helper contains one call. A checking object and a savings object can print different labels.

### 8.2 Super skips the override (Illustrative)

```java
String accountLabel() {
    return super.label();
}
```

The receiver is still the savings object. The body comes from `Account`.

### 8.3 Verified program

File: [`examples/07-inheritance/07-dynamic-dispatch/DispatchDemo.java`](../examples/07-inheritance/07-dynamic-dispatch/DispatchDemo.java)

```bash
javac DispatchDemo.java
java DispatchDemo
```

**Verified output:**

```text
-- virtual dispatch --
plainLabel=Ada:125
savingsLabel=Lin:200:savings:10
helper=Lin:200:savings:10
-- super and cast --
superLabel=Lin:200
castLabel=Lin:200:savings:10
-- not virtual --
staticGreeting=account-desk
classGreeting=savings-desk
stamped=account-stamp:Lin:200:savings:10
-- null receiver --
arg
nullCall=NullPointerException
```

- `savingsLabel` and `helper` show dispatch through an `Account` type.
- `castLabel` shows that a cast does not recover `Account.label()`.
- `staticGreeting` follows the declared type.
- `stamped` keeps the private stamp and the overridden label.
- `arg` prints before the null failure.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Using the variable's declared type to choose an override body | Runtime dispatch uses the object | Read the runtime class for ordinary instance calls |
| Casting to `Account` to call `Account.label()` | The override still runs | Call `super.label()` from the subclass when the superclass body is needed |
| Expecting `savings.greeting()` to use `SavingsAccount.greeting()` | Static selection uses the declared type | Call `SavingsAccount.greeting()` |
| Expecting a subclass method to replace a private superclass method | Private methods are not overridden | Override an inherited method |
| Assuming a null instance call skips argument evaluation | Arguments are evaluated first | Keep argument methods safe, and check null before the call when needed |
| Treating a `javap` opcode as JLS law | The JLS specifies lookup results; opcodes are the JVM/compiler form | Use the listing as evidence of one compiler's output |

## 10. Edge Cases and Limitations

- If no override exists, lookup continues to the superclass that declares or inherits the compile-time method.
- An abstract method has no body of its own. A concrete receiver class must supply the body, as Chapter 05 taught.
- Interface calls use the same idea with extra interface rules. Module 08 teaches them.
- Bridge methods can appear in generic overrides. Module 13 teaches bridges.
- A JVM may optimize a virtual call. The optimized code must preserve the JLS result.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Call an overridable instance method | One call site can use subclass behavior | The body depends on the runtime type |
| Call `super.method()` | Reuses the superclass body | The subclass must choose that path explicitly |
| Make a method `private`, `static`, or `final` | Dispatch cannot replace it | Subclasses cannot specialize that operation |
| Inspect types in the caller | The caller sees every case | Adding a subclass forces caller edits |

Prefer dispatch when the operation belongs to the object. Prefer a closed method when every subclass must keep one body.

## 12. Real-World Use Cases

A statement loop calls `account.label()` for every account. Each subclass supplies its label.

A test stores a service subclass in a superclass variable and relies on dispatch to run the test double's override.

A template method on an abstract class calls `kind()`, and dispatch selects the subclass `kind()`.

Logging calls `toString()` on an `Object` reference. Dispatch selects the subclass text form.

## 13. Revision and Mastery

- Compile time chooses the signature. Runtime dispatch chooses an overridable instance body.
- The receiver's runtime class is the starting point of override lookup.
- `super`, `private`, and `static` calls do not use that override search.
- A cast does not undo an override.
- A null instance receiver fails after arguments are evaluated.
- `invokevirtual`, `invokespecial`, and `invokestatic` are the usual bytecode forms of those modes.
- Dispatch tables are a permitted implementation, not a second language rule.

## 14. Exercises

1. For `Account savings = new SavingsAccount(...)`, which type chooses the compile-time declaration of `savings.label()`, and which type chooses the body?
2. Why did `helper=Lin:200:savings:10` use the savings label?
3. Why does `((Account) concrete).label()` still print the savings label?
4. Why does `savings.greeting()` print `account-desk`?
5. Why does `stampedLabel()` keep `account-stamp`?
6. Why did the null demo print `arg` before `NullPointerException`?
7. What does `invokevirtual` do for `account.label()`?
8. Why is a vtable not required knowledge for using dispatch correctly?

## 15. Exercise Solutions

1. The declared type `Account` chooses `Account.label()`. The runtime class `SavingsAccount` chooses the override body.
2. The helper parameter has declared type `Account`, but the argument names the savings object. Dispatch uses that object.
3. The cast changes the declared type. The object is still a `SavingsAccount`, so the override runs.
4. `greeting()` is static. Selection uses the declared type `Account`.
5. `stamp()` is private on `Account`. The subclass method of the same name does not override it. `label()` is still dispatched.
6. Arguments are evaluated before the null receiver check. `trace("arg")` ran, then the instance call failed.
7. It performs an ordinary instance call. The JVM selects the method from the runtime class of the receiver.
8. The language rule is the lookup result. A table is one way a JVM may implement that result. The observable rule is enough to predict the body.

## 16. Interview Questions

1. What is dynamic dispatch?
2. What does the compiler decide, and what does the runtime decide?
3. How does `super.method()` differ from an ordinary call?
4. Why does a null instance call throw `NullPointerException` after argument evaluation?
5. What is the difference between `invokevirtual` and `invokestatic`?

## 17. Interview Question Solutions

1. Runtime selection of an instance method body from the receiver object's class.
2. The compiler chooses the signature and invocation mode. For an ordinary instance call, the runtime chooses the override from the receiver's class.
3. `super.method()` skips override lookup and runs the superclass method on the current object. An ordinary call can run a subclass override.
4. The language evaluates the receiver and the arguments first. Only then does an instance call require a non-null receiver.
5. `invokevirtual` is an instance call with a receiver. `invokestatic` calls a static method and has no receiver object.

## 18. Chapter Summary

- Dynamic dispatch selects an override from the receiver's runtime class.
- The compiler still chooses the signature.
- `super`, `private`, and `static` calls follow different selection rules.
- A null instance receiver fails after arguments run.
- Bytecode instructions show those modes. The JLS result is the language rule.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Subclass contracts | [Chapter 08](08-liskov-substitution.md) |
| Interface dispatch and default methods | Module 08 |
| Bridge methods | Module 13 |
| JVM execution and optimization | Module 26 |
| `invokedynamic` | Module 50 |

Next: [Chapter 08](08-liskov-substitution.md).

## 20. References and Further Reading

- [JLS Java SE 21, §15.12 Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12)
- [JLS §15.12.4 Run-Time Evaluation of Method Invocation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4)
- [JVMS §6.5 `invokevirtual`](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-6.html#jvms-6.5.invokevirtual)
- [Module 05 Chapter 08 — Polymorphism Introduction](../05-object-oriented-programming/08-polymorphism-introduction.md)
- [Module 07 index](README.md)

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

- Performance → dispatch cost and inlining policy are implementation topics for Module 26.
- Security → no trust boundary is introduced by dispatch itself.
- Internal behavior → HotSpot vtables and inline caches are named only as permitted implementations.
- Language comparisons → dispatch in other languages is outside this chapter.
