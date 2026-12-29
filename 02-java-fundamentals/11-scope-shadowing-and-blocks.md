# Scope, Shadowing, and Blocks

> **Status:** Completed  
> **Module:** 02 — Java Fundamentals  
> **Chapter:** 11 — Scope, Shadowing, and Blocks  
> **Audience:** Track A beginners and Track B revision  
> **Target Java version:** 21  
> **Last reviewed:** 2026-12-28  
> **Chapter profile:** Technical  
> **Depth target:** Levels 2–3  
> **Verification note:** `examples/02-fundamentals/11-scope-shadowing-blocks/ScopeShadowingBlocks.java` compiled and ran, including a second run with argument `Ada`, and the seven broken files produced the recorded `javac` errors, on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-28. In-chapter snippets without a Verified label are Illustrative.

## 1. Learning Objectives

After completing this chapter, you should be able to:

- Define **scope** as the region of a program where a declared name can be referred to with a simple name.
- Write **blocks** `{ ... }` and say when a local declared in a block is visible.
- Explain that a local’s scope starts at its own initializer and continues through the rest of the enclosing block.
- Distinguish **shadowing** of a field by a local from illegal reuse of a local or parameter name.
- Reach a shadowed `static` field with `ClassName.field`.
- Apply **definite assignment**: every path that reads a local must already have stored a value.
- Predict when `if (true)` and `if` / `else` make a later read legal, and when a one-branch assignment leaves a local possibly unassigned.
- Read the `javac` messages for use before declaration, use after a block, redeclared locals, shadowed parameters, self-initialization, and unassigned reads.

## 2. Prerequisites

- [02-primitive-types.md](02-primitive-types.md) — locals; definite assignment at first mention
- [03-literals-and-variables.md](03-literals-and-variables.md) — locals versus fields; field defaults
- [05-booleans-chars-and-unicode.md](05-booleans-chars-and-unicode.md) — `boolean` conditions
- [08-operators-and-expressions.md](08-operators-and-expressions.md) — assignment; `&&` short-circuit
- [10-final-and-constants.md](10-final-and-constants.md) — blank finals still need definite assignment

Refreshers used here:

- A **local variable** is declared inside a method or block. It has no default value.
- A **field** is declared on a class. An omitted initializer stores a default value.
- `=` stores a value. A later store is assignment.
- `args` is the command-line argument array. `args.length` is the number of arguments.
- `true` and `false` are boolean literals.

This chapter needs a few extra forms. They are explained before the Verified program uses them:

- A **block** is a group of statements inside `{` and `}`. Chapter 02 used that word. This chapter makes the braces a scope boundary.
- A **simple name** is an unqualified name such as `count`. A **qualified name** includes a type or package, such as `ScopeShadowingBlocks.count`.
- A **method parameter** is a named input of a method. `main(String[] args)` already used `args`. Module 04 teaches methods. This chapter needs one rule: a parameter’s scope is the method body.
- An `if` statement runs a block when its condition is `true`. `if` / `else` runs one of two blocks. Module 03 teaches control flow. This chapter uses `if` because definite assignment follows those paths.
- `ClassName.field` reads a `static` field through the class name.

Method scope and class scope in depth wait for Modules 04 and 06. This chapter teaches block scope, local shadowing rules, and definite assignment.

## 3. Why This Concept Exists

A name is useful only where the compiler knows which declaration it means.

Three failures show up immediately:

1. `System.out.println(inner);` after the block that declared `inner` cannot find `inner`.
2. `int count = 10;` inside `main` makes `count` mean the local, even if the class also has a field `count`.
3. `int chosen; if (ready) { chosen = 7; } System.out.println(chosen);` fails because `ready` might be `false`.

**Scope** answers “where can this name be used?” **Shadowing** answers “which declaration wins when two names collide?” **Definite assignment** answers “has this local already received a value on every path that reads it?”

Java’s local rules are strict on purpose. A nested local cannot reuse an enclosing local’s name, because a simple name would then have no way to reach the outer local. A local may shadow a field, because the field can still be named through the class or through `this`.

## 4. Conceptual Explanation

### 4.1 Scope is where a simple name can find a declaration

JLS §6.3: the **scope** of a declaration is the region of the program within which the entity declared by the declaration can be referred to using a simple name, provided it is not shadowed.

A declaration is **in scope** at a point if its scope includes that point.

Useful mental model: scope is a visibility window. Inside the window, the simple name can mean that declaration. Outside the window, that declaration is not a candidate for the simple name.

Different kinds of declarations have different windows:

| Declaration | Scope, at the level this chapter needs |
|-------------|----------------------------------------|
| Local in a block | rest of that block, starting at its own initializer |
| Method parameter | entire method body |
| Field | entire class body, including nested declarations |
| `for` loop variable | the loop header and body; Module 03 |
| `catch` parameter | the `catch` block; Module 14 |

This chapter’s main window is the block.

### 4.2 A block is a scope boundary

JLS §14.2: a **block** is a sequence of statements, local variable declaration statements, and local class declarations within braces.

```java
{
    int inner = 4;
    System.out.println(inner);
}
```

A block runs its statements from first to last. The method body of `main` is itself a block. Nested braces create a nested block.

A local declared in the nested block is visible inside that block and inside blocks nested further inside it. After the closing `}`, the name is gone. A later `System.out.println(inner);` fails with `cannot find symbol`.

Sibling blocks may reuse a name:

```java
{
    int temp = 5;
}
{
    int temp = 6;
}
```

The first `temp` is out of scope before the second declaration begins. The two locals never occupy the same window.

### 4.3 A local’s scope starts at its own initializer

JLS §6.3: the scope of a local variable declared in a block is the rest of the block, starting with the declaration’s own initializer and including any further declarators to the right.

Two consequences follow.

First, a use **before** the declaration cannot see the local:

```java
System.out.println(count);
int count = 1;
```

The compiler reports `cannot find symbol`. The declaration has not opened the window yet.

Second, a use **inside the initializer** can see the local, and that is usually a bug:

```java
int x = x;
```

The right-hand `x` refers to the local being declared, not to a field of the same name. The local is not yet assigned, so `javac` reports `variable x might not have been initialized`. JLS example 6.3-2 is this trap.

A declaration such as `int width = 3, height = width;` is legal because `width` is already in scope when `height`’s initializer runs.

### 4.4 Shadowing lets a nearer declaration hide a farther one

JLS §6.4.1: some declarations may be **shadowed** in part of their scope by another declaration of the same name, in which case a simple name cannot be used to refer to the declared entity.

The everyday case in this module is a local that shadows a field:

```java
static int count = 1;

public static void main(String[] args) {
    int count = 10;
    System.out.println(count);                       // 10, the local
    System.out.println(ScopeShadowingBlocks.count);  // 1, the field
}
```

The field is still in scope in the class-body sense. The local shadows it for simple-name lookup. A qualified name can still reach the `static` field.

Shadowing is distinct from **hiding**, which Module 07 teaches for inherited members, and from **obscuring**, which happens when a simple name could mean a variable, a type, or a package and Java prefers the variable, then the type. Obscuring is rare in ordinary code because types usually start with a capital letter.

### 4.5 A local cannot shadow another local or a parameter

JLS §6.4: it is a compile-time error if the name of a local variable `v` is used to declare a new variable within the scope of `v`, unless the new variable is declared inside a class or interface nested in that scope.

It is also a compile-time error to reuse a parameter name as a local in the method body.

```java
int count = 1;
{
    int count = 2; // illegal
}
```

```java
public static void main(String[] args) {
    int args = 1; // illegal
}
```

Java forbids this because a simple name has no `outer.count` spelling for locals. If the inner `count` were allowed, the outer `count` would become unreachable.

JLS example 6.4-1 uses a `for` loop: `int i;` followed by `for (int i = 0; i < 10; i++)` is illegal, because the loop local would sit inside the scope of the earlier `i`. Module 03 teaches `for`. The name rule is already the same.

A nested class inside the method **may** declare a field or local with the same name. That nested class is a new naming level. Nested classes are Module 06. The beginner rule is: inside one method’s blocks, do not reuse a local or parameter name.

### 4.6 Definite assignment requires a value on every reading path

JLS Chapter 16: every local variable declared by a statement must have a definitely assigned value when any access of its value occurs. An access is a use of the name anywhere except as the left-hand side of a simple `=`.

A local has no default. Chapter 03 already recorded `variable count might not have been initialized`. This chapter adds the path rules.

**Straight-line code** is the easy case:

```java
int chosen;
chosen = 7;
System.out.println(chosen);
```

**Boolean constant expressions** matter. JLS §16.1.1: definite assignment looks at constant boolean values. `if (true) { always = 8; }` always assigns `always`, so a later read compiles. `if (false) { ... }` never assigns, so a store in that body does not prove a later read. [Chapter 14](14-statements-expressions-and-blocks.md) teaches the separate unreachable-statement rule: an `if (false)` body still compiles.

**A non-constant condition** is not assumed true, even if you know it will be true at run time:

```java
boolean ready = args.length >= 0;
int chosen;
if (ready) {
    chosen = 7;
}
System.out.println(chosen); // illegal: ready might be false
```

`args.length >= 0` is always true at run time, and it is not a compile-time constant. The compiler still requires an assignment on the false path, or a later assignment after the `if`. A non-`final` `boolean ready = true;` is the same kind of non-constant condition. After Chapter 10, note the exception: a `final boolean ready = true;` initialized with `true` is a constant variable, and JLS §16.1.1 treats that name as a boolean constant expression.

**`if` / `else`** can assign on both paths:

```java
int ready;
if (args.length == 0) {
    ready = 9;
} else {
    ready = 10;
}
System.out.println(ready);
```

After the `if` / `else`, `ready` is definitely assigned.

**Short-circuit operators** have their own definite-assignment rules. After `ready && (chosen = 7)`, `chosen` is not definitely assigned, because `&&` may skip the right operand. Chapter 08 taught short-circuit. This chapter only needs the assignment consequence: do not rely on `&&` or `||` to initialize a local for a later read.

Blank `final` locals use the same definite-assignment rules, plus the assign-once rule from Chapter 10.

### 4.7 Fields and parameters, named now

A field’s scope is the entire class body. A method can read a field declared later in the class. Fields still follow their own initialization rules from Chapters 03 and 10.

A parameter is definitely assigned when the method starts. Callers supply the value. A method body cannot declare a local with the same name as a parameter.

Method overloading, `this`, and instance-field qualification wait for Modules 04 and 06. For a `static` field, `ClassName.field` is the usable qualified form today.

## 5. Mechanism and Execution Flow

```mermaid
flowchart TD
  enterBlock["Enter a block"]
  declareLocal["Declare a local"]
  scopeOpen["Scope opens at the initializer and lasts to the block end"]
  lookup["A simple name looks for the nearest legal declaration"]
  shadowField{"Does a local shadow a field?"}
  useLocal["Simple name means the local"]
  useQualified["Qualified name can still reach the field"]
  daCheck{"Is the local definitely assigned before a read?"}
  rejectRead["Compile error: might not have been initialized"]
  readValue["Read the stored value"]
  leaveBlock["Leave the block: nested locals go out of scope"]
  enterBlock --> declareLocal --> scopeOpen --> lookup --> shadowField
  shadowField -->|yes| useLocal --> daCheck
  shadowField -->|no| daCheck
  useLocal --> useQualified
  daCheck -->|no| rejectRead
  daCheck -->|yes| readValue --> leaveBlock
  useQualified --> leaveBlock
```

Read the diagram from top to bottom.

1. Execution enters a block, such as `main` or a nested `{ ... }`.
2. A local declaration opens that local’s scope at its initializer.
3. A later simple name uses the nearest legal declaration. A local wins over a field of the same name. A qualified name can still read the field.
4. Before a read, definite assignment must already hold on that path.
5. When the block ends, locals declared in that block leave scope.

The compiler performs the scope, shadowing, and definite-assignment checks before the program runs. Runtime execution then stores and reads the values the compiler already accepted.

## 6. Terminology

| Term | Meaning |
|------|---------|
| **Scope** | Region where a declaration can be referred to by a simple name, unless shadowed |
| **In scope** | The declaration’s scope includes the current point |
| **Block** | Statements and declarations grouped by `{` and `}` |
| **Simple name** | Unqualified name such as `count` |
| **Qualified name** | Name that includes a type or package, such as `ScopeShadowingBlocks.count` |
| **Shadowing** | A nearer declaration makes a simple name stop referring to a farther declaration |
| **Hiding** | A subclass member replaces an inherited member; Module 07 |
| **Obscuring** | A simple name prefers a variable over a type, or a type over a package |
| **Definite assignment** | Compile-time proof that a local already has a value before a read |
| **Boolean constant expression** | Boolean expression whose `true` or `false` value is known at compile time |
| **Sibling blocks** | Two blocks that do not nest inside each other |

## 7. Syntax and Language Rules

### 7.1 Block and local visibility

```java
int outer = 3;
{
    int inner = 4;
    System.out.println(outer + inner);
}
System.out.println(outer);
```

`outer` remains visible in the nested block. `inner` does not remain visible after the nested block.

### 7.2 Illegal local reuse

| Illegal shape | Why |
|---------------|-----|
| Use a local before its declaration | the scope has not started |
| Use a nested local after its block | the scope has ended |
| Redeclare an enclosing local in a nested block | locals cannot shadow locals |
| Redeclare a parameter as a local | parameters cannot be shadowed by locals in the same body |
| Read a local on a path that may skip assignment | definite assignment fails |

### 7.3 Field shadowing

```java
int count = 10;                              // shadows static field count
System.out.println(ScopeShadowingBlocks.count);
```

Prefer a different local name when the field is still needed. Shadowing is legal and easy to misread.

### 7.4 Definite-assignment patterns that compile

| Pattern | Why the later read is legal |
|---------|-----------------------------|
| assign, then read | straight-line store |
| `if (true) { x = 1; }` then read | constant true always assigns |
| `if (c) { x = 1; } else { x = 2; }` then read | both paths assign |
| assign after the `if`, on every remaining path | the read happens after a guaranteed store |

## 8. Step-by-Step Examples

### 8.1 Shadowing, nested blocks, siblings, and definite assignment (Verified)

File: `examples/02-fundamentals/11-scope-shadowing-blocks/ScopeShadowingBlocks.java`

```powershell
cd examples\fundamentals\scope-shadowing-blocks
javac ScopeShadowingBlocks.java
java ScopeShadowingBlocks
```

**Verified** output on Oracle JDK 21.0.9 with no program arguments:

```text
localCount=10
fieldCount=1
outerPlusInner=7
outerAfterBlock=3
firstTemp=5
secondTemp=6
chosen=7
always=8
ready=9
paramValue=10
fieldStill=1
```

A second **Verified** run, `java ScopeShadowingBlocks Ada`, printed the same lines except `ready=10`. The `else` branch assigned `10` because `args.length` was no longer `0`.

Read the important lines:

- `localCount=10` is the local. `fieldCount=1` is `ScopeShadowingBlocks.count`.
- `outerPlusInner=7` uses `outer` inside the nested block. `outerAfterBlock=3` shows `outer` still lives after that block.
- `firstTemp=5` and `secondTemp=6` reuse `temp` in sibling blocks.
- `chosen=7` is a declare-then-assign local.
- `always=8` is assigned inside `if (true)`.
- `ready=9` or `ready=10` comes from both branches of `if` / `else`.
- `paramValue=10` is the method parameter. `fieldStill=1` shows the field is unchanged.

### 8.2 Use before declaration (Verified `javac` error)

`BrokenUseBeforeDeclare.java` prints `count` before `int count = 1;`.

**Verified** `javac` output:

```text
BrokenUseBeforeDeclare.java:9: error: cannot find symbol
        System.out.println(count);
                           ^
  symbol:   variable count
  location: class BrokenUseBeforeDeclare
1 error
```

The local’s scope has not started. This file has no field `count`, so the compiler finds no variable of that name.

### 8.3 Use after the nested block (Verified `javac` error)

`BrokenOutOfScope.java` prints `inner` after the nested block ends.

**Verified** `javac` output:

```text
BrokenOutOfScope.java:13: error: cannot find symbol
        System.out.println(inner);
                           ^
  symbol:   variable inner
  location: class BrokenOutOfScope
1 error
```

The nested block’s closing brace ends `inner`’s scope.

### 8.4 Nested local reuses an enclosing local name (Verified `javac` error)

`BrokenRedeclareLocal.java` declares `int count = 1;` and then `int count = 2;` in a nested block.

**Verified** `javac` output:

```text
BrokenRedeclareLocal.java:12: error: variable count is already defined in method main(String[])
            int count = 2;
                ^
1 error
```

Java rejects local-on-local shadowing.

### 8.5 Local reuses a parameter name (Verified `javac` error)

`BrokenShadowParameter.java` writes `int args = 1;` in `main`.

**Verified** `javac` output:

```text
BrokenShadowParameter.java:9: error: variable args is already defined in method main(String[])
        int args = 1;
            ^
1 error
```

The parameter `args` is already in scope for the whole method body.

### 8.6 Local initializer reads the new local (Verified `javac` error)

`BrokenSelfInitLocal.java` has a field `x` and writes `int x = x;`.

**Verified** `javac` output:

```text
BrokenSelfInitLocal.java:12: error: variable x might not have been initialized
        int x = x;
                ^
1 error
```

The initializer is already inside the local’s scope. The field is shadowed. The right-hand `x` is the unassigned local.

### 8.7 Assignment on only one non-constant branch (Verified `javac` error)

`BrokenAssignOneBranch.java` assigns `chosen` only when `ready` is true, then prints `chosen`.

**Verified** `javac` output:

```text
BrokenAssignOneBranch.java:15: error: variable chosen might not have been initialized
        System.out.println(chosen);
                           ^
1 error
```

`ready = args.length >= 0` is true at run time and still not a constant expression. The compiler requires the false path to be safe too.

### 8.8 Unassigned local (Verified `javac` error)

`BrokenUnassignedLocal.java` prints `count` with no assignment.

**Verified** `javac` output:

```text
BrokenUnassignedLocal.java:10: error: variable count might not have been initialized
        System.out.println(count);
                           ^
1 error
```

This is the same definite-assignment check Chapter 03 introduced, now placed next to the path rules.

### 8.9 Assign after a one-branch `if` (Illustrative)

```java
int chosen;
if (ready) {
    chosen = 7;
} else {
    chosen = 0;
}
System.out.println(chosen);
```

The `else` supplies the missing path. A later assignment that always runs after the `if` would also make the read legal.

## 9. Common Mistakes / Misconceptions

| Mistake | What actually happens |
|---------|------------------------|
| Using a nested local after `}` | the name is out of scope; `cannot find symbol` |
| Declaring a nested local with an enclosing local’s name | illegal; locals cannot shadow locals |
| Declaring `int args` in `main` | the parameter name is already in scope |
| Writing `int x = x;` to copy a field | the local shadows the field; the local is unassigned |
| Expecting a local to keep a block’s value after the block | that local no longer exists |
| Assuming `if (ready)` assigns on every path | the false path may skip the assignment |
| Treating `args.length >= 0` as compile-time `true` | it is always true at run time and still not a constant expression |
| Reading a field through a simple name after a local shadows it | the simple name means the local |
| Confusing shadowing with hiding | hiding is an inheritance rule; Module 07 |
| Reusing a name in a sibling block | legal, because the scopes do not overlap |

## 10. Edge Cases and Limitations

- **`if (false)` bodies do not run.** Definite assignment treats a constant-false body as a path that does not store. [Chapter 14](14-statements-expressions-and-blocks.md) teaches that the same body still compiles under the unreachable-statement rule.
- **`while (true)` can definitely assign** a local if every normal exit from the loop happens after the assignment. Module 03 teaches `while`. JLS Chapter 16 records the `break` case.
- **`&&`, `||`, and `? :` affect definite assignment** because they may skip an operand. Assign locals in statements when the later read must be safe.
- **A `for` local is scoped to that loop.** Module 03. It still cannot reuse an enclosing local’s name.
- **Pattern variables** have flow-sensitive scope. Modules 03 and 10.
- **`catch` parameters** are scoped to the `catch` block. Module 14.
- **Instance fields shadowed by locals** can be reached with `this.field`. Module 06 teaches `this`. This chapter uses `ClassName.field` for `static` fields.
- **Obscuring** can hide a type name if a local uses that spelling. Follow ordinary naming conventions: types start with a capital letter; locals start with a lowercase letter.

## 11. Design Trade-offs

| Choice | Benefit | Cost |
|--------|---------|------|
| Block scope | keeps temporary names local | a value needed later must be declared in an outer block |
| Locals may shadow fields | adding a field later does not force every local rename | a simple name can silently stop meaning the field |
| Locals may not shadow locals or parameters | a simple name always has one local meaning | nested blocks cannot reuse a convenient name |
| Sibling blocks may reuse names | short temporaries stay cheap | two `temp` locals can confuse a reader scanning quickly |
| Definite assignment on every path | catches unassigned reads before run time | the compiler ignores some facts that are obvious to a person |
| Constant-boolean analysis | `if (true)` can initialize a local | non-constant conditions stay conservative |

Declare a local in the smallest block that still covers every use. Give shadowed names a reason, or choose a different local name.

## 12. Language Comparisons

Short orientation only. Appendix long form comes later.

| Topic | Java | JavaScript `let` | Python 3 |
|-------|------|------------------|----------|
| Block scope for locals | yes | yes | function scope for ordinary locals; blocks do not create a new local scope |
| Nested local reusing an outer local name | illegal | legal; inner binding shadows | legal in nested functions; same function reuses the name |
| Local shadowing a field / attribute | local wins for the simple name | depends on `this` / object lookup | instance attributes use `self` |
| Unassigned local read | compile-time error | `undefined` for `var`; temporal dead zone for `let` | runtime `UnboundLocalError` if the local exists but has no value yet; `NameError` if the name was never assigned in that function |

Java’s compile-time definite assignment is stricter than languages that discover a missing value only when the read runs.

## 13. Real-World Use Cases

- A nested block holds a temporary index so the name cannot leak into later statements.
- A method parameter named `count` is used as `count` throughout the body; a second local `count` is rejected.
- A constructor parameter often shadows a field, then stores `this.count = count`. Module 06 writes that pattern. The shadowing rule is the same one this chapter taught.
- A parser assigns `chosen` in both `if` and `else`, then uses `chosen` after the branch.
- A debug print uses `ClassName.count` when a local of the same name is in scope.

## 14. Revision and Mastery

Track B:

1. When does a local’s scope start, and when does it end?
2. Why may a local shadow a field, while a nested local may not shadow an enclosing local?
3. Why does `int x = x;` fail even when a field `x` exists?
4. Why can sibling blocks reuse a name?
5. Why does `if (true) { always = 8; }` make a later read legal, while `if (ready) { chosen = 7; }` does not?
6. Why is `args.length >= 0` not treated as constant `true` by definite assignment?
7. How do you read a shadowed `static` field?

## 15. Exercises

### Beginner

1. What is the scope of a local declared in a nested block?
2. Compile and run `ScopeShadowingBlocks`. What do `localCount` and `fieldCount` print, and why are they different?
3. Why does printing `inner` after its nested block fail to compile?

### Intermediate

4. Why is `int count = 2;` illegal in a nested block when `main` already declared `int count = 1;`?
5. Why does `int x = x;` fail when the class has `static int x = 1;`?
6. A local `chosen` is assigned only inside `if (ready)`. Why is a read after the `if` illegal?

### Advanced

7. Why does `if (true) { always = 8; }` allow a later read of `always`, while `boolean ready = true; if (ready) { always = 8; }` does not?
8. Two sibling blocks each declare `int temp`. Why is that legal, while a nested redeclaration of `temp` is not?

## 16. Solutions and Discussion

1. The rest of that nested block, starting at the local’s initializer. After the closing `}`, the local is out of scope.
2. `localCount=10` and `fieldCount=1`. The local shadows the field for the simple name `count`. `ScopeShadowingBlocks.count` still reads the field.
3. The nested block’s scope ends at `}`. The later print cannot find `inner`.
4. JLS §6.4 forbids declaring a new variable with the name of a local that is already in scope. The inner `count` would make the outer `count` unreachable by a simple name.
5. The initializer is inside the local’s scope, so the right-hand `x` is the local. The field is shadowed. The local has not been assigned yet.
6. `ready` might be `false`, so the assignment might not run. Definite assignment requires every reading path to have stored a value.
7. `true` is a boolean constant expression, so the compiler knows the assignment always runs. `ready` is a variable, even when the program stored `true` in it, so the compiler still considers the skipped path.
8. Sibling scopes do not overlap. A nested block sits inside the outer local’s scope, so reusing the name is illegal.

## 17. Interview Questions

1. **What is scope?**  
   The region of a program where a declaration can be referred to by a simple name, unless that declaration is shadowed.

2. **Can a local variable shadow another local variable in Java?**  
   No. A nested block cannot redeclare an enclosing local or parameter name. A nested class is a separate naming level.

3. **Can a local shadow a field?**  
   Yes. The simple name then means the local. A `static` field can still be reached as `ClassName.field`.

4. **What is definite assignment?**  
   The compile-time rule that a local must already have a value on every path that reads it.

## 18. Chapter Summary

- Scope is the window where a simple name can find a declaration.
- A block is a scope boundary. A local is visible from its initializer through the rest of its block.
- A local may shadow a field. A local may not shadow another local or a parameter.
- Sibling blocks may reuse a name. Nested blocks may not.
- Definite assignment requires a stored value on every path that reads a local. Constant `true` and `if` / `else` can supply that proof. A non-constant one-branch assignment cannot.
- The Verified program prints a shadowed field, nested and sibling blocks, and path-assigned locals. The broken files record scope, reuse, self-init, and unassigned-read errors.

## 19. Topics Deferred / Next Steps

| Topic | Where it is taught |
|-------|--------------------|
| Console input and output | [Chapter 12](12-console-input-and-output.md) |
| Statements, expressions, unreachable code | [Chapter 14](14-statements-expressions-and-blocks.md) |
| `if`, `while`, and `for` in depth | Module 03 |
| Methods, parameters, overloading | Module 04 |
| Classes, instance fields, `this` | Module 06 |
| Hiding inherited members | Module 07 |
| Pattern-variable scope | Modules 03 and 10 |
| `catch` parameter scope | Module 14 |

Next chapter: [12-console-input-and-output.md](12-console-input-and-output.md).

## 20. References and Further Reading

- [JLS Java SE 21, §6.3 Scope of a Declaration](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.3)
- [JLS §6.4 Shadowing and Obscuring](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.4)
- [JLS §6.4.1 Shadowing](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.4.1)
- [JLS §14.2 Blocks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.2)
- [JLS Chapter 16 Definite Assignment](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html)
- [JLS §16.1.1 Boolean Constant Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html#jls-16.1.1)
- [Module 02 index](README.md)

## Review Checklist

- [x] Learning objectives covered
- [x] Profile and depth target recorded
- [x] Markdown presentation valid
- [x] Depth gate and Levels 2–3 passed for a Technical chapter
- [x] Verification labels honest
- [x] Teaching comments on new examples
- [x] Revision and Mastery included
- [x] `PROGRESS.md` updated honestly after review

**Omissions (section → reason):**

- Performance → scope is a compile-time visibility rule; this is not a benchmark chapter.
- Security → shadowing mistakes are correctness and readability issues.
- Full method and class scope → first-mention rules only; Modules 04 and 06 deepen them.
- Inheritance hiding → Module 07.
- Full control-flow statement catalog → Module 03; this chapter uses `if` for definite assignment.
