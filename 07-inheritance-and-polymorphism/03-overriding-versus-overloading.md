# Overriding versus Overloading

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 03 — Overriding versus Overloading  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/03-overriding-versus-overloading/OverrideRules.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Distinguish **overloading**, **overriding**, and **hiding**.
- Write an instance method that overrides a superclass method, and mark it with `@Override`.
- State the signature, return-type, access, `throws`, and `final` rules for a legal override.
- Predict which method or field a call uses when a subclass reuses a superclass name.
- Explain why a `private` superclass method cannot be overridden.
- Keep an overload when the parameter list changes, and keep an override when the signature stays the same.

## 2. Prerequisites

- [02-super-and-constructor-chaining.md](02-super-and-constructor-chaining.md) — `super.method(...)` and same-signature methods
- [01-extends-and-subclassing.md](01-extends-and-subclassing.md) — inherited members and declared type
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — runtime type chooses a replaced instance method
- [../04-methods-and-functions/03-overloading.md](../04-methods-and-functions/03-overloading.md) — same name, different parameter lists
- [../06-classes-and-objects/10-object-identity-equals-and-hashcode.md](../06-classes-and-objects/10-object-identity-equals-and-hashcode.md) — `@Override` on `equals`

Refreshers used here:

- A method **signature** is the method name plus its parameter types. The return type is not part of the signature.
- Overload resolution uses the compile-time types of the arguments.
- A subclass object can be stored in a superclass variable. The compiler allows calls that the declared type publishes.
- `private` members are not inherited.
- A member with no access modifier has **package access**: it is usable from the same package. Module 09 teaches the full access rules.

## 3. Why This Concept Exists

`Account.label()` prints `owner:cents`. A savings account needs a different label, `owner:cents:savings:rate`. The caller still wants to write `account.label()` for every account. That works only when the subclass method **overrides** the superclass method: same signature, and the runtime object chooses the body.

A second job is to add a related operation without replacing the first. `label("acct")` is a different signature, so it **overloads** the name. The compiler picks the overload from the arguments.

A third case looks similar and behaves differently. If the subclass redeclares a field or a `static` method, Java **hides** the superclass member. The compile-time type of the variable or class name chooses which declaration is used.

Mixing those three rules is a common source of bugs. A method that looks like a replacement can compile as a new overload. A static method can print the superclass text even when the object is a subclass. This chapter separates the three ideas and states the compiler rules that keep an override legal.

## 4. Conceptual Explanation

### 4.1 Overloading reuses a name with a different signature

Module 04 taught overloading inside one class. Inheritance keeps that rule. If two methods available to a class have the same name and signatures that are not override-equivalent, the name is overloaded (JLS §8.4.9).

```java
String label() {
    return owner + ":" + cents;
}

String label(String prefix) {
    return prefix + ":" + label();
}
```

`label()` and `label(String)` are two methods. A call `label("acct")` selects the second one at compile time. The Verified program printed `plainPrefixed=acct:Ada:125`.

A subclass can add another overload, such as `label(boolean)`. That declaration does not replace `label()` or `label(String)`.

### 4.2 Overriding replaces an inherited instance method

An instance method in a subclass **overrides** an instance method in a superclass when the subclass method has a matching signature and the superclass method is accessible to the subclass (JLS §8.4.8.1). The subclass then supplies the body that runs for objects of that subclass.

```java
@Override
String label() {
    return super.label() + ":savings:" + ratePercent;
}
```

The Verified run stored a `SavingsAccount` in an `Account` variable. `savingsAsAccount.label()` printed `savingsLabel=Lin:200:savings:10`. The declared type allowed the call. The runtime type chose `SavingsAccount.label()`.

`super.label()` still reaches `Account.label()` on the same object. The Verified run printed `accountCall=Lin:200`.

A cast back to `Account` does not recover the superclass body. `((Account) savingsAsAccount).label()` printed `castKeepsOverride=Lin:200:savings:10`. For an overridden instance method, the cast changes the declared type. It does not change which body runs (JLS §8.4.8.1).

If the subclass does not declare `label()`, the inherited `Account.label()` runs. Overriding is a declaration the subclass writes. Inheritance alone keeps the superclass method.

### 4.3 The same name can be an overload, an override, or neither

The signature decides the relationship.

| Subclass declaration | Relationship to `Account.label()` | What `account.label()` does |
|----------------------|-----------------------------------|-----------------------------|
| `String label()` | Override | Runs the subclass body |
| `String label(int ignored)` | Overload | Still runs `Account.label()` |
| `String label(String prefix)` | Override of `Account.label(String)` when that method exists; otherwise a new overload of `label` | `account.label()` still uses the no-argument `label()` |

`AlmostSavings` declared `label(int)` and did not declare `label()`. The Verified run printed `almostAsAccount=Bea:50` and `almostInt=almost:1`. The `Account` call had no integer argument, so it used the inherited method.

This is the mistake `@Override` exists to catch. A programmer who meant to replace `label()` and wrote `label(int)` still has a compiling class, unless the annotation is present.

### 4.4 `@Override` asks the compiler to check the replacement

`@Override` is an annotation. When a method carries it, `javac` requires that the method override a supertype method, or match one of the other cases in JLS §9.6.4.4. If the check fails, compilation stops.

```java
@Override
String label(int ignored) {
    return "savings";
}
```

`BrokenOverrideAnnotation.java` failed with `method does not override or implement a method from a supertype`. Without the annotation, that method would have compiled as an overload.

Module 06 used `@Override` on `equals` and `toString`. The same check applies to every override in this chapter. Mark each overriding method. The annotation documents the intent and turns a wrong signature into a compile error.

`@Override` does not change runtime behavior. A correct override without the annotation still overrides. The annotation is the compile-time check.

### 4.5 A legal override has to stay substitutable

Matching the signature is necessary. JLS §8.4.8.3 adds further requirements so a caller who knows only the superclass method can still use the subclass body.

**Return type.** The override may keep the same return type. If the return type is a reference type, the override may return a subtype. That narrower result is a **covariant return**. Primitive returns and `void` must stay identical.

```java
// Account
Account snapshot() { ... }

// SavingsAccount
@Override
SavingsAccount snapshot() { ... }
```

The Verified run called `savingsAsAccount.snapshot()` through an `Account` variable. The result was still a savings object, so `copyLabel=Lin:200:savings:10`. A `SavingsAccount` variable could keep the narrower type and read `savingsCopyRate=10`.

`BrokenReturnType.java` tried to override `Account snapshot()` with `String snapshot()`. `javac` reported `return type String is not compatible with Account`. A different return type does not create an overload, because the signature is still `snapshot()`.

**Access.** The override must give at least as much access as the overridden method. A `public` method stays `public`. A `protected` method may become `public`. Package access may become `protected` or `public`. Narrowing access is a compile error.

`BrokenNarrowAccess.java` overrode a `public` method with package access. `javac` reported `attempting to assign weaker access privileges; was public`.

**Checked exceptions.** A **checked exception** is an exception type the compiler requires the caller to handle or declare. Module 14 teaches exceptions in full. The override rule is: an overriding method may not add a checked exception that the overridden method does not allow. It may declare fewer checked exceptions, or none.

`BrokenCheckedThrows.java` added `throws Exception` to `label()`. `javac` reported `overridden method does not throw Exception`. Unchecked exceptions, such as `IllegalArgumentException`, are outside that `throws` restriction. A subclass body may still throw them.

**`final` methods.** A method declared `final` cannot be overridden or hidden (JLS §8.4.3.3). `BrokenFinalOverride.java` failed with `overridden method is final`. Chapter 04 teaches when a designer should close a method this way.

**`static` versus instance.** An instance method cannot override a `static` method. A `static` method cannot hide an instance method. `BrokenStaticInstanceMix.java` declared `static String label()` under an instance `label()` and failed with `overriding method is static`.

### 4.6 Hiding applies to static methods

A subclass `static` method **hides** a superclass `static` method with a matching accessible signature (JLS §8.4.8.2). Hiding is not overriding. The compiler chooses a `static` method from the compile-time type of the class name or variable, and from the class that the call names.

The Verified program called `savingsAsAccount.greeting()`. The variable type was `Account`, so the run printed `accountGreeting=account-desk`. `SavingsAccount.greeting()` printed `savingsGreeting=savings-desk`.

JLS example 8.4.8.2-1 makes the same distinction: a hidden class method follows the declared type, and an overridden instance method follows the object.

Call a `static` method with the class name. An instance expression such as `savingsAsAccount.greeting()` still compiles, and it still uses the compile-time type. The class name makes that choice visible.

A hidden `static` method can also be reached with a superclass class name, a cast, or `super.greeting()` from the subclass.

### 4.7 Hiding applies to fields

If a subclass declares a field with the same name as an accessible superclass field, the subclass field **hides** the superclass field (JLS §8.3). The two fields may even have different types. Field access uses the compile-time type of the expression.

The Verified program declared `tag` on both `Account` and `SavingsAccount`. `savingsAsAccount.tag` printed `accountTag=account`. `savings.tag` printed `savingsTag=savings`. `super.tag` inside the subclass printed `superTag=account`.

A cast to the superclass type **does** recover a hidden field. That is the field rule. It is the opposite of the overridden-method rule in Section 4.2.

These fields are package-visible so the hiding rule is easy to print. Production account state stays `private` and is reached through methods, as Module 05 and Module 06 taught. Field hiding is legal and usually a poor design, because two fields with one name make every read depend on the declared type.

### 4.8 Private methods are not overridden

A `private` method is not inherited, so a subclass method with the same signature is a new method (JLS §8.4.8.3). The subclass method may even use a different return type. Calls inside the superclass still reach the `private` method of that superclass.

`Account.stampedLabel()` calls `Account`'s private `stamp()`. `SavingsAccount` also declares `stamp()`. The Verified run printed `stamped=account-stamp:Lin:200:savings:10` and `savingsStamp=savings-stamp`. The superclass call used the private method. The subclass call used the subclass method. `label()` inside `stampedLabel()` was still the override, which is why the savings text appears after the account stamp.

Do not mark a `private` method with `@Override` and expect it to replace a superclass method. If the superclass method is `private`, there is nothing accessible to override.

### 4.9 Overload choice happens before the override body runs

A call that could match more than one signature is resolved in two steps that this chapter can already use:

1. At compile time, the compiler chooses one signature from the method name and the compile-time argument types.
2. If that chosen method is an instance method, the runtime type of the receiver chooses the overriding body.

`savingsAsAccount.label("acct")` first selects `label(String)`. `Account.label(String)` then calls `label()`. That inner call is an instance call on the savings object, so it runs `SavingsAccount.label()`. The Verified run printed `savingsPrefixed=acct:Lin:200:savings:10`.

`savings.label(true)` selects the subclass overload `label(boolean)`. The Verified run printed `savingsRateLabel=Lin:200:savings:10`.

Chapter 07 deepens the runtime selection mechanism. The observable order is enough here: arguments choose the signature, then the object chooses the instance body.

### 4.10 Package access can prevent an override

Overriding a package-access method requires the subclass to inherit that method. If the subclass is in a different package, the package-access method is not inherited. A same-signature method in the subclass is then a new method, and `@Override` fails.

`branch/BrokenPackageOverride.java` extends `bank.Account` and annotates `label()`. `Account.label()` has package access in `bank`. The recorded compile failed with `method does not override or implement a method from a supertype`.

Keep methods that subclasses in other packages should override `protected` or `public`. Module 09 teaches those modifiers in full.

## 5. Mechanism and Execution Flow

For `savingsAsAccount.label("acct")`:

1. The compiler sees declared type `Account` and argument type `String`.
2. It selects `Account.label(String)`, which `SavingsAccount` inherits.
3. At run time, that inherited method runs and calls `label()`.
4. The receiver is a `SavingsAccount`, so `SavingsAccount.label()` runs.
5. That body calls `super.label()`, then appends the savings text.

For `savingsAsAccount.greeting()`:

1. The compiler sees a `static` method call.
2. It selects `Account.greeting()` from the declared type `Account`.
3. The savings object does not change that choice.

For `savingsAsAccount.tag`:

1. The compiler selects `Account.tag` from the declared type.
2. The savings object's own `tag` field stays hidden from this expression.

```mermaid
flowchart TD
  call["Call or field read"] --> kind{"What was declared?"}
  kind -->|instance method| sig["Compile time: choose the signature from the arguments"]
  sig --> runtime["Run time: receiver type chooses the override"]
  kind -->|static method| staticPick["Compile time: declared type chooses the hidden or inherited method"]
  kind -->|field| fieldPick["Compile time: declared type chooses the hidden or inherited field"]
```

Follow the branch that matches the declaration. Instance methods can change with the object. Static methods and fields follow the type written in the source.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Overloading** | Same method name, signatures that are not override-equivalent |
| **Overriding** | Subclass instance method that replaces an accessible superclass instance method with a matching signature |
| **Hiding** | Subclass field or `static` method that redeclares a superclass name; selection uses the compile-time type |
| **Signature** | Method name plus parameter types |
| **Covariant return** | Override whose reference return type is a subtype of the overridden return type |
| **`@Override`** | Annotation that makes the compiler check that a method really overrides a supertype method |
| **Package access** | No access modifier; visible inside the same package |

## 7. Syntax and Language Rules

- Overloading requires a different signature. Return type alone does not overload a name (JLS §8.4.2, §8.4.9).
- An instance method overrides an accessible superclass instance method with a subsignature (JLS §8.4.8.1). For the non-generic methods in this chapter, that means the same name and parameter types.
- An override must be return-type-substitutable, must not narrow access, and must not add checked exceptions (JLS §8.4.8.3).
- A `static` method with a matching signature hides a superclass `static` method (JLS §8.4.8.2).
- A field hides accessible superclass fields with the same name (JLS §8.3).
- A `private` method is not overridden. A `final` method cannot be overridden or hidden.
- `@Override` is a compile-time check (JLS §9.6.4.4).
- A cast to the superclass type does not invoke an overridden instance method. It can select a hidden field or a hidden `static` method.

## 8. Step-by-Step Examples

### 8.1 Replace one instance method (Illustrative)

```java
class Account {
    String label() {
        return "account";
    }
}

class SavingsAccount extends Account {
    @Override
    String label() {
        return "savings";
    }
}

Account account = new SavingsAccount();
System.out.println(account.label());
```

The printed text is `savings`. The variable type is `Account`. The body comes from the object.

### 8.2 Add an overload beside the override (Illustrative)

```java
class SavingsAccount extends Account {
    @Override
    String label() {
        return super.label() + ":savings";
    }

    String label(boolean withRate) {
        return withRate ? label() : super.label();
    }
}
```

`label()` overrides. `label(boolean)` overloads. A caller with an `Account` variable can call `label()` and cannot call `label(boolean)` unless the variable is a `SavingsAccount`.

### 8.3 Verified program

File: [`examples/07-inheritance/03-overriding-versus-overloading/OverrideRules.java`](../examples/07-inheritance/03-overriding-versus-overloading/OverrideRules.java)

The program uses the account classes from this chapter: overrides, overloads, hidden `static` methods, hidden fields, a private method, and a covariant return.

```bash
javac OverrideRules.java
java OverrideRules
```

**Verified output:**

```text
-- override --
plainLabel=Ada:125
savingsLabel=Lin:200:savings:10
accountCall=Lin:200
castKeepsOverride=Lin:200:savings:10
-- overload and override --
plainPrefixed=acct:Ada:125
savingsPrefixed=acct:Lin:200:savings:10
savingsRateLabel=Lin:200:savings:10
-- accidental overload --
almostAsAccount=Bea:50
almostInt=almost:1
-- static hiding --
accountGreeting=account-desk
savingsGreeting=savings-desk
-- field hiding --
accountTag=account
savingsTag=savings
superTag=account
-- private is not overridden --
stamped=account-stamp:Lin:200:savings:10
savingsStamp=savings-stamp
-- covariant return --
copyLabel=Lin:200:savings:10
savingsCopyRate=10
```

- `plainLabel` uses `Account.label()`. `savingsLabel` uses the override through an `Account` variable.
- `accountCall` shows `super.label()`. `castKeepsOverride` shows that a cast does not undo the override.
- `savingsPrefixed` shows an inherited overload calling the overridden `label()`.
- `almostAsAccount` keeps `Account.label()` because `AlmostSavings` only overloaded the name.
- `accountGreeting` and `accountTag` follow the declared type `Account`.
- `stamped` keeps `account-stamp` because `stamp()` is private on `Account`.
- `savingsCopyRate` is available because `snapshot()` returns `SavingsAccount`.

### 8.4 Compile-fail demonstrations

File: [`examples/07-inheritance/03-overriding-versus-overloading/BrokenOverrideAnnotation.java`](../examples/07-inheritance/03-overriding-versus-overloading/BrokenOverrideAnnotation.java)

**Verified `javac` result:**

```text
BrokenOverrideAnnotation.java:22: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

File: [`examples/07-inheritance/03-overriding-versus-overloading/BrokenNarrowAccess.java`](../examples/07-inheritance/03-overriding-versus-overloading/BrokenNarrowAccess.java)

**Verified `javac` result:**

```text
BrokenNarrowAccess.java:21: error: label() in SavingsAccount cannot override label() in Account
    String label() {
           ^
  attempting to assign weaker access privileges; was public
1 error
```

File: [`examples/07-inheritance/03-overriding-versus-overloading/BrokenCheckedThrows.java`](../examples/07-inheritance/03-overriding-versus-overloading/BrokenCheckedThrows.java)

**Verified `javac` result:**

```text
BrokenCheckedThrows.java:24: error: label() in SavingsAccount cannot override label() in Account
    String label() throws Exception {
           ^
  overridden method does not throw Exception
1 error
```

File: [`examples/07-inheritance/03-overriding-versus-overloading/BrokenReturnType.java`](../examples/07-inheritance/03-overriding-versus-overloading/BrokenReturnType.java)

**Verified `javac` result:**

```text
BrokenReturnType.java:23: error: snapshot() in SavingsAccount cannot override snapshot() in Account
    String snapshot() {
           ^
  return type String is not compatible with Account
1 error
```

File: [`examples/07-inheritance/03-overriding-versus-overloading/BrokenStaticInstanceMix.java`](../examples/07-inheritance/03-overriding-versus-overloading/BrokenStaticInstanceMix.java)

**Verified `javac` result:**

```text
BrokenStaticInstanceMix.java:23: error: label() in SavingsAccount cannot override label() in Account
    static String label() {
                  ^
  overriding method is static
1 error
```

File: [`examples/07-inheritance/03-overriding-versus-overloading/BrokenFinalOverride.java`](../examples/07-inheritance/03-overriding-versus-overloading/BrokenFinalOverride.java)

**Verified `javac` result:**

```text
BrokenFinalOverride.java:20: error: label() in SavingsAccount cannot override label() in Account
    String label() {
           ^
  overridden method is final
1 error
```

Files: [`bank/Account.java`](../examples/07-inheritance/03-overriding-versus-overloading/bank/Account.java) and [`branch/BrokenPackageOverride.java`](../examples/07-inheritance/03-overriding-versus-overloading/branch/BrokenPackageOverride.java)

```bash
javac bank/Account.java branch/BrokenPackageOverride.java
```

**Verified `javac` result:**

```text
branch\BrokenPackageOverride.java:18: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Changing the parameter list and expecting an override | A different signature is an overload | Keep the parameter types, and add `@Override` |
| Omitting `@Override` on a replacement | A typo can compile as a new method | Annotate every override |
| Narrowing `public` to package access | The override would hide the method from callers who used the superclass | Keep or widen access |
| Adding `throws Exception` to an override | Callers of the superclass method would face a new checked exception | Handle the failure inside the override, or use an unchecked exception when that matches the contract |
| Expecting `account.greeting()` to follow the object for a `static` method | Static selection uses the declared type | Call `SavingsAccount.greeting()`, or make the operation an instance method |
| Reading `account.tag` and expecting the subclass field | Field access uses the declared type | Use a method, or read the field through a subclass variable |
| Redeclaring a private superclass method and expecting superclass code to call it | Private methods are not inherited | Override a method the subclass actually inherits |
| Casting to the superclass to reach an overridden method | The runtime type still selects the override | Call `super.method()` from the subclass |

## 10. Edge Cases and Limitations

- Generic signatures that erase to the same parameter types are override-equivalent. The compiler may emit a **bridge method** so the erased signature still overrides. Module 13 teaches bridges.
- An override may return a subtype. It may not return an unrelated type, and it may not change a primitive return to a different primitive.
- Constructors are not members and are not overridden. A subclass constructor chains with `super(...)`.
- Interface methods have their own override and implementation rules. Module 08 teaches interfaces. The class-to-class rules in this chapter are the ones a subclass uses for inherited instance methods.
- Later modules may show compiler-generated methods. Until then, treat a method as overridden only when the subclass declares a matching instance method for an inherited instance method.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Override an instance method | One call site can use subclass behavior | The subclass body must still do the job callers expect |
| Overload instead of override | Adds a related operation without changing existing calls | Callers must pass the extra argument to reach the new method |
| `@Override` on every replacement | Typos become compile errors | The annotation is extra source text |
| Hide a field or static method | Compiles, and can reuse a name | Readers must track the declared type to know which member is used |
| Covariant return | Subclass callers keep the narrower type | Callers that see only the superclass still receive the superclass return type |

Replace a method when the subclass operation is the same operation with specialized behavior. Add an overload when the caller is supplying different information. Prefer methods over hidden fields, so the declared type does not change which state a reader sees.

Chapter 08 states the substitution duty more formally: a subclass object should remain usable wherever the superclass is expected.

## 12. Real-World Use Cases

A statement printer stores every account in an `Account` variable and calls `label()`. Each subclass overrides `label()` and keeps the printer unchanged.

A parser overloads `parse(String)` and `parse(Path)` because the inputs differ. A subclass can override one of those methods without touching the other.

A test double extends a service class and overrides the instance method the test needs to control. `@Override` fails the test compile if the service method signature changes.

A library marks a method `final` when subclasses must keep that exact body. Callers can rely on the superclass implementation.

## 13. Revision and Mastery

- Overloading changes the signature. Overriding keeps the signature and replaces an instance method.
- The compiler chooses an overload. The runtime object chooses an override.
- Hiding applies to fields and static methods. Selection uses the compile-time type.
- `@Override` checks that a method really replaces a supertype method.
- A legal override keeps a substitutable return type, does not narrow access, and does not add checked exceptions.
- Private methods are not overridden. Final methods cannot be overridden.
- A superclass cast does not undo an override. It can reveal a hidden field.

## 14. Exercises

1. Is `label(String)` an override of `label()`? Why or why not?
2. Why did `almostAsAccount.label()` print `Bea:50`?
3. What does `@Override` change, and what does it leave unchanged at run time?
4. `savingsAsAccount` has declared type `Account` and names a `SavingsAccount`. What do `label()`, `greeting()`, and `tag` each use?
5. Why can `SavingsAccount.snapshot()` return `SavingsAccount` when `Account.snapshot()` returns `Account`?
6. Why is a package-access override with weaker access than `public` illegal?
7. `Account.stampedLabel()` printed `account-stamp` even though `SavingsAccount` declares `stamp()`. Explain.
8. Why does `((Account) savings).label()` still print the savings label, while `((Account) savings).tag` reads the account tag?

## 15. Exercise Solutions

1. No. The signatures differ because one method has a `String` parameter. That is an overload.
2. `AlmostSavings` declares `label(int)`, which does not override `label()`. The `Account` call uses inherited `Account.label()`.
3. `@Override` makes `javac` reject a method that does not override a supertype method. A correct override runs the same way with or without the annotation.
4. `label()` uses `SavingsAccount.label()` because instance overrides follow the runtime type. `greeting()` uses `Account.greeting()` because static hiding follows the declared type. `tag` uses `Account.tag` because field hiding follows the declared type.
5. `SavingsAccount` is a subtype of `Account`, so the narrower return type is covariant and still substitutable for callers who expect `Account`.
6. A caller who holds an `Account` expects to call the `public` method. A narrower override would make that published operation less accessible on the subclass.
7. `stamp()` on `Account` is `private`, so it is not inherited and not overridden. `stampedLabel()` calls that private method. The `label()` part of the same string still uses the override.
8. `label()` is an overridden instance method, so the cast does not change the body. `tag` is a hidden field, so the declared type `Account` selects `Account.tag`.

## 16. Interview Questions

1. What is the difference between overloading and overriding?
2. How is hiding different from overriding?
3. What checks does `@Override` perform?
4. Can an override return a subclass of the original return type?
5. Why does a private method not participate in overriding?

## 17. Interview Question Solutions

1. Overloading is several methods with one name and different parameter lists, chosen at compile time. Overriding is a subclass instance method with the same signature as an accessible superclass instance method. The runtime type chooses the override body.
2. Hiding redeclares a field or a static method. The compile-time type selects the hidden member. Overriding replaces an instance method, and the runtime type selects the body.
3. For a class method, it checks that the method overrides a supertype method. If that check fails, compilation fails. The annotation does not itself change dispatch.
4. Yes, when the return types are reference types and the override's return type is a subtype. That is a covariant return.
5. A private method is not inherited. The subclass cannot override a method it does not inherit. A same-signature subclass method is a separate method.

## 18. Chapter Summary

- Overloading shares a name across different signatures.
- Overriding replaces an inherited instance method with the same signature.
- Hiding redeclares a field or a static method, and the compile-time type selects it.
- `@Override` turns a failed replacement into a compile error.
- Override rules keep the subclass method usable wherever the superclass method was published.
- Private methods stay inside the class that declares them.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `final` classes and methods as a design choice | [Chapter 04](04-final-classes-and-methods.md) |
| Abstract methods and required overrides | Chapter 05 |
| Dynamic dispatch mechanism | Chapter 07 |
| Substitution and contracts | Chapter 08 |
| Interface implementation and default methods | Module 08 |
| Full access modifiers and packages | Module 09 |
| Bridge methods and generic signatures | Module 13 |
| Checked and unchecked exceptions | Module 14 |

Next: [Chapter 04](04-final-classes-and-methods.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.4.2 Method Signature](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.2)
- [JLS §8.4.8 Inheritance, Overriding, and Hiding](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8)
- [JLS §8.3 Field Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3)
- [JLS §8.4.3.3 `final` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.3)
- [JLS §9.6.4.4 `@Override`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.6.4.4)
- [Module 04 Chapter 03 — Overloading](../04-methods-and-functions/03-overloading.md)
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

- Performance → overload resolution and override selection cost is not the teaching goal of this chapter.
- Security → no trust boundary is introduced by override syntax itself.
- Internal behavior → bytecode dispatch and bridge methods belong to Chapter 07 and Module 13.
- Language comparisons → override and hide rules in other languages are outside this chapter.
