# Stack Frames and the Call Stack

> **Status:** Completed  
> **Module:** 04 — Methods  
> **Chapter:** 07 — Stack Frames and the Call Stack  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-29  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/04-methods/07-stack-frames-and-call-stack/CallStack.java` compiled and ran. `Overflow.java` compiled and printed the recorded overflow line. Both runs used Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Explain a **stack frame** as the storage for one method invocation.
- Explain the **call stack** as the frames of invocations that have started and have not yet completed, on one thread.
- Identify the **current frame** while a nested call is running.
- Trace why a caller's local variables remain available after the callee returns.
- Read a stack trace from the newest invocation back toward `main`.
- Explain why unbounded nested calls throw `StackOverflowError`.

## 2. Prerequisites

- [01-method-declarations.md](01-method-declarations.md) — calling a method; helpers in this module are `static`
- [02-parameters-and-return-values.md](02-parameters-and-return-values.md) — parameters and `return`
- [05-recursion.md](05-recursion.md) — unfinished calls and `StackOverflowError`
- [06-pass-by-value.md](06-pass-by-value.md) — each call has its own parameters
- [../03-control-flow/07-for-loops.md](../03-control-flow/07-for-loops.md) — indexed `for`, used to walk the stack-trace array
- [../03-control-flow/08-enhanced-for.md](../03-control-flow/08-enhanced-for.md) — arrays

Refreshers used here:

- A call starts a method. When that method returns, the caller continues at the next statement.
- Each call has its own parameters and local variables.
- Recursion can leave many calls unfinished at once.
- An array or `String` variable holds a reference. The object is separate from that variable.
- `main` is `static`. The helpers in the Verified program are `static` for the same reason as earlier Module 04 examples: `main` can call them by name.

## 3. Why This Concept Exists

A program rarely runs only one method. `main` calls `a`, `a` calls `b`, and `b` calls `c`. While `c` runs, the earlier calls are waiting. Each waiting call still owns its parameters and local variables.

The JVM keeps that waiting work on a **call stack**. Each invocation receives a **frame**. The frame is created when the invocation starts and discarded when the invocation completes.

This model explains facts you have already used:

- A callee uses its own locals. The caller's locals keep their values.
- After a callee returns, the caller resumes with those locals unchanged.
- Recursion grows the number of unfinished invocations.
- A stack trace lists the invocations that were on the stack when the trace was taken.

## 4. Conceptual Explanation

### 4.1 One invocation, one frame

JLS §15.12.4.5: a method invocation creates a new activation frame. The frame contains the argument values and enough space for the method's local variables, plus bookkeeping such as the return linkage. If there is not sufficient memory to create that activation frame, the invocation throws `StackOverflowError`.

JVMS §2.6: a frame stores data and partial results, returns values, and dispatches exceptions. A new frame is created each time a method is invoked. A frame is destroyed when its invocation completes, whether that completion is a normal return or an abrupt exit.

A teaching picture of one frame:

| Part of the frame | What it holds for this chapter |
|-------------------|--------------------------------|
| Parameters | The copied argument values for this invocation |
| Local variables | Variables declared in this invocation |
| Return linkage | Where the caller continues after this invocation completes |
| Partial results | Intermediate values while expressions are evaluated |

JVMS §2.6 also gives each frame an operand stack for those partial results, and a reference to the run-time constant pool. Operand-stack bytecode is Module 26. The rule needed now is that the listed values belong to one invocation.

### 4.2 The call stack holds invocations that have not completed

The **call stack** is the stack of frames for one thread. JVMS §2.5.2: each JVM thread has a private stack, created at the same time as the thread. The stack stores frames.

A **thread** is a sequence of execution. This chapter's programs run on one thread, the thread that starts in `main`. Module 24 covers programs with more than one thread. Each of those threads would have its own stack.

```mermaid
flowchart TD
  top["getStackTrace: current frame in the Verified trace"] --> printHere["printHere: waiting"]
  printHere --> c["c: waiting"]
  c --> b["b: waiting"]
  b --> a["a: waiting"]
  a --> main["main: waiting"]
```

The diagram shows the Verified program at the moment `printHere` asks for a stack trace. `getStackTrace` is then the current invocation. `printHere`, `c`, `b`, `a`, and `main` are still on the stack, because none of them has completed. When `getStackTrace` returns, `printHere` becomes current again. When `c` later returns, `b` becomes current.

JVMS §2.6: only one frame is current in a given thread. That frame belongs to the method that is executing now. Caller frames stay on the stack and wait. A waiting frame keeps its locals.

### 4.3 A nested call pauses the caller

The Verified program calls `a` from `main`, `b` from `a`, and `c` from `b`. It prints:

```text
enter=main
enter=a local=1
enter=b local=2
enter=c local=3
```

At `enter=c`, the frames for `main`, `a`, `b`, and `c` are on the stack. `c` is current. Each method printed its own `local`. Those locals live in different frames, even though three of them share the name `local`.

Then `c` returns:

```text
exit=c
resume=b local=2
```

`b` continues with the same `local` value it had before calling `c`. Calling `c` used a new frame. `b`'s frame stayed on the stack.

### 4.4 Locals belong to one frame

A local variable is usable in the block where it is declared, while that invocation is on the stack. After `c` returns, `c`'s `local` is gone with `c`'s frame. The next call to `c` creates a new frame and a new `local`.

A method therefore returns a value, and the caller stores that value in the caller's own variable. The callee's local ends when the callee's frame ends.

A returned reference follows the same return rule with a different payload. The frame disappears. The object can remain if the caller keeps the returned reference. Chapter 06 already used that idea for arrays. Section 4.9 places the object beside the frame.

### 4.5 Parameters are locals of the callee's frame

Chapter 06 said a parameter is a new variable. The frame is where that variable lives. Passing an argument copies a value into the new frame. Returning copies a result back to the waiting caller.

`a`, `b`, and `c` can each declare `local` because each name belongs to its own frame. The shared spelling is a naming coincidence.

### 4.6 A stack trace lists the newest invocation first

`Thread.currentThread()` returns the thread that is running now. `getStackTrace()` on that thread returns an array of `StackTraceElement` values. Each element describes one frame: the class, the method, and often a source line.

The Java SE 21 API for `Thread.getStackTrace()`: if the array is non-empty, the first element is the top of the stack, the most recent method invocation. The last element is the bottom of the stack, the least recent invocation.

Inside `c`, the Verified program asks `printHere` to print every method name in that array. The output was:

```text
frame=0 getStackTrace
frame=1 printHere
frame=2 c
frame=3 b
frame=4 a
frame=5 main
```

Index `0` is `getStackTrace`, because that method was running when the array was built. Index `1` is `printHere`, which called `getStackTrace`. Then come `c`, `b`, `a`, and `main`.

An exception stack trace uses the same newest-first order. Chapter 05 showed that order for a recursive overflow: the failing method appeared first, and the callers followed.

This Verified run printed six frames and stopped at `main`. Other runs or other JVMs can include extra frames. Treat the printed names as the record of this run. The API order rule is the portable part.

### 4.7 The stack has a limit

Each unfinished invocation needs a frame. The stack for a thread is finite. JVMS §2.5.2 allows a fixed stack size or a size that grows and shrinks. If the computation in a thread requires a larger stack than is permitted, the JVM throws `StackOverflowError`.

`Overflow.dive` calls itself with no base case. The Verified run printed `overflow=StackOverflowError`.

The depth that overflows is a property of the run: frame sizes, the available stack, and the JVM. Java does not define one maximum call depth for every program. This chapter records that the error happened on this run.

Chapter 05 already used this error for recursion. Ordinary calls can overflow too, if the chain of callers becomes too deep. Recursion is the usual first meeting with the limit, because one method can keep calling itself.

JVMS §2.5.2 also names `OutOfMemoryError`: if a dynamically sized stack must grow and the JVM cannot obtain the memory, or if a new thread's initial stack cannot be created. A beginner overflow in ordinary Java code is usually `StackOverflowError`. The memory-failure case is a JVMS limit to know when reading that specification.

### 4.8 Completing an invocation removes one frame

A `return`, or reaching the end of a `void` method, completes the current invocation normally. The JVM discards that frame and resumes the caller.

If a method returns a value, that value becomes the result of the call expression in the caller. The caller's frame is still on the stack to receive it.

An invocation can also complete abruptly by throwing. JVMS §2.6: the frame is destroyed on abrupt completion as well. The exception then moves to the caller. Exception handling is Module 14. For this chapter, the useful fact is that the frame ends either way, and a stack trace can still show who called whom.

The Overflow program uses `try` and `catch` so the teaching output stays one line, the same shortcut Chapter 05 used. `try` runs `dive()`. `catch (StackOverflowError e)` runs if that error is thrown. Module 14 teaches this construct in full.

### 4.9 Frames track calls; objects can outlive a call

Primitive locals and parameters hold their values in the invocation's frame. A local of reference type holds a reference in the frame. Copying that reference copies the reference value. It does not copy the array or `String` into the frame.

JVMS §2.5.3: the heap is the runtime data area from which memory for class instances and arrays is allocated. The heap is shared among threads. Module 25 and Module 26 teach the runtime data areas in depth. The distinction needed now is: a frame belongs to one invocation; an object can remain after that invocation completes, if a live reference still points to the object.

That is why two frames can refer to one array, as Chapter 06 showed. Discarding one frame leaves the array in place when the caller still holds a reference.

JVMS §2.5.2 notes that a JVM stack is never manipulated directly except to push and pop frames, so frames may be heap allocated. Treat “the stack” as the JVM's call structure for a thread. The teaching model does not require a particular memory layout.

## 5. Mechanism and Execution Flow

For the Verified call chain:

1. `main` starts. Its frame becomes current.
2. `main` calls `a`. A frame for `a` is created and becomes current. `main` waits.
3. `a` calls `b`. A frame for `b` becomes current.
4. `b` calls `c`. A frame for `c` becomes current.
5. `c` calls `printHere`. `printHere` calls `getStackTrace`. The printed chain is `getStackTrace`, `printHere`, `c`, `b`, `a`, `main`.
6. `getStackTrace` returns, then `printHere` returns. `c` finishes and its frame is discarded.
7. `b` resumes, then returns. Then `a` returns. Then `main` returns.

```mermaid
flowchart TD
  call["Caller invokes a method"] --> frame["Create a frame and copy argument values into parameters"]
  frame --> space{"Is there sufficient memory and stack space for the frame?"}
  space -->|no| overflow["Throw StackOverflowError"]
  space -->|yes| run["Run the method; this frame is current"]
  run --> nested{"Does the method call another method?"}
  nested -->|yes| call
  nested -->|no| done["Complete the invocation and discard the current frame"]
  done --> resume["Caller becomes current again"]
```

Follow the arrows from the top. A nested call repeats frame creation, so the stack grows. A completed invocation shrinks the stack by one frame. If the new frame cannot be created for lack of memory, the JLS invocation step throws `StackOverflowError` before the method body runs.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Frame** | Storage for one method invocation |
| **Call stack** | The frames of invocations that have started and have not yet completed, for one thread |
| **Current frame** | The frame of the method that is executing now |
| **Caller** | The method that invoked the current method |
| **Callee** | The method that was invoked |
| **Stack trace** | A list of frames on the stack, newest invocation first |
| **`StackTraceElement`** | One entry in that list, naming a class and method |
| **`StackOverflowError`** | The error thrown when an invocation cannot receive a new frame |

## 7. Syntax and Language Rules

- Every method invocation creates a frame (JLS §15.12.4.5).
- The frame holds that invocation's parameters and locals.
- The current frame belongs to the method that is executing.
- When an invocation completes, its frame is discarded and the caller resumes.
- Each thread has its own JVM stack (JVMS §2.5.2).
- If there is not sufficient memory to create the activation frame, the invocation throws `StackOverflowError`.
- `Thread.getStackTrace()` lists the most recent invocation first.
- A larger stack than the JVM permits also produces `StackOverflowError` (JVMS §2.5.2).

## 8. Step-by-Step Examples

### 8.1 A nested call in source form (Illustrative)

```java
static void greet() {
    System.out.println("hello");
}

public static void main(String[] args) {
    greet();
    System.out.println("done");
}
```

`main` starts and its frame is current. The call to `greet` creates a second frame. `greet` prints `hello` and completes. `main` then prints `done`. The caller's next statement runs only after the callee's frame is gone.

### 8.2 Verified program

File: [`examples/04-methods/07-stack-frames-and-call-stack/CallStack.java`](../examples/04-methods/07-stack-frames-and-call-stack/CallStack.java)

```bash
javac CallStack.java
java CallStack
```

**Verified output:**

```text
enter=main
enter=a local=1
enter=b local=2
enter=c local=3
frame=0 getStackTrace
frame=1 printHere
frame=2 c
frame=3 b
frame=4 a
frame=5 main
exit=c
resume=b local=2
exit=b
exit=a
exit=main
```

Reading the important results:

- The `enter` lines show invocations starting in order: `main`, `a`, `b`, `c`.
- Each method prints its own `local`. The values `1`, `2`, and `3` belong to different frames.
- The `frame` lines show the stack while `getStackTrace` is current. Index `0` is the newest invocation.
- `resume=b local=2` shows that `b` continued with its own local after `c` returned.
- The `exit` lines show frames finishing from the newest invocation outward.

The print loop in `printHere` is an indexed `for`. Module 03 taught that loop. `frames.length` is the number of elements. `frames[i].getMethodName()` reads the method name stored in one `StackTraceElement`.

### 8.3 Verified runtime failure: unbounded calls

File: [`examples/04-methods/07-stack-frames-and-call-stack/Overflow.java`](../examples/04-methods/07-stack-frames-and-call-stack/Overflow.java)

```bash
javac Overflow.java
java Overflow
```

**Verified output:**

```text
overflow=StackOverflowError
```

`dive` keeps calling `dive`. Each invocation adds a frame. The chain never completes, so a later invocation cannot receive a frame. The program catches the error only to keep the teaching output to one line.

### 8.4 An exception trace after a failure (Illustrative)

If `c` failed before calling `printHere`, a typical trace would start with `c`, then `b`, then `a`, then `main`. That order matches the Verified `frame=` lines: the newest invocation comes first.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Using a local from another method because the names match | Each frame has its own locals |
| Expecting a caller's local to vanish while the callee runs | The caller's frame stays on the stack and waits |
| Reading a stack trace from `main` downward as “what ran first” | The newest invocation is listed first |
| Expecting one fixed maximum call depth for all Java programs | The limit depends on the run |
| Catching `StackOverflowError` and continuing the same unbounded calls | The calls need a stopping point, or a loop |
| Expecting an object to disappear when the method that created it returns | A returned or shared reference can keep the object alive |
| Treating `getStackTrace` index `0` as the method you are studying | Index `0` is the newest invocation, often `getStackTrace` itself |

## 10. Edge Cases and Limitations

- `getStackTrace` includes itself as the newest frame on the Verified run.
- Native frames and JVM helper frames can appear in real traces. Their presence is an implementation detail.
- The stack size can be influenced by JVM options. Those options are outside the Java language, and this chapter does not rely on them.
- `StackOverflowError` extends `Error`. Catching it in the teaching program is only a way to print one line.
- Dynamically growing a stack can fail with `OutOfMemoryError` (JVMS §2.5.2). Ordinary unbounded Java calls in this handbook have thrown `StackOverflowError`.
- More than one thread means more than one stack. That belongs to Module 24.
- Recursive methods reuse one method name. Each invocation still has its own frame, with its own copy of the parameters.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Short call chains | Easy traces; little stack use | More work stays in one method |
| Helper methods | Clear names and smaller steps | Each unfinished helper keeps a frame |
| Recursion | Matches a nested definition | Depth grows with the input |
| Loop | One frame for the repetition | Nested structures can take more care to write |

Use helper methods freely for ordinary work. Use a loop when the call depth would grow with a large input.

## 12. Language Comparisons

| Language | Call storage |
|----------|--------------|
| Java | Each thread has a JVM stack of frames. Exhausting the permitted stack throws `StackOverflowError`. |
| Python | CPython also uses call frames. Deep recursion raises `RecursionError`. |
| C | A call stack holds frames too. Overflow is outside the language's defined behavior. |

Java reports stack exhaustion as an error that a stack trace can show. The durable fix is a stopping condition, or a loop that keeps one frame.

## 13. Real-World Use Cases

- Reading an exception stack trace to see which call failed and who called it
- Explaining why a recursive method crashes on a large input
- Using a debugger's call list: each waiting call still shows its locals
- Keeping helper methods small for ordinary call depth

## 14. Revision and Mastery

Track B recap:

- Each invocation has a frame.
- The call stack holds the current frame and the waiting callers for one thread.
- Only one frame is current.
- Locals belong to one frame.
- Completing an invocation discards that frame.
- `getStackTrace` lists the newest invocation first.
- Unbounded calls throw `StackOverflowError`.

Mastery checks:

1. While `getStackTrace` is running in the Verified program, which frames are on the stack?
2. Why is `b`'s `local` still `2` after `c` returns?
3. Why does the Verified trace list `getStackTrace` before `main`?

## 15. Exercises

### Beginner

1. What does a stack frame store for one invocation?
2. Which frame is current while `c` runs, before `c` calls `printHere`?
3. After `c` returns, which method becomes current?
4. Which error is thrown when an invocation cannot receive a new frame because memory for the frame is insufficient?

### Intermediate

5. In the Verified output, why does `resume=b local=2` appear after `exit=c`?
6. The Verified trace starts with `getStackTrace` and then `printHere`. Which method called `getStackTrace`?
7. Why can `a`, `b`, and `c` each declare a local named `local`?
8. Why does `dive` in `Overflow.java` throw `StackOverflowError`?

### Advanced

9. Why does returning a local `int` give the caller a value that the caller can store after the callee's frame is gone?
10. A method creates an array and returns it. Why can the caller still use the array after the method's frame is gone?
11. Why does a loop keep a large count in one frame, while unbounded recursion adds a frame for every step?

## 16. Interview Questions

1. **What is a stack frame?** The storage for one method invocation, including its parameters and local variables.
2. **What is the call stack?** The frames of invocations that have started and have not yet completed, on one thread.
3. **What happens when a method returns?** Its frame is discarded, and the caller resumes.
4. **What causes `StackOverflowError` in this chapter's model?** An invocation cannot receive a new frame, often because nested calls exhausted the permitted stack.
5. **In what order does `Thread.getStackTrace()` list frames?** The most recent invocation first, then its callers.

## 17. Solutions and Discussion

1. The invocation's parameters, its local variables, return linkage, and space for partial results.
2. `c`. Its frame is the one executing until it calls `printHere`.
3. `b`. Its frame was waiting directly below `c`.
4. `StackOverflowError` (JLS §15.12.4.5).
5. `c` completed and its frame was discarded. `b` then resumed with the local value stored in `b`'s frame.
6. `printHere`. The trace lists the newest invocation first and the caller next.
7. Each name belongs to its own frame. The names identify different variables.
8. Each call to `dive` adds a frame and the method never returns, so a later invocation cannot receive a frame.
9. The `return` copies the value to the caller. The callee's local ends with the callee's frame. The caller stores the copied value in a caller variable if it needs the value later.
10. The frame held the reference. Returning the reference lets the caller keep the object. The object is separate from the frame that created the reference.
11. A loop repeats inside the current frame. Each recursive step is a new invocation, so each unfinished step keeps its own frame.

## 18. Chapter Summary

- A stack frame belongs to one method invocation.
- The call stack holds the current invocation and the callers that are waiting, on one thread.
- Only one frame is current. Waiting frames keep their locals.
- Each frame has its own parameters and locals.
- Completing an invocation discards that frame and resumes the caller.
- `Thread.getStackTrace()` lists the newest invocation first.
- If an invocation cannot receive a new frame, it throws `StackOverflowError`.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Static and instance methods | Chapter 08 (`08-static-and-instance-methods.md`) |
| Exceptions, `try`, and `catch` | Module 14 |
| Threads and per-thread stacks | Module 24 |
| Runtime data areas | Modules 25 and 26 |
| Operand stacks and bytecode frames | Module 26 |

Next: Chapter 08 (`08-static-and-instance-methods.md`).

## 20. References and Further Reading

- [JLS Java SE 21, §15.12.4.5 Create Frame, Synchronize, Transfer Control](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.5)
- [JVMS §2.5.2 Java Virtual Machine Stacks](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5.2)
- [JVMS §2.5.3 Heap](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5.3)
- [JVMS §2.6 Frames](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.6)
- [Java SE 21 `Thread.getStackTrace()`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html#getStackTrace())
- [Module 04 Chapter 05 — Recursion](05-recursion.md)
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

- Performance → stack-size tuning is a JVM option, deferred with runtime areas.
- Security → stack traces can reveal call structure; safe logging belongs with later observability chapters.
- Internal behavior → operand-stack bytecode is deferred to Module 26; this chapter uses the JLS/JVMS frame model and labels it.
