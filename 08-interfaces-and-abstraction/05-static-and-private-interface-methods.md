# Static and Private Interface Methods

> **Status:** Completed  
> **Module:** 08 — Interfaces and Abstraction  
> **Chapter:** 05 — Static and Private Interface Methods  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/08-interfaces/05-static-and-private-interface-methods/StaticPrivateMethods.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a `static` method on an interface and call it on the interface name.
- Explain why implementors do not inherit static interface methods.
- Declare a `private` interface method and use it to share code inside the interface.
- Distinguish private instance helpers from private static helpers.
- Predict the compile errors for calling a static interface method on an instance and for calling a private helper from an implementor.

## 2. Prerequisites

- [04-default-methods.md](04-default-methods.md) — default methods and interface bodies
- [02-declaring-and-implementing-interfaces.md](02-declaring-and-implementing-interfaces.md) — public interface methods and constants
- [../06-classes-and-objects/06-static-members.md](../06-classes-and-objects/06-static-members.md) — static methods belong to the type, not to one object

Refreshers used here:

- A default method is a public instance method with a body.
- A static method is called on the type name and has no receiver.
- A private method is visible only inside the type that declares it.
- Interface fields are constants.

## 3. Why This Concept Exists

Default methods let an interface carry behavior. Two default methods may need the same formatting step. Putting that step on every implementor would duplicate it. Making the step public would add an operation callers never asked for.

Java 8 added `static` interface methods so a helper can live on the contract type. Java 9 added `private` interface methods so default and static methods can share code without publishing that helper.

The design split is:

- public contract methods for callers
- default bodies for inherited behavior
- static helpers for type-level operations
- private helpers for code that belongs inside the interface

## 4. Conceptual Explanation

### 4.1 A static interface method belongs to the interface

```java
interface Payable {
    static String currency() {
        return "USD";
    }
}
```

`Payable.currency()` is a static helper. The Verified program printed `currency=USD`. A static interface method is implicitly `public` unless declared `private`. This chapter's public static helpers use the short form without writing `public`.

A static method has no receiver. It cannot call instance methods such as `kind()` unless it first receives an object.

### 4.2 Implementors do not inherit static interface methods

`CardPayment` implements `Payable`. It does not inherit `currency()`. A caller writes `Payable.currency()`, not `card.currency()`.

`BrokenCallStaticOnInstance.java` wrote `card.currency()`. The compile failed with `illegal static interface method call` and `the receiver expression should be replaced with the type qualifier 'Payable'`.

Interface static methods are stricter than class static methods. Module 04 showed that a class static method may be called through an instance. `card.currency()` does not compile. Write `Payable.currency()`.

An implementing class may declare its own instance `currency()`. That method is a separate class method. It does not override the interface static method, because static methods are not overridden.

### 4.3 Static factories can live on the contract

```java
static Payable card(String owner, int cents) {
    return new CardPayment(owner, cents);
}
```

`Payable.card("Ada", 250)` returns a `Payable` whose object is a `CardPayment`. The Verified program printed `cardKind=card:Ada`. Callers that only need the contract never name `CardPayment`.

This is a small factory. It is not dependency injection. The method still chooses one concrete class. Chapter 09 returns to API design.

### 4.4 Private interface methods share code inside the interface

```java
default String receipt() {
    return format(kind(), amount());
}
default String auditLine() {
    return "audit:" + format(kind(), amount());
}
private String format(String kind, int amount) {
    return kind + ":" + amount + ":" + currency();
}
```

`format` is private. `receipt()` and `auditLine()` both use it. Callers see the public default methods. They do not see `format`.

The Verified program printed `cashReceipt=cash:Lin:80:USD` and `cashAudit=audit:cash:Lin:80:USD`. Both lines used the private helper.

A private interface method must have a body. `BrokenPrivateWithoutBody.java` failed with `missing method body, or declare abstract`. A private method cannot be abstract, because no implementor could supply the body.

### 4.5 Private helpers are not inherited

`BrokenCallPrivateHelper.java` overrode `receipt()` on `CardPayment` and called `format(...)`. The compile failed with `cannot find symbol` for `method format(String,int)` in `CardPayment`. The private interface method is not a member of the implementing class.

If an implementor needs the same formatting, it must write its own helper or call a public contract method.

### 4.6 Private static helpers

A private method may also be `static`:

```java
private static String stamp(String text) {
    return "pay:" + text;
}
```

A private static helper has no receiver. Other static methods and default methods on the same interface may call it. It is still hidden from implementors and callers.

Use a private instance method when the helper needs the receiver. Use a private static method when the helper needs only its arguments and interface constants.

### 4.7 Member roles

| Member | Visible to callers | Inherited by implementors | Has a receiver |
|--------|--------------------|---------------------------|----------------|
| Abstract method | Yes | Must be implemented | Yes |
| Default method | Yes | Yes, unless overridden | Yes |
| Public static method | Yes, on the interface name | No | No |
| Private method | No | No | Yes, unless `static` |
| Constant field | Yes | The constant is accessible; it is not instance state | No |

## 5. Mechanism and Execution Flow

For `Payable card = Payable.card("Ada", 250); card.receipt();`:

1. `Payable.card` runs as a static method on the interface.
2. It constructs a `CardPayment` and returns it as a `Payable`.
3. `card.receipt()` dispatches to the default `receipt()` because `CardPayment` does not override it.
4. The default calls the private `format` method on the same interface.
5. `format` calls `kind()`, `amount()`, and `Payable.currency()`.
6. The default returns `card:Ada:250:USD`.

```mermaid
flowchart TD
  factory["Payable.card(...)"] --> object["CardPayment object as Payable"]
  object --> receipt["default receipt()"]
  receipt --> helper["private format(...)"]
  helper --> result["kind:amount:currency"]
```

The static call never uses the later receiver. The default call does. The private helper is reachable only from methods of `Payable`.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Static interface method** | Method declared `static` on an interface; called on the interface name |
| **Private interface method** | Method declared `private` on an interface; visible only inside that interface |
| **Factory method** | Static method that constructs and returns an object |
| **Helper** | Method that supports other methods and is not part of the caller contract |

## 7. Syntax and Language Rules

- `static ReturnType name(...) { ... }` on an interface declares a static method (JLS §9.4).
- Call a static interface method with `InterfaceName.method(...)`.
- Implementors do not inherit static interface methods.
- A static interface method is not overridden by an implementor method of the same signature.
- `private ReturnType name(...) { ... }` declares a private instance helper (Java 9+).
- `private static ReturnType name(...) { ... }` declares a private static helper.
- A private interface method must have a body.
- Default methods and other interface methods may call private helpers of the same interface.
- Static interface methods arrived in Java 8. Private interface methods arrived in Java 9.

## 8. Step-by-Step Examples

### 8.1 Call a static helper (Illustrative)

```java
System.out.println(Payable.currency());
Payable card = Payable.card("Ada", 250);
```

Both calls use the interface name. `card.currency()` is illegal.

### 8.2 Share a private helper (Illustrative)

```java
default String receipt() {
    return format(kind(), amount());
}
private String format(String kind, int amount) {
    return kind + ":" + amount;
}
```

`receipt()` is public. `format` stays inside the interface.

### 8.3 Verified program

File: [`examples/08-interfaces/05-static-and-private-interface-methods/StaticPrivateMethods.java`](../examples/08-interfaces/05-static-and-private-interface-methods/StaticPrivateMethods.java)

```bash
javac StaticPrivateMethods.java
java StaticPrivateMethods
```

**Verified output:**

```text
-- static helper --
cardKind=card:Ada
cardReceipt=card:Ada:250:USD
currency=USD
-- default uses private helper --
cashReceipt=cash:Lin:80:USD
cashAudit=audit:cash:Lin:80:USD
```

- `Payable.card` constructs a card payment.
- `Payable.currency()` returns the constant through a static helper.
- `receipt()` and `auditLine()` share the private `format` method.

### 8.4 Compile-fail demonstrations

File: [`examples/08-interfaces/05-static-and-private-interface-methods/BrokenCallStaticOnInstance.java`](../examples/08-interfaces/05-static-and-private-interface-methods/BrokenCallStaticOnInstance.java)

**Verified `javac` result:**

```text
BrokenCallStaticOnInstance.java:11: error: illegal static interface method call
        System.out.println(card.currency());
                                        ^
  the receiver expression should be replaced with the type qualifier 'Payable'
1 error
```

File: [`examples/08-interfaces/05-static-and-private-interface-methods/BrokenCallPrivateHelper.java`](../examples/08-interfaces/05-static-and-private-interface-methods/BrokenCallPrivateHelper.java)

**Verified `javac` result:**

```text
BrokenCallPrivateHelper.java:45: error: cannot find symbol
        return format(kind(), amount());
               ^
  symbol:   method format(String,int)
  location: class CardPayment
1 error
```

File: [`examples/08-interfaces/05-static-and-private-interface-methods/BrokenPrivateWithoutBody.java`](../examples/08-interfaces/05-static-and-private-interface-methods/BrokenPrivateWithoutBody.java)

**Verified `javac` result:**

```text
BrokenPrivateWithoutBody.java:13: error: missing method body, or declare abstract
    private String format(String kind, int amount);
                   ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Repair |
|---------|--------------|--------|
| Calling `card.currency()` for a static interface method | Static interface methods are not instance methods | Write `Payable.currency()` |
| Expecting an implementor to inherit a static helper | Static interface methods are not inherited | Call the helper on the interface name |
| Calling a private interface helper from an implementor | Private methods are not inherited | Use a public contract method, or write a class helper |
| Declaring a private interface method with no body | Private methods cannot be abstract | Add the body |
| Putting caller operations in private methods | Callers cannot see private methods | Keep the public contract on public methods |

## 10. Edge Cases and Limitations

- A static interface method can be `private`. Then even `Payable.helper()` from outside the interface is illegal.
- An interface cannot declare both a static `currency()` and an instance `currency()`. Those methods have override-equivalent signatures. An implementing class may still declare its own instance `currency()` beside the interface's static helper. Prefer distinct names so callers are not surprised.
- Private interface methods arrived after default methods. Older Java 8 interfaces used public helpers or duplicated code.
- A static factory on an interface still couples that interface to the concrete class it constructs, unless the factory is moved elsewhere.

## 11. Design Trade-offs

| Choice | Gain | Cost |
|--------|------|------|
| Static helper on the interface | Callers find the helper next to the contract | The interface gains type-level operations |
| Private helper | Default methods share code without a public extra operation | Implementors cannot reuse that helper |
| Static factory on the interface | Callers can obtain a default implementor without naming the class | The interface now knows a concrete class |
| Separate utility class | The contract stays a list of instance operations | Callers must know a second type |

Prefer a static interface method for a helper that belongs to the contract type. Prefer a private method for code that only the interface body should use.

## 12. Real-World Use Cases

A payment interface publishes `Payable.currency()` and `Payable.card(...)`.

Two default methods share a private `format` helper so receipt lines stay consistent.

A library hides a private static validation helper used by several static factories on the same interface.

## 13. Revision and Mastery

- Static interface methods belong to the interface and are called on the interface name.
- Implementors do not inherit them.
- Private interface methods share code inside the interface.
- Private helpers are not visible to implementors.
- Private methods must have bodies.

## 14. Exercises

1. How does a caller invoke `Payable.currency()`?
2. Why did `card.currency()` fail?
3. Why can `receipt()` call `format` while `CardPayment` cannot?
4. Why must a private interface method have a body?
5. When should a private helper be `static`?
6. Does an implementor method named `currency()` override `Payable.currency()`?
7. What did `Payable.card` return in the Verified program?
8. Why might a public static factory on an interface be a design cost?

## 15. Exercise Solutions

1. `Payable.currency()`.
2. `currency()` is a static interface method. The call needs the type qualifier `Payable`.
3. `format` is private to `Payable`. Interface methods of `Payable` may call it. `CardPayment` does not inherit it.
4. No implementor can supply a private body. The declaring interface must provide it.
5. When the helper needs no receiver and uses only arguments and constants.
6. No. Static methods are not overridden. The class method is a separate method.
7. A `CardPayment` object, viewed as a `Payable`.
8. The interface becomes coupled to one concrete class.

## 16. Interview Questions

1. How do you call a static interface method?
2. Do implementing classes inherit static interface methods?
3. Why were private interface methods added?
4. Can a private interface method be abstract?
5. Can a default method call a private method on the same interface?

## 17. Interview Question Solutions

1. On the interface name, such as `Payable.currency()`.
2. No.
3. So default and static interface methods could share code without publishing extra public methods.
4. No. It must have a body.
5. Yes.

## 18. Chapter Summary

- Static interface methods are type-level helpers.
- Private interface methods hide shared code.
- Implementors inherit neither static nor private interface methods.
- Default methods can use private helpers to stay small.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Functional interfaces | Chapter 06 (`06-functional-interfaces-introduction.md`) |
| Marker interfaces | Chapter 07 |
| API design with interfaces | Chapter 09 |

Next: [Chapter 06 — Functional Interfaces Introduction](06-functional-interfaces-introduction.md).

## 20. References and Further Reading

- [JLS Java SE 21, §9.4 Method Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4)
- [JLS §15.12 Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12)
- [Module 08 Chapter 04 — Default Methods](04-default-methods.md)
- [Module 06 Chapter 06 — Static Members](../06-classes-and-objects/06-static-members.md)
- [Module 08 index](README.md)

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

- Performance → helper placement is a design topic, not a timing topic.
- Security → private helpers hide code; a full security model is outside this chapter.
- Internal behavior → how the JVM represents interface static methods belongs to later JVM chapters.
- Language comparisons → static helpers in other languages are outside this chapter.
