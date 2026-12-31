# The Object Class

> **Status:** Completed  
> **Module:** 07 — Inheritance and Polymorphism  
> **Chapter:** 06 — The Object Class  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-31  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/07-inheritance/06-the-object-class/ObjectHierarchy.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. `BrokenOverrideGetClass.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain that `java.lang.Object` is the root of the class hierarchy.
- Store any class instance or array in an `Object` variable and call `Object` methods on it.
- Restate the `equals`, `hashCode`, and `toString` contracts from Module 06.
- Show how a subclass with extra fields can break `equals` symmetry.
- Write hierarchy equality that requires the same runtime class, and keep `hashCode` aligned with that rule.
- Override `toString` on a subclass so the text includes the superclass text.
- Name the `Object` methods that are `final` and the methods deferred to later modules.

## 2. Prerequisites

- [05-abstract-classes.md](05-abstract-classes.md) — class hierarchies
- [03-overriding-versus-overloading.md](03-overriding-versus-overloading.md) — `@Override` and override rules
- [../06-classes-and-objects/10-object-identity-equals-and-hashcode.md](../06-classes-and-objects/10-object-identity-equals-and-hashcode.md) — `equals` and `hashCode` contracts
- [../06-classes-and-objects/11-tostring-and-object-methods.md](../06-classes-and-objects/11-tostring-and-object-methods.md) — `toString` and the `Object` method list
- [01-extends-and-subclassing.md](01-extends-and-subclassing.md) — a class with no `extends` clause extends `Object`

Refreshers used here:

- Every class is a subclass of `Object`, directly or indirectly.
- `==` on references compares identity. `equals` can define logical equality.
- Equal objects must have equal hash codes.
- `toString` is the text form used by printing and concatenation.
- `getClass()` returns the runtime class. It is `final`.

## 3. Why This Concept Exists

A printer, a debugger, and a collection cannot know every class an application will write. They need a few methods that every object already has. `Object` supplies that shared vocabulary: equality, hashing, text form, runtime class, and a handful of other operations.

Module 06 taught those methods for one class at a time. Inheritance adds a second problem. A `SavingsAccount` is an `Account`. If `Account.equals` treats every account with the same owner and balance as equal, and `SavingsAccount.equals` also requires the same rate, the two directions can disagree. Libraries assume `equals` is symmetric. A hierarchy that breaks that rule will look correct in one call and fail in the reverse call.

This chapter treats `Object` as the root type and then teaches `equals`, `hashCode`, and `toString` when subclasses enter the picture.

## 4. Conceptual Explanation

### 4.1 Object is the root class

`java.lang.Object` is the root of the class hierarchy. Every class has `Object` as a superclass (Java SE 21 `Object` documentation). A class with no `extends` clause extends `Object` directly. `Account` extends `Object`. `SavingsAccount` extends `Account`, so it extends `Object` indirectly.

All objects, including arrays, implement the methods of `Object`.

The Verified program stored an `Account` in an `Object` variable. `sameObject=true` shows that the variable still names the same account. `accountClass=Account` comes from `getClass()` on that `Object` variable.

An `int[]` was also stored in an `Object` variable. `arrayClass=[I` is the runtime class name of an `int` array. Arrays are objects. Module 11 teaches array types in depth. The fact needed here is that array objects inherit `Object` methods.

An `Object` variable can call methods declared on `Object`, such as `equals`, `hashCode`, `toString`, and `getClass`. It cannot call `Account.owner()` without a cast, because `Object` does not declare `owner`.

### 4.2 Default equals, hashCode, and toString still apply

If a class does not override these methods, it inherits `Object`'s definitions:

- `equals` is identity: an object equals only itself.
- `hashCode` is an identity-based code. As far as is reasonably practical, distinct objects receive distinct codes.
- `toString` returns the runtime class name, `@`, and the hash code in hexadecimal.

`PlainToken` declares none of those methods. The run printed `plainIdentity=true`, `plainOther=false`, and `plainToStringStarts=true`.

Those defaults are correct for identity. They are the wrong defaults when two objects should count as the same value.

### 4.3 The contracts still bind every override

These documented rules apply to every `equals`, `hashCode`, and `toString` override, including overrides on subclasses:

| Rule | Meaning |
|------|---------|
| Reflexive | `x.equals(x)` is `true` for a non-null `x` |
| Symmetric | `x.equals(y)` and `y.equals(x)` return the same result |
| Transitive | If `x.equals(y)` and `y.equals(z)` are both `true`, then `x.equals(z)` is `true` |
| Consistent | Repeated calls return the same result while the compared data is unchanged |
| Null-safe | `x.equals(null)` is `false` |
| Hash agreement | If `x.equals(y)` is `true`, then `x.hashCode()` and `y.hashCode()` are equal |
| Readable text | `toString` should be a concise representation that a person can read |

The compiler does not check those contracts. Collections and tests assume them. A hierarchy override that compiles can still be wrong.

### 4.4 A subclass field can break equals symmetry

Symmetry means `x.equals(y)` and `y.equals(x)` agree.

The Verified program includes a deliberately broken pair. `LooseAccount.equals` uses `instanceof LooseAccount` and compares owner and cents. `BrokenSavings.equals` requires a `BrokenSavings` and also compares the rate.

The run printed:

- `accountEqualsBroken=true`
- `brokenEqualsAccount=false`

`plain.equals(broken)` ran `LooseAccount.equals`. The savings object is a `LooseAccount`, and the owner and cents match, so the result is `true`. `broken.equals(plain)` ran `BrokenSavings.equals`. The plain account is not a `BrokenSavings`, so the result is `false`. The calls disagree, so symmetry fails.

`BrokenSavings.equals` returns `false` for a plain account, so this particular pair does not also show two savings objects that each equal the plain account. The verified failure is the symmetry break. A hierarchy still has to keep transitivity as well: if `x` equals `y` and `y` equals `z`, then `x` must equal `z`. Do not mix "any subclass with the same superclass fields" on one side and "same subclass plus extra fields" on the other.

### 4.5 Same-runtime-class equality keeps the hierarchy consistent

One workable rule for a value-style hierarchy is: two objects are equal only when they have the same runtime class, then compare the fields that class uses for equality.

`Account.equals` in the Verified program returns `false` when `other` is `null` or when `getClass() != other.getClass()`. After that check, the cast to `Account` is safe, and owner and cents are compared. `hashCode` uses the same two fields.

`SavingsAccount.equals` calls `super.equals(other)`. That call already requires the same runtime class and matching owner and cents. The savings method then compares the rate. `hashCode` combines the superclass code with the rate.

The run printed:

- `accountsEqual=true` and `accountHashMatch=true`
- `accountEqualsSavings=false` and `savingsEqualsAccount=false`
- `savingsEqual=true` and `savingsHashMatch=true`
- `savingsDifferentRate=false`

A plain account and a savings account are not equal, even with the same owner and cents. That is a design choice. Callers who need "same owner and balance, ignoring kind" should compare those fields explicitly, or use a shared value type that is not this hierarchy.

`getClass()` is the right check for this rule. `instanceof Account` would accept a subclass. `getClass` is `final`, so a subclass cannot fake the runtime class. `BrokenOverrideGetClass.java` failed with `overridden method is final`.

### 4.6 Final value classes avoid the mix

Module 06 already noted that value classes are easier to keep correct when they are `final`. If `Account` cannot be subclassed, `Account.equals` never has to decide what a savings object means. Chapter 04 taught `final` classes. Prefer a `final` value class when equality is part of the type's job and subclasses are not required.

Use the same-runtime-class rule when the hierarchy must exist and equality is still required. Document that different runtime classes are unequal.

### 4.7 toString on a hierarchy

A useful subclass `toString` usually includes the superclass text and then the subclass fields.

```java
@Override
public String toString() {
    return super.toString() + ":savings:" + ratePercent;
}
```

If `Account.toString` returns `Account(Lin,200)`, the savings text becomes `Account(Lin,200):savings:10`. The Verified run printed `accountText=Account(Lin,200)`, `savingsText=Account(Lin,200):savings:10`, and `objectText=Account(Lin,200):savings:10`. The `Object` variable still runs `SavingsAccount.toString()`, because `toString` is an overridden instance method.

`super.toString()` calls `Account.toString()`, not `Object.toString()`, because `Account` overrides it. If the superclass still uses `Object.toString()`, the subclass should not rely on that default for readable output. Override `toString` on the class that knows the useful fields.

Keep secrets and huge structures out of `toString`, as Module 06 taught.

### 4.8 Other Object methods on a hierarchy

| Method | Role | This chapter |
|--------|------|--------------|
| `getClass()` | Runtime class; `final` | Used for same-class equality |
| `clone()` | Protected shallow copy | Module 06 Chapter 12 taught copying; do not add `clone` unless a type must support that old protocol |
| `wait`, `notify`, `notifyAll` | Monitor coordination; `final` | Module 24 |
| `finalize()` | Deprecated cleanup hook | Do not override it in new code; Module 27 |

`getClass`, `wait`, `notify`, and `notifyAll` cannot be overridden. `clone` can be overridden. `Object.clone` is `protected`, so ordinary callers outside the class cannot call it unless a subclass widens access.

## 5. Mechanism and Execution Flow

For `plain.equals(broken)` in the broken pair:

1. The runtime type of `plain` is `LooseAccount`, so `LooseAccount.equals` runs.
2. `broken instanceof LooseAccount` is `true`.
3. Owner and cents match, so the result is `true`.

For `broken.equals(plain)`:

1. The runtime type of `broken` is `BrokenSavings`, so `BrokenSavings.equals` runs.
2. `plain instanceof BrokenSavings` is `false`.
3. The result is `false`.

For `savings.equals(sameSavings)` in the same-class design:

1. `SavingsAccount.equals` runs.
2. `super.equals` runs `Account.equals`.
3. The runtime classes match, and owner and cents match.
4. The rates match, so the result is `true`.

For `System.out.println(savingsAsObject)`:

1. Printing an object calls `toString`.
2. The runtime type is `SavingsAccount`, so `SavingsAccount.toString` runs.
3. That method calls `Account.toString` and appends the rate.

```mermaid
flowchart TD
  call["x.equals(y) on a hierarchy"] --> runtime["Runtime type of x chooses equals"]
  runtime --> rule{"Which equality rule did that class write?"}
  rule -->|instanceof superclass only| loose["Subclass extra fields may be ignored"]
  rule -->|same runtime class| same["Different classes are unequal"]
  loose --> symmetry{"Do both directions agree?"}
  symmetry -->|no| broken["Contract broken"]
  symmetry -->|yes| checkHash["Equal objects must share hashCode"]
  same --> checkHash
```

Choose one equality rule for the whole hierarchy, then make both directions use it. After that, keep `hashCode` on the same fields.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`Object`** | Root class of every Java class hierarchy |
| **Root type** | The type that every class inherits from |
| **Symmetry** | `x.equals(y)` and `y.equals(x)` return the same result |
| **Same-runtime-class equality** | Equality that requires `getClass()` to match before comparing fields |
| **Loose hierarchy equality** | Equality that accepts subclasses and may ignore subclass fields |

## 7. Syntax and Language Rules

- Every class extends `Object`, directly or indirectly.
- Arrays are objects and inherit `Object` methods.
- `equals`, `hashCode`, and `toString` are overridable. `getClass` is `final`.
- An `Object` variable can call `Object` methods. Subclass methods need the subclass type or a cast.
- `equals` overrides must keep the documented contract, including symmetry.
- If `equals` is overridden, override `hashCode` from the same fields.
- A subclass `toString` may call `super.toString()` when the superclass text is useful.

## 8. Step-by-Step Examples

### 8.1 Use Object as a declared type (Illustrative)

```java
Object value = new Account("Lin", 200);
System.out.println(value.getClass().getSimpleName());
System.out.println(value.toString());
```

The runtime class is still `Account`. `toString` follows that runtime class.

### 8.2 Require the same runtime class (Illustrative)

```java
@Override
public boolean equals(Object other) {
    if (this == other) {
        return true;
    }
    if (other == null || getClass() != other.getClass()) {
        return false;
    }
    Account that = (Account) other;
    return cents == that.cents && owner.equals(that.owner);
}
```

A savings object fails the `getClass` check when compared with a plain account. Both directions return `false`.

### 8.3 Verified program

File: [`examples/07-inheritance/06-the-object-class/ObjectHierarchy.java`](../examples/07-inheritance/06-the-object-class/ObjectHierarchy.java)

```bash
javac ObjectHierarchy.java
java ObjectHierarchy
```

**Verified output:**

```text
-- root type --
sameObject=true
accountClass=Account
arrayClass=[I
-- default Object methods --
plainIdentity=true
plainOther=false
plainToStringStarts=true
-- broken hierarchy equals --
accountEqualsBroken=true
brokenEqualsAccount=false
-- same-class hierarchy equals --
accountsEqual=true
accountHashMatch=true
accountEqualsSavings=false
savingsEqualsAccount=false
savingsEqual=true
savingsHashMatch=true
savingsDifferentRate=false
-- toString on the hierarchy --
accountText=Account(Lin,200)
savingsText=Account(Lin,200):savings:10
objectText=Account(Lin,200):savings:10
```

- The `Object` variable still names the account, and an `int` array's class name is `[I`.
- `PlainToken` keeps identity equality and the default `toString` prefix.
- The broken pair disagrees across the two call directions.
- Same-class equality is symmetric, and matching objects share hash codes.
- Subclass `toString` includes the superclass text, including through an `Object` variable.

### 8.4 Compile-fail demonstration

File: [`examples/07-inheritance/06-the-object-class/BrokenOverrideGetClass.java`](../examples/07-inheritance/06-the-object-class/BrokenOverrideGetClass.java)

**Verified `javac` result:**

```text
BrokenOverrideGetClass.java:13: error: getClass() in Account cannot override getClass() in Object
    public Class<?> getClass() {
                    ^
  overridden method is final
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Leaving default `equals` on a value class | Distinct objects with the same data compare unequal | Override `equals` and `hashCode` together |
| Superclass `instanceof` equality plus subclass extra fields | The two directions can disagree | Use same-runtime-class equality, or make the value class `final` |
| Overriding `equals` and leaving `hashCode` | Equal objects can hash differently | Hash the same fields `equals` compares |
| Subclass `toString` that ignores superclass fields | The printed text hides the account identity | Call `super.toString()` or print the inherited fields |
| Calling subclass methods on an `Object` variable | `Object` does not declare those methods | Cast after a type check, or keep a more specific variable |
| Overriding `getClass` | The method is `final` | Use `getClass()` as the runtime-class query |
| Overriding `finalize` for cleanup | Finalization is deprecated and unreliable | Use explicit close methods; Module 14 teaches `try`-with-resources |

## 10. Edge Cases and Limitations

- Interfaces are not classes. An interface type still inherits `Object` methods, so an interface variable can call `equals` and `toString`. Module 08 teaches interfaces.
- `getClass()` on a `null` reference throws `NullPointerException`. Equality code must test `null` first.
- Same-runtime-class equality treats a subclass as unequal to its superclass. That is consistent, and it may surprise callers who expected field-only equality.
- Mutable fields used by `equals` and `hashCode` can change after an object is stored in a hash collection. Prefer immutable equality fields.
- `clone` and `Cloneable` are an older copy protocol. Module 06 Chapter 12 preferred copy constructors and factories.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Default identity `equals` | Correct when each object is unique | Wrong for value objects |
| `final` value class | Equality stays inside one class | No subclasses |
| Same-runtime-class equality | Symmetry across a hierarchy | Superclass and subclass objects are never equal |
| Loose `instanceof` equality | Superclass and subclass can compare equal on shared fields | Extra subclass fields easily break symmetry |
| Subclass `toString` calling `super.toString()` | Text stays layered and readable | The superclass text format becomes part of the subclass output |

Prefer identity equality for entities with unique identity. Prefer a `final` class for values. If a value hierarchy must exist, use one documented equality rule for every class in that hierarchy.

Chapter 08 deepens substitution: a subclass should remain usable where the superclass is expected. Equality is one of those expectations when callers use `equals`.

## 12. Real-World Use Cases

A logging helper accepts `Object` and calls `toString`, so every domain object can appear in a log line.

A cache key type is a `final` class with `equals` and `hashCode` based on immutable fields.

A report printer stores rows as `Object` only at a boundary, then casts after checking the runtime type.

A savings type includes the rate in both `equals` and `toString`, so two savings accounts with different rates stay distinguishable.

## 13. Revision and Mastery

- `Object` is the root class. Arrays are objects.
- Default `equals` is identity. Default `toString` uses the runtime class name.
- `equals` must stay symmetric, including across subclasses.
- Same-runtime-class equality is one consistent hierarchy rule.
- A `final` value class avoids hierarchy equality entirely.
- `hashCode` must use the same fields as `equals`.
- Subclass `toString` should include the useful superclass text.
- `getClass` is `final`.

## 14. Exercises

1. Why can an `Account` be stored in an `Object` variable?
2. What does `PlainToken.equals` use to decide equality?
3. Why did `accountEqualsBroken` and `brokenEqualsAccount` disagree?
4. Why are a plain `Account` and a `SavingsAccount` unequal in the same-class design, even with the same owner and cents?
5. Why must `SavingsAccount.hashCode` include the rate if `equals` compares the rate?
6. What does `savingsText` include from the superclass?
7. Why is overriding `getClass` illegal?
8. When is a `final` value class simpler than same-runtime-class hierarchy equality?

## 15. Exercise Solutions

1. Every class extends `Object`, so an `Account` is an `Object`.
2. Identity. `Object.equals` returns `true` only when both references name the same object.
3. `LooseAccount.equals` accepts any `LooseAccount` with the same owner and cents. `BrokenSavings.equals` requires a `BrokenSavings`. The reverse call fails that test.
4. Same-runtime-class equality requires `getClass()` to match. `Account` and `SavingsAccount` are different runtime classes.
5. If two savings objects are equal, they have the same rate. Their hash codes must match, and objects that differ only in rate should be allowed to hash differently.
6. `Account.toString()`, which prints `Account(Lin,200)`, plus the savings suffix.
7. `Object.getClass` is `final`. A subclass cannot override a `final` method.
8. When subclasses are not required. Equality then stays inside one class, and no subclass field can disturb the contract.

## 16. Interview Questions

1. What is `java.lang.Object`?
2. What is the default behavior of `equals`?
3. Why is hierarchy `equals` harder than single-class `equals`?
4. How can `getClass()` help an `equals` override?
5. Why should subclass `toString` often call `super.toString()`?

## 17. Interview Question Solutions

1. The root class of the Java class hierarchy. Every class has `Object` as a superclass, and arrays are objects too.
2. Identity: an object equals only itself.
3. A subclass can add fields and override `equals` again. If one class ignores those fields and the other requires them, symmetry fails.
4. It reports the runtime class. Requiring the same runtime class stops a superclass object and a subclass object from being equal under two different rules.
5. The superclass already knows how to print its fields. The subclass can reuse that text and add its own fields.

## 18. Chapter Summary

- `Object` gives every object a shared set of methods.
- Default equality is identity. Value types override `equals` and `hashCode`.
- Hierarchy equality needs one rule that both directions obey.
- Same-runtime-class equality and `final` value classes are two workable designs.
- Subclass `toString` should remain readable and include superclass state.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Dynamic dispatch of `equals` and `toString` | [Chapter 07](07-dynamic-dispatch.md) |
| Substitution and contracts | Chapter 08 |
| Interfaces and `Object` methods | Module 08 |
| Collections that use `equals` and `hashCode` | Module 12 |
| Reflection and `Class` | Module 20 |
| `wait` and `notify` | Module 24 |
| Deprecated finalization | Module 27 |

Next: [Chapter 07](07-dynamic-dispatch.md).

## 20. References and Further Reading

- [`Object`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)
- [Module 06 Chapter 10 — Object Identity, equals, and hashCode](../06-classes-and-objects/10-object-identity-equals-and-hashcode.md)
- [Module 06 Chapter 11 — toString and Object Methods](../06-classes-and-objects/11-tostring-and-object-methods.md)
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

- Performance → hash collision cost was taught in Module 06; this chapter focuses on hierarchy contracts.
- Security → no new trust boundary beyond the Module 06 `toString` advice.
- Internal behavior → identity hash implementation is not required to use `Object`.
- Language comparisons → root types in other languages are outside this chapter.
