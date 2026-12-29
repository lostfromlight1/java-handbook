# Method Design

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 10 — Method Design  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/10-method-design/MethodDesign.java` compiled and ran on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Split a long method into **small methods** with one job each.
- Name methods with verbs, and name boolean queries with words such as `is`, `has`, or `can`.
- Distinguish a **query** from a **command**.
- Predict when a method that both answers and mutates will surprise a caller.
- Keep a query free of hidden writes to shared state.
- Write a short contract for a query and for a command.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — extracting a helper
- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — returning a result
- [06-pass-by-value.md](06-pass-by-value.md) — a method can mutate a shared array
- [08-static-and-instance-methods.md](08-static-and-instance-methods.md) — static helpers in this module
- [09-method-contracts-and-javadoc.md](09-method-contracts-and-javadoc.md) — documenting what a method promises

Refreshers used here:

- A method is a named block with parameters and an optional return value.
- An array argument copies a reference. Writes to elements are visible to the caller.
- A Javadoc comment records the contract.
- Chapter 01 already showed that a helper can replace a repeated block. This chapter decides how to choose those helpers.

## 3. Why This Concept Exists

A working method can still be hard to call. A name such as `doStuff` hides the job. A method that returns a total and also overwrites the array forces the caller to remember a hidden write. A fifty-line `main` mixes reading, checking, and printing until no piece can be reused.

Method design is the habit of giving each method one clear job, a name that states that job, and a contract that matches the body.

This chapter teaches that habit for methods. Module 42 covers broader clean-code practice. The rules needed now are small enough to apply to every helper in this handbook.

## 4. Conceptual Explanation

### 4.1 One method, one job

A small method does one job that a caller can name.

The Verified program separates three jobs:

- `sum` adds the elements and returns the total.
- `hasNegative` answers whether any element is negative.
- `fill` writes one value into every element.

`main` then prints those results. Each helper can be read without reading the others.

A method with two jobs is harder to name and harder to test. `nextIdThenAdvance` both returns the current id and increments the stored id. The Verified run printed `mixed=10` and then `afterMixed=11`. A caller who expected a pure read would be surprised by the increment.

### 4.2 Extract a method when a block has a nameable purpose

Extraction means moving a block into a new method and calling that method from the original place.

```java
int total = sum(readings);
boolean negative = hasNegative(readings);
```

The call site now reads as the job. The body of `sum` holds the loop. Chapter 01 introduced this move. The design question is whether the block is a job a reader would name.

Useful extraction signs:

- The block has a purpose you can say in a short verb phrase.
- The same block appears twice.
- The block needs a comment to explain what it does. The method name can replace that comment.

Leave a short, obvious block in place when a new name would add no meaning.

### 4.3 Names are part of the design

Chapter 01 used lower camel case and a leading verb: `printBanner`, `computeTotal`.

| Kind of method | Naming habit | Example |
|----------------|--------------|---------|
| Command | Verb phrase for the change | `fill`, `advanceId` |
| Query that returns a value | Verb or noun phrase for the answer | `sum`, `currentId` |
| Query that returns `boolean` | `is`, `has`, or `can` plus the condition | `hasNegative` |

A boolean name should read as a yes-or-no question. `hasNegative(readings)` reads as that question. `negative(readings)` is shorter and less clear.

Avoid names that hide a write. `currentId` promises a read. `nextIdThenAdvance` is honest because the name mentions both jobs. The clearer design is two methods.

### 4.4 A query answers; a command changes

A **query** returns information and leaves observable state as the caller found it. `sum` and `hasNegative` are queries. After those calls, the Verified program printed `afterQueries=4,-1,7`, the original readings.

A **command** changes state. `fill` is a command. After `fill(readings, 9)`, the run printed `afterFill=9,9,9`. `fill` returns `void`, so the caller uses the command for the change itself.

This split is often called **command-query separation**. A method is easier to reason about when it asks or acts, and the name says which one it is.

Java does not enforce the split. A method can return a value and also mutate. The design rule is a practice, and the contract should tell the truth either way.

### 4.5 Hidden mutation makes a query unsafe to repeat

If `sum` also filled the array with zeros, a second call would return a different total. The Verified `sum` leaves the array alone, so `sumAfterFill=27` is simply three nines.

A query that writes to a shared array, a field, or a file has a **side effect**: an effect beyond the returned value. Some side effects are the method's job, as with `fill`. A side effect inside a query is the problem.

Printing is a side effect too. A method named `sum` that also prints the total mixes a query with output. Prefer returning the total and letting the caller print, as the Verified `main` does.

### 4.6 Split a mixed method into a query and a command

The Verified program also shows the split form:

- `currentId(split)` returned `10` and left the stored id unchanged.
- `advanceId(split)` changed the stored id to `11`.
- `currentId(split)` then returned `11`.

The caller can read without advancing, and advance without needing the old value. The mixed method forced both effects into one call.

Some library methods both return and mutate. An iterator's `next` returns the current element and advances. That contract is documented. When you design a new method, start with the split unless a well-known API already combines the jobs.

### 4.7 Parameters and return values support the job

A query usually returns the answer. A command often returns `void`.

If a command must report success or failure, the contract should say so. Chapter 09 covered sentinel returns and thrown failures. This chapter's design point is that the report should belong to the command's job, and should not hide an unrelated query.

Keep the parameter list to the values the job needs. `sum` needs the array. `fill` needs the array and the fill value. A parameter that the body never reads is a design smell: the caller is being asked for unused input.

### 4.8 The contract matches the job

Chapter 09's Javadoc belongs on these methods.

- `sum` documents that it reads `values` and returns the total.
- `fill` documents that it rewrites every element.
- `hasNegative` documents the boolean meaning.

A query's contract should say that the input is left unchanged when that is true. A command's contract should say what it writes.

The Verified helpers omit `null` checks to keep the design lesson short. A production query that requires a non-null array should document and check that precondition, as Chapter 09 showed.

### 4.9 `main` can stay a short script of calls

`main` in the Verified program creates data, calls queries, prints, calls a command, and prints again. The loops live in the helpers.

That shape is a design goal for small programs: `main` shows the sequence, and named methods do the jobs.

### 4.10 Length is a clue, not a law

A method that no longer fits on one screen is a candidate for extraction. Line count alone is a weak rule. A short method can still mix two jobs, as `nextIdThenAdvance` does. A longer method can still be one job, such as a careful parse.

Ask whether the method has one nameable job, whether the name matches that job, and whether a query stays free of hidden writes.

## 5. Mechanism and Execution Flow

For the Verified readings `{4, -1, 7}`:

1. `sum` reads each element and returns `10`. The array stays `{4, -1, 7}`.
2. `hasNegative` finds `-1` and returns `true`. The array is still unchanged.
3. `fill` writes `9` into every element. The array becomes `{9, 9, 9}`.
4. `sum` now returns `27`.

For the mixed id method:

1. `nextIdThenAdvance` reads `10`, stores `11`, and returns `10`.
2. The caller who only wanted the current id has already advanced the store.

```mermaid
flowchart TD
  start["Choose a method job"] --> kind{"Does the caller need an answer, a change, or both?"}
  kind -->|answer| query["Write a query: return the answer and leave state unchanged"]
  kind -->|change| command["Write a command: perform the change"]
  kind -->|both| split["Split into a query and a command unless a documented API already combines them"]
  query --> name["Name the method for that one job"]
  command --> name
  split --> name
```

Follow the arrows from the top. First decide whether the caller needs an answer, a change, or both. Then write a query, a command, or a split pair. The name should state the chosen job.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Small method** | A method with one nameable job |
| **Extract** | Move a block into a new method and call it |
| **Query** | A method that returns information and leaves observable state unchanged |
| **Command** | A method that changes state |
| **Side effect** | An effect other than returning a value, such as writing an array or printing |
| **Command-query separation** | The practice of keeping queries and commands in separate methods |

## 7. Syntax and Language Rules

Java has no keyword for query or command. The design rules in this chapter are practice:

- Give each method one job.
- Use a verb-style name that matches that job.
- Let a query return the answer and leave shared state unchanged.
- Let a command perform the change, often with a `void` return.
- Document mutation in the contract.
- Split a method that both answers and mutates, unless the combined contract is intentional and written down.

## 8. Step-by-Step Examples

### 8.1 Verified program

File: [`examples/04-methods/10-method-design/MethodDesign.java`](../examples/04-methods/10-method-design/MethodDesign.java)

```bash
javac MethodDesign.java
java MethodDesign
```

**Verified output:**

```text
sum=10
hasNegative=true
afterQueries=4,-1,7
afterFill=9,9,9
sumAfterFill=27
mixed=10
afterMixed=11
current=10
afterAdvance=11
currentAfter=11
```

Reading the important results:

- `sum=10` and `hasNegative=true` are query results for `{4, -1, 7}`.
- `afterQueries=4,-1,7` shows that those queries left the array unchanged.
- `afterFill=9,9,9` shows that the command changed every element.
- `sumAfterFill=27` shows a later query reading the new contents.
- `mixed=10` and `afterMixed=11` show one call that both returned and incremented.
- `current=10`, `afterAdvance=11`, and `currentAfter=11` show the split query and command.

### 8.2 A long `main` before extraction (Illustrative)

```java
int total = 0;
for (int value : readings) {
    total = total + value;
}
boolean negative = false;
for (int value : readings) {
    if (value < 0) {
        negative = true;
        break;
    }
}
```

The same jobs appear in the Verified program as `sum(readings)` and `hasNegative(readings)`. The extracted names say what the loops compute.

### 8.3 A query that prints (Illustrative)

```java
static int sumAndPrint(int[] values) {
    int total = sum(values);
    System.out.println(total);
    return total;
}
```

The return value is a query result. The print is a side effect. A caller that only wanted the total still produces output. Prefer `sum` plus a print at the call site.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Naming a method `doIt` or `process` | The caller cannot see the job |
| Using a query name for a method that mutates | Callers repeat the call and change state twice |
| Returning a value from a method whose job is only to write | Callers may ignore a result that mattered, or assume a query |
| Leaving every loop in `main` | The sequence is harder to read, and the jobs cannot be reused |
| Extracting every two-line block | Names multiply without adding meaning |
| Treating command-query separation as a compiler rule | Java allows mixed methods; the contract and the name must stay honest |

## 10. Edge Cases and Limitations

- Some APIs combine a query and a command, such as reading and advancing. Document that combined contract.
- A command may return the previous value when that is the documented job, as some library updates do. The name and Javadoc must say so.
- Printing from `main` is normal. Printing from a query helper hides output inside a read.
- Instance methods in later modules use the same split: `value()` can be a query, and `increment()` can be a command.
- Broader style rules, including class-level design, belong to Module 42.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Small named helpers | Each job can be read and reused | More method declarations |
| Separate query and command | A read can be repeated safely | The caller writes two calls when both are needed |
| Combined read-and-advance | One call for a known API pattern | Easy to misuse if the name looks like a pure query |
| Keeping a tiny block inline | Less ceremony | Repeated logic can drift apart |

Prefer small queries and commands. Combine jobs only when the combined contract is the real API and the name says so.

## 12. Language Comparisons

| Language | Similar habit |
|----------|----------------|
| Java | Methods are named, and command-query separation is a design practice. |
| Python | Functions follow the same naming and side-effect habits. A function can still mutate a list argument. |
| SQL | A `SELECT` is query-like. An `UPDATE` is command-like. Mixing them in one statement is a different language design. |

The Java compiler checks types and returns. It does not check that a query left the array unchanged.

## 13. Real-World Use Cases

- Replacing a long `main` with `sum`, `hasNegative`, and `fill`
- Naming a boolean check `hasNegative` so an `if` reads clearly
- Splitting "get id and increment" into `currentId` and `advanceId`
- Documenting that `fill` mutates its array argument

## 14. Revision and Mastery

Track B recap:

- A method should have one nameable job.
- Names are verb phrases; boolean queries often start with `is`, `has`, or `can`.
- A query returns information and leaves observable state unchanged.
- A command changes state.
- A mixed method needs an honest name and contract, or a split.

Mastery checks:

1. Why did `afterQueries` still show `4,-1,7`?
2. Why is `nextIdThenAdvance` harder to use than `currentId` plus `advanceId`?
3. Why is `hasNegative` a clearer boolean name than `negative`?

## 15. Exercises

### Beginner

1. What is a query?
2. What is a command?
3. Give a suitable name for a method that returns whether an array is empty.
4. Why should `fill` return `void` in the Verified program?

### Intermediate

5. After `sum` and `hasNegative`, why was the array still `{4, -1, 7}`?
6. What two effects does `nextIdThenAdvance` have?
7. Why is printing inside `sum` a design problem?
8. What should the Javadoc of `fill` say about the array argument?

### Advanced

9. A method named `getNext` returns an id and increments a counter. What split would make the jobs clearer?
10. Why is a short mixed method still a design problem even though it is only a few lines?
11. When might a combined query-and-command still be acceptable?

## 16. Interview Questions

1. **What is command-query separation?** The practice of keeping methods that answer questions separate from methods that change state.
2. **What is a side effect?** An effect other than the returned value, such as mutating an argument or printing.
3. **How should a boolean query be named?** With a question-like prefix such as `is`, `has`, or `can`.
4. **Why extract a method?** To give a nameable job a name, so the call site reads clearly and the job can be reused.
5. **Does Java enforce query purity?** No. The compiler allows a returning method to mutate state.

## 17. Solutions and Discussion

1. A method that returns information and leaves observable state unchanged.
2. A method that changes state.
3. `isEmpty`, or `hasNoElements` if that matches the type's vocabulary.
4. Its job is the write. The caller does not need a returned total from `fill`.
5. Those methods are queries. They read elements and do not write them.
6. It returns the current id and increments the stored id.
7. The name promises a total. Output is an extra effect the caller may not want.
8. That it replaces every element with the fill value, so the caller knows the array contents change.
9. `currentId` for the read and `advanceId` for the increment.
10. The problem is the mixed jobs, not the line count. A caller can still trigger a hidden write.
11. When the combined behavior is the documented API, and the name does not pretend to be a pure query.

## 18. Chapter Summary

- Give each method one nameable job and a name that states that job.
- A query returns information and leaves observable state unchanged.
- A command changes state.
- Split a method that both answers and mutates, or document the combined contract honestly.
- `main` can stay a short sequence of named calls.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Object-oriented design | Module 05 |
| Classes and instance methods in depth | Module 06 |
| Broader clean-code practice | Module 42 |

This is the last chapter of Module 04.

Next: the [Module 04 assessment](../assessments/module-assessments/04-methods-and-functions-assessment.md), then [Module 05](../05-object-oriented-programming/README.md).

## 20. References and Further Reading

- [Module 04 Chapter 01 — Method Declarations](01-method-declarations.md)
- [Module 04 Chapter 06 — Pass-by-Value](06-pass-by-value.md)
- [Module 04 Chapter 09 — Method Contracts and Javadoc](09-method-contracts-and-javadoc.md)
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

- Performance → method-call cost is negligible for these design examples; inlining belongs with later JVM chapters.
- Security → input validation is the contract check from Chapter 09; this chapter focuses on job split and naming.
- Language internals → command and query are design terms, not JVM mechanisms.
