# Final Classes and Methods

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 04 — Final Classes and Methods  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/04-final-classes-and-methods/FinalExtension.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare a `final` class and explain that it cannot be subclassed.
- Declare a `final` method and explain that a subclass cannot override or hide it.
- Leave a class open while closing one method, and predict which calls still follow the runtime type.
- Choose when to close extension, and when an open class is the better design.
- Recognize library types such as `String` that are already `final`.
- Keep `final` classes, `final` methods, and `final` variables as separate rules.

## 2. Prerequisites

- [03-overriding-versus-overloading.md](03-overriding-versus-overloading.md) — overriding, hiding, and the `final` override ban
- [01-extends-and-subclassing.md](01-extends-and-subclassing.md) — `extends` and the ban on extending a `final` class
- [../02-java-fundamentals/10-final-and-constants.md](../02-java-fundamentals/10-final-and-constants.md) — `final` variables and fields
- [../06-classes-and-objects/09-immutability.md](../06-classes-and-objects/09-immutability.md) — closing a class so a subclass cannot break an invariant

Refreshers used here:

- A `final` variable is assigned once. A `final` field still holds one value or one reference after construction.
- A subclass inherits accessible members and can override an open instance method.
- `private` methods are not inherited, so a subclass cannot override them.
- An immutable class keeps its observable state fixed after construction. A subclass that overrides methods can break that guarantee unless extension is closed.

## 3. Why This Concept Exists

Inheritance lets a subclass replace behavior. That is useful when the superclass was written to be specialized. It is a problem when every object of the type must keep one definition.

`String` stores characters and publishes operations such as `length()` and `substring(...)`. If any programmer could subclass `String` and change those operations, every API that accepted a `String` would have to wonder which implementation it received. Java therefore declares `String` as a `final` class.

A class can also stay open and still protect one operation. `Account.statement()` can promise a fixed wrapper around `label()`. Subclasses may still specialize `label()`. They may not replace `statement()` itself.

`final` on a class or a method is the language tool for that closed definition. Module 02 used `final` for variables. This chapter uses the same keyword for types and methods.

## 4. Conceptual Explanation

### 4.1 A final class cannot be subclassed

A class declared `final` is complete. No other class may name it after `extends` (JLS §8.1.1.2).

```java
final class ClosedToken {
    String value() {
        return "token";
    }
}
```

`BrokenExtendFinalClass.java` tried `class FancyToken extends ClosedToken` and failed with `cannot inherit from final ClosedToken`.

Because a `final` class has no subclasses, its methods are never overridden (JLS §8.1.1.2). The methods do not each need the `final` modifier for that guarantee. The class already closed the hierarchy.

The Verified program constructed `ClosedToken` directly. It printed `token=pay-17` and `tokenText=ClosedToken(pay-17)`. Callers use the class itself. There is no subclass form.

`java.lang.String` is `final`. `BrokenExtendString.java` failed with `cannot inherit from final String`. Other library classes are `final` for the same reason: the published behavior is the whole type.

### 4.2 A final method cannot be overridden or hidden

A method declared `final` may still be inherited. A subclass may call it. A subclass may not declare a method that overrides or hides it (JLS §8.4.3.3).

```java
class Account {
    final String id() {
        return owner + "#" + cents;
    }
}
```

`BrokenOverrideFinalMethod.java` tried to override `id()` and failed with `overridden method is final`.

The same ban applies to `static` methods. A `final` static method cannot be hidden. `BrokenHideFinalStatic.java` failed with `overridden method is static,final`. The compiler's wording says `override` even though a static method is hidden rather than overridden. The rule is the same: the subclass declaration is illegal.

The Verified run stored a `SavingsAccount` in an `Account` variable. `savings.id()` printed `savingsId=Lin#200`. The object was a savings account. The method body was still `Account.id()`, because that method is `final`.

### 4.3 An open class can mix closed and open methods

`Account` in the Verified program is not `final`. `SavingsAccount` extends it. Two methods are `final`: `id()` and `statement()`. One method is open: `label()`.

The run printed:

- `plainLabel=Ada:125`
- `savingsLabel=Lin:200:savings:10`
- `plainStatement=statement:Ada:125`
- `savingsStatement=statement:Lin:200:savings:10`

`statement()` is `final`, so every account uses `Account.statement()`. That method calls `label()`. The `label()` call is an ordinary instance call, so a savings object still uses `SavingsAccount.label()`. Closing the wrapper does not freeze every method the wrapper calls.

This split is the usual reason to mark one method `final` on an open class: the superclass keeps an algorithm, and subclasses customize a named step. Chapter 05 uses that pattern with abstract classes and calls it a template method. The local rule is enough here: a `final` method can call an overridable method, and the overridable call still follows the runtime type.

### 4.4 Private methods and methods of a final class already cannot be overridden

JLS §8.4.3.3: a `private` method, and every method declared immediately within a `final` class, behaves as if it were `final`, because it is impossible to override it.

A `private` method is not inherited. A subclass method with the same signature is a new method, as Chapter 03 taught. Adding `final` to a `private` method does not change that inheritance rule.

A method of a `final` class can omit `final` and still be closed to overriding, because no subclass exists. Writing `final` on those methods is optional and can document intent. The class modifier is the rule that closes extension.

### 4.5 Final classes and abstract classes cannot be combined

Chapter 05 teaches abstract classes: a class that may be incomplete and cannot be instantiated with `new`. An abstract class needs a subclass to complete it. A `final` class forbids subclasses. Java therefore rejects a class declared both `final` and `abstract`.

`BrokenFinalAndAbstract.java` failed with `illegal combination of modifiers: abstract and final`.

The local fact needed now is the modifier conflict. Chapter 05 explains abstract classes in full.

### 4.6 Final variables, final methods, and final classes are different rules

| Declaration | What `final` freezes |
|-------------|----------------------|
| `final int cents` | The variable is assigned once |
| `final String id()` | Subclasses cannot override or hide the method |
| `final class ClosedToken` | No class may extend `ClosedToken` |

A `final` field does not make a class `final`. A class with `final` fields can still be subclassed unless the class itself is `final`. A `final` class can still have non-`final` fields and mutable state. `final` on the class closes subclassing. It does not by itself make objects immutable.

Module 06's immutability recipe used a `final` class as one way to stop a subclass from overriding methods with mutable behavior. The other parts of that recipe, `private` fields and no mutators, still matter.

### 4.7 When to close extension

Close a class with `final` when the type's definition should stay exactly as published:

- The class has an invariant that a subclass override could break.
- Callers should rely on one implementation, as with `String`.
- The class is a small value or token, and specialization by inheritance is not part of the design.
- The class is immutable, and a subclass must not replace equality, copying, or accessors.

Leave a class open when subclasses are part of the design:

- Several kinds share state and differ in one operation, such as `Account` and `SavingsAccount`.
- A framework expects application classes to extend a base type.
- Tests or later modules need a specialized subclass.

Mark a method `final` on an open class when that method's body is part of the published contract, even though other methods remain overridable. `statement()` in the Verified program is that case.

Closing extension has a cost. A later requirement that needed a subclass now needs composition, a new type, or a change to the closed class. Chapter 09 introduces sealed classes, which allow a fixed list of subclasses instead of either "any subclass" or "no subclass". Module 15 deepens sealed types. Composition, the has-a alternative, is Module 09.

### 4.8 Inlining is permitted, and it is not a design rule

JLS §8.4.3.3 allows a machine-code generator or optimizer to inline a `final` method, replacing the call with the method body, while preserving the call's semantics. If the receiver is `null`, a `NullPointerException` must still be thrown, and arguments must still be evaluated in order.

That permission is a language guarantee about preserved behavior. It is not a promise that a particular JVM always inlines `final` methods, and it is not a reason to mark methods `final` for speed. This handbook targets Java 21 language rules. Whether HotSpot inlines a given call is an implementation choice. Use `final` to close a definition. Measure performance separately if it matters.

## 5. Mechanism and Execution Flow

For `new SavingsAccount("Lin", 200, 10)` stored in an `Account` variable:

1. Construction follows Chapter 02: `Account` initializes, then `SavingsAccount`.
2. `id()` is `final`, so the compiler and runtime use `Account.id()`.
3. `label()` is open, so the runtime type `SavingsAccount` selects `SavingsAccount.label()`.
4. `statement()` is `final`, so `Account.statement()` runs.
5. Inside `statement()`, `label()` is called again on the same object, so the savings label appears inside the statement text.

For `new ClosedToken("pay-17")`:

1. Only `ClosedToken` can be constructed. No subclass constructor exists.
2. `value()` and `toString()` run on `ClosedToken`.
3. A later `extends ClosedToken` declaration fails at compile time, before any such subclass object can be created.

```mermaid
flowchart TD
  decl["Read the declaration"] --> classFinal{"Is the class final?"}
  classFinal -->|yes| noSub["No subclass can be declared"]
  classFinal -->|no| methodFinal{"Is the method final?"}
  methodFinal -->|yes| keepBody["Subclass inherits the method and cannot replace it"]
  methodFinal -->|no| openMethod["Subclass may override an instance method or hide a static method"]
  keepBody --> callOpen["A final method may still call an open method"]
  callOpen --> runtime["That open call follows the runtime type"]
```

Read the class modifier first. Then read the method modifier. A closed method can still call an open method on the same object.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`final` class** | Class that cannot be subclassed |
| **`final` method** | Method that a subclass cannot override or hide |
| **Closed extension** | Design in which further subclasses are forbidden |
| **Open method** | Inherited method that a subclass may override or hide |
| **Inlining** | Implementation technique that may copy a method body to a call site while preserving the call's semantics |

## 7. Syntax and Language Rules

- `final class Name` cannot be extended (JLS §8.1.1.2).
- A `final` class cannot also be `abstract` (JLS §8.1.1.2).
- `final` on a method prevents overriding and hiding (JLS §8.4.3.3).
- Methods of a `final` class, and `private` methods, already cannot be overridden.
- A `final` method on an open class is inherited and can call overridable methods.
- `final` on a variable is the assignment rule from Module 02. It does not close a class.
- Sealed classes, which permit a fixed set of subclasses, are Chapter 09.

## 8. Step-by-Step Examples

### 8.1 Close a whole class (Illustrative)

```java
final class ClosedToken {
    private final String value;

    ClosedToken(String value) {
        this.value = value;
    }

    String value() {
        return value;
    }
}
```

Callers construct `ClosedToken`. They cannot write `class FancyToken extends ClosedToken`.

### 8.2 Close one method on an open class (Illustrative)

```java
class Account {
    final String statement() {
        return "statement:" + label();
    }

    String label() {
        return owner + ":" + cents;
    }
}
```

A subclass may override `label()`. It may not override `statement()`. The statement text still includes the subclass label.

### 8.3 Verified program

File: [`examples/07-inheritance/04-final-classes-and-methods/FinalExtension.java`](../examples/07-inheritance/04-final-classes-and-methods/FinalExtension.java)

```bash
javac FinalExtension.java
java FinalExtension
```

**Verified output:**

```text
-- open class, mixed methods --
plainId=Ada#125
savingsId=Lin#200
plainLabel=Ada:125
savingsLabel=Lin:200:savings:10
plainStatement=statement:Ada:125
savingsStatement=statement:Lin:200:savings:10
-- final class --
token=pay-17
tokenText=ClosedToken(pay-17)
```

- `plainId` and `savingsId` both use `Account.id()`.
- `savingsLabel` uses the override.
- `savingsStatement` uses the final wrapper and the overridden label.
- `ClosedToken` is used directly. The program never declares a subclass of it.

### 8.4 Compile-fail demonstrations

File: [`examples/07-inheritance/04-final-classes-and-methods/BrokenExtendFinalClass.java`](../examples/07-inheritance/04-final-classes-and-methods/BrokenExtendFinalClass.java)

**Verified `javac` result:**

```text
BrokenExtendFinalClass.java:17: error: cannot inherit from final ClosedToken
class FancyToken extends ClosedToken {
                         ^
1 error
```

File: [`examples/07-inheritance/04-final-classes-and-methods/BrokenOverrideFinalMethod.java`](../examples/07-inheritance/04-final-classes-and-methods/BrokenOverrideFinalMethod.java)

**Verified `javac` result:**

```text
BrokenOverrideFinalMethod.java:20: error: id() in SavingsAccount cannot override id() in Account
    String id() {
           ^
  overridden method is final
1 error
```

File: [`examples/07-inheritance/04-final-classes-and-methods/BrokenHideFinalStatic.java`](../examples/07-inheritance/04-final-classes-and-methods/BrokenHideFinalStatic.java)

**Verified `javac` result:**

```text
BrokenHideFinalStatic.java:18: error: bankName() in SavingsAccount cannot override bankName() in Account
    static String bankName() {
                  ^
  overridden method is static,final
1 error
```

File: [`examples/07-inheritance/04-final-classes-and-methods/BrokenFinalAndAbstract.java`](../examples/07-inheritance/04-final-classes-and-methods/BrokenFinalAndAbstract.java)

**Verified `javac` result:**

```text
BrokenFinalAndAbstract.java:12: error: illegal combination of modifiers: abstract and final
final abstract class BrokenFinalAndAbstract {
               ^
1 error
```

File: [`examples/07-inheritance/04-final-classes-and-methods/BrokenExtendString.java`](../examples/07-inheritance/04-final-classes-and-methods/BrokenExtendString.java)

**Verified `javac` result:**

```text
BrokenExtendString.java:12: error: cannot inherit from final String
class FancyText extends String {
                        ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Extending `String` or another `final` library class | The API closed the type | Compose a new class that holds a `String` |
| Overriding a `final` method on an open class | The method body is closed | Override an open method, or change the superclass if the design allows it |
| Marking the class `final` when only one method must stay fixed | Subclasses that the design needs become illegal | Mark that method `final` and leave the class open |
| Expecting `final` fields to forbid subclasses | Field `final` is an assignment rule | Declare the class `final` when subclassing must stop |
| Expecting a `final` class to make objects immutable | The class can still have mutable fields and mutators | Apply the Module 06 immutability recipe as well |
| Marking methods `final` only to chase inlining | The JLS permits inlining and does not require a particular JVM to do it | Use `final` to close behavior |
| Declaring a class both `final` and `abstract` | One modifier forbids subclasses and the other requires them | Choose one design |

## 10. Edge Cases and Limitations

- A `final` class can still extend a non-`final` superclass. `final` stops further subclassing of that class. It does not erase the superclass.
- A `final` method can be overloaded. `final String id()` and `String id(String prefix)` are different signatures. Only the matching signature is closed.
- Constructors are not overridden, so `final` is not used on constructors.
- Interfaces are not declared `final`. An interface can be `sealed`, which Chapter 09 introduces.
- Records are implicitly `final`. Module 15 teaches records.
- Enum classes cannot be subclassed by application code. Module 15 teaches enums.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| `final` class | One published definition; callers need not fear subclass overrides | Later specialization cannot use inheritance |
| Open class | Subclasses can specialize behavior | Every overridable method is part of the extension contract |
| `final` method on an open class | One algorithm stays fixed | Subclasses cannot adapt that method |
| Open method called from a `final` method | Subclasses customize a step | The `final` method's result can still vary with the runtime type |

Prefer `final` when the type is a finished value or a published invariant. Prefer an open class when the handbook's account hierarchy is the model: shared state, specialized labels. Prefer a `final` method when the wrapper must stay stable and a named step may vary.

## 12. Real-World Use Cases

`String`, `Integer`, and many other JDK value types are `final`, so libraries can reason about their methods.

An immutable `Money` class is declared `final` so a subclass cannot override `equals` or introduce a mutable balance.

A report base class leaves `formatRow()` open and marks `printReport()` `final`, so every report keeps the same header, row loop, and footer.

A security token type is `final` so application code cannot subclass it and weaken validation.

## 13. Revision and Mastery

- A `final` class cannot be subclassed.
- A `final` method cannot be overridden or hidden.
- Methods of a `final` class already cannot be overridden.
- An open class can mix `final` and overridable methods.
- A `final` method can call an overridable method, and that call still follows the runtime type.
- `final` variables, `final` methods, and `final` classes are separate rules.
- Close extension when the published definition must stay fixed. Leave it open when subclasses are part of the design.

## 14. Exercises

1. Can a class extend `ClosedToken`? What compiler message records that failure?
2. Why did `savingsId=Lin#200` use `Account.id()` even though the object was a `SavingsAccount`?
3. `statement()` is `final`. Why did `savingsStatement` still include `:savings:10`?
4. Does declaring every field `final` make the class impossible to subclass?
5. Why is `final abstract class BrokenFinalAndAbstract` illegal?
6. Can a subclass hide `static final String bankName()`?
7. When is a `final` method a better choice than a `final` class?
8. Why is marking a method `final` a weak reason for a performance claim?

## 15. Exercise Solutions

1. No. `ClosedToken` is `final`. The recorded compiler message is `cannot inherit from final ClosedToken`.
2. `id()` is `final`, so `SavingsAccount` inherits `Account.id()` and cannot replace it.
3. `Account.statement()` ran and called `label()`. That call used `SavingsAccount.label()` because the object was a savings account.
4. No. `final` fields freeze assignment of those fields. Subclassing is forbidden only when the class is `final`.
5. `final` forbids subclasses, and `abstract` requires a subclass to complete the class. Java rejects the combination.
6. No. A `final` static method cannot be hidden. The recorded message is `overridden method is static,final`.
7. When subclasses are useful, but one method's body is part of the published contract and must stay unchanged.
8. The JLS permits an implementation to inline a `final` method while preserving semantics. It does not require a JVM to inline every `final` call. Use `final` to close the definition.

## 16. Interview Questions

1. What does `final` mean on a class?
2. What does `final` mean on a method?
3. Can a `final` method call an overridable method?
4. Why is `String` a `final` class?
5. How is `final` on a class different from `final` on a field?

## 17. Interview Question Solutions

1. The class cannot be subclassed. Its methods are never overridden.
2. A subclass cannot override or hide that method. The subclass can still inherit and call it.
3. Yes. The `final` method's body stays fixed. An overridable call inside it still follows the runtime type of the receiver.
4. So every `String` keeps the published character and method behavior. Callers do not have to consider subclass implementations.
5. A `final` class forbids subclasses. A `final` field is assigned once. A class can have `final` fields and still be subclassed.

## 18. Chapter Summary

- `final` on a class closes subclassing.
- `final` on a method closes overriding and hiding.
- An open class can protect one method and leave others overridable.
- Closing extension protects a published definition and removes inheritance as a later extension path.
- Sealed classes, taught next in this module's Chapter 09, allow a fixed list of subclasses.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Abstract classes and incomplete types | [Chapter 05](05-abstract-classes.md) |
| Template methods in depth | [Chapter 05](05-abstract-classes.md) |
| Sealed classes and a fixed subclass list | Chapter 09; Module 15 |
| Composition as an alternative to inheritance | Module 09 |
| Records as implicitly `final` classes | Module 15 |
| JVM optimization and inlining in depth | Module 26 |

Next: [Chapter 05](05-abstract-classes.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.1.2 `sealed`, `non-sealed`, and `final` Classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.2)
- [JLS §8.4.3.3 `final` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.3)
- [Module 02 Chapter 10 — final and Constants](../02-java-fundamentals/10-final-and-constants.md)
- [Module 06 Chapter 09 — Immutability](../06-classes-and-objects/09-immutability.md)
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

- Performance → inlining is mentioned only as a JLS permission, not as a tuning guide.
- Security → closing a token type is listed as a use case; a full security design is outside this chapter.
- Internal behavior → HotSpot inlining policy is an implementation detail and is not required here.
- Language comparisons → `final` types in other languages are outside this chapter.
