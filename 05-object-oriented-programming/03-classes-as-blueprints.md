# Classes as Blueprints

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 03 — Classes as Blueprints  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/03-classes-as-blueprints/ClassBlueprints.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define a **class** as a named type that describes fields and methods.
- Define an **object** as one instance of a class, created with `new`.
- Explain the blueprint picture: one class, many objects.
- Create several instances of one class and predict that each instance keeps its own state.
- Read a simple class declaration and a matching `new` expression.
- Use a declared constructor, and recognize the default constructor when a class declares none.
- Distinguish changing one object's state from changing the class.

## 2. Prerequisites

- [02-objects-state-and-behavior.md](02-objects-state-and-behavior.md) — state, behavior, identity, and values
- [01-why-object-oriented-programming.md](01-why-object-oriented-programming.md) — why objects keep data and operations together
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — class, object, `new`, constructors, instance methods
- [../02-java-fundamentals/03-literals-and-variables.md](../02-java-fundamentals/03-literals-and-variables.md) — variables and types

Refreshers used here:

- A **type** names what a value is. `int` is a primitive type. `Account` is a class type.
- A reference variable holds a reference to an object, or `null`.
- `new Account("Ada", 100)` creates an `Account` object.
- An instance field belongs to one object. An instance method runs on a receiver.
- If a class declares no constructor, the compiler supplies a default constructor with no parameters.

This chapter uses those tools. The new question is how one class description produces many objects.

## 3. Why This Concept Exists

Chapter 02 showed that two counters can hold different counts. That only works if the program can create more than one counter from the same description.

A class is that description. `Account` says that every account has an owner, a balance in cents, and operations such as `deposit`. The class is written once. The program can then create Ada's account, Lin's account, and a guest account from that same description.

Without the class-versus-object distinction, a beginner often treats the class name as if it were already an account. `Account.deposit(25)` looks tempting and is illegal for an instance method. The class is the blueprint. The object is the thing that has a balance.

## 4. Conceptual Explanation

### 4.1 A class is a named type and a blueprint

A **class** is a named type whose body can declare fields, constructors, and methods. In this handbook, `class Account { ... }` introduces the type `Account`.

The class is a blueprint in a practical sense:

- It names the fields every account will have.
- It names the operations every account can perform.
- It does not, by itself, hold Ada's current balance.

The class also acts as a type. After `Account ada = new Account("Ada", 100);`, the variable `ada` has type `Account`. The compiler uses that type to decide which fields and methods `ada` may use.

JLS §4.3.1: an object is a class instance or an array. This chapter focuses on class instances. Arrays remain objects of a different kind, already introduced in Module 03.

### 4.2 An object is one instance

An **object**, in this chapter's usual sense, is one **instance** of a class. `new Account("Ada", 100)` creates one `Account` object. A second `new Account("Lin", 40)` creates a second object.

The class exists as a type in the program. The objects exist at run time as the things that hold state. You write the class in source. You create objects while the program runs.

A useful mental model:

| Question | Answer comes from |
|----------|-------------------|
| What fields does every account have? | The class `Account` |
| What is Ada's balance right now? | The `Account` object that `ada` refers to |
| How many accounts exist? | How many `Account` objects were created and are still in use |

### 4.3 One class, many objects

The Verified program created `ada`, `lin`, `guest`, and `adaTwin` from the same class `Account`. Each `new` produced a distinct object.

The run printed `sameObject=false` for `ada` and `lin`. Later it printed `twinSameObject=false` even though `adaTwin.label()` matched `ada`'s current label `Ada:125`. Matching values do not collapse two instances into one.

Each object has its own instance fields (JLS §8.3.1.1). After `ada.deposit(25)`, the run printed `adaAfter=Ada:125` and `linStill=Lin:40`. The class still described both accounts. Only Ada's object changed.

```mermaid
flowchart TD
  cls["class Account: owner, cents, deposit, label"] --> ada["ada: Ada, 125"]
  cls --> lin["lin: Lin, 40"]
  cls --> guest["guest: Guest, 0"]
  cls --> twin["adaTwin: Ada, 125"]
```

The diagram is the state after Ada's deposit and the later creations. One class description sits at the top. Four objects sit below it. `ada` and `adaTwin` can show the same label and still be different objects.

### 4.4 Creating an instance with `new`

The usual way to create a class instance is a **class instance creation expression**: `new` followed by the class name and an argument list.

```java
Account ada = new Account("Ada", 100);
```

Read that line in two steps:

1. `new Account("Ada", 100)` creates an `Account` object and runs the matching constructor.
2. The assignment stores a reference to that object in `ada`.

The constructor used here is the one declared in `Account`. It receives the owner and the starting cents, then writes those values into this object's fields. `this` is the current object, as Module 04 taught: `this.owner` is this account's `owner` field. Module 06 teaches constructors in full: overloading, `this()`, and initialization order. This chapter uses one constructor so a new account can start with useful state.

`new` is what creates the instance. Declaring `class Account` does not create Ada's account. Declaring `Account ada;` does not create an account either. That declaration only introduces a variable that can later hold a reference.

### 4.5 Declared constructor versus default constructor

The Verified `Account` declares:

```java
Account(String owner, int cents) {
    this.owner = owner;
    this.cents = cents;
}
```

Because that constructor exists, `new Account("Ada", 100)` is the matching creation form. `new Account()` would not match this class, because `Account` has no constructor that takes no arguments. JLS §8.8.9 supplies a default constructor only when the class declares no constructor at all.

The Verified `Ticket` class declares no constructor. JLS §8.8.9: if a class declares no constructor, the compiler supplies a **default constructor** with no parameters. That is why `new Ticket()` is legal.

`Ticket` also writes `String code = "T-1";` in the class body. That field initializer runs when the object is created, so the Verified run printed `ticket=T-1`. Module 06 teaches initialization order. The local rule is enough here: a class with no declared constructor can still be instantiated with `new Ticket()`, and a field initializer can give the new object a starting value.

### 4.6 The class does not hold each object's current state

A common confusion is to treat `Account` as if it stored one shared balance. Instance fields do not work that way.

- The class names the field `cents`.
- Each object stores its own `cents` value.
- `ada.deposit(25)` writes Ada's field.

Static fields, taught in Module 04, belong to the class and are shared. This chapter's teaching types use instance fields only. If a later design needs one shared counter for "how many accounts were created," that would be a static field, with the sharing risks Module 06 and Module 24 discuss.

### 4.7 Variables name objects; they are not the objects

`Account ada` introduces a variable. After `ada = new Account("Ada", 100)`, that variable refers to one object. Chapter 02 already showed that a second variable can alias the same object, and that reassignment can move a name to a different object.

The class-versus-object lesson is related and distinct:

- `Account` is the type and the blueprint.
- `ada` is a name that can refer to one `Account` object.
- The object is the instance that holds `owner` and `cents`.

You can have the class with zero objects. You can have the class with many objects. You cannot have an `Account` object without the class that defines it.

### 4.8 Teaching fields stay visible on purpose

The teaching `Account` leaves `owner` and `cents` visible, the same shortcut Chapters 01 and 02 used. Chapter 05 hides fields. Visible fields make it easy to see that each object has its own state. Production accounts usually keep the balance behind methods.

## 5. Mechanism and Execution Flow

For the Verified program:

1. The program loads the class `Account`. No account object exists yet.
2. `new Account("Ada", 100)` creates object A and runs `Account(String, int)`. `ada` refers to A.
3. `new Account("Lin", 40)` creates object B. `lin` refers to B.
4. `ada == lin` is `false`. The labels are `Ada:100` and `Lin:40`.
5. `ada.deposit(25)` writes A's `cents`. B is unchanged.
6. `new Account("Guest", 0)` creates object C.
7. `new Account("Ada", 125)` creates object D. D's label matches A's label. `ada == adaTwin` is `false`.
8. `new Ticket()` uses the default constructor. The new ticket's `code` is `T-1`.

```mermaid
flowchart TD
  declare["Write class Account"] --> none["No Account object exists yet"]
  none --> create["new Account(...) creates one instance"]
  create --> ctor["The matching constructor writes starting state"]
  ctor --> use["The program calls methods on that object"]
  use --> more{"Need another account?"}
  more -->|yes| create
  more -->|no| done["Each created object keeps its own fields"]
```

Follow the arrows from the top. The class is written first. Each `new` adds one instance. Later calls use the objects, not the class name as a stand-in for an account.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Class** | Named type that describes fields, constructors, and methods |
| **Blueprint** | Informal picture of a class: one description, many instances |
| **Object / instance** | One runtime value created from a class |
| **Class instance creation** | `new` expression that creates an object |
| **Constructor** | Member that initializes a new object |
| **Default constructor** | Constructor supplied when a class declares none (JLS §8.8.9) |
| **Instance field** | Field stored separately on each object |

## 7. Syntax and Language Rules

- `class Name { ... }` declares a class type.
- `new Name(...)` creates one instance and runs a matching constructor.
- A class that declares a constructor with parameters does not automatically keep a no-argument constructor.
- A class that declares no constructor receives a default constructor (JLS §8.8.9).
- Each instance has its own instance fields.
- An instance method is called on an object, not on the class name as if the class were that object.
- Declaring a reference variable does not create an object.

## 8. Step-by-Step Examples

### 8.1 Declaring a class does not create an account (Illustrative)

The teaching `Account` used throughout this chapter is the Verified type: fields, constructor `Account(String, int)`, `deposit`, and `label`. Declaring that class still creates no account object.

```java
void openLater() {
    Account ada;
    // ada.deposit(25); // does not compile: local ada is not assigned
    ada = new Account("Ada", 100);
    ada.deposit(25);
}
```

`Account ada;` introduces a local variable. A local has no default value. Until `ada` is assigned, `javac` rejects a read of `ada`, including `ada.deposit(25)`. The class exists. No `Account` object exists yet.

A field is different. An instance field `Account ada;` starts as `null`. A call such as `ada.deposit(25)` on that field compiles and then fails at run time with `NullPointerException`. Either way, declaring the variable did not create an account.

### 8.2 Creating two instances (Illustrative)

```java
Account ada = new Account("Ada", 100);
Account lin = new Account("Lin", 40);
ada.deposit(25);
```

These lines use the same Verified `Account`, including `Account(String, int)` and `deposit`. Two objects now exist. The deposit changes Ada's object. Lin's object still has its starting cents.

### 8.3 Verified program

File: [`examples/05-oop/03-classes-as-blueprints/ClassBlueprints.java`](../examples/05-oop/03-classes-as-blueprints/ClassBlueprints.java)

The teaching types and the key lines of `main`, shown here as an Illustrative excerpt:

```java
class Account {
    String owner;
    int cents;

    Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    void deposit(int amount) {
        cents = cents + amount;
    }

    String label() {
        return owner + ":" + cents;
    }
}

class Ticket {
    String code = "T-1";
}

Account ada = new Account("Ada", 100);
Account lin = new Account("Lin", 40);
ada.deposit(25);
Account guest = new Account("Guest", 0);
Account adaTwin = new Account("Ada", 125);
Ticket ticket = new Ticket();
```

`Account` is the blueprint. Each `new Account(...)` creates one instance. `Ticket` declares no constructor, so `new Ticket()` uses the default constructor. The field initializer gives every new ticket the code `T-1`.

```bash
javac ClassBlueprints.java
java ClassBlueprints
```

**Verified output:**

```text
sameObject=false
ada=Ada:100
lin=Lin:40
adaAfter=Ada:125
linStill=Lin:40
guest=Guest:0
twinLabel=Ada:125
twinSameObject=false
ticket=T-1
```

Reading the important results:

- `sameObject=false` shows that two `new` expressions created two objects.
- `ada=Ada:100` and `lin=Lin:40` show two instances of one class with different starting state.
- `adaAfter=Ada:125` and `linStill=Lin:40` show that a change to one instance left the other instance alone.
- `guest=Guest:0` shows that the same class can create another object later.
- `twinLabel=Ada:125` and `twinSameObject=false` show matching values with different identity.
- `ticket=T-1` shows a class with no declared constructor, created with `new Ticket()`.

### 8.4 A class used only as a name (Illustrative)

```java
class AccountRules {
    static int maxDeposit() {
        return 10_000;
    }
}
```

`AccountRules` is a class. It can be useful as a named toolbox, as Chapter 01 noted. It is not a blueprint for account objects unless it also describes account state and instance behavior.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Treating the class name as an object | `Account.deposit(25)` has no receiver account | Create an object, then call the instance method on it |
| Thinking `Account ada;` creates an account | A local declaration introduces a variable that must still be assigned; a field starts as `null` | Assign `new Account(...)` before using the object |
| Expecting one shared `cents` for every account | Instance fields belong to each object | Read and write the field through the object that owns it |
| Assuming matching labels mean the same object | Values can match while identity differs | Use `==` for identity; compare fields for values |
| Writing `new Account()` after declaring `Account(String, int)` | A default constructor is supplied only when the class declares no constructor | Call the constructor that the class actually declares |
| Believing a class of only static helpers is an object model | No instance holds account state | Give the domain thing its own class and instances |

## 10. Edge Cases and Limitations

- A class can exist with no objects. Creation is a separate step.
- `new` can fail if the constructor throws. This chapter's constructors only store values.
- Arrays are objects, and they are not class instances in the `Account` sense (JLS §4.3.1). Array creation uses `new int[3]` or an initializer, taught in Module 03.
- Nested classes, anonymous classes, and records create instances with extra rules. Those belong to Modules 06 and 15.
- This chapter does not teach access control. The teaching fields are visible so the blueprint is easy to read.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| One class for many accounts | Shared description; each object keeps its own state | The class must name the fields every account needs |
| Constructor arguments at `new` | A new object starts with useful values | Callers must supply those values |
| Default constructor plus field initializers | Short creation for a simple type | Callers cannot pass starting values unless a constructor is added |
| Visible teaching fields | Easy to inspect state while learning | Callers can write inconsistent values; Chapter 05 hides them |

## 12. Real-World Use Cases

A bank program declares `Account` once. Opening an account is `new Account(...)`. Closing a session does not rewrite the class. It stops using some objects and may create others.

A game declares `Enemy` once and creates many enemy objects. Each enemy has its own position. Damaging one enemy leaves the others unchanged.

A library catalog declares `Book` once. Each copy or each title record is an object, depending on the model. The class is the shared description. The objects are the records the program stores.

## 13. Revision and Mastery

Track B summary:

- A class is a type and a blueprint. An object is one instance.
- `new` creates the instance and runs a constructor.
- One class can produce many objects with separate instance fields.
- A declared constructor determines the legal `new` argument lists.
- No declared constructor means a default constructor is supplied.
- Matching field values do not imply matching identity.

Ask:

1. After `class Account { ... }`, how many account objects exist?
2. What does `new Account("Ada", 100)` create, and what does the assignment store?
3. Why can `ada` and `lin` both have type `Account` and still be different objects?
4. Why did `linStill=Lin:40` remain true after `ada.deposit(25)`?
5. Why is `new Ticket()` legal when `Ticket` declares no constructor?
6. Why is `new Account()` illegal for the Verified `Account`?
7. Does `adaTwin` become the same object as `ada` because both labels are `Ada:125`?

## 14. Exercises

1. Write one sentence that distinguishes `Account` from `ada`.
2. After a local declaration `Account ada;`, has an account object been created? Can `ada.deposit(25)` compile before `ada` is assigned?
3. Create two `Account` objects with the same owner and cents. Are they the same object?
4. If `ada.deposit(25)` runs, what happens to `lin`'s cents?
5. A class declares `Account(String owner, int cents)` and no other constructor. Which creation is legal: `new Account()` or `new Account("Ada", 100)`?
6. A class declares only `String code = "T-1";` and no constructor. Which creation form works?
7. Why is the class called a blueprint in this chapter?
8. Name one fact that belongs to the class, and one fact that belongs to one object.
9. Why does this chapter still show a constructor even though Module 06 teaches constructors?
10. A program has `class Account` and never writes `new Account(...)`. Can it call `ada.deposit(25)` on a live account?

## 15. Exercise Solutions

1. `Account` is the class type and blueprint. `ada` is a variable that can refer to one `Account` object.
2. No. The declaration introduces a local variable. A local must be assigned before use, so `ada.deposit(25)` does not compile yet. An object appears when `new` runs and a reference is stored.
3. No. Each `new` creates a distinct object. The field values can still match.
4. Nothing. `lin` refers to a different object with its own `cents` field.
5. `new Account("Ada", 100)` is legal. `new Account()` does not match the declared constructor.
6. `new Ticket()` works because the compiler supplies a default constructor.
7. One class description can produce many objects, and the class itself is not one of those objects.
8. Class: every account has a `cents` field. Object: Ada's current `cents` is `125`.
9. Instances need a usable creation form. The full constructor rules still belong to Module 06.
10. No. There is no account object to receive the call.

## 16. Interview Questions

1. What is the difference between a class and an object?
2. What does `new` do?
3. When does Java supply a default constructor?
4. Why can two objects of one class hold different field values?
5. Why is declaring a local reference variable not the same as creating an object?

## 17. Interview Question Solutions

1. A class is a named type that describes members. An object is one instance of that class.
2. It creates a class instance and runs a matching constructor, then yields a reference to the new object.
3. When the class declares no constructor at all (JLS §8.8.9).
4. Each object has its own instance fields.
5. A local variable can hold a reference after it is assigned. Creation happens with `new`, or by receiving a reference from elsewhere. An unassigned local cannot even be read.

## 18. Chapter Summary

- A class is a named type and a blueprint for instances.
- An object is one instance, usually created with `new`.
- One class can produce many objects with separate state.
- Constructors initialize new objects; a missing constructor yields a default constructor.
- Matching values do not make two instances the same object.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Messages and method calls on objects | Chapter 04 (`04-messages-and-method-calls-on-objects.md`) |
| Constructors, initialization order, `equals` | Module 06 |
| Access modifiers | Module 09 |
| Nested and anonymous classes | Module 06 |

Next: Chapter 04 (`04-messages-and-method-calls-on-objects.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §4.3.1 Objects](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.3.1)
- [JLS §8.8.9 Default Constructor](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.9)
- [JLS §15.9 Class Instance Creation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.9)
- [Module 05 Chapter 02 — Objects, State, and Behavior](02-objects-state-and-behavior.md)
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

- Performance → allocation cost is a later JVM topic; this chapter is about class versus instance.
- Security → visible teaching fields are a shortcut; encapsulation follows in Chapter 05.
- Internal behavior → class loading and object headers are deferred to Module 26; this chapter uses the JLS class/instance model.
- Language comparisons → other languages' prototype objects are outside this Java-first module.
