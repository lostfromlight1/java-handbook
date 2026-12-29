# Why Object-Oriented Programming

> **Status:** Completed  
> **Module:** 05 — Object-Oriented Programming  
> **Chapter:** 01 — Why Object-Oriented Programming  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/05-oop/01-why-object-oriented-programming/WhyObjects.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain why a program can keep related data and operations together as an **object**.
- Contrast a design that passes parallel arrays through static helpers with a design that uses objects.
- State Java's **OOP bias**: application types are classes, classic `main` lives in a class, and Java has no free functions.
- Choose a static helper when the job is a calculation that needs no object state.
- Recognize that inventing a class is a modeling choice, and that a class used only as a bag of static methods is not yet an object design.
- Create one object with `new` and call an instance method on it, refreshing Module 04.

## 2. Prerequisites

- [../02-java-fundamentals/02-primitive-types.md](../02-java-fundamentals/02-primitive-types.md) — primitives versus references
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — `String` as an object
- [../03-control-flow/08-enhanced-for.md](../03-control-flow/08-enhanced-for.md) — arrays
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — class, object, `new`, instance methods
- [../04-methods-and-functions/10-method-design.md](../04-methods-and-functions/10-method-design.md) — query versus command

Refreshers used here:

- A **class** is a named type that can declare fields and methods.
- An **object** is one instance of a class. `new Account("Ada", 100)` creates an `Account` object.
- A **static method** belongs to the class and needs no receiver object.
- An **instance method** runs on a receiver. `ada.deposit(25)` asks that account to deposit.
- Classic `main` is `static`, so the launcher can call it without constructing the program class.
- Java has primitive values such as `int`, and reference values that point to objects.

This chapter uses those tools. It does not reteach Module 04. The new question is why a program would put data and behavior on objects in the first place.

## 3. Why This Concept Exists

Early programs in this handbook kept data in local variables and arrays, and kept operations in static methods. That shape works for a small calculation. It becomes fragile when several pieces of data describe one thing.

Two accounts need two names and two balances. A common first design stores names in one array and balances in another, then uses the same index for both. The deposit helper receives the balance array and the index. Nothing in the language says that `names[0]` and `balances[0]` belong together. A later edit can sort one array and forget the other.

An object is a way to name that belonging. An `Account` holds its own owner and balance, and `deposit` is an operation of that account. The caller says `ada.deposit(25)`. The account uses its own state.

Object-oriented programming, at this chapter's level, is the practice of modeling a program as objects that hold state and provide behavior. Later chapters in this module add identity, messages, encapsulation, abstraction, inheritance, polymorphism, and composition. This chapter answers the prior question: why introduce objects at all?

## 4. Conceptual Explanation

### 4.1 Data and operations can travel separately

A static helper such as `deposit(int[] balances, int index, int cents)` is a function on a class. It receives every piece of data it needs. That is clear when the data is one number. It is less clear when one real-world thing is split across several variables.

The Verified program first stores:

```java
String[] names = {"Ada", "Lin"};
int[] balances = {100, 40};
```

`names[0]` is `"Ada"` and `balances[0]` is `100` only because the programmer kept the indexes aligned. After `deposit(balances, 0, 25)`, the run printed `arrayAda=Ada:125`. The numbers are correct. The structure still depends on the caller remembering which index belongs to which name.

If a third array stored overdraft limits, every helper would need that array too. Each new field of "an account" becomes another parallel array, or another loose variable.

### 4.2 An object keeps one thing's data together

An object is one runtime value that can hold several fields. JLS §4.3.1: an object is a class instance or an array. A reference value points to an object, or is `null`.

In the Verified program, `Account` declares `owner` and `cents`. `new Account("Ada", 100)` creates one object with those starting values. `ada.deposit(25)` changes that object's `cents`. The run printed `objectAda=Ada:125` and `objectLin=Lin:40`. Lin's object was a different account, so Ada's deposit left Lin unchanged.

The object form does not magically compute a different deposit. Both designs added `25`. The difference is where the balance lives and who is responsible for updating it.

```mermaid
flowchart TD
  arrays["Parallel arrays: names[i] and balances[i]"] --> helper["Static deposit receives arrays and an index"]
  helper --> callerDuty["Caller must keep indexes aligned"]
  object["Account object holds owner and cents"] --> method["ada.deposit uses that object's cents"]
  method --> namedThing["The caller names the account, not an index"]
```

Follow the two paths. The array path puts the pairing duty on the caller. The object path stores the pairing inside the account. The printed balances match because both paths added the same amount.

### 4.3 Behavior belongs with the state it uses

A deposit needs the current balance. If the balance lives on the account, the deposit method can live on the account too. The caller supplies the amount. The receiver supplies the state.

That is the practical meaning of "state and behavior together":

| Design | Where the balance lives | Who updates it |
|--------|-------------------------|----------------|
| Parallel arrays | `balances[index]` | A static helper that receives the array and index |
| Account object | `ada`'s `cents` field | `ada.deposit(amount)` |

Chapter 02 treats state and behavior as the object's two faces. This chapter only needs the reason to put them on one named thing.

### 4.4 Java programs are class-shaped

Java has no free functions. Every method is declared in a type. Classic `main` is a static method of a class. Application types such as `Account` are classes.

That is Java's OOP bias. The language expects you to organize code as types. A file can still contain only static helpers, as many Module 04 examples did. Those helpers are legal Java. They are functions attached to a class, and they do not by themselves create an object model.

Primitives remain primitives. An `int` is not an object. Java is not a language in which "everything is an object." Wrapper types such as `Integer` exist when an `int` must be treated as an object. Module 02 already taught that distinction.

### 4.5 Static helpers remain the right tool for some jobs

`Math.max(3, 8)` needs two numbers and no `Math` object. The Verified program used `Math.max(ada.balance(), lin.balance())` and printed `larger=125`. That call is a calculation. It does not belong to one account.

A static method is the right tool when:

- the result depends only on the arguments
- there is no object whose state the operation should own
- the operation is a library calculation such as `Math.max` or `Integer.parseInt`

An instance method is the right tool when the operation reads or changes one object's state, or when the job is "this account deposits."

Module 04 Chapter 08 taught the calling rules. This chapter uses those rules to choose a design.

### 4.6 A class of only static methods is not an object model

A class named `AccountUtils` with only static methods can still deposit into arrays. The class is then a namespace for functions. Callers still pass the data in. No `Account` object exists.

That style can be useful for pure helpers. It is a weak model of accounts, because the account's data still lives outside any account type.

OOP in this module means objects with state and behavior. A type earns that description when callers create instances and ask those instances to do work.

### 4.7 Modeling has a cost

Objects add names, types, and files. A two-line calculation does not need an `Account` class. A program that will grow more account rules usually does.

Useful questions before inventing a type:

- Is there a thing in the domain with more than one piece of data?
- Will several operations need that same data?
- Would a caller benefit from saying `ada.deposit(25)` rather than passing arrays and indexes?

If the answers are no, a static helper or a local variable is enough.

### 4.8 What this chapter leaves visible on purpose

The Verified `Account` fields are not `private`. Any code in the same package can read `ada.cents`. Chapter 05 introduces hiding internals. This chapter keeps the fields visible so the structure of state-plus-behavior is easy to see.

Inheritance, interfaces, and design patterns are later topics. They are ways to organize objects after objects exist. They are not required to see why one account object is clearer than two parallel arrays.

## 5. Mechanism and Execution Flow

For the object half of the Verified program:

1. `main` starts. No `Account` object exists yet.
2. `new Account("Ada", 100)` creates an object, runs the constructor, and stores the reference in `ada`.
3. `new Account("Lin", 40)` creates a second object.
4. `ada.deposit(25)` runs `deposit` with `ada` as the receiver. That object's `cents` becomes `125`.
5. `lin` still holds `40`.
6. `Math.max` compares the two balances and returns `125`.

For the array half:

1. Two arrays hold names and balances.
2. `deposit(balances, 0, 25)` adds `25` to `balances[0]`.
3. `main` prints `names[0]` and `balances[0]` together, relying on the shared index.

The two halves print the same account numbers. The object half no longer needs an index to name Ada's balance.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Object-oriented programming** | Modeling a program as objects that hold state and provide behavior |
| **Object** | One runtime instance of a class, or an array |
| **Class** | The named type that declares the fields and methods of its instances |
| **State** | The data an object currently holds |
| **Behavior** | Operations that read or change that state |
| **Static helper** | A class method that receives its data as arguments and needs no receiver object |
| **Parallel arrays** | Two or more arrays whose shared index is meant to join related values |
| **Java's OOP bias** | Methods live in types; classic programs start in a class; there are no free functions |

## 7. Syntax and Language Rules

- Every Java method is declared in a type. Java has no free functions.
- `new TypeName(...)` creates an object and runs a constructor.
- An instance method is called on a receiver: `ada.deposit(25)`.
- A static method is called on the class, or by bare name inside the same class.
- Primitive values are not objects.
- A class may declare only static methods. That class is then a home for helpers, and callers still supply the data.

## 8. Step-by-Step Examples

### 8.1 A static helper and loose variables (Illustrative)

```java
static int deposit(int balance, int cents) {
    return balance + cents;
}

int adaBalance = 100;
adaBalance = deposit(adaBalance, 25);
```

This works for one balance. The caller must store the returned value. A second account needs a second variable. A name for each account still lives somewhere else.

### 8.2 Verified program: arrays, then objects

File: [`examples/05-oop/01-why-object-oriented-programming/WhyObjects.java`](../examples/05-oop/01-why-object-oriented-programming/WhyObjects.java)

The object half of that file, shown here as an Illustrative excerpt:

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

    int balance() {
        return cents;
    }

    String label() {
        return owner + ":" + cents;
    }
}

Account ada = new Account("Ada", 100);
Account lin = new Account("Lin", 40);
ada.deposit(25);
System.out.println("objectAda=" + ada.label());
System.out.println("objectLin=" + lin.label());
System.out.println("larger=" + Math.max(ada.balance(), lin.balance()));
```

`Account` holds `owner` and `cents`. The constructor stores the starting values. `deposit` is a command on the receiver. `balance` and `label` are queries. `ada.deposit(25)` changes only Ada's object. `label()` returns text such as `Ada:125` for printing.

```bash
javac WhyObjects.java
java WhyObjects
```

**Verified output:**

```text
arrayAda=Ada:125
arrayLin=Lin:40
objectAda=Ada:125
objectLin=Lin:40
larger=125
```

Reading the important results:

- `arrayAda=Ada:125` shows the parallel-array design after depositing `25` into index `0`.
- `arrayLin=Lin:40` shows that index `1` was left alone.
- `objectAda=Ada:125` and `objectLin=Lin:40` show the same numbers from two `Account` objects.
- `larger=125` shows a static calculation over the two object balances.

The two designs agree on the amounts. The object design keeps each name with its balance and lets `ada.deposit(25)` name the receiver.

### 8.3 A class that is only a bag of helpers (Illustrative)

```java
class AccountUtils {
    static void deposit(int[] balances, int index, int cents) {
        balances[index] = balances[index] + cents;
    }
}
```

`AccountUtils` is a class. It still uses parallel-array thinking. Creating the class did not create an account object.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Saying Java has no functions | Static methods are functions declared on a class |
| Saying everything in Java is an object | Primitives such as `int` are not objects |
| Putting every helper in a class and calling the program object-oriented | An object model needs instances with state and behavior |
| Keeping related fields in parallel arrays as the program grows | The shared index is a pairing the language does not enforce |
| Making a type for every temporary number | Modeling has a cost; a local `int` can be enough |
| Using a static method to change one account's balance stored outside any account | The data and the operation stay separated |

## 10. Edge Cases and Limitations

- Arrays are objects (JLS §4.3.1). The parallel-array design already uses objects. It still fails to model an account as one thing.
- `String` values are objects. The Verified `names` array holds references to `String` objects.
- A static helper can receive an `Account` and still be a helper. The object remains the home of the balance.
- Public fields in the teaching `Account` are a visibility shortcut. Chapter 05 hides them.
- This chapter does not claim that OOP is the only useful style. It claims that Java is built around types, and that objects fit data that belongs together.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Local variables and static helpers | Short for a small calculation | Related data can scatter as the program grows |
| Parallel arrays | Compact for a fixed list of records | Indexes must stay aligned by hand |
| One object per account | Name, balance, and deposit stay together | More types and construction |
| Static calculation such as `Math.max` | No object required | A poor fit for operations that own state |

Use objects when the domain has things with data and operations. Keep static helpers for calculations that need no receiver.

## 12. Language Comparisons

| Language | How programs are shaped |
|----------|-------------------------|
| Java | Methods live in types. Classic `main` is static. Application models often use objects. Primitives are not objects. |
| Python | Functions can stand alone. Classes and objects are optional for small scripts. |
| Go | Functions can stand alone. Structs group data. Methods can be declared on a named type. |

Java's class requirement does not force every method to be an instance method. It does mean every method has a declaring type.

## 13. Real-World Use Cases

- A bank account that owns a balance and a deposit operation
- A game character that owns health and a damage operation
- A library `Math.max` call that needs no domain object
- Replacing parallel arrays of names and scores with one object per student

## 14. Revision and Mastery

Track B recap:

- Related data and the operations that use it can live on one object.
- Parallel arrays pair values only by index.
- Java methods live in types. Static helpers remain valid for calculations.
- A class of only static methods is not an object model.
- Invent a type when the domain has a thing with state and behavior.

Mastery checks:

1. Why did both halves of the Verified program print `125` for Ada, and what still differed?
2. Why is `Math.max` a poor candidate for an instance method of `Account`?
3. Why is `AccountUtils` with only static helpers not yet an object design?

## 15. Exercises

### Beginner

1. What problem do parallel arrays create for names and balances?
2. What does `new Account("Ada", 100)` produce?
3. Why can `main` call `Math.max` without an `Account` object?
4. Is an `int` an object in Java?

### Intermediate

5. In the Verified program, why did `lin` stay at `40` after `ada.deposit(25)`?
6. Why does `deposit(int[] balances, int index, int cents)` need an index?
7. When is a static helper a better choice than a new type?
8. Why does this chapter leave `Account` fields visible?

### Advanced

9. A program stores `owners`, `balances`, and `limits` in three arrays. What object design would hold those three values together?
10. A class `ScoreMath` has only `static int max(int a, int b)`. Is that object-oriented modeling of a student score? Why or why not?
11. Why is "Java has no functions" an incomplete description of static methods?

## 16. Interview Questions

1. **Why use objects?** To keep one thing's state and the operations that use that state together.
2. **What is Java's OOP bias?** Methods live in types, classic programs start in a class, and there are no free functions.
3. **Are primitives objects in Java?** No. An `int` is a primitive value.
4. **When is a static helper appropriate?** When the result depends on the arguments and no object owns the operation's state.
5. **Does declaring a class make a design object-oriented?** Only if the design uses instances with state and behavior, rather than a bag of static helpers alone.

## 17. Solutions and Discussion

1. The arrays pair values only by a shared index. The language does not keep `names[i]` tied to `balances[i]`.
2. One `Account` object whose constructor stores owner `"Ada"` and balance `100`.
3. `Math.max` is a static method. It needs two numbers, and no account state.
4. No. `int` is a primitive type.
5. `ada` and `lin` are different objects. `deposit` changed only the receiver's `cents`.
6. The helper does not receive an account. The index selects which slot in the balance array to update.
7. When the job is a calculation on arguments and no object should own that job.
8. Visible fields make the state easy to see. Chapter 05 introduces hiding.
9. A type such as `Account` with owner, balance, and limit fields, plus methods that use those fields.
10. No. It is a static calculation. A student score object would hold the score and provide operations on that score.
11. Java has no free functions. Static methods are still functions, declared on a class.

## 18. Chapter Summary

- Objects keep one thing's data and operations together.
- Parallel arrays rely on indexes to pair related values.
- Java programs are class-shaped, and static helpers remain useful for calculations.
- Primitives are not objects.
- A class of only static methods is not an object model.
- Invent a type when the domain has a thing with state and behavior.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| State, behavior, identity, and values | Chapter 02 (`02-objects-state-and-behavior.md`) |
| Classes as blueprints | Chapter 03 |
| Encapsulation | Chapter 05 |
| Class mechanics, constructors, `equals` | Module 06 |
| Design patterns | Module 41 |

Next: Chapter 02 (`02-objects-state-and-behavior.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §4.3.1 Objects](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.3.1)
- [JLS §8.4.3.2 `static` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.2)
- [Module 04 Chapter 08 — Static and Instance Methods](../04-methods-and-functions/08-static-and-instance-methods.md)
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

- Performance → object allocation cost is a later JVM topic; this chapter is about modeling.
- Security → public teaching fields are a visibility shortcut; encapsulation follows in Chapter 05.
- Internal behavior → heap layout is deferred to Module 25; this chapter uses the JLS object/reference model.
