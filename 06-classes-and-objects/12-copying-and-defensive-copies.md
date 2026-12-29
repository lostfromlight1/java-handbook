# Copying and Defensive Copies

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 12 — Copying and Defensive Copies  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/12-copying-and-defensive-copies/Copying.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenCloneCall.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Distinguish aliasing, shallow copying, and deep copying.
- Copy arrays with `clone()` and `Arrays.copyOf`.
- Write copy constructors and copy factory methods.
- Identify and close leaks of mutable internal state.
- Decide which components need copying.
- Explain why a copy constructor is usually preferred over `Object.clone`.

## 2. Prerequisites

- [09-immutability.md](09-immutability.md) — immutable objects
- [04-constructors.md](04-constructors.md) — copy constructors
- [../05-object-oriented-programming/05-encapsulation-introduction.md](../05-object-oriented-programming/05-encapsulation-introduction.md) — encapsulation
- [../04-methods-and-functions/06-pass-by-value.md](../04-methods-and-functions/06-pass-by-value.md) — passing references

Refreshers used here:

- A reference variable holds a reference to an object.
- Passing a reference lets the callee reach the same object.
- Immutable objects can be shared safely.

## 3. Why This Concept Exists

A `private` field hides the variable. It does nothing to hide the object that variable refers to if some other code also holds a reference to that object. When a class stores an array it received, or returns the array it holds, outside code can change the class's state without going through its methods.

Copying breaks that unwanted sharing. You also copy deliberately when you want an independent version to experiment with, such as a draft of a configuration.

## 4. Conceptual Explanation

### 4.1 Aliasing is not copying

```java
int[] original = {1, 2, 3};
int[] alias = original;
alias[0] = 9;
```

`alias` and `original` refer to one array, so `original` now prints `[9, 2, 3]`. Assignment and parameter passing copy references.

### 4.2 Copying arrays

`original.clone()` creates a new array of the same type and length and copies each element. Changing `duplicate[1]` left `original` alone.

`Arrays.copyOf(original, 4)` copies into an array of the requested length. Extra slots receive the type's default, giving `[9, 2, 3, 0]`. `System.arraycopy` copies a range into an existing array.

All three are **shallow**: each slot's value is copied. For an `int[]`, that is a complete copy. For a `Person[]`, each slot holds a reference, so both arrays refer to the same `Person` objects. Renaming through `rosterCopy` changed `roster[0]`, which printed `rosterShared=Kai`.

### 4.3 Shallow and deep copies

```java
final class Person {
    private String name;

    Person(String name) { this.name = name; }
    Person(Person other) { this.name = other.name; }

    String name() { return name; }
    void rename(String name) { this.name = name; }
}

final class Team {
    private String team;
    private final Person lead;

    Team(String team, Person lead) {
        this.team = team;
        this.lead = lead;
    }

    Team shallowCopy() { return new Team(team, lead); }
    Team deepCopy() { return new Team(team, new Person(lead)); }

    void team(String team) { this.team = team; }
    Person lead() { return lead; }

    @Override
    public String toString() { return team + ":" + lead.name(); }
}
```

A **shallow copy** creates a new outer object and copies its field values as they are. The shallow copy of `team` had its own `team` name, yet shared the same `Person`: `original=Core:Grace`, `shallow=Copy:Grace`, `sameLead=true`.

A **deep copy** also copies the mutable objects reachable from it. `deep` changed its lead to `Hopper` while `original` stayed `Core:Grace`.

"Deep" is a design choice about how far to copy. Copy mutable components that the object owns. Share immutable components such as `String`. Usually share collaborators owned elsewhere, such as a logger.

### 4.4 Copy constructors and copy factories

`Person(Person other)` is a copy constructor. A static factory such as `Person.copyOf(other)` offers the same thing with a descriptive name. Both make it explicit in source which fields are copied and which are duplicated.

### 4.5 Defensive copies

A **defensive copy** isolates a class from outside references to the mutable state it owns.

```java
final class Cart {
    private final int[] prices;

    Cart(int[] prices) {
        this.prices = Arrays.copyOf(prices, prices.length);
    }

    int[] prices() {
        return Arrays.copyOf(prices, prices.length);
    }

    int total() {
        int sum = 0;
        for (int price : prices) {
            sum = sum + price;
        }
        return sum;
    }
}
```

- **Input copy.** The constructor stores its own array.
- **Output copy.** The accessor returns a fresh array.

`OpenCart` is the same class without those copies: it assigns `this.prices = prices` and returns `prices`. After callers overwrite both prices through the outside references, `Cart` still totals `300` and `OpenCart` totals `0`.

Make the input copy before validating the data and validate the copy. Otherwise another thread could change the caller's array between the check and the copy.

### 4.6 Alternatives to returning copies

Copying on every accessor call costs memory and time. Often the class can expose a narrower view:

- Return computed answers such as `total()`.
- Return single immutable elements, such as `priceAt(int index)` and `size()`.
- Use immutable component types from the start.

Storing immutable objects is the simplest defense, because no copy is needed in either direction.

### 4.7 `Object.clone`

`Object.clone()` is `protected` and performs a field-by-field shallow copy. For a custom class to support it, the class must implement the `Cloneable` marker interface and usually override `clone` publicly, and deep copying still has to be written by hand. Interfaces and exceptions come later in Modules 08 and 14.

Array `clone()` is public and convenient. For your own classes, prefer a copy constructor or copy factory.

## 5. Mechanism and Execution Flow

Trace of the shallow and deep copies:

1. `team` holds `"Core"` and a `Person` named `Ada`.
2. `shallowCopy()` creates a second `Team` pointing to that same `Person`.
3. Renaming through `shallow` changes the shared `Person` to `Grace`.
4. `deepCopy()` creates a third `Team` with a new `Person` copied from the current one.
5. Renaming through `deep` changes only the new `Person`.

```mermaid
flowchart LR
  t1["team"] --> p1["Person lead"]
  t2["shallow"] --> p1
  t3["deep"] --> p2["copied Person"]
```

`team` and `shallow` converge on one `Person`. `deep` has its own.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Aliasing** | Two or more references to the same object |
| **Shallow copy** | New object whose reference fields share the originals' components |
| **Deep copy** | New object whose owned mutable components are copied too |
| **Defensive copy** | Copy that prevents outside code from reaching internal mutable state |
| **Copy constructor** | Constructor that builds a new instance from another |
| **Ownership** | Whether an object is responsible for a component's state |

## 7. Syntax and Language Rules

- Every array has a public `clone()` method that performs a shallow copy (JLS §10.7).
- `Object.clone()` is protected and makes a shallow copy.
- Java has no built-in general deep-copy operation.
- Passing or returning a reference to a mutable object shares that object.

## 8. Step-by-Step Examples

### 8.1 Deep-copying an array of mutable objects (Illustrative)

```java
static Person[] deepCopy(Person[] people) {
    Person[] result = new Person[people.length];
    for (int i = 0; i < people.length; i++) {
        result[i] = new Person(people[i]);
    }
    return result;
}
```

### 8.2 Copying a two-dimensional array (Illustrative)

```java
int[][] grid = {{1, 2}, {3, 4}};
int[][] copy = new int[grid.length][];
for (int row = 0; row < grid.length; row++) {
    copy[row] = grid[row].clone();
}
```

`grid.clone()` alone would copy only the outer array and share the rows.

### 8.3 Element access instead of an output copy (Illustrative)

```java
int size() { return prices.length; }
int priceAt(int index) { return prices[index]; }
```

### 8.4 Verified program

File: [`examples/06-classes/12-copying-and-defensive-copies/Copying.java`](../examples/06-classes/12-copying-and-defensive-copies/Copying.java)

An Illustrative excerpt of the remaining `main` calls:

```java
int[] duplicate = original.clone();
duplicate[1] = 8;
int[] longer = Arrays.copyOf(original, 4);

Team team = new Team("Core", new Person("Ada"));
Team shallow = team.shallowCopy();
shallow.team("Copy");
shallow.lead().rename("Grace");

Team deep = team.deepCopy();
deep.lead().rename("Hopper");

Person[] roster = {new Person("Lin")};
Person[] rosterCopy = roster.clone();
rosterCopy[0].rename("Kai");

int[] prices = {100, 200};
Cart cart = new Cart(prices);
prices[0] = 0;
int[] returned = cart.prices();
returned[1] = 0;

int[] rawPrices = {100, 200};
OpenCart open = new OpenCart(rawPrices);
rawPrices[0] = 0;
open.prices()[1] = 0;
```

```bash
javac Copying.java
java Copying
```

**Verified output:**

```text
alias=[9, 2, 3]
afterClone=[9, 2, 3] [9, 8, 3]
longer=[9, 2, 3, 0]
original=Core:Grace
shallow=Copy:Grace
sameLead=true
originalStill=Core:Grace
deep=Core:Hopper
rosterShared=Kai
cartTotal=300
openTotal=0
```

Each printed line reports the state immediately after the corresponding changes in `main`. The `sameLead` check and the later `originalStill` check follow the shallow and deep mutations respectively.

### 8.5 Compile-fail: calling `Object.clone` from outside

File: [`examples/06-classes/12-copying-and-defensive-copies/BrokenCloneCall.java`](../examples/06-classes/12-copying-and-defensive-copies/BrokenCloneCall.java)

**Verified `javac` result:**

```text
BrokenCloneCall.java:17: error: clone() has protected access in Object
        Object copy = item.clone();
                          ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Using assignment to snapshot an array | Both names share one array | `clone()` or `Arrays.copyOf` |
| Cloning an array of mutable objects | Elements stay shared | Copy each element |
| Copying only on input | The accessor still leaks | Copy on output or expose elements |
| Copying immutable objects | Wasted work | Share them |
| Validating before copying | Caller can change data in between | Copy first, then validate |
| Deep-copying a shared service | Duplicates something meant to be shared | Copy only owned state |

## 10. Edge Cases and Limitations

- Object graphs with cycles need bookkeeping so each object is copied once.
- A copy constructor of a non-final class copies only the fields it knows about, losing subclass state. On non-final types this is called slicing.
- `Arrays.copyOf` and `clone()` throw `NullPointerException` on a `null` array.
- If a component's static type is open to subclasses, copying with that type's copy constructor may not reproduce the runtime type.

## 11. Performance and Security Considerations

Copies allocate memory in proportion to what is copied. On hot paths, prefer immutable values or narrow accessors. Some APIs intentionally take ownership of an array to avoid copying; when they do, that transfer must be documented clearly.

Defensive copying is a security practice at trust boundaries. If a class checks that an input array contains only allowed values and then keeps the caller's array, the caller can replace those values after the check.

## 12. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Share a reference | No extra work | Coupled mutations |
| Shallow copy | Cheap independent outer object | Shared inner state |
| Deep copy | Full independence | More allocation and code |
| Immutable components | Safe sharing with no copies | New objects when values change |

## 13. Real-World Use Cases

An undo feature can keep a deep copy of a document before an edit.

A cryptographic key holder copies the input `byte[]` so the caller cannot silently alter the key, and returns copies to authorized callers.

Older code using the mutable `java.util.Date` relied heavily on defensive copies. Modern `java.time` types are immutable and can be shared directly.

## 14. Revision and Mastery

- Assignment aliases; it does not copy objects.
- Array cloning and `Arrays.copyOf` are shallow.
- Deep copies duplicate owned mutable components.
- Defensive copies close leaks on input and output.
- Immutable components remove the need to copy.

## 15. Exercises

1. Predict `a[0]` after `int[] a = {5}; int[] b = a; b[0] = 1;`.
2. Why is `team.lead() == shallow.lead()` true?
3. Write a method that deep-copies an `int[][]`.
4. Find both leaks: `final class Keys { private final byte[] key; Keys(byte[] k) { key = k; } byte[] key() { return key; } }`.
5. Should a `String` field be defensively copied?
6. Why validate the copy rather than the original argument?
7. Give an alternative to returning a full copy of an internal array.
8. Why is a copy constructor usually preferred over `Object.clone` for custom classes?

## 16. Exercise Solutions

1. `1`, because `a` and `b` share the array.
2. The shallow copy reused the same `Person` reference.
3. ```java
   static int[][] deepCopy(int[][] grid) {
       int[][] result = new int[grid.length][];
       for (int i = 0; i < grid.length; i++) {
           result[i] = grid[i].clone();
       }
       return result;
   }
   ```
4. The constructor keeps the caller's array and `key()` returns the internal array. Use `k.clone()` and `key.clone()`.
5. No. `String` is immutable.
6. The caller could otherwise modify the original between validation and copying.
7. Return individual elements or computed results.
8. A copy constructor is explicit, type-safe, and needs no marker interface or exception handling.

## 17. Interview Questions

1. What is the difference between a shallow and a deep copy?
2. What is a defensive copy?
3. Is `array.clone()` deep or shallow?
4. Is Java pass-by-reference?

## 18. Interview Question Solutions

1. A shallow copy shares referenced components; a deep copy duplicates them.
2. A copy made so that a class's mutable internal state is not shared with callers.
3. Shallow. For primitive arrays that is sufficient.
4. No. Java passes everything by value, and for objects that value is a reference.

## 19. Chapter Summary

- References share objects unless a copy is made.
- Shallow copies duplicate one level; deep copies reach owned mutable components.
- Defensive copies protect encapsulation at both the input and output boundaries.
- Copy constructors and factories are the straightforward way to copy objects.

## 20. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Array utilities in depth | Module 11 |
| Collection copies and unmodifiable views | Module 12 |
| `Object` and `clone` across hierarchies | Module 07 |

This completes Module 06. Try the [Module 06 assessment](../assessments/module-assessments/06-classes-and-objects-assessment.md), then continue to [Module 07](../07-inheritance-and-polymorphism/README.md).

## 21. References and Further Reading

- [JLS Java SE 21, §10.7 Array Members](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html#jls-10.7)
- [`Arrays.copyOf(int[], int)`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#copyOf%28int%5B%5D,int%29)
- [`Object.clone()`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#clone%28%29)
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

- Internal behavior → the JVM intrinsic behind array copying belongs to Module 28.
- Language comparisons → copy semantics in other languages are outside this chapter.
