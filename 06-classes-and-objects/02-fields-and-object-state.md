# Fields and Object State

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 02 — Fields and Object State  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/02-fields-and-object-state/FieldState.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenBlankFinal.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **field** as a variable declared on a class.
- Distinguish an **instance field** from a **static field**.
- Predict the default value of a field that has no initializer.
- Explain why a local variable has no default, while a field does.
- Read a field initializer and a constructor assignment as two ways to give a field a starting value.
- State a simple **invariant** for an object's fields, and check that a command preserves it.
- Predict the `javac` error when a blank `final` instance field is never assigned.

## 2. Prerequisites

- [01-class-declarations-and-members.md](01-class-declarations-and-members.md) — class body and members
- [../05-object-oriented-programming/02-objects-state-and-behavior.md](../05-object-oriented-programming/02-objects-state-and-behavior.md) — state and separate objects
- [../05-object-oriented-programming/05-encapsulation-introduction.md](../05-object-oriented-programming/05-encapsulation-introduction.md) — `private` fields
- [../02-java-fundamentals/03-literals-and-variables.md](../02-java-fundamentals/03-literals-and-variables.md) — locals, fields, and defaults
- [../02-java-fundamentals/10-final-and-constants.md](../02-java-fundamentals/10-final-and-constants.md) — `final` variables

Refreshers used here:

- An object holds state. Two objects of one class keep separate instance fields.
- A local variable must be assigned before it is read.
- `private` hides a field from other classes.
- `final` means the variable is assigned once.
- `this` is the current object inside a constructor or instance method.

This chapter uses those tools. The new question is how fields store object state, including defaults and simple state rules.

## 3. Why This Concept Exists

Module 05 treated state as "the data an object holds." That data lives in fields. If a field starts as `null` when the designer meant `""`, a later call can throw `NullPointerException`. If two accounts accidentally share one `cents` field, a deposit into one account changes the other.

Fields are also where invariants live. An account whose balance should never be updated by a zero deposit needs that rule written next to the field writes. Module 09 deepens encapsulation design. This chapter previews the idea: fields hold state, and the type should keep that state meaningful.

## 4. Conceptual Explanation

### 4.1 A field is a variable declared on a class

A **field** is a member variable of a class (JLS §8.3). It is declared in the class body, not inside a method.

```java
class Account {
    private final String owner;
    private int cents;
}
```

`owner` and `cents` are fields. `amount` in `deposit(int amount)` is a parameter, not a field. A variable declared inside `main` is a local, not a field.

The Verified `Account` keeps both fields `private`. Callers use methods. The teaching `Blank` type leaves fields visible so the default values are easy to print.

### 4.2 Instance fields belong to one object

An **instance field** is a field declared without `static`. Each object has its own copy (JLS §8.3.1.1, refreshed from Module 04).

The Verified program created `ada` at `100` and `lin` at `40`. After `ada.deposit(25)`, the run printed `adaAfter=Ada:125` and `linStill=Lin:40`. Ada's `cents` changed. Lin's `cents` did not.

A **static field** belongs to the class and is shared. Chapter 06 teaches static members. This chapter's teaching types use instance fields, plus the reminder that a static field is the shared kind.

```mermaid
flowchart TD
  cls["class Account: owner, cents"] --> ada["ada: Ada, 125"]
  cls --> lin["lin: Lin, 40"]
```

The diagram is the state after Ada's deposit. One class declares the fields. Each object stores its own values.

### 4.3 Fields receive default values

JLS §4.12.5: each instance variable is initialized with a default value when the object is created.

| Field type | Default value |
|------------|---------------|
| `byte`, `short`, `int`, `long` | zero |
| `float`, `double` | positive zero |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| Any reference type | `null` |

The Verified `Blank` class declares `count`, `ready`, and `label` with no initializers. After `new Blank()`, the run printed `defaultCount=0`, `defaultReady=false`, and `defaultLabelNull=true`.

A default is a legal starting value. It is often a poor domain value. A `String` field that defaults to `null` is not an empty name. Prefer an explicit initializer or a constructor assignment when the object needs a meaningful start.

Module 02 already showed these defaults. This chapter applies them to object state: a newly created object has field values even before a constructor body writes them. Chapter 05 teaches the full initialization order.

### 4.4 Locals still have no defaults

A local variable must be explicitly given a value before it is used (JLS §4.12.5). The compiler checks definite assignment.

```java
void demo() {
    int local;
    // System.out.println(local); // does not compile
}
```

The same name as a field would have printed `0`. Locals do not get that default. Module 02 taught this contrast. It still matters here: reading `ada.cents` is legal if `cents` is accessible, even when no constructor assigned it. Reading an unassigned local is not legal.

### 4.5 Initializers and constructors write starting values

A field declaration may include an initializer:

```java
int cents = 0;
```

A constructor may also assign the field:

```java
Account(String owner, int cents) {
    this.owner = owner;
    this.cents = cents;
}
```

The Verified `Account` uses the constructor form. `new Account("Ada", 100)` stores `"Ada"` and `100`. Those values replace whatever default the fields received at creation. If a field also had an initializer, the constructor assignment would replace that initializer's value. Chapter 05 traces that order.

`owner` is `final`. It is assigned once, in the constructor. `cents` is not `final`, because deposits change it.

Chapter 04 teaches constructors in full. Chapter 05 teaches the order of defaults, initializers, and constructors. The local rule is enough here: a field can start from a default, an initializer, or a constructor assignment, and object state is the current field values after those writes.

### 4.6 A blank final field must be assigned

A **blank final** is a `final` field with no initializer. A blank `final` instance field must be definitely assigned by the end of every constructor (JLS §8.3.1.2).

The compile-fail program declares `final String owner;` and a constructor that never assigns `owner`. `javac` reported:

```text
BrokenBlankFinal.java:28: error: variable owner might not have been initialized
    }
    ^
1 error
```

The constructor ends without giving `owner` a value. A `final` instance field cannot stay at its default if the class never assigns it.

### 4.7 Invariants preview: rules about field state

An **invariant** is a rule that should remain true of an object's state after construction and after each command.

For the Verified `Account`, a simple invariant is:

- `owner` stays the name given at construction
- after construction, `cents` changes only through `deposit`
- a non-positive deposit leaves `cents` unchanged

After construction and `ada.deposit(25)`, the run printed `adaOwner=Ada` and `adaCents=125`. After `ada.deposit(0)`, it printed `adaAfterReject=125`. The rejected command preserved the balance.

This is a preview. The teaching constructor still accepts any starting `cents`, including a negative start. A stricter account would reject that start. Module 09 deepens encapsulation design. The local habit is: name the field rules, and make writes go through methods that preserve them.

### 4.8 Visible teaching fields versus production fields

`Blank` leaves fields visible so defaults can be printed from `main`. `Account` hides fields, as Module 05 taught. Both are legal. Production types with state rules usually hide fields so callers cannot skip the methods that preserve invariants.

## 5. Mechanism and Execution Flow

For `new Blank()`:

1. The object is created.
2. `count` receives `0`, `ready` receives `false`, and `label` receives `null`.
3. `Blank` declares no constructor, so the default constructor runs and writes nothing more.
4. `main` reads the default field values.

For `new Account("Ada", 100)` then `ada.deposit(25)`:

1. The object is created and instance fields receive defaults.
2. The constructor assigns `owner` and `cents`.
3. `deposit(25)` adds `25` to this object's `cents`.
4. Lin's fields are a different object's state and stay unchanged.

```mermaid
flowchart TD
  create["new creates the object"] --> defaults["Instance fields receive defaults"]
  defaults --> ctor["Constructor or initializer writes starting values"]
  ctor --> state["Object state is the current field values"]
  state --> command{"Does a command write a field?"}
  command -->|yes| updated["That object's fields change"]
  command -->|no| same["Fields stay as they were"]
```

Follow the arrows from creation to later commands. Defaults come first. Later writes produce the state the program observes.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Field** | Variable declared on a class |
| **Instance field** | Field stored separately on each object |
| **Static field** | Field belonging to the class; shared |
| **Default value** | Initial field value from JLS §4.12.5 when no other value has been written yet |
| **Field initializer** | `=` expression on a field declaration |
| **Blank final** | `final` field with no initializer |
| **Invariant** | Rule that should remain true of an object's state |

## 7. Syntax and Language Rules

- Declare a field in the class body: `private int cents;`
- An instance field belongs to one object.
- A field with no initializer receives a default value.
- A local has no default and must be assigned before use.
- A `final` field must be assigned once.
- A blank final that is never assigned fails to compile.
- `private` fields are read and written by methods of the same class.

## 8. Step-by-Step Examples

### 8.1 Defaults on a blank object (Illustrative)

```java
Blank blank = new Blank();
System.out.println(blank.count);
System.out.println(blank.label == null);
```

`count` prints `0`. The `label` test prints `true`. Those are field defaults, not constructor arguments.

### 8.2 Verified program

File: [`examples/06-classes/02-fields-and-object-state/FieldState.java`](../examples/06-classes/02-fields-and-object-state/FieldState.java)

The teaching types and the key lines of `main`, shown here as an Illustrative excerpt. The printed lines below come from the linked Verified file.

```java
class Blank {
    int count;
    boolean ready;
    String label;
}

class Account {
    private final String owner;
    private int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    String owner() {
        return owner;
    }

    int balance() {
        return cents;
    }

    String label() {
        return owner + ":" + cents;
    }

    void deposit(int amount) {
        if (amount > 0) {
            cents = cents + amount;
        }
    }
}

Blank blank = new Blank();
Account ada = new Account("Ada", 100);
Account lin = new Account("Lin", 40);
ada.deposit(25);
ada.deposit(0);
```

`Blank` shows defaults. `Account` stores starting state in fields, keeps two objects separate, and refuses a zero deposit so the balance stays put.

```bash
javac FieldState.java
java FieldState
```

**Verified output:**

```text
defaultCount=0
defaultReady=false
defaultLabelNull=true
adaStart=Ada:100
linStart=Lin:40
adaAfter=Ada:125
linStill=Lin:40
adaOwner=Ada
adaCents=125
adaAfterReject=125
```

Reading the important results:

- `defaultCount=0`, `defaultReady=false`, and `defaultLabelNull=true` show field defaults on `Blank`.
- `adaStart=Ada:100` and `linStart=Lin:40` show constructor-written state on two objects.
- `adaAfter=Ada:125` and `linStill=Lin:40` show that a deposit changed only Ada's `cents`.
- `adaOwner=Ada` and `adaCents=125` show the invariant preview after a successful deposit.
- `adaAfterReject=125` shows that `deposit(0)` left the balance unchanged.

### 8.3 Compile-fail: blank final never assigned

File: [`examples/06-classes/02-fields-and-object-state/BrokenBlankFinal.java`](../examples/06-classes/02-fields-and-object-state/BrokenBlankFinal.java)

```bash
javac BrokenBlankFinal.java
```

**Verified `javac` result:** `variable owner might not have been initialized`. One error. The program does not run.

### 8.4 A local mistaken for a field (Illustrative)

```java
void show() {
    int cents;
    System.out.println(cents);
}
```

`cents` here is a local. It has no default. `javac` rejects the read. An instance field named `cents` would have started at `0`.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Assuming a `String` field starts as `""` | The default is `null` | Assign a real starting value |
| Assuming a local `int` starts at `0` | Locals have no default | Initialize the local |
| Sharing one `cents` field for every account | That would be a static field | Use an instance field |
| Leaving a blank `final` unassigned | The compiler requires a definite assignment | Assign it in the constructor |
| Letting callers write fields that have rules | Invariants can be skipped | Hide fields; write through methods |
| Treating a default as a meaningful domain value | `0` or `null` may be illegal in the model | Initialize explicitly |

## 10. Edge Cases and Limitations

- Array components also receive defaults. Module 03 taught arrays.
- A `final` field can still refer to a mutable object. `final int[] deposits` still allows slot writes. Chapter 09 deepens immutability.
- Static fields receive defaults when the class is prepared. Chapter 06 teaches static members.
- This chapter does not print initialization order traces. Chapter 05 does.
- The teaching `Account` constructor does not reject a negative start. That stricter invariant is left as a design exercise.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Relying on field defaults | Short declarations | `null` and `0` often surprise callers |
| Constructor assignment | Each object can start with caller-supplied values | Every constructor must leave fields meaningful |
| Field initializers | Same start for every object | Less flexible than constructor arguments |
| Hidden fields plus methods | Invariants can be checked in one place | Callers must use the methods |
| Visible teaching fields on `Blank` | Defaults are easy to print | Callers can write the fields directly |

## 12. Real-World Use Cases

A session object starts with `ready = false` as an explicit initializer, not as an accidental default. Callers can trust the flag.

A customer record assigns `name` in the constructor and keeps it `final`. Later code can read the name without wondering whether it is still `null`.

A bank account stores `cents` in an instance field. Deposits write that field through a method that refuses non-positive amounts.

## 13. Revision and Mastery

Track B summary:

- Fields are class variables that hold state.
- Instance fields belong to one object.
- Fields receive JLS defaults; locals do not.
- Initializers and constructors write starting values.
- A blank final must be assigned.
- An invariant is a state rule the type should preserve.

Ask:

1. What is the default value of an `int` field? Of a `String` field?
2. Why did `linStill=Lin:40` stay true after Ada's deposit?
3. Why is reading an unassigned local different from reading an unassigned field?
4. What does a blank final require?
5. What invariant does the Verified `deposit(0)` call preserve?
6. Why does `Blank` leave fields visible while `Account` hides them?
7. When does Chapter 05 deepen this chapter's initialization story?

## 14. Exercises

1. Declare a private instance field `cents` of type `int`.
2. After `new Blank()`, what are `count`, `ready`, and `label` in the Verified program?
3. Ada starts at `100` and deposits `25`. What is `ada.balance()`?
4. Why does Lin's label stay `Lin:40` after Ada deposits?
5. A local `int cents;` is read before assignment. What happens?
6. Why does `BrokenBlankFinal.java` fail to compile?
7. Give one invariant for the Verified `Account`.
8. Why is a default `null` owner a poor account state?
9. Is `amount` in `deposit(int amount)` a field?
10. Why does this chapter preview invariants without teaching full encapsulation design?

## 15. Exercise Solutions

1. `private int cents;`
2. `0`, `false`, and `null`.
3. `125`
4. Each object has its own `cents` field. Ada's deposit writes Ada's field.
5. `javac` rejects the read because the local might not have been initialized.
6. The blank final `owner` is never assigned in the constructor.
7. A non-positive deposit leaves `cents` unchanged. Another acceptable answer: `owner` stays the constructed name.
8. Later calls that use the owner can fail, and `null` is not a person's name.
9. No. It is a parameter.
10. The local job is fields, defaults, and a first state rule. Module 09 deepens encapsulation design.

## 16. Interview Questions

1. What is a field?
2. What default does a reference field receive?
3. How do instance fields differ from static fields?
4. What is a blank final?
5. What is an invariant?

## 17. Interview Question Solutions

1. A variable declared on a class, as opposed to a local or a parameter.
2. `null`
3. An instance field belongs to one object. A static field belongs to the class and is shared.
4. A `final` field with no initializer, which must still be assigned once.
5. A rule that should remain true of an object's state after construction and updates.

## 18. Chapter Summary

- Fields store object state.
- Instance fields are per object; defaults apply when no value has been written.
- Locals must be assigned before use.
- Constructors and initializers give fields meaningful starts.
- Invariants are state rules the type should preserve.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Instance methods and `this` | Chapter 03 (`03-instance-methods-and-this.md`) |
| Constructors | Chapter 04 |
| Initialization order | Chapter 05 |
| Static members | Chapter 06 |
| Encapsulation design | Module 09 |

Next: Chapter 03 (`03-instance-methods-and-this.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §4.12.5 Initial Values of Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.5)
- [JLS §8.3 Field Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3)
- [JLS §8.3.1.1 `static` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.1)
- [JLS §8.3.1.2 `final` Fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.3.1.2)
- [Module 02 Chapter 03 — Literals and Variables](../02-java-fundamentals/03-literals-and-variables.md)
- [Module 06 Chapter 01 — Class Declarations and Members](01-class-declarations-and-members.md)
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

- Performance → field access cost is negligible here.
- Security → hidden fields are previewed; encapsulation design is Module 09.
- Internal behavior → object layout is deferred to Module 25; this chapter uses the JLS field model.
- Language comparisons → other languages' property syntax is outside this Java-first module.
