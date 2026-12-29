# `toString` and `Object` Methods

> **Status:** Completed  
> **Module:** 06 — Classes and Objects  
> **Chapter:** 11 — `toString` and `Object` Methods  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/06-classes/11-tostring-and-object-methods/ObjectMethods.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. `BrokenToStringAccess.java` produced the recorded `javac` error on the same JDK. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain where `Object`'s methods come from.
- Read the default `toString` format and replace it with a useful one.
- Recognize when Java calls `toString` implicitly.
- Keep secrets, heavy work, and cycles out of `toString`.
- Display arrays and possibly `null` references safely.
- Name the other `Object` methods and their roles.

## 2. Prerequisites

- [10-object-identity-equals-and-hashcode.md](10-object-identity-equals-and-hashcode.md) — `equals`, `hashCode`, and `@Override`
- [../05-object-oriented-programming/07-inheritance-introduction.md](../05-object-oriented-programming/07-inheritance-introduction.md) — `extends` and `super`
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — concatenation

Refreshers used here:

- Every class is a subclass of `Object`.
- `@Override` checks that a method replaces a superclass method.
- `super.method()` calls the superclass version of a method.

## 3. Why This Concept Exists

The earlier chapters printed objects through invented methods such as `describe()` or `label()`. Only code that knew those names could use them. Logging libraries, debuggers, test frameworks, and string concatenation need one agreed method that every object has.

`Object` provides that shared vocabulary. `toString` is the text form of an object, and the other `Object` methods cover equality, hashing, runtime type, copying, and thread coordination.

## 4. Conceptual Explanation

### 4.1 `Object` is the root

A class declared without `extends` directly extends `java.lang.Object` (JLS §8.1.4). Every object therefore has `Object`'s methods, and an `Object` variable can refer to any object.

### 4.2 The default `toString`

`Object.toString()` returns the class name, an `@`, and the object's hash code in hexadecimal:

```java
getClass().getName() + '@' + Integer.toHexString(hashCode())
```

`Plain` declares nothing, so its text follows that format. The demonstration compares against the computed value to keep output stable: `defaultFormat=true`.

That format identifies the type and roughly the instance. It says nothing about the contents.

### 4.3 Overriding `toString`

```java
class Order {
    private final int id;
    private final String owner;
    private final int[] quantities;
    private final String token;

    Order(int id, String owner, int[] quantities, String token) {
        this.id = id;
        this.owner = owner;
        this.quantities = quantities.clone();
        this.token = token;
    }

    String owner() { return owner; }
    boolean hasToken() { return token != null; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[id=" + id
                + ", owner=" + owner
                + ", quantities=" + Arrays.toString(quantities)
                + ", hasToken=" + hasToken() + "]";
    }
}
```

Guidelines for a good `toString`:

- Include the class name and the fields that help someone debugging.
- Name each field so the output explains itself.
- Leave out secrets such as passwords, tokens, and sensitive personal data. `Order` reports only whether a token exists.
- Summarize very large contents instead of printing all of them.
- Keep it cheap and free of side effects. Debuggers and loggers may call it unexpectedly.
- Never return `null`.

`toString` must stay `public`, because an override cannot reduce visibility.

### 4.4 Implicit calls

Java converts an object to text with `toString` in several places:

- `System.out.println(order)`
- `"concat=" + order`
- `String.valueOf(order)`
- logging and string-formatting APIs

The Verified output shows the same text from all three explicit forms.

### 4.5 Arrays and `null`

Arrays inherit `Object.toString`, so printing an array gives something like `[I@1b6d3586`. `Arrays.toString(numbers)` prints `[2, 5]`. Use `Arrays.deepToString` for nested arrays.

When a `null` reference is concatenated, Java uses the text `"null"`. Calling `missing.toString()` directly throws `NullPointerException`. `String.valueOf(missing)` returns `"null"`, and `Objects.toString(missing, "none")` returns your fallback, `none`.

### 4.6 `toString` in subclasses

```java
class ExpressOrder extends Order {
    private final int days;

    ExpressOrder(int id, String owner, int days) {
        super(id, owner, new int[] {1}, null);
        this.days = days;
    }

    @Override
    public String toString() {
        return super.toString() + "(days=" + days + ")";
    }
}
```

`Order.toString` uses `getClass().getSimpleName()`, which reports the runtime class, so the subclass output starts with `ExpressOrder`.

### 4.7 A debugging aid rather than an API

Do not parse `toString` output back into fields. Keep accessors such as `owner()` for program logic. Some standard classes document a strict format, as `Integer.toString` does, but application classes usually keep their text form free to change.

### 4.8 Preview of the other `Object` methods

| Method | Role | Taught in |
|--------|------|-----------|
| `equals(Object)` | Logical equality | Chapter 10 |
| `hashCode()` | Hash summary consistent with `equals` | Chapter 10 |
| `toString()` | Text representation | This chapter |
| `getClass()` | Runtime class of the object | Module 20 |
| `clone()` | Low-level shallow copy mechanism | Chapter 12 and Module 07 |
| `finalize()` | Deprecated cleanup hook | Module 27 |
| `wait`, `notify`, `notifyAll` | Thread coordination on an object's monitor | Module 24 |

`getClass`, `wait`, `notify`, and `notifyAll` are `final` and cannot be overridden. Module 07 examines `Object` in full.

## 5. Mechanism and Execution Flow

Trace of `System.out.println("concat=" + order)`:

1. String conversion checks whether `order` is `null` (JLS §5.1.11).
2. If it is not `null`, `order.toString()` runs.
3. The resulting text is joined to `"concat="`.
4. `println` prints the combined string.

```mermaid
flowchart TD
  expr["String + reference"] --> check{"reference is null?"}
  check -->|yes| n["Use the text null"]
  check -->|no| ts["Call toString on the runtime class"]
  ts --> join["Join into one String"]
  n --> join
```

Which `toString` body runs is decided by the object's runtime class.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **`Object`** | Root class of the Java class hierarchy |
| **String conversion** | Turning a value into text, as in concatenation |
| **`toString`** | Method that returns a text representation of an object |
| **Runtime class** | The actual class of an object, reported by `getClass()` |
| **Redaction** | Omitting or masking sensitive values in output |

## 7. Syntax and Language Rules

- A class without `extends` directly extends `Object` (JLS §8.1.4).
- Override as `public String toString()`.
- String conversion maps `null` to `"null"` and otherwise calls `toString()` (JLS §5.1.11).
- `Object.toString()` is specified as class name, `@`, and hexadecimal hash code.

## 8. Step-by-Step Examples

### 8.1 A recursive cycle (Illustrative)

```java
class Parent {
    Child child;

    @Override
    public String toString() { return "Parent[" + child + "]"; }
}

class Child {
    Parent parent;

    @Override
    public String toString() { return "Child[" + parent + "]"; }
}
```

If a `Parent` and `Child` refer to each other, these methods call each other without end and fail with `StackOverflowError`. Print an identifier on one side instead of the whole object.

### 8.2 Summarizing a large array (Illustrative)

```java
class Batch {
    private final String[] items;

    Batch(String[] items) { this.items = items.clone(); }

    @Override
    public String toString() {
        return "Batch[size=" + items.length + "]";
    }
}
```

### 8.3 Verified program

File: [`examples/06-classes/11-tostring-and-object-methods/ObjectMethods.java`](../examples/06-classes/11-tostring-and-object-methods/ObjectMethods.java)

An Illustrative excerpt of `main`, with `class Plain { }` and the classes from Section 4:

```java
Plain plain = new Plain();
String expected = "Plain@" + Integer.toHexString(plain.hashCode());
System.out.println("defaultFormat=" + plain.toString().equals(expected));

Order order = new Order(17, "Ada", new int[] {2, 5}, "tok-123");
System.out.println(order);
System.out.println("concat=" + order);
System.out.println("valueOf=" + String.valueOf(order));

int[] numbers = {2, 5};
System.out.println("arrayDefault=" + numbers.toString().startsWith("[I@"));
System.out.println("arrayNice=" + Arrays.toString(numbers));

Order missing = null;
System.out.println("nullConcat=" + missing);
System.out.println("fallback=" + Objects.toString(missing, "none"));

Object anything = order;
System.out.println("runtimeClass=" + anything.getClass().getSimpleName());
System.out.println("subclass=" + new ExpressOrder(18, "Lin", 2));
System.out.println("owner=" + order.owner());
```

```bash
javac ObjectMethods.java
java ObjectMethods
```

**Verified output:**

```text
defaultFormat=true
Order[id=17, owner=Ada, quantities=[2, 5], hasToken=true]
concat=Order[id=17, owner=Ada, quantities=[2, 5], hasToken=true]
valueOf=Order[id=17, owner=Ada, quantities=[2, 5], hasToken=true]
arrayDefault=true
arrayNice=[2, 5]
nullConcat=null
fallback=none
runtimeClass=Order
subclass=ExpressOrder[id=18, owner=Lin, quantities=[1], hasToken=false](days=2)
owner=Ada
```

### 8.4 Compile-fail: weaker access on `toString`

File: [`examples/06-classes/11-tostring-and-object-methods/BrokenToStringAccess.java`](../examples/06-classes/11-tostring-and-object-methods/BrokenToStringAccess.java)

**Verified `javac` result:**

```text
BrokenToStringAccess.java:14: error: toString() in BrokenToStringAccess cannot override toString() in Object
    String toString() {
           ^
  attempting to assign weaker access privileges; was public
1 error
```

## 9. Common Mistakes / Misconceptions

| Mistake | Why it fails | Better approach |
|---------|----------------|-----------------|
| Writing `tostring()` | Declares a different method | Use `toString()` with `@Override` |
| Concatenating `this` inside `toString` | Infinite recursion | Concatenate fields |
| Printing arrays directly | Shows type and hash code | `Arrays.toString` |
| Including passwords or tokens | Secrets spread into logs | Omit or mask them |
| Doing I/O in `toString` | Logging becomes slow or fails | Return already available state |
| Parsing `toString` output | Brittle when the format changes | Use accessors |

## 10. Edge Cases and Limitations

- If your class overrides `hashCode` but not `toString`, the default `toString` shows that overridden hash code.
- Records generate a `toString` from their components (Module 15).
- Collections format their elements by calling each element's `toString`.
- `Object`'s methods are available on interface-typed variables too (Module 08).

## 11. Security Considerations

`toString` output routinely ends up in logs, error pages, and monitoring tools that more people can read than the original data store. Treat any field placed in `toString` as potentially visible to that wider audience. Leave out credentials, session identifiers, and personal information that is not needed for debugging.

## 12. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Print every field | Maximum debugging detail | Noise and possible leakage |
| Print a short summary | Compact logs | May hide the field you need later |
| Specified stable format | Can be relied on by callers | Locks in the format |
| Unspecified debugging format | Freedom to change | Not suitable for parsing |

## 13. Real-World Use Cases

A failed test assertion prints the expected and actual objects with `toString`.

An IDE debugger may show objects using `toString` while you inspect variables.

Server logs such as `log.info("Created {}", order)` call the object's `toString`.

## 14. Revision and Mastery

- All classes inherit `Object`'s methods.
- Default `toString` is `ClassName@hexHash`.
- Concatenation and printing call `toString` implicitly.
- Keep `toString` readable, cheap, and free of secrets.

## 15. Exercises

1. What does the default `toString` look like for an object of a class `Point` in the unnamed package whose hash code is `255`?
2. Write `toString` for a class `Book` with `String title` and `int pages`.
3. Why is `println(numbers)` unhelpful for an `int[]`?
4. What is the result of `"x=" + ref` when `ref` is `null`?
5. Why does `ExpressOrder`'s output begin with `ExpressOrder`?
6. Find the bug: `@Override public String toString() { return "Box" + this; }`.
7. Which fields of a `User` with `id`, `email`, and `passwordHash` belong in `toString`?
8. Which `Object` methods cannot be overridden?

## 16. Exercise Solutions

1. `Point@ff`.
2. ```java
   @Override
   public String toString() {
       return "Book[title=" + title + ", pages=" + pages + "]";
   }
   ```
3. Arrays use the default `Object.toString`, which does not show elements.
4. `"x=null"`.
5. `getClass()` returns the runtime class of the receiver.
6. Concatenating `this` calls `toString` again forever.
7. `id`. `passwordHash` should never appear, and `email` should be omitted or masked unless it is needed and permitted in logs.
8. `getClass`, `wait`, `notify`, and `notifyAll`, which are declared `final`.

## 17. Interview Questions

1. Why override `toString`?
2. What does `Object.toString` return?
3. Name the methods of `Object`.

## 18. Interview Question Solutions

1. To give objects a readable representation for debugging and logging.
2. The class name, `@`, and the hexadecimal hash code.
3. `equals`, `hashCode`, `toString`, `getClass`, `clone`, `finalize`, `wait`, `notify`, and `notifyAll`.

## 19. Chapter Summary

- `Object` gives every class a common set of methods.
- `toString` provides a text form used throughout Java.
- A useful `toString` exposes debugging detail while protecting sensitive data.

## 20. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Copying objects | Chapter 12 (`12-copying-and-defensive-copies.md`) |
| Full treatment of `Object` | Module 07 |
| `getClass` and reflection | Module 20 |
| `wait` and `notify` | Module 24 |

Next: Chapter 12 (`12-copying-and-defensive-copies.md`).

## 21. References and Further Reading

- [`Object`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)
- [`String.valueOf(Object)`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#valueOf%28java.lang.Object%29)
- [`Arrays.toString(int[])`, Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#toString%28int%5B%5D%29)
- [JLS Java SE 21, §5.1.11 String Conversion](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.11)
- [JLS §8.1.4 Superclasses](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.4)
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

- Performance → keeping `toString` cheap is covered in Section 4.3.
- Internal behavior → how the compiler encodes concatenation is covered with strings in Module 11.
- Language comparisons → text representation protocols elsewhere are outside this chapter.
