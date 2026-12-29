# Method Declarations

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 01 — Method Declarations  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/01-method-declarations/MethodDeclarations.java` compiled and ran with no arguments and with argument `Ada`. `BrokenNestedMethod.java`, `BrokenMissingReturnType.java`, `BrokenUseVoidResult.java`, `BrokenDuplicateSignature.java`, `BrokenUnknownCall.java`, and `BrokenInstanceCall.java` produced the recorded `javac` errors. All of those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain what a **method** is and why programs are split into methods.
- Identify the modifiers, return type, name, parameter list, and body of a method declaration.
- Declare a `void` method and a method that returns a value.
- Call a method and trace how control moves into it and back.
- State what a **method signature** includes.
- Explain why the helpers in this chapter are declared `static`.
- Recognize common declaration and call errors.

## 2. Prerequisites

- [../01-java-getting-started/07-first-program-and-main.md](../01-java-getting-started/07-first-program-and-main.md) — classes and `main`
- [../02-java-fundamentals/11-scope-shadowing-and-blocks.md](../02-java-fundamentals/11-scope-shadowing-and-blocks.md) — local variables and scope
- [../02-java-fundamentals/14-statements-expressions-and-blocks.md](../02-java-fundamentals/14-statements-expressions-and-blocks.md) — statements and expressions
- [../03-control-flow/07-for-loops.md](../03-control-flow/07-for-loops.md) — loops

Refreshers used here:

- Java code lives inside a class. A program starts at `public static void main(String[] args)`.
- A local variable exists only inside the block where it is declared.
- An expression produces a value. A statement performs an action.
- You have already called library methods such as `System.out.println`, `Integer.parseInt`, and `Math.abs`.

## 3. Why This Concept Exists

A program written entirely inside `main` grows into one long list of steps. Two problems appear quickly:

- **Repetition.** The same calculation is copied in several places, and a fix must be made in every copy.
- **Readability.** The reader has to work out what each group of lines is for.

A method gives a group of steps a name. The code is written once and run wherever it is called. A call such as `rectangleArea(3, 4)` tells the reader what is happening without showing how.

In Java, every method belongs to a class or another type declaration. Java has no free-standing functions outside a type.

## 4. Conceptual Explanation

### 4.1 What a method is

JLS §8.4: a method declares executable code that can be invoked, passing a fixed number of values as arguments. **Invoke** and **call** mean the same thing here.

```java
static void printBanner() {
    System.out.println("banner=Methods");
}
```

This is a **declaration**. It describes the method. The body runs only when some other code calls it:

```java
printBanner();
```

The Verified program calls `printBanner` three times and prints the banner three times. It also declares an `unused` method that is never called, so that method prints nothing.

Useful mental model: a declaration is a recipe written down. A call is cooking from that recipe.

### 4.2 Parts of a declaration

```java
private static int rectangleArea(int width, int height) {
    int result = width * height;
    return result;
}
```

| Part | In the example | Role |
|------|----------------|------|
| Modifiers | `private static` | Adjust access and behavior |
| Return type | `int` | The type of value the method gives back |
| Name | `rectangleArea` | The identifier used to call it |
| Parameter list | `(int width, int height)` | The inputs the method expects |
| Body | `{ ... }` | The statements that run on each call |

The part before the body is often called the **method header**. Strictly, the JLS counts the modifiers separately from the header. Modifiers are optional. The return type, name, parentheses, and body are required.

### 4.3 `void` and return types

JLS §8.4.5: the result of a method is either a return type or the keyword `void`, which means the method returns no value.

```java
static void greet(String name) {
    System.out.println("greet=Hello, " + name);
}

static int rectangleArea(int width, int height) {
    int result = width * height;
    return result;
}
```

A `void` method is called for its action. A method with a return type is usually called for its value:

```java
greet("Ada");
int area = rectangleArea(3, 4);
```

The Verified program prints `area=12`.

A `void` call cannot be used where a value is needed. `int value = greet("Ada");` fails to compile. Leaving out the return type entirely is also an error: `static greet()` reports `invalid method declaration; return type required`.

### 4.4 Parameters and arguments

A **parameter** is a variable declared in the method header. An **argument** is the value supplied in a call.

```java
static void greet(String name) { ... } // name is a parameter
greet("Ada");                          // "Ada" is an argument
```

On each call, Java creates fresh parameter variables and fills them with the argument values (JLS §8.4.1). A method with no parameters still has empty parentheses, both in its declaration and in its calls.

Chapter 02 covers parameters and return values in depth.

### 4.5 The method body

The body is a block (JLS §8.4.7). Its statements run from top to bottom on each call.

- A `void` method ends when it reaches the closing brace or a `return;` statement.
- A method with a return type must not be able to reach the end of its body without returning a value.
- Local variables declared in the body belong to that one call.

An empty body `{}` is legal for a `void` method. A semicolon in place of the body is allowed only for `abstract` and `native` methods, which later modules cover.

### 4.6 Calling a method

A call is the method name followed by parentheses holding any arguments (JLS §15.12). The code that makes the call is the **caller**.

Inside the same class, a `static` method can be called by its bare name or through the class name:

```java
printBanner();
MethodDeclarations.printBanner();
```

Both forms run the same method. The class-qualified form is how you call a `static` method of another class, as in `Math.abs(-3)`.

A call to a method that returns a value is an expression. It can be assigned, printed, or combined with other values. Writing it as a statement on its own is legal and discards the result.

```java
rectangleArea(1, 1); // result discarded

for (int side = 1; side <= 2; side++) {
    System.out.println("square=" + rectangleArea(side, side));
}
```

### 4.7 Methods calling methods

A method body can call other methods. In the Verified program, `main` calls `printReport`, and `printReport` calls `rectangleArea`:

```java
private static void printReport(int width, int height) {
    System.out.println("report=begin");
    System.out.println("report=area " + rectangleArea(width, height));
    System.out.println("report=end");
}
```

The output is `report=begin`, `report=area 10`, and `report=end`. Each call finishes before its caller continues.

### 4.8 The method signature

A method's **signature** is its name together with its parameter types (JLS §8.4.2). For `rectangleArea`, the signature is `rectangleArea(int, int)`. Generic methods, taught in Module 13, also include their type parameters.

The signature does not include:

- the return type
- parameter names
- modifiers

A class cannot declare two methods with the same signature:

```java
static int twice(int n) { return n * 2; }
static long twice(int value) { return value * 2L; } // already defined
```

Both have the signature `twice(int)`. Methods that share a name but have different parameter types are **overloads**, which Chapter 03 teaches.

### 4.9 Why these methods are `static`

A `static` method belongs to the class itself and is called without an object (JLS §8.4.3.2). `main` is `static`, so it can call other `static` methods of the same class directly.

A method declared without `static` is an **instance method**. It runs on a particular object. Calling one by its bare name from `main` fails with `non-static method greet() cannot be referenced from a static context`. Chapter 08 explains the calling rules, and Module 06 covers objects.

### 4.10 Access modifiers

An access modifier controls which code may call a method:

| Modifier | Who can call it |
|----------|-----------------|
| `public` | Any code that can access the class |
| `private` | Only code inside the same top-level class |
| none | Code in the same package, a named group of related classes |

`protected` also exists and matters with inheritance. The examples here mostly omit an access modifier to stay short. `printReport` is `private` to show a helper meant only for internal use. Module 09 covers encapsulation.

### 4.11 Where methods are declared

A method is declared directly inside a class body. Java does not allow a method declaration inside another method. The order of methods in a class does not matter, because a method's name is in scope throughout the class body (JLS §6.3). `main` in the Verified program calls helpers declared below it.

### 4.12 Naming

By convention, method names use lower camel case and start with a verb: `printBanner`, `computeTotal`, `isEmpty`. A good name says what the method does, so the call reads clearly.

## 5. Mechanism and Execution Flow

For `int area = rectangleArea(3, 4);` inside `main`:

1. `main` evaluates the arguments `3` and `4`.
2. Java creates the parameters `width` and `height` and gives them those values.
3. Control moves into `rectangleArea`. `main` waits.
4. The body computes `result` as `12`.
5. `return result;` ends the call and hands `12` back.
6. `main` resumes and stores `12` in `area`.

```mermaid
sequenceDiagram
  participant M as main
  participant R as printReport
  participant A as rectangleArea
  M->>R: printReport(5, 2)
  R->>A: rectangleArea(5, 2)
  A-->>R: 10
  R-->>M: returns
```

Read the diagram from top to bottom. Each caller waits while the method it called runs. `rectangleArea` returns `10` to `printReport`, and `printReport` then returns to `main`. Chapter 07 describes the call stack that tracks these waiting calls.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Method** | A named block of code declared in a type |
| **Declaration** | The code that defines a method |
| **Call** | An expression that runs a method; a `void` call produces no value |
| **Caller** | The code that makes a call |
| **Method header** | The part of a declaration before the body |
| **Method body** | The block of statements a call runs |
| **Return type** | The type of value a method gives back |
| **`void`** | Marks a method that returns no value |
| **Parameter** | A variable declared in the method header |
| **Argument** | A value passed in a call |
| **Signature** | A method's name and parameter types |

## 7. Syntax and Language Rules

```java
modifiers returnType methodName(Type1 first, Type2 second) {
    // body
}
```

- A method is declared in a type body, such as a class.
- The return type or `void` is required.
- Parentheses are required even with no parameters.
- Each parameter has its own type and name. `int a, b` is not allowed in a parameter list.
- Two methods in one class cannot have the same signature.
- A call must name a declared method and pass arguments compatible with its parameter types.
- A `void` call can be a statement but cannot supply a value.
- `var` cannot be used for a return type or a parameter type.

## 8. Step-by-Step Examples

### 8.1 Verified program: declaring and calling methods

File: [`examples/04-methods/01-method-declarations/MethodDeclarations.java`](../examples/04-methods/01-method-declarations/MethodDeclarations.java)

```bash
javac MethodDeclarations.java
java MethodDeclarations
java MethodDeclarations Ada
```

**Verified (Oracle JDK 21.0.9, 2026-12-28), no arguments:**

```text
main=start
banner=Methods
banner=Methods
banner=Methods
greet=Hello, Java
area=12
report=begin
report=area 10
report=end
square=1
square=4
main=end
```

**Verified, argument `Ada`:**

```text
main=start
banner=Methods
banner=Methods
banner=Methods
greet=Hello, Ada
area=12
report=begin
report=area 10
report=end
square=1
square=4
main=end
```

Reading the important results:

- The banner appears three times, once per call.
- Only the `greet=` line changes with the argument.
- The ignored `rectangleArea(1, 1)` call runs but leaves no trace.
- `square=1` and `square=4` come from calls inside a loop.
- `unused` never prints because nothing calls it.

### 8.2 Verified compile failure: method inside a method

File: [`examples/04-methods/01-method-declarations/BrokenNestedMethod.java`](../examples/04-methods/01-method-declarations/BrokenNestedMethod.java)

```text
BrokenNestedMethod.java:11: error: illegal start of expression
        static void helper() {
        ^
BrokenNestedMethod.java:15: error: class, interface, enum, or record expected
}
^
2 errors
```

The second error is a side effect of the first. Move `helper` into the class body.

### 8.3 Verified compile failure: missing return type

File: [`examples/04-methods/01-method-declarations/BrokenMissingReturnType.java`](../examples/04-methods/01-method-declarations/BrokenMissingReturnType.java)

```text
BrokenMissingReturnType.java:9: error: invalid method declaration; return type required
    static greet() {
           ^
1 error
```

### 8.4 Verified compile failure: using a `void` result

File: [`examples/04-methods/01-method-declarations/BrokenUseVoidResult.java`](../examples/04-methods/01-method-declarations/BrokenUseVoidResult.java)

```text
BrokenUseVoidResult.java:13: error: incompatible types: void cannot be converted to int
        int value = greet();
                         ^
1 error
```

### 8.5 Verified compile failure: duplicate signature

File: [`examples/04-methods/01-method-declarations/BrokenDuplicateSignature.java`](../examples/04-methods/01-method-declarations/BrokenDuplicateSignature.java)

```text
BrokenDuplicateSignature.java:13: error: method twice(int) is already defined in class BrokenDuplicateSignature
    static long twice(int value) {
                ^
1 error
```

### 8.6 Verified compile failure: unknown method

File: [`examples/04-methods/01-method-declarations/BrokenUnknownCall.java`](../examples/04-methods/01-method-declarations/BrokenUnknownCall.java)

```text
BrokenUnknownCall.java:14: error: cannot find symbol
        printBaner();
        ^
  symbol:   method printBaner()
  location: class BrokenUnknownCall
1 error
```

### 8.7 Verified compile failure: instance method called from `main`

File: [`examples/04-methods/01-method-declarations/BrokenInstanceCall.java`](../examples/04-methods/01-method-declarations/BrokenInstanceCall.java)

```text
BrokenInstanceCall.java:14: error: non-static method greet() cannot be referenced from a static context
        greet();
        ^
1 error
```

For a helper that needs no object, declare it `static`.

### 8.8 Extracting a method from repeated code (Illustrative)

Before:

```java
System.out.println("Total: " + (2 * 30));
System.out.println("Total: " + (5 * 12));
```

After:

```java
static void printTotal(int quantity, int price) {
    System.out.println("Total: " + (quantity * price));
}

// in main
printTotal(2, 30);
printTotal(5, 12);
```

The formatting now lives in one place.

## 9. Common Mistakes / Misconceptions

| Misconception | More accurate statement |
|---------------|-------------------------|
| Declaring a method runs it | Only a call runs the body |
| A method must be declared above its caller | Order inside a class does not matter |
| The return type is part of the signature | The signature is the name and parameter types |
| A method can be declared inside `main` | Methods are declared in the class body |
| `printBanner;` calls the method | A call needs parentheses: `printBanner();` |
| A `void` call can be stored in a variable | `void` produces no value |
| Parameters can share one type keyword | Each parameter repeats its type |

## 10. Edge Cases and Limitations

- A method with a return type may contain no `return` if its body cannot complete normally, for example a body that only throws an exception (JLS §8.4.7).
- A method and a variable may share a name, because calls are recognized by their parentheses. Avoid this for clarity.
- `static public` is legal, but the conventional order is `public static`.
- A method header may also include a `throws` clause for exceptions, covered in Module 14.
- Calling a method has a small cost. In practice the JVM often optimizes calls, so write clear methods first.

## 11. Design Trade-offs

| Need | Prefer | Why |
|------|--------|-----|
| Perform an action | `void` method | No value to report |
| Compute a result | method with a return type | The caller decides how to use it |
| Reuse a calculation | a named method | One definition to read and fix |
| Internal helper | `private static` | Keeps it out of the class's public surface |
| A one-line step used once | inline code | A method name may add little |

Returning a value is usually more flexible than printing it. `rectangleArea` can feed a report, a test, or another calculation. A method that only prints can do just that.

## 12. Language Comparisons

| Topic | Java | Python | Go |
|-------|------|--------|----|
| Where functions live | Inside a type | Anywhere | Package level or on a type |
| No result | `void` | returns `None` | no result type |
| Nested function declarations | no | yes | function literals |

See [Java vs Python](../appendix/java-vs-python.md) and [Java vs Go](../appendix/java-vs-go.md).

## 13. Real-World Use Cases

- Computing prices, totals, and conversions
- Validating input in one shared place
- Printing reports or log lines in a consistent format
- Splitting a long `main` into named steps
- Library utilities such as `Math.max` and `Integer.parseInt`

## 14. Revision and Mastery

Track B recap:

- A declaration has optional modifiers, a return type or `void`, a name, a parameter list, and a body.
- A call transfers control to the body and resumes the caller afterward.
- The signature is the name plus parameter types.
- `static` methods are called without an object.

Mastery checks:

1. What is the signature of `public static String format(int code, String label)`?
2. Why does `int x = System.out.println("hi");` fail?
3. Why can `main` call a helper declared later in the same class?

## 15. Exercises

### Beginner

1. Declare a `void` method `printLine` that prints `----`, and call it twice.
2. Identify the return type, name, and parameters of `static double half(double value)`.
3. Why does `static show() { }` fail to compile?
4. What happens if a declared method is never called?

### Intermediate

5. Declare `static int square(int n)` and print the square of `7`.
6. Explain why `static int f(int a)` and `static String f(int b)` cannot coexist.
7. Fix `void hello() { }` so that `main` can call `hello();` directly.
8. Move a method that was accidentally declared inside `main` to the correct place.

### Advanced

9. Trace the order of output when `main` calls `a()`, and `a()` calls `b()` between two prints of its own. `b()` prints one line.
10. Rewrite a `void` method that prints a computed total so that it returns the total instead. Explain the benefit.
11. Why is the return type excluded from the signature? Consider a call written as a statement.

## 16. Interview Questions

1. **What is a method signature?** The method's name and its parameter types.
2. **What does `void` mean?** The method returns no value.
3. **What is the difference between a parameter and an argument?** A parameter is declared by the method. An argument is the value passed in a call.
4. **Can two methods differ only by return type?** No. They would have the same signature.
5. **Why are helper methods called from `main` often `static`?** `main` is `static` and can call other `static` methods without an object.

## 17. Solutions and Discussion

1. `static void printLine() { System.out.println("----"); }` and in `main`, `printLine(); printLine();`. One declaration serves both calls.
2. Return type `double`, name `half`, one parameter `double value`.
3. Every method needs a return type or `void`. Write `static void show() { }`.
4. The class compiles, and that body never runs.
5. `static int square(int n) { return n * n; }` and `System.out.println(square(7));`. The call's value is passed straight to `println`.
6. Both have the signature `f(int)`. Return types and parameter names do not distinguish methods.
7. Declare it `static void hello() { }`. A `static` method needs no object.
8. Place the declaration inside the class braces but outside `main`.
9. `a`'s first print, then `b`'s output, then `a`'s second print. Each call completes before its caller continues.
10. Change `void printTotal(...)` into `int total(...)` that returns the value. The caller can print, store, or test the result.
11. A call such as `f(1);` does not show which return type was wanted, so the compiler could not choose between two such methods.

## 18. Chapter Summary

- A method is a named block of code declared in a class.
- Its header lists modifiers, a return type or `void`, a name, and parameters.
- The body runs only when the method is called.
- The signature is the name and parameter types.
- `static` helpers can be called directly from `main`.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Parameters and return values | [Chapter 02](02-parameters-and-return-values.md) |
| Overloading | Chapter 03 |
| The call stack | Chapter 07 |
| `static` and instance methods | Chapter 08 |
| Objects and instance methods in depth | Module 06 |

Next: [02-parameters-and-return-values.md](02-parameters-and-return-values.md)

## 20. References and Further Reading

- [JLS Java SE 21, §8.4 Method Declarations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4)
- [JLS §8.4.1 Formal Parameters](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.1)
- [JLS §8.4.2 Method Signature](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.2)
- [JLS §8.4.3.2 `static` Methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.2)
- [JLS §8.4.5 Method Result](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.5)
- [JLS §8.4.7 Method Body](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.7)
- [JLS §14.17 The `return` Statement](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)
- [JLS §6.3 Scope of a Declaration](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.3)
- [JLS §15.12 Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12)
- [Module 04 index](README.md)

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

- Performance → call overhead and inlining belong to the JVM modules.
- Security → access modifiers are introduced briefly; encapsulation is Module 09.
- Instance methods → Chapter 08 and Module 06.
