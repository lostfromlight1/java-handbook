# Objects, State, and Behavior

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 02 — Objects, State, and Behavior  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/02-objects-state-and-behavior/ObjectState.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define an object's **state** as the data it currently holds.
- Define **behavior** as operations that read or change that state.
- Predict that two objects of the same class keep separate state.
- Distinguish **identity** from **values**: two objects can hold the same field values and still be different objects.
- Explain **aliasing**: two variables can refer to one object.
- Use `==` on references as an identity test, and compare field values by hand when the question is about contents.

## 2. Prerequisites

- [01-why-object-oriented-programming.md](01-why-object-oriented-programming.md) — why objects keep data and operations together
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — `==` versus `equals` for `String`
- [../04-methods-and-functions/06-pass-by-value.md](../04-methods-and-functions/06-pass-by-value.md) — copied references and aliasing
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — instance fields and instance methods
- [../04-methods-and-functions/10-method-design.md](../04-methods-and-functions/10-method-design.md) — query versus command

Refreshers used here:

- An object is one instance of a class. A reference variable holds a reference to an object, or `null`.
- An instance field belongs to one object.
- `==` on `String` references asks whether both names refer to the same object. `equals` compares text.
- Assignment copies a reference. It does not copy the object.
- A command changes state. A query reads state.

## 3. Why This Concept Exists

Chapter 01 showed why an account should keep its name and balance together. The next questions are practical:

- What is the account's state right now?
- What happens when one account deposits?
- If two accounts both have balance `100`, are they the same account?
- If two variables both name one account, what does a deposit through one name do to the other?

Without those distinctions, a program can update the wrong object, treat two customers as one, or miss a change that arrived through an alias.

## 4. Conceptual Explanation

### 4.1 State is the object's current data

**State** is the data an object holds at a moment. For the Verified `Counter`, the state is the `count` field.

`new Counter(1)` creates an object whose state starts at `1`. After `increment()`, that object's state is `2`. The class `Counter` describes that every counter has a count. The object holds the current number.

State can change. A counter that only ever held `1` would still have state. The useful point is that the object remembers the current value between calls.

The teaching `Counter` leaves `count` visible, the same shortcut Chapter 01 used for `Account`. Chapter 05 hides fields. The field `count` and the query `count()` can share a spelling because one is a variable and the other is a method. Calls are recognized by parentheses.

### 4.2 Behavior reads or changes state

**Behavior** is what the object can do. In Java, instance methods are the usual form of that behavior.

- `increment()` is a command. It changes `count`.
- `count()` is a query. It returns the current count and leaves it unchanged.

The Verified program printed `first=2` after `first.increment()`. The query `first.count()` then reported the new state.

Behavior uses the receiver's state. `first.increment()` updates `first`. It does not update every `Counter` in the program.

### 4.3 Two objects keep separate state

The Verified program created `first` and `second`, both starting at `1`. After only `first.increment()`, the run printed `first=2` and `second=1`.

Each object has its own `count` field (JLS §8.3.1.1, refreshed from Module 04). Changing one object's field leaves the other object's field alone.

```mermaid
flowchart TD
  first["first refers to Counter A, count 2"] --> a["Object A"]
  second["second refers to Counter B, count 1"] --> b["Object B"]
  alias["alias refers to Counter A"] --> a
```

The diagram is the state after the alias assignment later in the program. `first` and `alias` reach object A. `second` reaches object B. A and B can hold different counts because they are different objects.

### 4.4 Identity asks which object this is

**Identity** asks whether two references name the same object. It does not ask whether the objects currently look alike.

JLS §15.21.3: for reference types, `==` is `true` when both operands are `null` or both refer to the same object.

The Verified run printed `startSameObject=false`. `first` and `second` were different objects from the moment they were created, even though both started at `1`.

Identity stays with the object. Incrementing `first` does not make it become `second`. Creating a new counter creates a new identity.

This chapter does not print a memory address. Identity is the language idea: same object or different object. Module 06 deepens `equals` and `hashCode`.

### 4.5 Values ask what the object currently holds

**Values** are the field contents. Two objects can have equal values and different identities.

At the start of the Verified run, `startSameCount=true` and `startSameObject=false`. The counts matched. The objects did not.

After `first.increment()`, `sameCount=false` because the counts were `2` and `1`. The identity result stayed `sameObject=false`.

The teaching program compares counts with `first.count() == second.count()`. That `==` is on `int` values, so it compares numbers. Module 02 already taught that `==` on `int` compares the primitive values.

Do not use `==` on two `Counter` references when the question is "do they have the same count?" That `==` asks identity. Compare the fields, or later use a documented `equals` method.

### 4.6 Aliasing: two names, one object

**Aliasing** means two variables refer to the same object. Module 04 Chapter 06 already showed this for arrays.

```java
Counter alias = first;
```

The assignment copies the reference stored in `first`. It does not create a second counter. The Verified run printed `aliased=true`.

Then `alias.increment()` changed the one shared object. The run printed `firstAfterAlias=3` and `alias=3`. `secondStill=1` showed that the other object was untouched.

A write through either alias is visible through the other name, because both names reach the same state.

### 4.7 Reassigning a variable does not destroy the object

If `first` is later assigned a different reference, the original object can remain alive if `alias` still refers to it. The variable changed. The object did not vanish merely because one name moved on.

This chapter's Verified program keeps `first` pointing at the original object. The rule still matters: identity belongs to the object, and variables are names that can be rebound.

```java
Counter alias = first;
first = new Counter(1);
```

After those two lines, `alias` still refers to the original object. `first` refers to a newly created counter. The original object remains reachable through `alias`.

### 4.8 `String` already taught a version of this

Module 02 showed that two `String` objects can hold the same characters while `==` is `false`. User-defined types follow the same identity rule. The new work is to apply it to objects whose state your own methods change.

`equals` for a user type is Module 06. Until then, compare the fields that matter, and use `==` when the question is identity or `null`.

### 4.9 Behavior should respect the object's state

A command such as `increment` is allowed to change state. A query such as `count()` should leave state unchanged, as Chapter 10 of Module 04 taught.

If `count()` also incremented, a caller who only wanted to read would change the object. Identity would stay the same. The values would change as a hidden side effect.

## 5. Mechanism and Execution Flow

For the Verified program:

1. `new Counter(1)` creates object A. `first` refers to A.
2. `new Counter(1)` creates object B. `second` refers to B.
3. The counts match. `first == second` is `false`.
4. `first.increment()` changes A's count to `2`. B stays `1`.
5. `alias = first` copies A's reference into `alias`.
6. `alias.increment()` changes A's count to `3`. `first.count()` is also `3`.
7. B remains `1`.

```mermaid
flowchart TD
  create["new creates a distinct object"] --> state["The object holds its own field values"]
  state --> call["An instance call uses the receiver's state"]
  call --> change{"Does the method write a field?"}
  change -->|yes| updated["That object's state changes"]
  change -->|no| same["That object's state stays as it was"]
  updated --> alias{"Do two variables refer to this object?"}
  same --> alias
  alias -->|yes| visible["The change is visible through both names"]
  alias -->|no| oneName["Only names of this object see the change"]
```

Follow the arrows from the top. Creation makes identity. Fields hold values. A call uses one receiver. Aliases share that receiver's state.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **State** | The data an object currently holds |
| **Behavior** | Operations that read or change that state |
| **Identity** | Which object a reference names |
| **Values** | The current field contents |
| **Aliasing** | Two or more variables referring to the same object |
| **`==` on references** | Identity test: same object, or both `null` |

## 7. Syntax and Language Rules

- Each object has its own instance fields.
- An instance method runs on one receiver and uses that receiver's state.
- `==` on object references tests identity (JLS §15.21.3).
- `==` on `int` values tests numeric equality.
- Assignment of a reference copies the reference, not the object.
- A write through one alias is visible through the other aliases of that object.

## 8. Step-by-Step Examples

### 8.1 Two counters with matching start values (Illustrative)

```java
Counter first = new Counter(1);
Counter second = new Counter(1);
boolean sameCount = first.count() == second.count();
boolean sameObject = first == second;
```

`sameCount` is `true`. `sameObject` is `false`. The objects agree on the current value and remain distinct.

### 8.2 Verified program

File: [`examples/05-oop/02-objects-state-and-behavior/ObjectState.java`](../examples/05-oop/02-objects-state-and-behavior/ObjectState.java)

The teaching type and the key lines of `main`, shown here as an Illustrative excerpt:

```java
class Counter {
    int count;

    Counter(int start) {
        this.count = start;
    }

    void increment() {
        count = count + 1;
    }

    int count() {
        return count;
    }
}

Counter first = new Counter(1);
Counter second = new Counter(1);
System.out.println(first.count() == second.count());
System.out.println(first == second);
first.increment();
Counter alias = first;
alias.increment();
```

`count` is the field that stores state. `count()` is the query that reads it. `increment()` writes the field of the receiver. `first == second` asks identity. `first.count() == second.count()` asks whether the two `int` values match.

```bash
javac ObjectState.java
java ObjectState
```

**Verified output:**

```text
startSameCount=true
startSameObject=false
first=2
second=1
sameObject=false
sameCount=false
aliased=true
firstAfterAlias=3
alias=3
secondStill=1
```

Reading the important results:

- `startSameCount=true` and `startSameObject=false` separate values from identity.
- `first=2` and `second=1` show separate state after one increment.
- `sameObject=false` shows that the two original objects are still distinct after the increment.
- `sameCount=false` shows that the values now differ.
- `aliased=true` shows that `alias` and `first` name one object.
- `firstAfterAlias=3` and `alias=3` show a write through the alias.
- `secondStill=1` shows that the other object kept its own state.

### 8.3 Comparing identity when the question is contents (Illustrative)

```java
if (first == second) {
    System.out.println("same counter");
}
```

This test succeeds only when `first` and `second` refer to one object. Two counters that both hold `1` fail the test. If the question is the count, compare `first.count()` and `second.count()`.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Using `==` to ask whether two counters have the same count | `==` asks whether they are the same object |
| Expecting two `new Counter(1)` objects to be the same object | Each `new` creates a distinct object |
| Incrementing one counter and expecting every counter to change | Each object has its own state |
| Assigning `alias = first` and expecting a copy of the counter | The assignment copies the reference |
| Reassigning one variable and assuming the object is gone | Another alias can still refer to that object |
| Treating a query that mutates as a harmless read | The values change even though identity stays the same |

## 10. Edge Cases and Limitations

- `first == null` is an identity test against the null reference. It does not read a field.
- Calling a method on `null` throws `NullPointerException`, as Module 04 recorded.
- Arrays are objects. Two array variables can alias one array, as Module 04 showed.
- `String` interning can make some `==` tests on strings succeed. Module 02 warned against using `==` for text content. This chapter's `Counter` objects are created with `new`, so each `new` is a distinct object.
- `equals` and `hashCode` are deferred to Module 06.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Compare identity with `==` | Answers "same object?" | Wrong tool for "same values?" |
| Compare fields by hand | Clear for a small teaching type | Easy to forget a field as the type grows |
| Share one object through aliases | Several names can use one state | A write through one name surprises the others |
| Give each caller its own object | Independent state | More objects to create and track |

Decide first whether the question is identity or values. Then choose `==` or a field comparison.

## 12. Language Comparisons

| Language | Identity versus values |
|----------|------------------------|
| Java | `==` on references tests identity. Field comparison or `equals` tests values. |
| Python | `is` tests identity. `==` usually tests values. |
| JavaScript | `===` on objects tests identity. There is no built-in deep value equality for ordinary objects. |

Java's `==` is closer to Python's `is` than to Python's `==` when the operands are objects.

## 13. Real-World Use Cases

- Two bank-account objects with the same balance are still two accounts
- A shared configuration object aliased by two parts of a program
- Checking `account == null` before calling a method
- Reading a counter without changing it

## 14. Revision and Mastery

Track B recap:

- State is current data. Behavior reads or changes that data.
- Each object has its own instance fields.
- Identity is which object. Values are current contents.
- `==` on references tests identity.
- Aliases share one object's state.

Mastery checks:

1. Why was `startSameObject` false when both counters started at `1`?
2. Why did `firstAfterAlias` become `3` after `alias.increment()`?
3. Why is `first.count() == second.count()` a different question from `first == second`?

## 15. Exercises

### Beginner

1. What is the state of a `Counter` in the Verified program?
2. Which Verified method is a command, and which is a query?
3. What does `first == second` test?
4. What does `alias = first` copy?

### Intermediate

5. Why did `second` stay `1` after `first.increment()`?
6. Why was `startSameCount` true while `startSameObject` was false?
7. After `alias.increment()`, why did `first.count()` print `3`?
8. Why is `==` the wrong test for "do these two counters hold the same count?"

### Advanced

9. If `first` is assigned a new `Counter` after `alias = first`, what object does `alias` still refer to?
10. A method named `count()` increments the field and then returns it. Why does that break the query idea from Module 04?
11. Two `String` objects hold `"Ada"`. Which operator asks whether they are the same object, and which method asks whether the text matches?

## 16. Interview Questions

1. **What is object state?** The data the object currently holds.
2. **What is identity?** Which object a reference names, independent of the current field values.
3. **What does `==` do on two object references?** It tests whether they refer to the same object, or are both `null`.
4. **What is aliasing?** Two variables referring to one object, so a write through one name is visible through the other.
5. **Can two objects have the same field values?** Yes. Matching values do not make them the same object.

## 17. Solutions and Discussion

1. The current `count` field.
2. `increment()` is a command. `count()` is a query.
3. Whether `first` and `second` refer to the same object.
4. The reference stored in `first`. It does not copy the `Counter` object.
5. `first` and `second` are different objects with separate `count` fields.
6. Both objects started with count `1`, and `new` created two identities.
7. `alias` and `first` referred to the same object, so the increment changed the count that `first` reads.
8. That `==` tests identity. Two different counters can hold the same count.
9. The original object, the one `first` referred to at the assignment.
10. A query should leave state unchanged. Incrementing inside `count()` is a hidden command.
11. `==` asks identity. `equals` asks whether the character sequences match.

## 18. Chapter Summary

- State is an object's current data. Behavior reads or changes that data.
- Two objects of one class keep separate instance fields.
- Identity asks which object. Values ask what the object holds.
- `==` on references tests identity.
- Aliases share one object's state.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Classes as blueprints | Chapter 03 (`03-classes-as-blueprints.md`) |
| `equals` and `hashCode` | Module 06 |
| Immutability | Module 06 |
| Heap and garbage collection | Modules 25 and 27 |

Next: Chapter 03 (`03-classes-as-blueprints.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §15.21.3 Reference Equality Operators `==` and `!=`](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21.3)
- [JLS §8.3.1.1 `static` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.1)
- [JLS §4.3.1 Objects](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.3.1)
- [Module 05 Chapter 01 — Why Object-Oriented Programming](01-why-object-oriented-programming.md)
- [Module 05 index](README.md)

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

- Performance → identity comparison cost is negligible; heap layout is deferred.
- Security → aliasing of mutable state is noted; defensive copies belong to Module 06.
- Internal behavior → object headers and identity hash codes are deferred; this chapter uses the JLS identity model.
