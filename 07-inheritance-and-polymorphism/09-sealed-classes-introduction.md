# Sealed Classes Introduction

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 09 — Sealed Classes Introduction  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/09-sealed-classes-introduction/SealedAccounts.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile-fail files in that folder produced the recorded `javac` errors on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain why a hierarchy sometimes needs a closed set of direct subclasses.
- Declare a `sealed` class and name its permitted subclasses with `permits`.
- Mark each direct subclass `final`, `sealed`, or `non-sealed`.
- Predict the compiler errors for an unpermitted subclass and a missing subclass modifier.
- Contrast `final`, `sealed`, and open classes.
- Read a simple exhaustive `switch` over a sealed hierarchy, and leave deeper pattern design to Module 15.

## 2. Prerequisites

- [08-liskov-substitution.md](08-liskov-substitution.md) — subclasses as substitutes
- [05-abstract-classes.md](05-abstract-classes.md) — incomplete superclasses
- [04-final-classes-and-methods.md](04-final-classes-and-methods.md) — closing a class completely
- [../03-control-flow/10-pattern-matching-in-switch-intro.md](../03-control-flow/10-pattern-matching-in-switch-intro.md) — type patterns and exhaustive `switch`

Refreshers used here:

- A `final` class cannot be subclassed.
- An open class can be subclassed by any accessible class.
- An abstract class cannot be constructed with `new`.
- A **type pattern** such as `SavingsAccount savings` tests the runtime type and, when it matches, binds a typed variable.
- An enhanced `switch` must be exhaustive: every possible selector value must be covered.

## 3. Why This Concept Exists

Chapter 04 closed a class with `final`: no subclasses at all. An ordinary class stays open: any accessible class may extend it. Some designs need a middle ground.

A payment result is either approved or declined. A shape in a small drawing tool is a circle or a rectangle. Those hierarchies model a fixed set of kinds. If any later class can add another direct subclass, every `switch` and every reviewer must assume an unknown extra kind.

A **sealed** class names the direct subclasses that are allowed (JLS §8.1.1.2). The hierarchy can still have subclasses. The set of direct subclasses is closed. `final` remains the tool when even that set should be empty.

## 4. Conceptual Explanation

### 4.1 Sealed means the direct subclasses are known

```java
sealed abstract class Account permits SavingsAccount, CheckingAccount, OpenAccount {
    abstract String kind();
}
```

`sealed` says the direct subclasses are known when `Account` is declared. `permits` lists those classes. Only a listed class may extend `Account` directly.

`BrokenUnpermittedSubclass.java` let `CheckingAccount` extend `Account` while `permits` named only `SavingsAccount`. The compile failed with `class is not allowed to extend sealed class: Account (as it is not listed in its 'permits' clause)`.

If the `permits` clause is omitted, Java infers the permitted subclasses from the classes in the same compilation unit that extend the sealed class (JLS §8.1.6). This chapter writes `permits` explicitly, so the allowed list is visible at the sealed declaration.

### 4.2 Each direct subclass chooses a modifier

A class with a sealed direct superclass must be declared `final`, `sealed`, or `non-sealed` (JLS §8.1.1.2).

| Modifier on the direct subclass | Meaning |
|---------------------------------|---------|
| `final` | This leaf has no further subclasses |
| `sealed` | This subclass itself names a closed set of further subclasses |
| `non-sealed` | This subclass reopens extension |

`BrokenMissingSubclassModifier.java` declared `class SavingsAccount extends Account` with none of those modifiers. The compile failed with `sealed, non-sealed or final modifiers expected`.

The Verified program uses:

- `final class SavingsAccount`
- `final class CheckingAccount`
- `non-sealed class OpenAccount`
- `final class ExtraAccount extends OpenAccount`

`ExtraAccount` is legal because `OpenAccount` is `non-sealed`. `ExtraAccount` is not a direct subclass of `Account`, so it does not appear in `Account`'s `permits` list.

### 4.3 permits has its own rules

`permits` requires `sealed`. `BrokenPermitsWithoutSealed.java` wrote `class Account permits SavingsAccount` and failed with `invalid permits clause`.

In the unnamed module used by these default-package examples, every permitted subclass must belong to the same package as the sealed class (JLS §8.1.6). A named module requires the same module. The sealed type and its direct subclasses are maintained together.

A permitted name must actually extend the sealed class. Listing a class that does not extend it is a compile error.

`non-sealed` is legal only when the class has a sealed direct superclass or a sealed direct superinterface. `BrokenNonSealedWithoutSealedParent.java` failed with `non-sealed modifier not allowed here`.

### 4.4 Sealed, final, and open classes

| Declaration | Direct subclasses |
|-------------|-------------------|
| `final class ClosedToken` | None |
| `sealed class Account permits ...` | Only the permitted classes |
| `class Account` | Any accessible subclass |

Use `final` when the type is complete and subclassing is not part of the design. Use `sealed` when the type is a closed set of kinds. Leave the class open when unknown future subclasses are part of the design, such as a plugin base that applications extend.

A sealed class may be abstract, as `Account` is in the Verified program. Sealing controls subclasses. Abstractness controls whether the sealed class itself can be constructed.

### 4.5 A closed set makes exhaustive handling possible

Because `Account`'s direct subclasses are known, a `switch` can cover those kinds.

```java
return switch (account) {
    case SavingsAccount savings -> savings.label();
    case CheckingAccount checking -> checking.label();
    case OpenAccount open -> open.label();
};
```

Each `case` is a type pattern. Module 03 taught type patterns and exhaustiveness. The new fact is that sealing supplies the closed set. Covering `SavingsAccount`, `CheckingAccount`, and `OpenAccount` covers every direct kind.

`ExtraAccount` is an `OpenAccount`, so `case OpenAccount open` matches it. The Verified run printed `extraKind=extra` and `extraLabel=Sam:50:extra`. Reopening one branch means that branch can grow. The `switch` still handles every `OpenAccount`, including later subclasses of `OpenAccount`.

If a direct kind is missing from the `switch`, the compiler rejects the non-exhaustive `switch`. Module 15 deepens sealed types, records, and pattern design. This chapter only needs the closed-set idea and one exhaustive `switch`.

### 4.6 Sealed interfaces exist, and Module 08 teaches interfaces

An interface can also be sealed. A permitted implementor must still be `final`, `sealed`, or `non-sealed`, or a record or enum, which are implicitly closed in the ways Module 15 teaches. This chapter stays with sealed classes. Module 08 teaches interfaces. Module 15 combines sealed types with records and deeper patterns.

### 4.7 When to seal a hierarchy

Seal a hierarchy when:

- The domain has a known set of kinds.
- Callers should handle those kinds exhaustively.
- New direct kinds should require a change to the sealed declaration, so the change is visible.

Leave a hierarchy open when:

- Application code or plugins must add subclasses the library cannot list.
- The superclass is a reuse base rather than a closed set of values.

Do not seal a type merely to look strict. If future subclasses are expected and unknown, an open class is the honest design. Chapter 08 still requires every subclass, permitted or not, to honor the superclass contract.

## 5. Mechanism and Execution Flow

For `new SavingsAccount("Lin", 200, 10)`:

1. The compiler checks that `SavingsAccount` is listed in `Account`'s `permits` clause.
2. It checks that `SavingsAccount` is `final`, `sealed`, or `non-sealed`.
3. Construction follows the usual `super(...)` chain.
4. `describe(savings)` switches on the runtime type and selects `case SavingsAccount`.

For a forbidden `class CheckingAccount extends Account` when `CheckingAccount` is not permitted:

1. The compiler rejects the subclass declaration.
2. No such object can be constructed.

For `new ExtraAccount("Sam", 50)`:

1. `ExtraAccount` extends `OpenAccount`, which is `non-sealed`.
2. The object is an `Account` through the chain `ExtraAccount` → `OpenAccount` → `Account`.
3. `describe` matches `case OpenAccount`.

```mermaid
flowchart TD
  decl["See extends Account"] --> sealed{"Is Account sealed?"}
  sealed -->|no| open["Any accessible subclass is allowed"]
  sealed -->|yes| listed{"Is the subclass listed in permits?"}
  listed -->|no| reject["Compile error"]
  listed -->|yes| mod{"Is the subclass final, sealed, or non-sealed?"}
  mod -->|no| rejectMod["Compile error"]
  mod -->|yes| ok["The direct subclass is legal"]
```

Sealing is a compile-time membership check. After the hierarchy compiles, ordinary construction and dispatch still apply.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Sealed class** | Class whose direct subclasses are known and restricted |
| **`permits`** | Clause that lists the permitted direct subclasses |
| **Permitted subclass** | Direct subclass allowed by a sealed class |
| **`non-sealed`** | Modifier that reopens extension under a sealed parent |
| **Closed kind set** | The fixed direct subclasses of a sealed type |
| **Exhaustive switch** | A `switch` that covers every possible selector value |

## 7. Syntax and Language Rules

- `sealed class Name permits A, B` restricts direct subclasses to `A` and `B` (JLS §8.1.1.2, §8.1.6).
- `permits` without `sealed` is illegal.
- A direct subclass of a sealed class must be `final`, `sealed`, or `non-sealed`.
- Permitted subclasses must be in the same package in an unnamed module, or the same module in a named module.
- If `permits` is omitted, permitted subclasses are inferred from the same compilation unit.
- `non-sealed` requires a sealed direct superclass or superinterface.
- Records are implicitly `final`. Enums are implicitly `final` or `sealed`. Module 15 teaches both.
- Full sealed-type and pattern design is Module 15.

## 8. Step-by-Step Examples

### 8.1 Declare a sealed hierarchy (Illustrative)

```java
sealed abstract class Account permits SavingsAccount, CheckingAccount {
}

final class SavingsAccount extends Account {
}

final class CheckingAccount extends Account {
}
```

Only those two classes may extend `Account` directly. Each is `final`, so the hierarchy stops there.

### 8.2 Reopen one branch (Illustrative)

```java
non-sealed class OpenAccount extends Account {
}

final class ExtraAccount extends OpenAccount {
}
```

`OpenAccount` is a permitted direct subclass. `ExtraAccount` extends the reopened branch.

### 8.3 Verified program

File: [`examples/07-inheritance/09-sealed-classes-introduction/SealedAccounts.java`](../examples/07-inheritance/09-sealed-classes-introduction/SealedAccounts.java)

```bash
javac SealedAccounts.java
java SealedAccounts
```

**Verified output:**

```text
-- closed kinds --
savingsKind=savings:10
checkingKind=checking
savingsLabel=Lin:200:savings:10
checkingLabel=Ada:125:checking
-- non-sealed branch --
extraKind=extra
extraLabel=Sam:50:extra
```

- Savings and checking are permitted `final` leaves.
- `describe` switches on the sealed direct kinds.
- `ExtraAccount` extends the `non-sealed` branch and is described through `case OpenAccount`.

### 8.4 Compile-fail demonstrations

File: [`examples/07-inheritance/09-sealed-classes-introduction/BrokenUnpermittedSubclass.java`](../examples/07-inheritance/09-sealed-classes-introduction/BrokenUnpermittedSubclass.java)

**Verified `javac` result:**

```text
BrokenUnpermittedSubclass.java:17: error: class is not allowed to extend sealed class: Account (as it is not listed in its 'permits' clause)
final class CheckingAccount extends Account {
      ^
1 error
```

File: [`examples/07-inheritance/09-sealed-classes-introduction/BrokenMissingSubclassModifier.java`](../examples/07-inheritance/09-sealed-classes-introduction/BrokenMissingSubclassModifier.java)

**Verified `javac` result:**

```text
BrokenMissingSubclassModifier.java:15: error: sealed, non-sealed or final modifiers expected
class SavingsAccount extends Account {
^
1 error
```

File: [`examples/07-inheritance/09-sealed-classes-introduction/BrokenPermitsWithoutSealed.java`](../examples/07-inheritance/09-sealed-classes-introduction/BrokenPermitsWithoutSealed.java)

**Verified `javac` result:**

```text
BrokenPermitsWithoutSealed.java:11: error: invalid permits clause
class Account permits SavingsAccount {
              ^
  (class must be sealed)
1 error
```

File: [`examples/07-inheritance/09-sealed-classes-introduction/BrokenNonSealedWithoutSealedParent.java`](../examples/07-inheritance/09-sealed-classes-introduction/BrokenNonSealedWithoutSealedParent.java)

**Verified `javac` result:**

```text
BrokenNonSealedWithoutSealedParent.java:15: error: non-sealed modifier not allowed here
non-sealed class SavingsAccount extends Account {
           ^
  (class SavingsAccount does not have any sealed supertypes)
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Extending a sealed class without being permitted | Direct subclasses are closed | Add the class to `permits`, or extend a `non-sealed` subclass if that branch is open |
| Forgetting `final`, `sealed`, or `non-sealed` | Java requires the subclass to declare its own extension policy | Choose the modifier that matches the design |
| Writing `permits` on a non-sealed class | `permits` belongs to sealed declarations | Add `sealed`, or remove `permits` |
| Marking a class `non-sealed` under an ordinary superclass | `non-sealed` only reopens a sealed parent | Use an ordinary class declaration |
| Treating `sealed` as `final` | Sealed types can have the permitted subclasses | Use `final` when no subclass is allowed |
| Expecting a `switch` on a sealed type to ignore a missing kind | Exhaustive `switch` requires every direct kind | Cover each permitted subclass, or add `default` when the design allows it |

## 10. Edge Cases and Limitations

- Local and anonymous classes cannot be permitted subclasses of a sealed class. Permitted subclasses need canonical names.
- A sealed class with no permitted subclass is illegal if `permits` is omitted and no same-unit subclass exists.
- Sealing restricts direct subclasses. A `non-sealed` subclass can have further subclasses that are not listed on the original sealed class.
- Modules and packages constrain where permitted subclasses may live. These examples use the default package.
- Pattern matching details, record patterns, and algebraic design belong to Module 15.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| `final` class | No subclasses at all | No kind hierarchy |
| `sealed` class | Closed kinds; exhaustive handling | New direct kinds require editing the sealed type |
| `non-sealed` subclass | One branch can grow | That branch is no longer a closed set of leaves |
| Open class | Unknown future subclasses | Callers cannot assume a fixed kind list |

Prefer sealed types for a domain vocabulary. Prefer open inheritance for frameworks that expect application subclasses. Prefer `final` for a single complete type.

## 12. Real-World Use Cases

A compiler represents an expression as a sealed type with permitted literal, binary, and variable subclasses.

A payment API returns a sealed result: approved, declined, or pending.

A game models a sealed tile kind and switches on those kinds when rendering.

A library seals a public result type and leaves one `non-sealed` subclass for documented extension.

## 13. Revision and Mastery

- A sealed class names its permitted direct subclasses.
- Each direct subclass must be `final`, `sealed`, or `non-sealed`.
- `final` closes a class completely. `sealed` closes the direct subclass set. An ordinary class stays open.
- `non-sealed` reopens one branch.
- A closed kind set makes exhaustive `switch` practical.
- Module 15 deepens sealed types, records, and patterns.

## 14. Exercises

1. Why is a sealed class a middle ground between `final` and an open class?
2. Which classes may extend `Account` directly in the Verified program?
3. Why is `ExtraAccount` legal even though it is not listed in `Account`'s `permits` clause?
4. What modifier is missing in `BrokenMissingSubclassModifier`?
5. Why does `permits` require `sealed`?
6. Why can `describe` omit `default`?
7. What happens to exhaustiveness if `OpenAccount` is `non-sealed`?
8. When is an open class a better choice than a sealed class?

## 15. Exercise Solutions

1. `final` allows no subclasses. An open class allows any accessible subclass. A sealed class allows only the named direct subclasses.
2. `SavingsAccount`, `CheckingAccount`, and `OpenAccount`.
3. `ExtraAccount` extends `OpenAccount`, not `Account`. `OpenAccount` is `non-sealed`, so further subclasses are allowed.
4. `final`, `sealed`, or `non-sealed` on `SavingsAccount`.
5. `permits` lists the closed subclass set. That list is meaningful only on a sealed declaration.
6. The three permitted direct subclasses are all covered. `ExtraAccount` is matched by `case OpenAccount`.
7. New subclasses of `OpenAccount` remain possible. The `switch` still covers them through `case OpenAccount`, so the direct-kind `switch` stays exhaustive.
8. When unknown future subclasses are part of the design, such as application extensions of a library base class.

## 16. Interview Questions

1. What does `sealed` mean on a class?
2. What does `permits` do?
3. Which modifiers may a direct subclass of a sealed class use?
4. What does `non-sealed` mean?
5. How does sealing help a `switch`?

## 17. Interview Question Solutions

1. The class's direct subclasses are known and restricted to the permitted set.
2. It names the classes that may directly extend the sealed class.
3. `final`, `sealed`, or `non-sealed`.
4. The subclass reopens extension, so further classes may extend it.
5. The compiler knows the direct kinds, so a `switch` can be checked for exhaustiveness.

## 18. Chapter Summary

- Sealed classes close the set of direct subclasses.
- `permits` names that set.
- Direct subclasses declare whether they are leaves, sealed again, or reopened.
- `final`, `sealed`, and open classes are three different extension policies.
- Module 15 deepens sealed types with records and patterns.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Interfaces, including sealed interfaces | Module 08 |
| Records as permitted leaves | Module 15 |
| Record patterns and deeper sealed design | Module 15 |
| Modules and packages | Module 01 and later module chapters |

This completes Module 07. Take the [Module 07 assessment](../assessments/module-assessments/07-inheritance-and-polymorphism-assessment.md), then continue to [Module 08](../08-interfaces-and-abstraction/README.md).

## 20. References and Further Reading

- [JLS Java SE 21, §8.1.1.2 `sealed`, `non-sealed`, and `final` Classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.2)
- [JLS §8.1.6 Permitted Direct Subclasses](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.6)
- [Module 03 Chapter 10 — Pattern Matching in Switch Intro](../03-control-flow/10-pattern-matching-in-switch-intro.md)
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

- Performance → sealing is a compile-time restriction, not a runtime tuning topic.
- Security → closing a hierarchy can reduce surprise subclasses; a full security model is outside this chapter.
- Internal behavior → sealed metadata in class files belongs to later JVM chapters.
- Language comparisons → sealed types in other languages are outside this chapter.
