# Class Declarations and Members

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 01 — Class Declarations and Members  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/01-class-declarations-and-members/ClassMembers.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenPublicFileName.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Read a **class declaration** as a header plus a **class body**.
- Name the declarations that may appear in a class body: fields, methods, constructors, nested types, and initializers.
- Distinguish **members** from constructors and initializers, using the JLS meaning of member.
- Declare a `public` top-level class and a package-private top-level class.
- Predict the `javac` error when a public class name does not match its file name on this file-system JDK.
- Preview access modifiers on a class and on its members, leaving the full access rules to Module 09.

## 2. Prerequisites

- [../05-object-oriented-programming/03-classes-as-blueprints.md](../05-object-oriented-programming/03-classes-as-blueprints.md) — class versus object; creating instances
- [../05-object-oriented-programming/05-encapsulation-introduction.md](../05-object-oriented-programming/05-encapsulation-introduction.md) — `private` and `public`
- [../04-methods-and-functions/01-method-declarations.md](../04-methods-and-functions/01-method-declarations.md) — method declarations
- [../04-methods-and-functions/08-static-and-instance-methods.md](../04-methods-and-functions/08-static-and-instance-methods.md) — instance members and constructors
- [../01-java-getting-started/08-packages-classpath-and-project-layout.md](../01-java-getting-started/08-packages-classpath-and-project-layout.md) — packages and source files

Refreshers used here:

- A class is a named type and a blueprint. `new` creates an instance.
- A field stores state. A method is an operation. A constructor initializes a new object.
- `private` hides a member from other classes. `public` publishes it.
- A top-level class with no access modifier is package-private.

This chapter uses those tools. The new question is how a class declaration is written and what its body may contain.

## 3. Why This Concept Exists

Module 05 used classes as mental models: accounts, customers, printers. Module 06 now treats the class declaration as a language construct you can read and write precisely.

A class declaration is the unit that introduces the type. The body is where the type's pieces live. If you cannot tell a field from a method, or a constructor from a member, later chapters on initialization, `this`, and `equals` have nothing solid to stand on.

Java also ties some class declarations to source files. On the usual file-system JDK, a public class named `ClassMembers` belongs in `ClassMembers.java`. That rule is easy to trip over on the first day a program grows past one type.

## 4. Conceptual Explanation

### 4.1 A class declaration has a header and a body

A **class declaration** introduces a class type. The usual form is:

```java
class Account {
    // class body
}
```

The **header** is the part before the body: optional modifiers, the keyword `class`, the name, and later optional `extends` or `implements` clauses. Module 05 already used `extends`. Module 08 teaches `implements`. This chapter's headers stay small: `public class ClassMembers` and `class Account`.

The **class body** is the block `{ ... }`. JLS §8.1.7: a class body may contain fields, methods, nested classes and interfaces, instance initializers, static initializers, and constructors.

A class with an empty body is legal:

```java
class Empty {
}
```

`new Empty()` can still create an object, because the compiler supplies a default constructor when none is declared. The object simply has no declared fields of its own.

### 4.2 What the body may declare

| Body declaration | Role in this chapter | Deepened later |
|------------------|----------------------|----------------|
| Field | Named storage on the class or on each object | Chapter 02 |
| Method | Named operation | Chapters 03 and 06 |
| Constructor | Initializes a new object | Chapter 04 |
| Nested class or interface | Type declared inside another type | Chapters 07 and 08 |
| Instance initializer | Block that runs during construction | Chapter 05 |
| Static initializer | Block that runs when the class is initialized | Chapter 05 |

The Verified `Account` body declares fields, a constructor, and methods. That is the usual teaching shape. Nested types and initializers are named here so the body inventory is complete. Their rules wait for later chapters.

### 4.3 Members are not the same as every body declaration

JLS §8.2: the **members** of a class are the members inherited from its superclass and superinterfaces, plus the fields, methods, member classes, and member interfaces declared in the body.

Constructors, static initializers, and instance initializers are **not** members. They are still declared in the body. They are not inherited.

That distinction matters later. A subclass can inherit `Account.balance()`. It does not inherit `Account`'s constructor. Module 07 teaches inheritance of members. This chapter needs the vocabulary: "member" is a JLS term, and constructors sit beside members rather than inside that term.

Fields and methods may share a spelling, as Module 05 showed with `count` and `count()`. Lookup uses different contexts (JLS §6.5). Handbook style prefers distinct names when that is easy. This handbook still uses `owner` and `owner()` in teaching types when the parentheses make the call obvious.

### 4.4 Top-level classes and compilation units

A **top-level class** is declared directly in a compilation unit, not inside another type (JLS §7.6). `ClassMembers` and `Account` in the Verified file are both top-level classes.

A **nested class** is declared inside another type. Chapter 07 teaches nested classes. This chapter's examples stay top-level.

A compilation unit is the source file `javac` reads. The Verified file `ClassMembers.java` contains two top-level classes. That is legal. The public class is `ClassMembers`. `Account` is package-private.

### 4.5 Access preview for the class itself

A top-level class may be `public` or package-private. JLS §7.6: `protected`, `private`, and `static` are compile-time errors on a top-level class.

- `public class ClassMembers` can be used from other packages, subject to module rules taught later.
- `class Account` is accessible in the same package. These teaching files use the unnamed package, so `ClassMembers` can name `Account`.

Member access is the Module 05 preview: `private` fields, package-private methods in this example, `public` on the launcher class. Module 09 teaches the full access table, including `protected` and packages.

This chapter's access job is a preview: know that both the class and its members have access, and that a top-level class cannot be `private`.

### 4.6 Public class names and file names

JLS §7.6: if packages are stored in a file system, the host may require that a public class be found in a file whose name matches the class name plus an extension such as `.java`. The same optional rule applies to a type referred to from other compilation units of the package.

Oracle `javac` 21.0.9 enforces that rule. The compile-fail file is named `BrokenPublicFileName.java` and declares `public class WrongName`. The compiler reported:

```text
BrokenPublicFileName.java:13: error: class WrongName is public, should be declared in a file named WrongName.java
public class WrongName {
       ^
1 error
```

The practical rule for this handbook: the public class that holds `main` matches the file name. Helper types in the same file stay package-private, as `Account` does.

A database host is not required to use that file-name rule. This handbook's Verified runs use a file-system JDK.

### 4.7 One class declaration, many objects

Declaring `class Account` does not create Ada's account. Module 05 already taught that. The declaration introduces the type and its body. `new Account("Ada", 100)` creates an object whose fields follow that body.

The Verified run printed `label=Ada:125` after a deposit, then `lin=Lin:40` and `adaStill=Ada:125`. Both objects used the same members. Each object kept its own field values.

### 4.8 What this chapter does not deepen

- Field defaults and invariants: Chapter 02
- `this` and shadowing: Chapter 03
- Constructor overloading and `this()`: Chapter 04
- Initialization order: Chapter 05
- Static members: Chapter 06
- Nested classes: Chapter 07
- Full access rules: Module 09

Those topics appear here only as names in the body inventory or as refreshers.

## 5. Mechanism and Execution Flow

For the Verified program:

1. `javac` reads `ClassMembers.java` and finds public class `ClassMembers` plus package-private class `Account`.
2. The launcher calls `ClassMembers.main`.
3. `new Account("Ada", 100)` creates an `Account` and runs the constructor declared in the body.
4. `ada.deposit(25)` runs a method member. The private `cents` field changes.
5. Query members read `owner` and `cents`.
6. A second `new Account("Lin", 40)` creates a second object with the same members and different field values.

```mermaid
flowchart TD
  file["ClassMembers.java"] --> header["Class headers: ClassMembers and Account"]
  header --> body["Each body declares fields, constructors, methods"]
  body --> create["new Account(...) creates one object"]
  create --> call["main calls method members on that object"]
```

Follow the arrows from the source file to one object. The declaration is the type. `new` creates the instance. Calls use members declared in the body.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Class declaration** | The construct that introduces a class type |
| **Class header** | Modifiers, `class`, name, and optional heritage clauses |
| **Class body** | The `{ ... }` block of declarations |
| **Member** | Inherited or declared field, method, member class, or member interface (JLS §8.2) |
| **Top-level class** | Class declared directly in a compilation unit |
| **Compilation unit** | Source unit `javac` compiles, usually one `.java` file |
| **Package-private** | Access when no access modifier is written |

## 7. Syntax and Language Rules

- `class Name { ... }` declares a class.
- The body may declare fields, methods, constructors, nested types, and initializers (JLS §8.1.7).
- Members are fields, methods, member classes, and member interfaces, including inherited ones (JLS §8.2).
- Constructors and initializers are declared in the body and are not members.
- A top-level class may be `public` or package-private. It cannot be `private`, `protected`, or `static`.
- On this file-system JDK, a public top-level class must match its file name.
- One compilation unit may contain more than one top-level class. At most one of them is public under the file-name rule.

## 8. Step-by-Step Examples

### 8.1 Header and body (Illustrative)

```java
public class ClassMembers {
    public static void main(String[] args) {
        System.out.println("ready");
    }
}
```

The header is `public class ClassMembers`. The body contains one method, `main`.

### 8.2 Verified program

File: [`examples/06-classes/01-class-declarations-and-members/ClassMembers.java`](../examples/06-classes/01-class-declarations-and-members/ClassMembers.java)

The teaching types and the key lines of `main`, shown here as an Illustrative excerpt:

```java
public class ClassMembers {
    public static void main(String[] args) {
        Account ada = new Account("Ada", 100);
        ada.deposit(25);
        System.out.println(ada.label());
        Account lin = new Account("Lin", 40);
        System.out.println(lin.label());
    }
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
```

`ClassMembers` is the public top-level class. `Account` is a package-private top-level class in the same file. The `Account` body declares fields, a constructor, and methods. The constructor initializes one object. The methods are members that read or change that object.

```bash
javac ClassMembers.java
java ClassMembers
```

**Verified output:**

```text
owner=Ada
balance=125
label=Ada:125
lin=Lin:40
adaStill=Ada:125
```

Reading the important results:

- `owner=Ada` and `balance=125` show query members reading Ada's fields after `deposit(25)`.
- `label=Ada:125` shows a method member that combines those fields.
- `lin=Lin:40` and `adaStill=Ada:125` show two objects using the same members with separate state.

### 8.3 Compile-fail: public class and file name

File: [`examples/06-classes/01-class-declarations-and-members/BrokenPublicFileName.java`](../examples/06-classes/01-class-declarations-and-members/BrokenPublicFileName.java)

```bash
javac BrokenPublicFileName.java
```

**Verified `javac` result:** `class WrongName is public, should be declared in a file named WrongName.java`. One error. The program does not run.

### 8.4 Empty body (Illustrative)

```java
class Empty {
}

Empty value = new Empty();
```

The body declares nothing. The default constructor still allows `new Empty()`. The object has no declared fields from `Empty`.

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Treating the class declaration as an object | The declaration introduces a type | Create instances with `new` |
| Calling a constructor a member | JLS §8.2 excludes constructors from members | Say the body declares constructors; members are fields, methods, and nested types |
| Declaring a top-level class `private` | JLS §7.6 forbids that modifier on a top-level class | Use package-private or `public` |
| Naming a public class differently from its file | This file-system `javac` rejects the mismatch | Match `public class ClassMembers` to `ClassMembers.java` |
| Putting two public top-level classes in one file | The file-name rule allows at most one such public type | Keep helpers package-private, or use separate files |
| Expecting a subclass to inherit constructors | Constructors are not members and are not inherited | Declare subclass constructors; Module 07 teaches `super(...)` |

## 10. Edge Cases and Limitations

- A stray semicolon after a class declaration is legal and unused in new code (JLS §7.6).
- Nested classes can be `private` or `protected`. Those modifiers apply to member classes, not to top-level classes.
- Initializers can appear in the body. Their order is Chapter 05.
- Module 01 already taught packages. This chapter's examples stay in the unnamed package.
- Records, enums, and interfaces are other type declarations. Modules 08 and 15 teach them.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| One public class per file | Matches the usual file-system rule; easy to find | More files |
| Package-private helper in the same file | Small demos stay in one place | Helpers are not a public API |
| Private fields and package-private methods | Hides state inside the teaching package | Other packages cannot call those methods |
| Listing initializers and nested types now | The body inventory is complete | Those constructs are not practiced until later chapters |

## 12. Real-World Use Cases

A library publishes `public class Account` in `Account.java`. Other packages import that type. Helper types in the same package can stay package-private.

A teaching demo keeps `public class ClassMembers` and `class Account` in one file. The public launcher matches the file name. The helper does not need to be public.

A code reader opens an unfamiliar class and inventories the body: fields, constructors, methods, nested types. That inventory is the map for the rest of Module 06.

## 13. Revision and Mastery

Track B summary:

- A class declaration has a header and a body.
- The body may declare fields, methods, constructors, nested types, and initializers.
- Members are fields, methods, member classes, and member interfaces, including inherited ones.
- Constructors and initializers are not members.
- Top-level classes are `public` or package-private.
- On this file-system JDK, a public class name matches its file name.

Ask:

1. What belongs in a class header, and what belongs in the body?
2. Name four kinds of declarations that may appear in a class body.
3. Why is a constructor not a member?
4. Which access forms are legal for a top-level class?
5. Why did `BrokenPublicFileName.java` fail to compile?
6. Can one `.java` file declare both `public class ClassMembers` and `class Account`?
7. After `class Account { ... }`, how many account objects exist?

## 14. Exercises

1. Write a class declaration with header `class Ticket` and an empty body.
2. Name the members declared in the Verified `Account` body. Do not list the constructor as a member.
3. Is `Account(String, int)` a member? Why or why not?
4. Which file name matches `public class ClassMembers`?
5. What access does `class Account` have when no modifier is written?
6. Can a top-level class be declared `private class Hidden`?
7. After the Verified `main` deposits `25` into Ada's account that started at `100`, what does `balance()` return?
8. Why can `ClassMembers` name `Account` in the Verified file?
9. A file `Demo.java` declares `public class Demo` and `public class Helper`. What file-system rule does that break?
10. Why does this chapter mention nested classes without teaching their rules?

## 15. Exercise Solutions

1. `class Ticket { }`
2. Fields `owner` and `cents`; methods `owner`, `balance`, `label`, and `deposit`.
3. No. JLS §8.2: constructors are not members.
4. `ClassMembers.java`
5. Package-private.
6. No. A top-level class cannot be `private`.
7. `125`
8. Both classes are in the same unnamed package, and `Account` is package-private.
9. A file-system host may require at most one public type, and that type's name must match the file name.
10. Nested classes are part of the body inventory. Their enclosing-instance rules belong to Chapter 07.

## 16. Interview Questions

1. What can a class body contain?
2. What is a class member?
3. Are constructors members?
4. What access modifiers are legal on a top-level class?
5. Why must a public class often match its file name?

## 17. Interview Question Solutions

1. Fields, methods, constructors, nested types, instance initializers, and static initializers.
2. A field, method, member class, or member interface of the class, including inherited members.
3. No. They are declared in the body and are not inherited as members.
4. `public` or none, which means package-private.
5. File-system implementations may require it so the compiler can find the public type. Oracle `javac` enforces that rule.

## 18. Chapter Summary

- A class declaration introduces a type with a header and a body.
- The body holds fields, methods, constructors, nested types, and initializers.
- Members are the fields, methods, and nested types, including inherited ones.
- Top-level classes are public or package-private.
- On this JDK, a public class name matches its source file name.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Fields and object state | Chapter 02 (`02-fields-and-object-state.md`) |
| Instance methods and `this` | Chapter 03 |
| Constructors | Chapter 04 |
| Initialization order | Chapter 05 |
| Nested classes | Chapter 07 |
| Full access rules | Module 09 |

Next: Chapter 02 (`02-fields-and-object-state.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §7.6 Top Level Class and Interface Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-7.html#jls-7.6)
- [JLS §8.1 Class Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1)
- [JLS §8.1.7 Class Body and Member Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.7)
- [JLS §8.2 Class Members](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.2)
- [Module 05 Chapter 03 — Classes as Blueprints](../05-object-oriented-programming/03-classes-as-blueprints.md)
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

- Performance → class declaration cost is not the teaching point.
- Security → access is previewed; full access design is Module 09.
- Internal behavior → class loading is deferred to Module 26; this chapter uses the JLS declaration model.
- Language comparisons → other languages' class syntax is outside this Java-first module.
