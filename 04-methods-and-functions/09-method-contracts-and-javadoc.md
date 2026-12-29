# Method Contracts and Javadoc

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 09 — Method Contracts and Javadoc  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/09-method-contracts-and-javadoc/Contracts.java` compiled and ran. `javadoc -d` produced `Contracts.html` and reported one warning about the implicit default constructor. Those runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain a **method contract**: what the caller must provide, and what the method promises.
- Name a **precondition** and a **postcondition**.
- Reject an illegal argument with `throw` and `IllegalArgumentException`.
- Write a Javadoc comment with a summary sentence, `@param`, `@return`, and `@throws`.
- Explain that `javac` compiles a method even when its Javadoc is missing or wrong.
- Generate HTML documentation with the `javadoc` tool.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — method declarations
- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — parameters, return values, early return
- [06-pass-by-value.md](06-pass-by-value.md) — arguments are copied into parameters
- [08-static-and-instance-methods.md](08-static-and-instance-methods.md) — helpers in this module are `static`
- [../02-java-fundamentals/06-strings-introduction.md](../02-java-fundamentals/06-strings-introduction.md) — `null` and `NullPointerException`

Refreshers used here:

- A parameter is the method's own variable, initialized from the argument.
- `return` ends the current call and can hand a value back.
- `null` means a reference that points to no object.
- A method call on `null` throws `NullPointerException`.
- `try` and `catch` can handle a thrown failure. Earlier chapters used that pair only as a one-line teaching shortcut. Module 14 teaches it fully.

## 3. Why This Concept Exists

A method name and a parameter list tell a caller how to spell the call. They do not say which argument values are legal, or what the result means.

`clamp(n, max)` might mean "keep `n` between `0` and `max`." A caller still needs to know whether `max` may be negative, what happens when `n` is negative, and whether the method returns a value or changes something else.

A **contract** is that agreement. The caller promises to meet the **preconditions**. The method promises a result or an effect, the **postconditions**, when those preconditions hold.

Javadoc is the usual written form of a Java API contract. The `javadoc` tool turns those comments into HTML. Library documentation, including the Java SE API pages, is written in this style.

The compiler checks types. It does not check that a comment is true. A method can compile and still break its own comment. Runtime checks and tests are how a program enforces the parts it can test.

## 4. Conceptual Explanation

### 4.1 A contract is an agreement between caller and method

For a method, the contract answers:

| Question | Contract part |
|----------|----------------|
| What must be true of the arguments, and of the receiver if there is one? | Preconditions |
| What will be true after a normal return? | Postconditions |
| What happens when a precondition is broken? | The failure rule, often an exception |

The Verified `clamp` method uses this contract:

- Precondition: `max` is greater than or equal to `0`.
- Postcondition: the returned value is between `0` and `max`, inclusive. A negative `n` becomes `0`. An `n` above `max` becomes `max`.
- Failure: a negative `max` throws `IllegalArgumentException`.

`clamp(5, 10)` meets the precondition and returned `5`. `clamp(1, -1)` broke the precondition. The run printed `badMax=IllegalArgumentException:max must be >= 0`.

### 4.2 Preconditions belong to the caller; checks belong to the method

A precondition is a duty of the caller. The caller of `clamp` must pass a non-negative `max`.

The method can still test that duty. A check at the start of the body turns a silent wrong result into a clear failure. The Verified `clamp` tests `max < 0` before it uses `max` as a bound.

Some preconditions are expensive or impossible to test fully. A method that searches a sorted array may require a sorted argument. A full check would scan the whole array. The Javadoc can still state the requirement. This chapter's examples test the cheap, important cases.

### 4.3 Postconditions describe a successful return

A postcondition is what the caller may rely on after the method returns normally.

For `clamp`, a normal return means the result is in range. The caller does not need to clamp the result again.

A `void` method can have a postcondition too. An `increment` method on a counter can promise that the counter's value is one larger than before the call. Chapter 08's `Counter.increment` had that effect.

If the method throws, the normal postcondition does not apply. The call ended abruptly.

### 4.4 `throw` reports a broken contract

`throw` ends the current method immediately and reports a failure object to the caller. The statements after `throw` in that method do not run.

```java
if (max < 0) {
    throw new IllegalArgumentException("max must be >= 0");
}
```

`new IllegalArgumentException("max must be >= 0")` creates the failure object. The string is the **detail message**.

Java SE 21 documents `IllegalArgumentException` as a `RuntimeException` thrown to indicate that a method has been passed an illegal or inappropriate argument.

`NullPointerException` is the failure used when a required reference is `null`. Module 02 already recorded that exception for a call on a `null` string.

This chapter uses `throw` as the way a method refuses a broken precondition. Module 14 teaches exception types, checked exceptions, and handling in depth.

The Verified program catches the failures so it can print one line and continue. `catch (IllegalArgumentException e)` runs when `clamp` throws that type. `e.getMessage()` returns the detail message. Without the catch, the program would abort and print a stack trace.

### 4.5 `Objects.requireNonNull` checks a required reference

`java.util.Objects.requireNonNull(text, "text")` returns `text` when it is not `null`. When `text` is `null`, it throws `NullPointerException`. The second argument is used in the exception message.

The Verified `lengthOf` method calls `requireNonNull` and then `length()`. `lengthOf("Ada")` printed `length=3`. `lengthOf(null)` printed `nullText=NullPointerException`.

A method that documents "must not be `null`" and then calls an instance method on that reference will often throw `NullPointerException` anyway. An explicit check makes the contract visible at the start of the body.

### 4.6 Javadoc is the written contract

A **documentation comment** begins with `/**` and ends with `*/`. The standard doclet recognizes it only when it sits immediately before a declaration, such as a method (Documentation Comment Specification for the Standard Doclet, JDK 21).

```java
/**
 * Returns {@code n} limited to the closed range from 0 through {@code max}.
 *
 * @param n the value to limit
 * @param max the inclusive upper bound; must be greater than or equal to 0
 * @return 0 if {@code n} is negative, {@code max} if {@code n} is greater
 *         than {@code max}, otherwise {@code n}
 * @throws IllegalArgumentException if {@code max} is negative
 */
public static int clamp(int n, int max) {
```

The first sentence is the summary. The specification asks for a concise but complete summary sentence.

| Tag | Role |
|-----|------|
| `@param` | Describes one parameter |
| `@return` | Describes the returned value of a non-`void` method |
| `@throws` | Describes a failure the method may throw, and when |

`{@code n}` is an inline tag. It marks `n` as code in the generated HTML.

Ordinary `//` and `/* */` comments are for readers of the source. They are not Javadoc. A comment inside a method body is ignored by the doclet.

### 4.7 `javac` does not enforce the comment

`javac` compiles the method body. It does not require a Javadoc comment. It does not compare the comment with the code.

A comment that says "`max` may be negative" while the body throws on a negative `max` still compiles. The program's behavior follows the body. Readers who trust the comment are misled.

Keep the comment and the checks aligned. When the behavior changes, update both.

### 4.8 `javadoc` generates HTML from the comments

The JDK tool `javadoc` reads documentation comments and writes HTML.

```bash
javadoc -d docs Contracts.java
```

On the Verified run, `javadoc` created `Contracts.html`. The default visibility is public and protected members, so `clamp` and `lengthOf` are `public` in the example and appear in that HTML. The tool also printed one warning: `use of default constructor, which does not provide a comment`. `Contracts` declares no constructor, so the compiler supplies a default constructor (JLS §8.8.9). The doclet warned that this implicit constructor has no comment. The HTML was still generated.

The generated pages are a convenience for readers of an API. This chapter's contract is already in the source comment. Do not commit generated `docs/` output as a teaching artifact.

### 4.9 Document the failure rule the caller needs

A useful `@throws` tag says which failure and which condition produces it:

```text
@throws IllegalArgumentException if max is negative
```

Unchecked exceptions such as `IllegalArgumentException` and `NullPointerException` do not have to appear in a `throws` clause. Documenting them still helps the caller. Module 14 explains checked versus unchecked exceptions.

If a method returns a special value instead of throwing, the contract must say so. A search that returns `-1` for "not found" has that postcondition. Callers then test for `-1`. Chapter 02 already used returned values to report results. This chapter adds the duty to write that rule down.

### 4.10 A contract can forbid mutation, or allow it

Chapter 06 showed that a method can change a shared array. The contract should say whether the method writes through a reference parameter.

- A query that only reads the array should say that it leaves the array unchanged.
- A method that fills the array should say which elements it writes.

Without that sentence, a caller cannot know whether the array after the call is the same content as before.

### 4.11 Tests and comments work together

A comment states the contract. A check in the body enforces a precondition the method can test. A small `main` or a later test can call the method with legal and illegal arguments and compare the results with the comment.

The Verified program is that kind of check: three legal `clamp` calls, one illegal `max`, one legal `lengthOf`, and one `null` string.

## 5. Mechanism and Execution Flow

For `clamp(1, -1)` in the Verified program:

1. The caller reads the Javadoc, or already knows the contract: `max` must be at least `0`.
2. The call copies `1` and `-1` into `n` and `max`.
3. `clamp` tests `max < 0`.
4. `throw new IllegalArgumentException(...)` ends `clamp` abruptly. No clamped value is returned.
5. The Verified `main` catches the exception and prints the type and the detail message.

For `clamp(15, 10)`:

1. `max` is `10`, so the precondition holds.
2. `n` is greater than `max`, so the method returns `10`.
3. The postcondition holds: `10` is between `0` and `10`.

```mermaid
flowchart TD
  call["Caller invokes the method"] --> pre{"Do the documented preconditions hold?"}
  pre -->|no, and the method checks| fail["throw reports the broken contract"]
  pre -->|no, and the method does not check| wrong["The result may be unspecified or surprising"]
  pre -->|yes| body["Run the body"]
  body --> post["A normal return meets the postconditions"]
```

Follow the arrows from the top. A documented precondition is the caller's duty. A check in the body turns a broken duty into a thrown failure. When the preconditions hold and the method returns normally, the caller may rely on the postconditions.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Contract** | The agreement about legal inputs, successful results, and failure behavior |
| **Precondition** | What must be true before the call |
| **Postcondition** | What is true after a normal return |
| **Detail message** | The string stored on an exception, returned by `getMessage()` |
| **Javadoc comment** | A `/** ... */` comment immediately before a declaration |
| **`@param` / `@return` / `@throws`** | Javadoc tags for parameters, results, and failures |
| **`javadoc`** | The JDK tool that generates HTML from documentation comments |

## 7. Syntax and Language Rules

- A documentation comment starts with `/**` and is recognized immediately before a declaration.
- The first sentence should summarize the method.
- `@param`, `@return`, and `@throws` describe the contract parts.
- `throw` ends the method abruptly.
- `IllegalArgumentException` reports an illegal or inappropriate argument.
- `Objects.requireNonNull` throws `NullPointerException` for a `null` reference.
- `javac` does not require Javadoc and does not check that a comment matches the body.

## 8. Step-by-Step Examples

### 8.1 Verified program

File: [`examples/04-methods/09-method-contracts-and-javadoc/Contracts.java`](../examples/04-methods/09-method-contracts-and-javadoc/Contracts.java)

```bash
javac Contracts.java
java Contracts
javadoc -d docs Contracts.java
```

**Verified output:**

```text
clampMid=5
clampLow=0
clampHigh=10
badMax=IllegalArgumentException:max must be >= 0
length=3
nullText=NullPointerException
```

Reading the important results:

- `clampMid=5` is already in range, so `clamp` returns `n`.
- `clampLow=0` shows the postcondition for a negative `n`.
- `clampHigh=10` shows the postcondition for an `n` above `max`.
- `badMax=IllegalArgumentException:max must be >= 0` shows the failure rule for a negative `max`.
- `length=3` shows a legal `lengthOf` call.
- `nullText=NullPointerException` shows the failure rule for a `null` string.

`javadoc -d` wrote `Contracts.html` on this run, included the public `clamp` and `lengthOf` contracts, and warned about the uncommented default constructor.

### 8.2 A comment that is not Javadoc (Illustrative)

```java
// Returns n limited to 0 through max.
public static int clamp(int n, int max) {
```

This `//` comment can help a source reader. `javadoc` does not treat it as the method's documentation comment.

### 8.3 An unchecked comment can drift (Illustrative)

```java
/** Returns n unchanged. */
public static int clamp(int n, int max) {
    return Math.max(0, Math.min(n, max));
}
```

The body clamps. The comment says the value is unchanged. `javac` accepts the method. The contract a reader sees is wrong until the comment is fixed.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Treating the method name as the whole contract | Names omit ranges, `null` rules, and failure behavior |
| Writing Javadoc that the body does not follow | `javac` still compiles; callers are misled |
| Using `//` and expecting `javadoc` to publish it | Only `/** ... */` immediately before the declaration is a documentation comment |
| Returning a wrong value for a broken precondition with no documentation | Callers cannot tell success from failure |
| Catching every failure and printing a line in production code | The teaching demos catch only to keep output short |
| Forgetting to document mutation of an array argument | The caller cannot tell whether the array still has its old contents |

## 10. Edge Cases and Limitations

- A method can document a precondition it does not check. The caller still owes that duty.
- `requireNonNull` uses `NullPointerException`. Some APIs use `IllegalArgumentException` for a `null` argument. Follow the documented contract of the method you are calling.
- `@throws` can document unchecked exceptions even when the method has no `throws` clause.
- The implicit default constructor can produce a `javadoc` warning when it has no comment. The Verified run showed that warning.
- HTML generation depends on the doclet. This chapter uses the JDK 21 standard doclet.
- Exception design, including when to throw and which type to choose, is Module 14.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Check cheap preconditions in the body | Failures are immediate and named | Extra tests at the start of the method |
| Document an expensive precondition without a full check | The method stays fast | A careless caller can still pass illegal input |
| Throw on a broken precondition | An uncaught failure stops the program with a stack trace | An unchecked throw can still be ignored at compile time, so a careless caller may crash later. Catch-or-declare rules for checked exceptions belong to Module 14 |
| Return a sentinel such as `-1` | Simple for some searches | The caller must remember to test the sentinel |
| Full Javadoc on public API methods | Callers can read the contract without the body | Comments must be kept in sync with the code |

Write the contract for every method another person, or you next month, will call. Check the preconditions that are cheap and important.

## 12. Language Comparisons

| Language | Contract habit |
|----------|----------------|
| Java | Javadoc comments are the usual published contract. Runtime checks are written in the body. |
| Python | Docstrings sit in the function body. Type hints describe types, and separate checks enforce value rules. |
| C | Header comments document contracts. The language has no Javadoc equivalent built into the standard compiler. |

Java's compiler checks types. The published prose contract is still a documentation responsibility.

## 13. Real-World Use Cases

- Reading a Java SE API page: the summary, parameters, return value, and throws clauses
- Rejecting a negative size before allocating or looping
- Stating that a helper leaves its array argument unchanged
- Generating HTML docs for a small library with `javadoc`

## 14. Revision and Mastery

Track B recap:

- A contract states preconditions, postconditions, and failure behavior.
- The caller owes the preconditions. The method owes the postconditions after a normal return.
- `throw` reports a broken precondition.
- Javadoc is the written contract. `javac` does not enforce the prose.
- `javadoc` generates HTML from `/** ... */` comments.

Mastery checks:

1. What is the precondition of the Verified `clamp`?
2. Why did `clamp(1, -1)` print an exception line instead of a number?
3. Why can a wrong Javadoc comment survive compilation?

## 15. Exercises

### Beginner

1. What is a precondition?
2. What is a postcondition?
3. Which comment form does `javadoc` recognize for a method?
4. Which exception type does the Verified `clamp` throw for a negative `max`?

### Intermediate

5. What did `clamp(-3, 10)` return, and which postcondition does that illustrate?
6. Why does `lengthOf` call `Objects.requireNonNull`?
7. Why does the Verified program catch `IllegalArgumentException`?
8. What does `e.getMessage()` return for the Verified `badMax` failure?

### Advanced

9. A search method returns `-1` when the value is absent. What must the contract say?
10. Why should a method that writes into an array argument document that mutation?
11. `clamp` checks `max < 0` and does not check every possible integer overflow in a more complex formula. Why can a contract mention a duty the body does not fully test?

## 16. Interview Questions

1. **What is a method contract?** The agreement about required inputs, successful results, and failure behavior.
2. **What is a precondition?** A condition the caller must satisfy before the call.
3. **What does `throw` do?** It ends the current method abruptly and reports a failure object.
4. **Does `javac` check Javadoc against the body?** No. The comment can drift from the code.
5. **Which Javadoc tags describe parameters, results, and failures?** `@param`, `@return`, and `@throws`.

## 17. Solutions and Discussion

1. A condition that must hold before the call, usually about the arguments.
2. A condition that holds after a normal return.
3. A `/** ... */` documentation comment immediately before the method.
4. `IllegalArgumentException`.
5. `0`. A negative `n` is raised to the lower bound of the documented range.
6. The contract requires a non-null string. `requireNonNull` throws `NullPointerException` when that duty is broken.
7. The catch keeps the teaching output to one line and lets the program continue. Module 14 teaches handling properly.
8. `max must be >= 0`, the detail message passed to the exception constructor.
9. That `-1` means "not found," and that a found result is a valid index or the found value, depending on the method.
10. Chapter 06 showed that the write is visible to the caller. The contract tells the caller whether that write is part of the method's job.
11. Some duties are expensive or awkward to test completely. The comment still tells the caller the duty. Cheap, important checks still belong in the body.

## 18. Chapter Summary

- A method contract states preconditions, postconditions, and failure behavior.
- The caller owes the preconditions. After a normal return, the caller may rely on the postconditions.
- `throw` reports a broken precondition. `IllegalArgumentException` is the usual type for a bad argument.
- Javadoc comments are the written contract and can be turned into HTML by `javadoc`.
- `javac` does not check that a Javadoc comment matches the body.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Method design, naming, command versus query | Chapter 10 (`10-method-design.md`) |
| Exception types and handling | Module 14 |
| Encapsulation and public API surface | Module 09 |

Next: Chapter 10 (`10-method-design.md`).

## 20. References and Further Reading

- [Documentation Comment Specification for the Standard Doclet (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/specs/javadoc/doc-comment-spec.html)
- [Java SE 21 `IllegalArgumentException`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/IllegalArgumentException.html)
- [Java SE 21 `Objects.requireNonNull`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Objects.html#requireNonNull(T,java.lang.String))
- [JLS §8.8.9 Default Constructor](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.9)
- [Module 04 Chapter 02 — Parameters and Return Values](02-parameters-and-return-values.md)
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

- Performance → contract-check cost is negligible for these examples; expensive invariant checks are mentioned as a documentation choice.
- Security → validating external input belongs with later I/O and security chapters; this chapter teaches the method-level contract.
- Internal behavior → exception machinery is deferred to Module 14; this chapter uses `throw` as the contract-failure tool.
