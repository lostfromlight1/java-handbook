# Local and Anonymous Classes

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 08 — Local and Anonymous Classes  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/08-local-and-anonymous-classes/LocalClasses.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenCapture.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Declare and use a local class inside a method body.
- Create an anonymous subclass with a `new SuperType() { ... }` expression.
- Explain how constructor arguments and instance initializer blocks work for anonymous classes.
- Identify local variables that are effectively final and can be captured.
- Explain what `this` means inside an anonymous class.
- Decide when a local or anonymous class is worth using.

## 2. Prerequisites

- [07-nested-and-inner-classes.md](07-nested-and-inner-classes.md) — nested classes and enclosing instances
- [05-initialization-order.md](05-initialization-order.md) — instance initializer blocks
- [../05-object-oriented-programming/08-polymorphism-introduction.md](../05-object-oriented-programming/08-polymorphism-introduction.md) — overriding through a subclass
- [../02-java-fundamentals/10-final-and-constants.md](../02-java-fundamentals/10-final-and-constants.md) — effectively final
- [../02-java-fundamentals/09-var-and-type-inference.md](../02-java-fundamentals/09-var-and-type-inference.md) — `var`

Refreshers used here:

- A subclass can replace a superclass method with the same signature.
- A local variable is effectively final if it is never reassigned after initialization.
- An inner class created in an instance context has an enclosing instance.

## 3. Why This Concept Exists

Sometimes a piece of behavior is needed in exactly one place. A checkout method wants a `PriceRule` that subtracts 20 percent and reads that number from a local variable. A top-level class for that one use adds a file and constructor plumbing.

Local and anonymous classes let you declare the helper where it is used and let it read the surrounding locals. Anonymous classes also show up throughout older Java code for listeners and callbacks. Recognizing them prepares you for lambdas in Module 16, which replaced many of those one-method uses.

## 4. Conceptual Explanation

The examples in this chapter customize this superclass:

```java
class PriceRule {
    private final String name;
    PriceRule() { this("rule"); }
    PriceRule(String name) { this.name = name; }
    String name() { return name; }
    int apply(int price) { return price; }
}
```

### 4.1 Local classes

A **local class** is a named class declared inside a block (JLS §14.3).

```java
int percent = 20;

class Discount extends PriceRule {
    int apply(int price) {
        return price - price * percent / 100;
    }
}

int result = new Discount().apply(1000);
```

`Discount` can be named only within the rest of that block. Because it has a name, you can declare constructors in it and create several instances.

Restrictions:

- No access modifiers such as `public` or `private`.
- A normal local class cannot be declared `static`.
- Local records and local enums are implicitly static. Module 15 covers them.

This chapter subclasses the regular class `PriceRule` shown above. In practice these classes more often implement an interface, which Module 08 introduces.

### 4.2 Anonymous classes

An **anonymous class** is declared by a class instance creation expression that ends with a class body (JLS §15.9.5).

```java
int fee = 50;
PriceRule shipping = new PriceRule() {
    int apply(int price) {
        return price + fee;
    }
};
```

One expression does two jobs: it declares a nameless subclass of `PriceRule`, and it creates one instance of that subclass. Note the semicolon after the closing brace. The whole thing is an expression inside a statement.

Anonymous classes are always inner classes. Since they have no name, they cannot declare a constructor.

### 4.3 Setting up an anonymous object

Arguments in the parentheses are passed to a constructor of the superclass:

```java
PriceRule flat = new PriceRule("flat") {
    {
        System.out.println("setup " + name());
    }

    int apply(int price) {
        return 999;
    }
};
```

`PriceRule(String)` runs first. Then the instance initializer block prints `setup flat`. Field initializers and initializer blocks are the tools for extra setup, because no anonymous-class constructor can be written.

### 4.4 What callers can see

`shipping` is declared as `PriceRule`, so code using `shipping` can call only members of `PriceRule`. A method declared only in the anonymous body is hidden behind that declared type.

With `var`, the variable keeps the anonymous type itself:

```java
var tally = new Object() {
    int count = 0;
    void tick() { count = count + 1; }
};
tally.tick();
tally.tick();
```

`Object` is the root class of all Java classes. Chapter 11 introduces it. Treat `var` with anonymous classes as an occasional trick. A named type is clearer for anything you reuse.

### 4.5 Capturing locals

Local and anonymous classes can read locals and parameters of enclosing blocks, provided those variables are `final` or **effectively final** (JLS §4.12.4).

A variable is effectively final when all of these hold:

- It is assigned a value once.
- It is never assigned again, and never used as the operand of `++` or `--`.
- It could be marked `final` without changing the program.

Reassignment anywhere in the variable's scope disqualifies it, even if the reassignment appears after the class:

```java
int bonus = 5;
class Reward {
    int amount() { return bonus; } // compile error
}
bonus = 10;
```

Why this rule exists: an object of a local or anonymous class can live longer than the block that created it.

```java
static PriceRule capped(int limit) {
    return new PriceRule("cap") {
        int apply(int price) {
            if (price > limit) {
                return limit;
            }
            return price;
        }
    };
}
```

In `main`, after `PriceRule later = capped(300);`, the call to `capped(300)` has returned and its parameter `limit` no longer exists on that stack frame, yet `later.apply(450)` still returned `300`. Java gives the object its own copy of the captured value. Requiring the variable to be unchanging means the copy and the original can never disagree.

The rule applies only to local variables and parameters. Fields of the enclosing object may be read and changed freely.

Effectively final restricts reassignment of the variable. An effectively final array reference still lets the array contents change.

### 4.6 `this` inside local and anonymous classes

Inside an anonymous class method, `this` is the anonymous object. When the anonymous class is created from an instance context, `Outer.this` names the enclosing object:

```java
class Store {
    private final String label;

    Store(String label) { this.label = label; }

    PriceRule rule() {
        return new PriceRule() {
            String name() {
                return Store.this.label;
            }
        };
    }
}
```

Local and anonymous classes declared in a static method such as `main` have no enclosing instance. They can use static members of the outer class and captured locals.

### 4.7 Choosing among them

| Need | Prefer |
|------|--------|
| One short customization used once | Anonymous class |
| Several instances or a constructor, still private to one method | Local class |
| Reuse across methods | Static nested or top-level class |
| A single function for a functional interface | Lambda (Module 16) |

Keep local and anonymous classes short. Once one grows past a screen or so, give it a name of its own.

## 5. Mechanism and Execution Flow

Trace of `capped(300)`:

1. `limit` holds `300` when `capped` starts.
2. `new PriceRule("cap") { ... }` creates the anonymous object through the `PriceRule(String)` constructor, and the object keeps its own copy of `limit`.
3. `capped` returns and its frame ends.
4. `later.apply(450)` runs the overriding body and compares against the retained `300`.

```mermaid
flowchart TD
  call["capped(300)"] --> make["Create anonymous object with PriceRule cap and a copy of limit"]
  make --> ret["capped returns"]
  ret --> use["later.apply(450) uses retained limit"]
  use --> out["Result 300"]
```

Capture happens when the object is created. Later calls read the retained value.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Local class** | Named class declared inside a block |
| **Anonymous class** | Nameless class declared and instantiated in one `new` expression |
| **Capture** | Use of an enclosing local variable or parameter by a nested class |
| **Effectively final** | A variable that is never reassigned, even without the `final` keyword |
| **Instance initializer block** | `{ }` setup block run for each new object |

## 7. Syntax and Language Rules

- A local class is scoped to its block and has no access modifier (JLS §14.3).
- An anonymous class extends the named class. It is not `final` (JLS §15.9.5), yet nothing can subclass it, because it has no name for an `extends` clause.
- Anonymous classes cannot declare constructors. Their superclass constructor arguments go in the `new` parentheses.
- Every local variable or parameter used but not declared in an inner class must be final or effectively final (JLS §8.1.3).
- In Java 21, local and anonymous classes may declare static members.

## 8. Step-by-Step Examples

### 8.1 Local class with a constructor (Illustrative)

```java
static String summary() {
    String unit = "ms";

    class Reading {
        private final int value;

        Reading(int value) { this.value = value; }

        String text() { return value + unit; }
    }

    return new Reading(12).text() + ", " + new Reading(30).text();
}
```

`summary()` returns `12ms, 30ms`.

### 8.2 Capturing a snapshot of a changing local (Illustrative)

```java
int base = 10;
base = base + 5;
int snapshot = base;

PriceRule plus = new PriceRule() {
    int apply(int price) {
        return price + snapshot;
    }
};
```

`snapshot` is effectively final, so it can be captured even though `base` changed.

### 8.3 Mutable fields versus captured locals (Illustrative)

```java
class Counter {
    private int total;

    PriceRule counting() {
        return new PriceRule() {
            int apply(int price) {
                total = total + 1;
                return price;
            }
        };
    }
}
```

`total` is a field of the enclosing `Counter`, so the anonymous object may update it.

### 8.4 Verified program

File: [`examples/06-classes/08-local-and-anonymous-classes/LocalClasses.java`](../examples/06-classes/08-local-and-anonymous-classes/LocalClasses.java)

The types and factory method are the ones declared in Section 4. This Illustrative excerpt lists the printing calls in `main`:

```java
System.out.println("discount=" + new Discount().apply(1000));
System.out.println("discountAgain=" + new Discount().apply(500));
System.out.println("shipping=" + shipping.apply(1000));
System.out.println(flat.name() + "=" + flat.apply(10));
System.out.println("tally=" + tally.count);
PriceRule later = capped(300);
System.out.println("capped=" + later.apply(450));
System.out.println("uncapped=" + later.apply(120));
Store store = new Store("Corner Shop");
System.out.println("store=" + store.rule().name());
```

The anonymous `flat` object is created just before its line is printed, which is why `setup flat` appears between `shipping` and `flat`.

```bash
javac LocalClasses.java
java LocalClasses
```

**Verified output:**

```text
discount=800
discountAgain=400
shipping=1050
setup flat
flat=999
tally=2
capped=300
uncapped=120
store=Corner Shop
```

- The two `discount` lines come from two instances of one local class.
- `shipping` is an anonymous subclass that captured `fee`.
- `setup flat` shows the superclass constructor ran before the initializer block.
- `tally` uses members visible only through the anonymous type.
- `capped` and `uncapped` use a value captured by a method that has already returned.
- `store` reaches the enclosing `Store`.

`javac` named the generated classes `LocalClasses$1Discount.class` and `LocalClasses$1.class` through `LocalClasses$4.class`, plus `Store$1.class`.

### 8.5 Compile-fail: capturing a reassigned local

File: [`examples/06-classes/08-local-and-anonymous-classes/BrokenCapture.java`](../examples/06-classes/08-local-and-anonymous-classes/BrokenCapture.java)

**Verified `javac` result:**

```text
BrokenCapture.java:21: error: local variables referenced from an inner class must be final or effectively final
                return bonus;
                       ^
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Mutating a captured local | The variable must be effectively final | Use a field or return a result |
| Forgetting the `;` after an anonymous class | The declaration is part of a statement | End the statement with `;` |
| Assuming `this` is the outer object | `this` is the anonymous object | Use `Outer.this` |
| Adding a constructor to an anonymous class | Anonymous classes have no name | Pass arguments to the superclass or use an initializer block |
| Extending a `final` class anonymously | No subclass of a `final` class is allowed | Use composition |
| Writing long anonymous classes | The surrounding method becomes hard to read | Extract a named class |

## 10. Edge Cases and Limitations

- Each `new SuperType() { ... }` expression declares its own class. Running it twice at runtime creates two objects of that one class.
- The enhanced-for loop variable and parameters can be effectively final.
- A local class can capture a local only if that local was definitely assigned before the class declaration.
- An anonymous class can implement one interface. Module 08 covers interfaces.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Anonymous class | Behavior sits at the point of use | Cannot be named or tested separately |
| Local class | Named and reusable within one method | Lengthens the method |
| Named member class | Testable and reusable | More ceremony for a one-off |
| Lambda (Module 16) | Concise single-behavior callbacks | Only for functional interfaces |

## 12. Real-World Use Cases

Swing applications often write `button.addActionListener(new ActionListener() { ... })`, an anonymous implementation of a listener interface.

In JUnit tests, a local or anonymous subclass can stand in for a small dependency with fixed behavior.

Framework hooks that require overriding several methods of a class are still handled with anonymous or named classes, because a lambda supplies only one method.

## 13. Revision and Mastery

- Local classes are named classes scoped to a block.
- Anonymous classes create one subclass object inline.
- Captured locals must be final or effectively final.
- Fields may still be mutated.
- `this` inside the nested body is the nested object.

## 14. Exercises

1. Write an anonymous `PriceRule` that halves the price.
2. Is `x` effectively final in `int x = 1; x++;`?
3. Why can `later` use `limit` after `capped` has returned?
4. How does `PriceRule("flat")` receive its argument in the anonymous example?
5. Fix `BrokenCapture` so that `Reward` captures the final intended value `10`.
6. Why can `tally.tick()` compile while `Object t = tally; t.tick();` cannot?
7. What does `this` mean inside `Store.rule()`'s anonymous `name()` method?
8. When is a local class a better fit than an anonymous class?

## 15. Exercise Solutions

1. ```java
   PriceRule half = new PriceRule() {
       int apply(int price) {
           return price / 2;
       }
   };
   ```
2. No. `x++` modifies it.
3. The anonymous object retained the captured value when it was created.
4. The argument in `new PriceRule("flat")` is forwarded to the superclass constructor.
5. Declare `int bonus = 10;` and remove the later assignment.
6. `tally` has the anonymous type. `t` has type `Object`, which does not declare `tick`.
7. The anonymous `PriceRule` subclass object.
8. When you need several instances, a constructor, or a readable name within that one method.

## 16. Interview Questions

1. What is an anonymous class?
2. Can an anonymous class have a constructor?
3. What does effectively final mean?
4. What does `this` refer to in an anonymous class?

## 17. Interview Question Solutions

1. A nameless class declared and instantiated at once by a `new` expression with a body.
2. It cannot declare one. The compiler provides an anonymous constructor that forwards to the superclass.
3. A local or parameter that is not reassigned after it is initialized.
4. The instance of the anonymous class.

## 18. Chapter Summary

- Local and anonymous classes put small helpers inside the code that uses them.
- Anonymous classes customize a superclass in a single expression.
- Captured locals are final or effectively final and outlive their block.
- Prefer named types when helpers grow or are reused.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Interfaces for callbacks | Module 08 |
| Lambdas and capture | Module 16 |
| Object immutability | Chapter 09 (`09-immutability.md`) |

Next: Chapter 09 (`09-immutability.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §14.3 Local Class Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.3)
- [JLS §15.9.5 Anonymous Class Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.9.5)
- [JLS §4.12.4 `final` Variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.4)
- [JLS §8.1.3 Inner Classes and Enclosing Instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.3)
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

- Performance → comparing anonymous classes with lambdas belongs to Module 16.
- Security → no trust boundary is introduced here.
- Internal behavior → synthetic capture fields belong to JVM internals in Module 26.
- Language comparisons → closures in other languages are left for the lambda module.
