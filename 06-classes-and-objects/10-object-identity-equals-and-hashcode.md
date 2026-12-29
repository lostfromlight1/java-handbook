# Object Identity, `equals`, and `hashCode`

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 10 — Object Identity, `equals`, and `hashCode`  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/10-object-identity-equals-and-hashcode/Equality.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenEqualsOverride.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Distinguish reference identity from logical equality.
- State the `equals` contract and implement it for a value object.
- State the `hashCode` contract and explain why `equals` and `hashCode` are overridden together.
- Explain hash collisions.
- Avoid the common pitfalls of overloaded `equals`, mutable keys, and null fields.

## 2. Prerequisites

- [09-immutability.md](09-immutability.md) — value objects
- [../05-object-oriented-programming/02-objects-state-and-behavior.md](../05-object-oriented-programming/02-objects-state-and-behavior.md) — identity
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — overriding
- [../04-methods-and-functions/03-overloading.md](../04-methods-and-functions/03-overloading.md) — overload selection
- [../03-control-flow/10-pattern-matching-in-switch-intro.md](../03-control-flow/10-pattern-matching-in-switch-intro.md) — `instanceof` patterns

Refreshers used here:

- `==` on references compares identity.
- A subclass method with the same signature replaces the superclass method.
- `javac` chooses an overload from the declared types of the arguments.

## 3. Why This Concept Exists

Two `Sku` objects read from two different files can describe the same product. They are distinct objects in memory, so `==` says `false`. The business rule, though, says they are the same item.

Java gives every object an `equals` method so a class can define that logical sameness. It pairs `equals` with `hashCode`, a number that hash-based data structures use to narrow a search. Libraries across the JDK rely on both methods following one agreement.

## 4. Conceptual Explanation

### 4.1 Identity and equality

**Identity** is whether two references point to the same object. **Logical equality** is whether two objects represent the same value according to their class.

Every class inherits from `java.lang.Object`, which declares `public boolean equals(Object obj)`. The default behavior is identity: an object equals only itself. `PlainSku`, which declares only a `code` field and does not override `equals`, therefore printed `plainEquals=false` for two objects holding `"A-1"`.

### 4.2 A working value object

```java
import java.util.Objects;

final class Sku {
    private final String code;
    private final String region;

    Sku(String code, String region) {
        this.code = code;
        this.region = region;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Sku sku)) {
            return false;
        }
        return Objects.equals(code, sku.code) && Objects.equals(region, sku.region);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, region);
    }
}
```

Two `Sku("A-1", "US")` objects printed `identity=false` and `equals=true`.

### 4.3 Reading the `equals` method

1. **Signature.** `public boolean equals(Object other)`. The parameter must be `Object` and the method must be `public`.
2. **`@Override`.** This annotation asks `javac` to verify that the method overrides a superclass method. If the signature is wrong, compilation fails.
3. **Identity shortcut.** `if (this == other)` is optional and covers the reflexive case immediately.
4. **Type check.** `other instanceof Sku sku` is `false` for `null` and for other types. The `!` form makes `sku` available after the `if`, because execution continues only when the pattern matched.
5. **Component comparison.** Use `==` for primitive fields and `equals` or `Objects.equals` for references. `Objects.equals(x, y)` returns `true` when both are `null`, so `new Sku("B", null)` equals another such object.

### 4.4 The `equals` contract

The `Object.equals` documentation requires that equality be:

| Property | Requirement |
|----------|-------------|
| Reflexive | `x.equals(x)` is `true` |
| Symmetric | `x.equals(y)` if and only if `y.equals(x)` |
| Transitive | If `x` equals `y` and `y` equals `z`, then `x` equals `z` |
| Consistent | Repeated calls return the same result while the compared data is unchanged |
| Null-safe | `x.equals(null)` is `false` |

These rules are documented expectations. The compiler does not check them, but library code assumes them.

### 4.5 What `hashCode` is for

`hashCode()` returns an `int` summary of an object. A hash-based collection uses that number to choose where to store and look for the object, and then uses `equals` among the few candidates found there. Module 12 teaches those collections.

The `Object.hashCode` contract says:

1. During one execution of a program, the hash code of an object must stay the same as long as the information used by `equals` is unchanged.
2. If two objects are equal according to `equals`, their hash codes **must** be equal.
3. Unequal objects **may** have the same hash code. Producing distinct codes for unequal objects tends to improve performance.

### 4.6 Collisions

A **collision** happens when unequal objects share a hash code. `"Aa"` and `"BB"` both hash to the same value, and the run printed `collision=true`. Since there are far more possible objects than `int` values, collisions cannot be avoided in general. A hash code is never proof that two objects are equal.

### 4.7 Override both together

`MissingHashSku` overrides `equals` and leaves `hashCode` alone. It inherits `Object.hashCode`, which is based on identity. The run confirmed this with `identityHashUsed=true`. Two equal `MissingHashSku` objects will usually have different hash codes, so a hash-based collection may look in the wrong place and conclude the object is absent.

Compute `hashCode` from the same fields that `equals` compares. Including a field that `equals` ignores can give equal objects different codes.

`Objects.hash(...)` combines the fields' hash codes. A manual form is also common:

```java
int result = Integer.hashCode(x);
result = 31 * result + Integer.hashCode(y);
return result;
```

### 4.8 The overload trap

`OverloadedSku` declares `boolean equals(OverloadedSku other)`. This adds an overload and leaves `Object.equals(Object)` in place.

- `o1.equals(o2)` with both declared `OverloadedSku` picked the overload: `overloadDirect=true`.
- `o1.equals(asObject)` picked `equals(Object)`: `overloadViaObject=false`.

Libraries hold values as `Object`, so they skip the overload. Mark every override with `@Override`.

### 4.9 Mutable state and equality

If the fields used by `equals` and `hashCode` change while an object sits in a hash-based collection, the collection can no longer find it. Value objects should be immutable, as Chapter 09 recommended.

Do not base equality on random values, clocks, or external resources that the object does not control.

### 4.10 Inheritance and arrays

Mixing `equals` across a superclass and subclass is notoriously hard, because a subclass with an extra field tends to break symmetry or transitivity. Keeping value classes `final` avoids that.

Arrays do not override `equals` or `hashCode`. Compare array contents with `Arrays.equals` and hash them with `Arrays.hashCode` from `java.util.Arrays`.

## 5. Mechanism and Execution Flow

Trace of `a.equals(b)`:

1. `a` and `b` refer to different objects, so the identity shortcut does not return.
2. `b` is a `Sku`, and the pattern binds `sku`.
3. `"A-1"` equals `"A-1"` and `"US"` equals `"US"`.
4. The method returns `true`.

```mermaid
flowchart TD
  start["a.equals(other)"] --> same{"a == other?"}
  same -->|yes| yes["true"]
  same -->|no| type{"other is a Sku?"}
  type -->|no| no["false"]
  type -->|yes| cmp{"code and region equal?"}
  cmp -->|yes| yes
  cmp -->|no| no
```

The type check rejects `null` without a separate null test.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Identity** | Sameness of object, tested with `==` |
| **Logical equality** | Sameness of value, tested with `equals` |
| **Contract** | Rules the documentation requires implementations to follow |
| **Hash code** | `int` summary of an object used by hash-based structures |
| **Collision** | Unequal objects with the same hash code |
| **`@Override`** | Annotation that makes the compiler check an overriding declaration |

## 7. Syntax and Language Rules

- Reference `==` tests whether operands refer to the same object (JLS §15.21.3).
- `equals` is overridden as `public boolean equals(Object obj)`.
- `hashCode` is overridden as `public int hashCode()`.
- `@Override` reports a compile error when no supertype method is overridden (JLS §9.6.4.4).
- The contracts come from the `Object` API documentation.

## 8. Step-by-Step Examples

### 8.1 Primitive and array fields (Illustrative)

```java
import java.util.Arrays;

final class Reading {
    private final int id;
    private final int[] samples;

    Reading(int id, int[] samples) {
        this.id = id;
        this.samples = samples.clone();
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Reading r)) {
            return false;
        }
        return id == r.id && Arrays.equals(samples, r.samples);
    }

    @Override
    public int hashCode() {
        return 31 * Integer.hashCode(id) + Arrays.hashCode(samples);
    }
}
```

`samples.clone()` makes a separate copy of the array, which Chapter 12 revisits.

### 8.2 A legal but poor `hashCode` (Illustrative)

```java
@Override
public int hashCode() {
    return 42;
}
```

This satisfies the contract and puts every object in the same place, which defeats the purpose of hashing.

### 8.3 The defective classes (Illustrative excerpt)

```java
class OverloadedSku {
    private final String code;
    OverloadedSku(String code) { this.code = code; }
    boolean equals(OverloadedSku other) {
        return other != null && code.equals(other.code);
    }
}

final class MissingHashSku {
    private final String code;
    MissingHashSku(String code) { this.code = code; }
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof MissingHashSku that)) {
            return false;
        }
        return code.equals(that.code);
    }
}
```

### 8.4 Verified program

File: [`examples/06-classes/10-object-identity-equals-and-hashcode/Equality.java`](../examples/06-classes/10-object-identity-equals-and-hashcode/Equality.java)

An Illustrative excerpt of `main`:

```java
Sku a = new Sku("A-1", "US");
Sku b = new Sku("A-1", "US");
Sku alias = a;
System.out.println("aliasIdentity=" + (a == alias));
System.out.println("identity=" + (a == b));
System.out.println("equals=" + a.equals(b));
System.out.println("symmetric=" + b.equals(a));
System.out.println("nullEquals=" + a.equals(null));
System.out.println("otherType=" + a.equals("A-1"));
System.out.println("sameHash=" + (a.hashCode() == b.hashCode()));
System.out.println("differentEquals=" + a.equals(new Sku("A-2", "US")));
System.out.println("nullRegions=" + new Sku("B", null).equals(new Sku("B", null)));
System.out.println("plainEquals=" + new PlainSku("A-1").equals(new PlainSku("A-1")));
OverloadedSku o1 = new OverloadedSku("A-1");
OverloadedSku o2 = new OverloadedSku("A-1");
Object asObject = o2;
System.out.println("overloadDirect=" + o1.equals(o2));
System.out.println("overloadViaObject=" + o1.equals(asObject));
System.out.println("collision=" + ("Aa".hashCode() == "BB".hashCode()));
MissingHashSku m = new MissingHashSku("A-1");
System.out.println("identityHashUsed=" + (m.hashCode() == System.identityHashCode(m)));
```

`System.identityHashCode(m)` returns the hash code that `Object.hashCode` would produce.

```bash
javac Equality.java
java Equality
```

**Verified output:**

```text
aliasIdentity=true
identity=false
equals=true
symmetric=true
nullEquals=false
otherType=false
sameHash=true
differentEquals=false
nullRegions=true
plainEquals=false
overloadDirect=true
overloadViaObject=false
collision=true
identityHashUsed=true
```

### 8.5 Compile-fail: `@Override` on an overload

File: [`examples/06-classes/10-object-identity-equals-and-hashcode/BrokenEqualsOverride.java`](../examples/06-classes/10-object-identity-equals-and-hashcode/BrokenEqualsOverride.java)

**Verified `javac` result:**

```text
BrokenEqualsOverride.java:14: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Comparing `String` values with `==` | Tests identity | Use `equals` |
| Overriding `equals` without `hashCode` | Equal objects can have different hash codes | Override both |
| `equals(MyType other)` | Overloads instead of overriding | Use `Object` and `@Override` |
| Different fields in `equals` and `hashCode` | May violate the contract | Use the same fields |
| Calling `Objects.equals` on arrays | Compares array identity | Use `Arrays.equals` |
| Mutating a key after storing it | Its hash code changes | Use immutable keys |
| Assuming equal hash codes mean equal objects | Collisions exist | Confirm with `equals` |

## 10. Edge Cases and Limitations

- Floating-point fields: `Double.compare(x, y) == 0` treats two `NaN` values as equal and `0.0` and `-0.0` as different, matching `Double.hashCode`.
- `Objects.hash` allocates a small varargs array. Performance-critical code sometimes computes the hash by hand.
- Identity hash codes can also collide and are not unique identifiers.
- Not every class needs a custom `equals`. Objects whose identity is their meaning can keep the default.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| All fields in equality | Matches the full value | Every field must be stable |
| Only an identifier field | Matches an entity in a database | Two objects with different data can compare equal |
| `Objects.hash` | Short and readable | Small allocation overhead |
| Manual hash computation | No allocation | Easier to get inconsistent |
| Keeping default identity equality | Nothing to maintain | Wrong for value objects |

## 12. Real-World Use Cases

Domain identifiers such as `CustomerId` or `OrderNumber` define value equality so lookups work with a freshly parsed identifier.

Unit test assertions commonly call `equals` to compare expected and actual values.

Records, taught in Module 15, generate `equals` and `hashCode` from their components.

## 13. Revision and Mastery

- `==` is identity for references.
- `Object.equals` defaults to identity.
- `equals` is reflexive, symmetric, transitive, consistent, and false for `null`.
- Equal objects must have equal hash codes.
- Override `equals` and `hashCode` together using the same fields.

## 14. Exercises

1. Given `Sku x = new Sku("Z", "EU"); Sku y = new Sku("Z", "EU");`, what are `x == y` and `x.equals(y)`?
2. Why does `equals(null)` return `false` in `Sku` without an explicit null check?
3. Name and describe the five parts of the `equals` contract.
4. Can two unequal objects have the same hash code? Support your answer with the chapter's output.
5. What is wrong with `hashCode` using `code`, `region`, and a randomly generated `int` while `equals` uses `code` and `region`?
6. Write `equals` and `hashCode` for `final class Point` with `final int x, y`.
7. Why did `overloadViaObject=false` happen?
8. How should two `int[]` fields be compared for content equality?

## 15. Exercise Solutions

1. `false` and `true`. They are distinct objects with equal contents.
2. `null instanceof Sku` is `false`.
3. Reflexive (equals itself), symmetric (both directions agree), transitive (chains agree), consistent (stable while unchanged), and false for `null`.
4. Yes. `"Aa"` and `"BB"` collided.
5. Two equal objects could get different hash codes, which violates the contract.
6. ```java
   @Override
   public boolean equals(Object other) {
       if (!(other instanceof Point p)) {
           return false;
       }
       return x == p.x && y == p.y;
   }

   @Override
   public int hashCode() {
       return 31 * x + y;
   }
   ```
7. The argument's declared type was `Object`, so `javac` selected the inherited `equals(Object)`.
8. `Arrays.equals(a, b)`.

## 16. Interview Questions

1. What is the difference between `==` and `equals`?
2. Why must `hashCode` be overridden with `equals`?
3. What is a hash collision?
4. What happens if `equals` takes the class's own type as its parameter?

## 17. Interview Question Solutions

1. For references, `==` compares identity and `equals` compares logical equality as defined by the class.
2. Hash-based collections rely on equal objects having equal hash codes.
3. Unequal objects returning the same hash code.
4. It overloads `equals`, and callers holding an `Object` still use the inherited method.

## 18. Chapter Summary

- Identity and logical equality answer different questions.
- Classes define logical equality by overriding `equals(Object)`.
- `hashCode` must agree with `equals`.
- Immutable value objects are the easiest place to get equality right.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| `toString` and other `Object` methods | Chapter 11 (`11-tostring-and-object-methods.md`) |
| Hash maps and sets | Module 12 |
| Generated equality in records | Module 15 |
| Overriding rules | Module 07 |
| Annotations | Module 20 |

Next: Chapter 11 (`11-tostring-and-object-methods.md`).

## 20. References and Further Reading

- [`Object.equals`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#equals%28java.lang.Object%29)
- [`Object.hashCode`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#hashCode%28%29)
- [`Objects`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Objects.html)
- [JLS Java SE 21, §15.21.3 Reference Equality Operators](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21.3)
- [JLS §9.6.4.4 `@Override`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.6.4.4)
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

- Performance → hashing costs are developed with hash maps in Module 12.
- Security → deliberate hash-flooding attacks are outside this introduction.
- Internal behavior → how HotSpot stores identity hash codes belongs to Module 26.
- Language comparisons → value equality in other languages is outside this chapter.
