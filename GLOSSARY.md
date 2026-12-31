# Glossary

Shared terminology for this handbook. Prefer linking here instead of redefining terms inconsistently.

| Term | Definition | Introduced |
|------|------------|------------|
| **Programming** | Writing precise instructions that a computer can execute to solve a problem or perform a task. | [Module 00 Ch.01](00-programming-foundations/01-what-is-programming-and-what-is-java.md) |
| **Source code** | Human-readable program text written in a programming language. | Module 00 Ch.01 |
| **Compiler** | A program that translates source code into another form (for Java: into bytecode). | Module 00 Ch.01 |
| **Bytecode** | Platform-neutral instructions stored in `.class` files; executed by a JVM. | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) |
| **JDK** | Java Development Kit — tools and libraries for developing Java programs (includes compiler). | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) |
| **JRE** | Java Runtime Environment — components needed to run Java applications. | Module 00 Ch.01 (historical); deepen in Module 01 Ch.04 |
| **JVM** | Java Virtual Machine — runtime that loads bytecode and executes it. | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) |
| **Algorithm** | A finite, unambiguous sequence of steps to solve a problem. | Module 00 Ch.01 |
| **HotSpot** | Widely used OpenJDK JVM implementation (implementation detail, not the language itself). | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) |
| **LTS** | Long-Term Support Java release (e.g. 8, 11, 17, 21, 25). | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) / [Version history](appendix/java-version-history.md) |
| **Java SE** | Java Platform, Standard Edition: language, JVM specification, and standard libraries. | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) |
| **WORA** | Write once, run anywhere: portable bytecode under compatibility caveats. | [Module 01 Ch.01](01-java-getting-started/01-what-is-java.md) |
| **Process** | OS-managed running instance of a program. | [Module 00 Ch.02](00-programming-foundations/02-how-computers-execute-programs.md) |
| **Thread** | A sequence of execution within a process. | Module 00 Ch.02 |
| **Call stack** | The frames of invocations that have started and have not yet completed, for one thread. | [Module 04 Ch.07](04-methods-and-functions/07-stack-frames-and-call-stack.md) |
| **Pseudocode** | Informal structured description of an algorithm. | [Module 00 Ch.03](00-programming-foundations/03-algorithms-and-problem-solving.md) |
| **Edge case** | Unusual but valid input that often breaks naive code. | Module 00 Ch.03 |
| **State** | The data a program (or component) holds at a moment in time. | [Module 00 Ch.04](00-programming-foundations/04-data-and-basic-structures.md) |
| **Array** | Fixed-length indexed sequence of elements of one type. | Module 00 Ch.04 |
| **Big-O** | Notation classifying how cost grows as input size grows. | [Module 00 Ch.05](00-programming-foundations/05-complexity-and-debugging-mindset.md) |
| **Off-by-one** | Boundary error in loops or indexes (wrong by a single step). | Module 00 Ch.05; [Module 03 Ch.06](03-control-flow/06-while-and-do-while.md) |
| **Logic bug** | Program runs without crashing but produces incorrect results. | Module 00 Ch.05 |
| **PATH** | OS list of directories searched for executables. | [Module 01 Ch.05](01-java-getting-started/05-installing-jdk-21.md) |
| **JAVA_HOME** | Environment variable pointing at the JDK root directory. | [Module 01 Ch.05](01-java-getting-started/05-installing-jdk-21.md) |
| **IDE** | Integrated Development Environment (editor + project + run/debug). | Optional; Module 01 teaches the CLI first |
| **Exit code** | Integer status a process returns to the OS (0 often means success). | Mentioned in Module 01 Ch.07; deepened later |
| **Package** | Namespace for Java types; usually mirrors directories. | [Module 01 Ch.08](01-java-getting-started/08-packages-classpath-and-project-layout.md) |
| **Classpath** | Locations where the JVM and `javac` search for user classes (directories and JARs). | [Module 01 Ch.06](01-java-getting-started/06-javac-java-and-jshell.md) / Ch.08 |
| **Garbage collection (GC)** | JVM automatic reclaiming of unreachable objects from the heap. | [Module 01 Ch.04](01-java-getting-started/04-jdk-jre-and-jvm.md) |
| **Heap** | JVM-managed memory region for objects. | Module 00 Ch.02 |
| **JShell** | Official Java REPL included with the JDK. | [Module 01 Ch.06](01-java-getting-started/06-javac-java-and-jshell.md) |
| **Reference type** | Type whose values are references to objects (or `null`), not inline primitive bits. | [Module 02 Ch.02](02-java-fundamentals/02-primitive-types.md) |
| **Autoboxing** | Automatic conversion between a primitive and its wrapper type (e.g. `int` ↔ `Integer`). | [Module 02 Ch.13](02-java-fundamentals/13-wrapper-types-and-boxing.md) |
| **Wrapper class** | Class that holds one primitive value in an object, such as `Integer` for `int`. | [Module 02 Ch.13](02-java-fundamentals/13-wrapper-types-and-boxing.md) |
| **Boxing** | Conversion from a primitive value to its wrapper object. | [Module 02 Ch.13](02-java-fundamentals/13-wrapper-types-and-boxing.md) |
| **Unboxing** | Conversion from a wrapper object to its primitive value; unboxing `null` throws `NullPointerException`. | [Module 02 Ch.13](02-java-fundamentals/13-wrapper-types-and-boxing.md) |
| **Primitive type** | One of Java’s eight built-in non-reference value types. | [Module 02 Ch.02](02-java-fundamentals/02-primitive-types.md) |
| **Statically typed** | Every variable and expression has a type known at compile time. | [Module 02 Ch.02](02-java-fundamentals/02-primitive-types.md) |
| **Assignment** | Store a compatible value into a variable with `=` after the variable exists; primitive assignment copies the value. | [Module 02 Ch.03](02-java-fundamentals/03-literals-and-variables.md) |
| **Initialization** | Give a variable its first value in the declaration, as in `int count = 42;`. | [Module 02 Ch.03](02-java-fundamentals/03-literals-and-variables.md) |
| **Local variable** | Variable declared inside a method or block; must be assigned before it is read. | [Module 02 Ch.03](02-java-fundamentals/03-literals-and-variables.md) |
| **Field** | Variable declared on a class; omitted initializers receive default values. | [Module 02 Ch.03](02-java-fundamentals/03-literals-and-variables.md); [Module 06 Ch.02](06-classes-and-objects/02-fields-and-object-state.md) |
| **Instance field** | Field stored separately on each object. | [Module 06 Ch.02](06-classes-and-objects/02-fields-and-object-state.md) |
| **Invariant** | Rule that should remain true of an object's state after construction and updates. | [Module 06 Ch.02](06-classes-and-objects/02-fields-and-object-state.md) |
| **Identifier** | Name for a program element; Java letter first, then Java letters or digits; not a reserved keyword or `true`/`false`/`null`. | [Module 02 Ch.01](02-java-fundamentals/01-identifiers-keywords-and-comments.md) |
| **Keyword** | Reserved spelling the language owns; reserved keywords cannot be identifiers. Contextual keywords depend on position. | [Module 02 Ch.01](02-java-fundamentals/01-identifiers-keywords-and-comments.md) |
| **Comment** | `//` or `/* ... */` source text discarded by the compiler after Unicode-escape translation. | [Module 02 Ch.01](02-java-fundamentals/01-identifiers-keywords-and-comments.md) |
| **Literal** | Source-code representation of a fixed value (e.g. `42`, `"hi"`, `true`). | [Module 02 Ch.03](02-java-fundamentals/03-literals-and-variables.md) |
| **Expression** | Code that produces a value. | [Module 02 Ch.02](02-java-fundamentals/02-primitive-types.md); deepened in [Module 02 Ch.08](02-java-fundamentals/08-operators-and-expressions.md) and [Module 02 Ch.14](02-java-fundamentals/14-statements-expressions-and-blocks.md) |
| **Statement** | Code executed for its effect; statements do not have values of their own. | [Module 02 Ch.14](02-java-fundamentals/14-statements-expressions-and-blocks.md) |
| **Empty statement** | A lone `;` that does nothing and completes normally. | [Module 02 Ch.14](02-java-fundamentals/14-statements-expressions-and-blocks.md) |
| **Unreachable statement** | A statement with no possible execution path from the start of the method; a compile-time error. | [Module 02 Ch.14](02-java-fundamentals/14-statements-expressions-and-blocks.md) |
| **Operator** | Symbol that computes a value from one or more operands. | [Module 02 Ch.08](02-java-fundamentals/08-operators-and-expressions.md) |
| **Precedence** | Ranking that decides grouping of operators when parentheses are absent. | [Module 02 Ch.08](02-java-fundamentals/08-operators-and-expressions.md) |
| **Short-circuit** | Skipping evaluation of the right operand when the result is already known. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md); [Module 03 Ch.01](03-control-flow/01-boolean-conditions.md) |
| **Scope** | Region of a program where a declared name can be referred to with a simple name, unless shadowed. | [Module 02 Ch.11](02-java-fundamentals/11-scope-shadowing-and-blocks.md) |
| **Shadowing** | A nearer declaration of the same name makes a simple name stop referring to a farther declaration. | [Module 02 Ch.11](02-java-fundamentals/11-scope-shadowing-and-blocks.md); [Module 06 Ch.03](06-classes-and-objects/03-instance-methods-and-this.md) |
| **Definite assignment** | Compile-time proof that a local already has a value on every path that reads it. | [Module 02 Ch.11](02-java-fundamentals/11-scope-shadowing-and-blocks.md) |
| **Standard streams** | `System.in`, `System.out`, and `System.err`: the process’s ordinary input, output, and error streams. | [Module 02 Ch.12](02-java-fundamentals/12-console-input-and-output.md) |
| **PrintStream** | Output stream that prints Java values as text; `System.out` and `System.err` are `PrintStream`s. | [Module 02 Ch.12](02-java-fundamentals/12-console-input-and-output.md) |
| **Scanner** | Text parser that splits input into tokens with a delimiter and converts tokens with `next` methods. | [Module 02 Ch.12](02-java-fundamentals/12-console-input-and-output.md) |
| **Token** | One delimiter-separated piece of scanner input. Default `Scanner` delimiters are whitespace. | [Module 02 Ch.12](02-java-fundamentals/12-console-input-and-output.md) |
| **printf format string** | Text with ordinary characters and `%` specifiers such as `%s`, `%d`, `%.2f`, and `%n`. | [Module 02 Ch.12](02-java-fundamentals/12-console-input-and-output.md) |
| **Widening** | Numeric conversion to a type that can hold every source value’s magnitude; some widenings such as `int` to `float` can still lose precision. | [Module 02 Ch.02](02-java-fundamentals/02-primitive-types.md); deepened in [Module 02 Ch.07](02-java-fundamentals/07-type-conversion-and-casting.md) |
| **Narrowing** | Numeric conversion that may lose information; usually requires a cast except for a fitting constant assigned to `byte`, `short`, or `char`. | [Module 02 Ch.02](02-java-fundamentals/02-primitive-types.md); deepened in [Module 02 Ch.07](02-java-fundamentals/07-type-conversion-and-casting.md) |
| **Cast** | Explicit conversion written `(TargetType) value`. Primitive narrowing casts never throw; they may change the value. | [Module 02 Ch.07](02-java-fundamentals/07-type-conversion-and-casting.md) |
| **Numeric promotion** | Widening numeric operands to a common type before an operator runs; `byte` and `short` arithmetic promotes to `int`. | [Module 02 Ch.07](02-java-fundamentals/07-type-conversion-and-casting.md) |
| **var** | Local-variable type inference (Java 10+); still statically typed. | [Module 02 Ch.09](02-java-fundamentals/09-var-and-type-inference.md) |
| **Local-variable type inference** | Compiler computation of a local’s type from its initializer; requested with `var`. | [Module 02 Ch.09](02-java-fundamentals/09-var-and-type-inference.md) |
| **final variable** | Variable that may be assigned only once; after that assignment it always holds the same value. | [Module 02 Ch.10](02-java-fundamentals/10-final-and-constants.md) |
| **Blank final** | `final` variable whose declaration has no initializer; it must still be assigned once before use. | [Module 02 Ch.10](02-java-fundamentals/10-final-and-constants.md) |
| **Constant variable** | `final` primitive or `String` initialized with a constant expression. | [Module 02 Ch.10](02-java-fundamentals/10-final-and-constants.md) |
| **Fall-through** | Classic switch continuing into the next case without `break`. | [Module 03 Ch.04](03-control-flow/04-switch-statements.md) |
| **Switch expression** | A `switch` that produces a value (arrow form common). | [Module 03 Ch.05](03-control-flow/05-switch-expressions.md) |
| **yield** | Statement that supplies the value of the enclosing `switch` expression. | [Module 03 Ch.05](03-control-flow/05-switch-expressions.md) |
| **Loop** | A statement that repeats a body; each repetition is an iteration. | [Module 03 Ch.06](03-control-flow/06-while-and-do-while.md) |
| **Infinite loop** | A loop whose condition never becomes `false` and whose body never exits. | [Module 03 Ch.06](03-control-flow/06-while-and-do-while.md) |
| **Loop variable** | The variable a loop uses to count or to hold the current element. | [Module 03 Ch.07](03-control-flow/07-for-loops.md) |
| **Enhanced for** | For-each loop over an array or `Iterable`. | [Module 03 Ch.08](03-control-flow/08-enhanced-for.md) |
| **break** | Statement that ends an enclosing loop or `switch` statement, or a labeled enclosing statement. | [Module 03 Ch.09](03-control-flow/09-break-continue-and-labels.md) |
| **continue** | Statement that ends the current iteration of a loop. | [Module 03 Ch.09](03-control-flow/09-break-continue-and-labels.md) |
| **Label** | A name attached to a statement so a `break` or `continue` inside it can target it. | [Module 03 Ch.09](03-control-flow/09-break-continue-and-labels.md) |
| **Pattern matching** | Testing a value against a pattern and binding pattern variables when it succeeds. | [Module 03 Ch.10](03-control-flow/10-pattern-matching-in-switch-intro.md) |
| **Dominance** | A `switch` label that can never apply because an earlier label always matches first. | [Module 03 Ch.10](03-control-flow/10-pattern-matching-in-switch-intro.md) |
| **Exhaustiveness** | All possible values/types of a switch selector are handled. | [Module 03 Ch.05](03-control-flow/05-switch-expressions.md); classic statements may omit `default` ([Ch.04](03-control-flow/04-switch-statements.md)) |
| **Method** | Named block of code on a class that can take parameters and optionally return a value. | [Module 04 Ch.01](04-methods-and-functions/01-method-declarations.md) |
| **Method signature** | A method's name together with its parameter types. | [Module 04 Ch.01](04-methods-and-functions/01-method-declarations.md) |
| **void** | Marks a method that returns no value. | [Module 04 Ch.01](04-methods-and-functions/01-method-declarations.md) |
| **Parameter** | Named variable declared in a method header that receives a value from the caller. | [Module 04 Ch.02](04-methods-and-functions/02-parameters-and-return-values.md) |
| **Argument** | Value supplied at a method call and matched to a parameter by position. | [Module 04 Ch.02](04-methods-and-functions/02-parameters-and-return-values.md) |
| **Early return** | A `return` placed before the end of a method body to finish a special case immediately. | [Module 04 Ch.02](04-methods-and-functions/02-parameters-and-return-values.md) |
| **Overloading** | Multiple methods sharing a name but differing in parameter lists, including methods a subclass adds beside inherited ones. | [Module 04 Ch.03](04-methods-and-functions/03-overloading.md); [Module 07 Ch.03](07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) |
| **Overload resolution** | Compile-time choice of one overloaded method from the argument count and the compile-time argument types. | [Module 04 Ch.03](04-methods-and-functions/03-overloading.md) |
| **Varargs** | Trailing `Type... name` parameter accepting zero or more arguments as an array. | [Module 04 Ch.04](04-methods-and-functions/04-varargs.md) |
| **Recursion** | A method calling itself (directly or indirectly) with a base case that stops the chain. | [Module 04 Ch.05](04-methods-and-functions/05-recursion.md) |
| **Base case** | The input on which a recursive method returns without calling itself again. | [Module 04 Ch.05](04-methods-and-functions/05-recursion.md) |
| **Pass-by-value** | Method argument mechanism where the callee receives a copy of each argument value. | [Module 04 Ch.06](04-methods-and-functions/06-pass-by-value.md) |
| **Alias** | Two variables that refer to the same object. | [Module 04 Ch.06](04-methods-and-functions/06-pass-by-value.md) |
| **Stack frame** | Storage for one method invocation on a thread’s JVM stack (locals, parameters, return linkage). | [Module 04 Ch.07](04-methods-and-functions/07-stack-frames-and-call-stack.md) |
| **StackOverflowError** | Error thrown when an invocation cannot receive a new frame, often because nested calls exhausted the permitted stack. | [Module 04 Ch.07](04-methods-and-functions/07-stack-frames-and-call-stack.md) |
| **Static method** | Method belonging to a class, invoked without a receiver object. | [Module 04 Ch.08](04-methods-and-functions/08-static-and-instance-methods.md) |
| **Instance method** | Method invoked on an object; implicit `this` receiver. | [Module 04 Ch.08](04-methods-and-functions/08-static-and-instance-methods.md); [Module 06 Ch.03](06-classes-and-objects/03-instance-methods-and-this.md) |
| **Method contract** | Agreement about a method’s preconditions, postconditions, and failure behavior. | [Module 04 Ch.09](04-methods-and-functions/09-method-contracts-and-javadoc.md) |
| **Precondition** | Condition the caller must satisfy before a method call. | [Module 04 Ch.09](04-methods-and-functions/09-method-contracts-and-javadoc.md) |
| **Postcondition** | Condition that holds after a method returns normally. | [Module 04 Ch.09](04-methods-and-functions/09-method-contracts-and-javadoc.md) |
| **Javadoc** | `/** ... */` documentation comments published as API docs by the `javadoc` tool. | [Module 04 Ch.09](04-methods-and-functions/09-method-contracts-and-javadoc.md) |
| **Query** | Method that returns information and leaves observable state unchanged. | [Module 04 Ch.10](04-methods-and-functions/10-method-design.md) |
| **Command** | Method whose job is to change state. | [Module 04 Ch.10](04-methods-and-functions/10-method-design.md) |
| **Side effect** | Effect other than the returned value, such as mutating an argument or printing. | [Module 04 Ch.10](04-methods-and-functions/10-method-design.md) |
| **Method reference** | `Type::name` or `obj::name` shorthand for a lambda that calls an existing method. | Module 16 Ch.06 (`06-method-references.md`, planned) |
| **Object-oriented programming** | Modeling a program as objects that hold state and provide behavior. | [Module 05 Ch.01](05-object-oriented-programming/01-why-object-oriented-programming.md) |
| **Class** | Blueprint defining fields and methods for a type. | [Module 05 Ch.03](05-object-oriented-programming/03-classes-as-blueprints.md); [Module 06 Ch.01](06-classes-and-objects/01-class-declarations-and-members.md) |
| **Class member** | Field, method, member class, or member interface of a class, including inherited members. Constructors and initializers are not members. | [Module 06 Ch.01](06-classes-and-objects/01-class-declarations-and-members.md) |
| **Compilation unit** | Source unit `javac` compiles, usually one `.java` file. | [Module 06 Ch.01](06-classes-and-objects/01-class-declarations-and-members.md) |
| **Object** | Runtime instance of a class, typically created with `new`. | [Module 05 Ch.02](05-object-oriented-programming/02-objects-state-and-behavior.md) |
| **State** | The data an object currently holds. | [Module 05 Ch.02](05-object-oriented-programming/02-objects-state-and-behavior.md) |
| **Behavior** | Operations that read or change an object's state. | [Module 05 Ch.02](05-object-oriented-programming/02-objects-state-and-behavior.md) |
| **Identity** | Which object a reference names, independent of the object's current field values. | [Module 05 Ch.02](05-object-oriented-programming/02-objects-state-and-behavior.md) |
| **Receiver** | The object an instance method runs on; the target of a message. | [Module 05 Ch.04](05-object-oriented-programming/04-messages-and-method-calls-on-objects.md) |
| **Message** | Informal name for an instance method call sent to a receiver. | [Module 05 Ch.04](05-object-oriented-programming/04-messages-and-method-calls-on-objects.md) |
| **Encapsulation** | Hiding representation and controlling access so invariants can be enforced. | [Module 05 Ch.05](05-object-oriented-programming/05-encapsulation-introduction.md) |
| **Abstraction** | Exposing essential operations while hiding implementation details. | [Module 05 Ch.06](05-object-oriented-programming/06-abstraction-introduction.md) |
| **Inheritance** | `extends` relationship where a subclass is-a specialized superclass. | [Module 05 Ch.07](05-object-oriented-programming/07-inheritance-introduction.md); [Module 07 Ch.01](07-inheritance-and-polymorphism/01-extends-and-subclassing.md) |
| **Subclass** | Class that extends another class and inherits its accessible members. | [Module 07 Ch.01](07-inheritance-and-polymorphism/01-extends-and-subclassing.md) |
| **Superclass** | Class named by `extends`, or `Object` when a normal class omits `extends`. | [Module 07 Ch.01](07-inheritance-and-polymorphism/01-extends-and-subclassing.md) |
| **Polymorphism** | Same call site; runtime type decides which overridden instance method runs. | [Module 05 Ch.08](05-object-oriented-programming/08-polymorphism-introduction.md) |
| **Dynamic dispatch** | Runtime selection of an instance method body from the receiver object’s class. | [Module 07 Ch.07](07-inheritance-and-polymorphism/07-dynamic-dispatch.md) |
| **Liskov Substitution Principle (LSP)** | Subtypes must be replaceable for their supertypes without breaking caller expectations. | [Module 07 Ch.08](07-inheritance-and-polymorphism/08-liskov-substitution.md) |
| **Abstract class** | Class declared `abstract`; may declare abstract methods; cannot be instantiated with `new`. | [Module 07 Ch.05](07-inheritance-and-polymorphism/05-abstract-classes.md) |
| **Abstract method** | Method with a signature and no body; a concrete subclass must implement it. | [Module 07 Ch.05](07-inheritance-and-polymorphism/05-abstract-classes.md) |
| **Template method** | Superclass concrete algorithm, often `final`, that calls steps supplied by subclasses. | [Module 07 Ch.05](07-inheritance-and-polymorphism/05-abstract-classes.md) |
| **Sealed type** | Class or interface restricting which types may directly extend or implement it (`permits`). | [Module 07 Ch.09](07-inheritance-and-polymorphism/09-sealed-classes-introduction.md); [Module 15 Ch.03](15-enums-records-and-sealed-types/03-sealed-types-and-patterns.md) |
| **Enum type** | Reference type whose instances are a fixed set of named constants, implicitly extending `Enum`. | [Module 15 Ch.01](15-enums-records-and-sealed-types/01-enums.md) |
| **Record** | Immutable data class: compiler-generated accessors, `equals`, `hashCode`, and `toString` from the header components. | [Module 15 Ch.02](15-enums-records-and-sealed-types/02-records.md) |
| **Record pattern** | Pattern that deconstructs record components in `switch` or `instanceof` (e.g. `case Point(var x, var y)`). | Module 15 Ch.03 |
| **Exhaustive switch** | `switch` covering all possibilities; compiler-checked for sealed types and enum constants when complete. | [Module 07 Ch.09](07-inheritance-and-polymorphism/09-sealed-classes-introduction.md); [Module 15 Ch.03](15-enums-records-and-sealed-types/03-sealed-types-and-patterns.md) |
| **`protected`** | Member visible to subclasses and same-package code; part of an inheritance extension API. | [Module 09](09-encapsulation-and-design/README.md) Ch.01 (`01-access-modifiers.md`, planned) |
| **Composition** | Has-a design where an object uses/owns another object as a part or collaborator. | [Module 05 Ch.09](05-object-oriented-programming/09-composition-and-relationships-introduction.md) |
| **Constructor** | Declaration named after its class that initializes a new instance during `new`. | [Module 06 Ch.04](06-classes-and-objects/04-constructors.md) |
| **Default constructor** | No-argument constructor the compiler supplies when a class declares no constructors. | [Module 06 Ch.04](06-classes-and-objects/04-constructors.md) |
| **Constructor chaining** | One constructor invoking another constructor, either in the same class via `this(...)` or in the direct superclass via `super(...)`. | [Module 06 Ch.04](06-classes-and-objects/04-constructors.md); [Module 07 Ch.02](07-inheritance-and-polymorphism/02-super-and-constructor-chaining.md) |
| **`super(...)`** | Explicit call to a constructor of the direct superclass; required when that class has no accessible no-argument constructor. | [Module 07 Ch.02](07-inheritance-and-polymorphism/02-super-and-constructor-chaining.md) |
| **Implicit `super()`** | No-argument superclass constructor call inserted when a constructor names neither `this(...)` nor `super(...)`. | [Module 07 Ch.02](07-inheritance-and-polymorphism/02-super-and-constructor-chaining.md) |
| **`super.method(...)`** | Call to a superclass method on the current object; search starts at the direct superclass. | [Module 07 Ch.02](07-inheritance-and-polymorphism/02-super-and-constructor-chaining.md) |
| **Overriding** | Subclass instance method that replaces an accessible superclass instance method with a matching signature. | [Module 07 Ch.03](07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) |
| **Hiding** | Subclass field or `static` method that redeclares a superclass name; selection uses the compile-time type. | [Module 07 Ch.03](07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) |
| **`@Override`** | Annotation that makes the compiler check that a method really overrides a supertype method. | [Module 06 Ch.10](06-classes-and-objects/10-object-identity-equals-and-hashcode.md); [Module 07 Ch.03](07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) |
| **Covariant return** | Override whose reference return type is a subtype of the overridden method's return type. | [Module 07 Ch.03](07-inheritance-and-polymorphism/03-overriding-versus-overloading.md) |
| **`final` class** | Class that cannot be subclassed. | [Module 07 Ch.04](07-inheritance-and-polymorphism/04-final-classes-and-methods.md) |
| **`final` method** | Method that a subclass cannot override or hide. | [Module 07 Ch.04](07-inheritance-and-polymorphism/04-final-classes-and-methods.md) |
| **`Object`** | Root class of every Java class hierarchy; arrays are objects too. | [Module 06 Ch.11](06-classes-and-objects/11-tostring-and-object-methods.md); [Module 07 Ch.06](07-inheritance-and-polymorphism/06-the-object-class.md) |
| **Static initializer** | `static { }` block run once, in source order with static field initializers, when the class is initialized. | [Module 06 Ch.05](06-classes-and-objects/05-initialization-order.md) |
| **Instance initializer** | Bare `{ }` block in a class body run for each new object before the constructor body. | [Module 06 Ch.05](06-classes-and-objects/05-initialization-order.md) |
| **Static field** | Field declared `static` with one copy shared by the class; also called a class variable. | [Module 06 Ch.06](06-classes-and-objects/06-static-members.md) |
| **Static factory method** | `static` method that returns an instance, often giving construction a descriptive name. | [Module 06 Ch.06](06-classes-and-objects/06-static-members.md) |
| **Static nested class** | Nested class declared `static`; no implicit reference to an enclosing instance. | [Module 06 Ch.07](06-classes-and-objects/07-nested-and-inner-classes.md) |
| **Inner class** | Non-static nested class; inner member instances are tied to an enclosing outer instance. | [Module 06 Ch.07](06-classes-and-objects/07-nested-and-inner-classes.md) |
| **Anonymous class** | Class without a name, declared and instantiated in one `new SuperType() { }` expression. | [Module 06 Ch.08](06-classes-and-objects/08-local-and-anonymous-classes.md) |
| **Local class** | Named class declared inside a block and scoped to that block. | [Module 06 Ch.08](06-classes-and-objects/08-local-and-anonymous-classes.md) |
| **Immutability** | Object state is not intended to change after construction; updates modeled by new instances. | [Module 06 Ch.09](06-classes-and-objects/09-immutability.md) |
| **Value object** | Type defined by its field values rather than object identity; often immutable. | [Module 06 Ch.09](06-classes-and-objects/09-immutability.md) |
| **Builder pattern** | Mutable helper assembles optional configuration, then produces an immutable product in `build()`. | [Module 06 Ch.09](06-classes-and-objects/09-immutability.md) |
| **Equals contract** | Reflexive, symmetric, transitive, consistent equality; `null` yields false. | [Module 06 Ch.10](06-classes-and-objects/10-object-identity-equals-and-hashcode.md) |
| **hashCode contract** | Equal objects must share the same hash code; used by hash-based collections. | [Module 06 Ch.10](06-classes-and-objects/10-object-identity-equals-and-hashcode.md) |
| **`toString`** | `Object` method that returns a text representation of an object; defaults to `ClassName@hexHash`. | [Module 06 Ch.11](06-classes-and-objects/11-tostring-and-object-methods.md) |
| **Shallow copy** | Copy that creates a new outer object while sharing the objects its fields reference. | [Module 06 Ch.12](06-classes-and-objects/12-copying-and-defensive-copies.md) |
| **Deep copy** | Copy that also duplicates the owned mutable objects reachable from the original. | [Module 06 Ch.12](06-classes-and-objects/12-copying-and-defensive-copies.md) |
| **Defensive copy** | Copy taken on input or output to keep a class's mutable internal state private. | [Module 06 Ch.12](06-classes-and-objects/12-copying-and-defensive-copies.md) |
| **Interface** | Reference type declaring operations (`implements`) that concrete classes must fulfill; enables multiple independent contracts per class. | [Module 08 Ch.01](08-interfaces-and-abstraction/01-why-interfaces.md) |
| **Programming contract** | Obligations at a type boundary: syntactic signatures plus documented behavioral guarantees callers and implementors must honor. | [Module 08 Ch.01](08-interfaces-and-abstraction/01-why-interfaces.md) |
| **`implements`** | Keyword declaring that a class satisfies one or more interface contracts. | [Module 08 Ch.02](08-interfaces-and-abstraction/02-declaring-and-implementing-interfaces.md) |
| **Default method** | Interface instance method with a body; inherited by implementors unless overridden (Java 8+). | [Module 08 Ch.04](08-interfaces-and-abstraction/04-default-methods.md) |
| **Functional interface** | Interface with exactly one abstract instance method (SAM); target type for lambdas and method references. | [Module 08 Ch.06](08-interfaces-and-abstraction/06-functional-interfaces-introduction.md) |
| **Single abstract method (SAM)** | The one abstract instance method a functional interface exposes to lambda implementations. | [Module 08 Ch.06](08-interfaces-and-abstraction/06-functional-interfaces-introduction.md) |
| **Marker interface** | Interface declaring no methods; tags a type for frameworks or domain rules (e.g. `Serializable`). | [Module 08 Ch.07](08-interfaces-and-abstraction/07-marker-interfaces.md) |
| **Dependency Inversion Principle (DIP)** | High-level modules depend on abstractions; concrete details implement those abstractions at wiring time. | [Module 08 Ch.09](08-interfaces-and-abstraction/09-api-design-with-interfaces.md) |
| **Testing seam** | Place where a collaborator can be replaced without rewriting the type that uses it, often an interface-typed constructor or method parameter. | [Module 08 Ch.09](08-interfaces-and-abstraction/09-api-design-with-interfaces.md) |
| **Fake implementor** | Simple implementor written for a check; it honors the same contract and usually records calls or returns a fixed answer. | [Module 08 Ch.09](08-interfaces-and-abstraction/09-api-design-with-interfaces.md) |
| **Public API** | Types and members intended for use outside the owning library or package; stable dependency surface. | [Module 09 Ch.01](09-encapsulation-and-design/01-access-control-and-api-boundaries.md) |
| **Information hiding** | Concealing internal representation so callers cannot bypass invariants. | Module 09 Ch.01 |
| **Coupling** | Degree of interdependence between software units; lower is usually easier to change. | [Module 09 Ch.02](09-encapsulation-and-design/02-coupling-and-cohesion.md) |
| **Cohesion** | Degree to which elements inside one module belong to a single, focused purpose. | Module 09 Ch.02 |
| **Single Responsibility Principle (SRP)** | A class should have one reason to change—one axis of responsibility at its abstraction level. | Module 09 Ch.02 |
| **Delegation** | An object forwards a request to a collaborator that performs the work. | [Module 09 Ch.03](09-encapsulation-and-design/03-composition-versus-inheritance.md) |
| **Fragile base class** | Superclass change that breaks subclasses without edits to subclass code. | Module 09 Ch.03 |
| **Static typing** | Types of variables and expressions are checked at compile time before the program runs. | [Module 10 Ch.01](10-java-type-system/01-static-and-strong-typing.md) |
| **Strong typing** | Incompatible types do not mix silently; mismatches are compile errors or require explicit casts. | Module 10 Ch.01 |
| **Declared type** | The type written in source for a variable, parameter, or field; used by the compiler. | Module 10 Ch.01 |
| **Runtime class** | The `Class<?>` of the object actually referenced at run time; may differ from declared type under polymorphism. | Module 10 Ch.01 |
| **Type test** | Runtime check that a reference is assignment-compatible with a type, chiefly `instanceof`. | [Module 10 Ch.02](10-java-type-system/02-instanceof-and-pattern-matching.md) |
| **Type pattern** | Pattern such as `case String s` or `instanceof String s` that tests a type and binds a variable when it matches. | Module 10 Ch.02 |
| **Narrowing reference conversion** | Treating a supertype reference as a subtype after a safe proof (cast or pattern). | Module 10 Ch.02 |
| **Invariance (generics)** | `G<A>` is not a subtype of `G<B>` even when `A` extends `B`; prevents unsafe writes through the wrong static type. | [Module 10 Ch.03](10-java-type-system/03-variance-wildcards-and-erasure-preview.md) |
| **Wildcard** | Unknown or flexible type argument in generics: `?`, `? extends T`, or `? super T`. | [Module 13 Ch.02](13-generics/02-bounds-and-wildcards.md) (preview M10 Ch.03) |
| **PECS** | Producer Extends, Consumer Super—use `? extends T` when reading, `? super T` when writing. | Module 13 Ch.02 |
| **Type erasure** | Compile-time generic type information is removed in bytecode; type parameters become their bounds or `Object` at runtime. | [Module 13 Ch.03](13-generics/03-type-erasure-and-restrictions.md) (preview M10 Ch.03) |
| **Type parameter** | Formal placeholder on a generic class or method declaration (`T` in `Box<T>`). | [Module 13 Ch.01](13-generics/01-generic-types-and-methods.md) |
| **Type argument** | Concrete type substituted for a type parameter at a use site (`String` in `Box<String>`). | Module 13 Ch.01 |
| **Raw type** | Generic type or interface used without type arguments—weakens static checking for legacy interop. | Module 13 Ch.01 |
| **Bounded type parameter** | Type parameter constrained with `extends` (`T extends Number`) or intersection (`T extends A & B`). | [Module 13 Ch.02](13-generics/02-bounds-and-wildcards.md) |
| **Bridge method** | Synthetic method emitted so overriding remains correct after type erasure changes erased signatures. | Module 13 Ch.03 |
| **Heap pollution** | Illegal element types present at runtime in a generically typed collection due to arrays, raw types, or unsafe casts. | Module 13 Ch.03 |
| **Wildcard capture** | Compiler technique introducing a fresh type variable so code operating on wildcard parameters type-checks. | Module 13 Ch.02 |
| **Array** | Fixed-length, indexed sequence of elements of one type; length set at creation and exposed via `length` field. | [Module 11 Ch.01](11-arrays-and-strings/01-arrays.md) |
| **String** | Immutable reference type for text; `length()` and indexes count UTF-16 code units. Content equality uses `equals`, not `==`. | [Module 02 Ch.06](02-java-fundamentals/06-strings-introduction.md) |
| **String immutability** | After construction, a `String`'s character sequence cannot change; mutating APIs return new strings. | [Module 02 Ch.06](02-java-fundamentals/06-strings-introduction.md); deepen in [Module 11 Ch.02](11-arrays-and-strings/02-strings-and-immutability.md) |
| **String pool** | JVM-managed set of canonical string literals and interned strings that may share identity for equal content. | Interned literals introduced in [Module 02 Ch.06](02-java-fundamentals/06-strings-introduction.md); pool mechanics in Module 11 Ch.02 |
| **StringBuilder** | Mutable, growable character buffer for efficient string assembly; not thread-safe (unlike `StringBuffer`). | [Module 11 Ch.03](11-arrays-and-strings/03-stringbuilder-and-text-blocks.md) |
| **Text block** | Multiline string literal delimited by `"""` with compiler rules for incidental indentation stripping (JEP 378). | [Module 02 Ch.03](02-java-fundamentals/03-literals-and-variables.md) |
| **Overflow** | A numeric result outside the representable range of its type. Integer operators wrap; they do not throw. | [Module 02 Ch.04](02-java-fundamentals/04-numeric-types-and-overflow.md) |
| **Integer division** | `/` when both operands are integers; the fractional part is discarded toward zero. | [Module 02 Ch.04](02-java-fundamentals/04-numeric-types-and-overflow.md) |
| **BigDecimal** | Decimal numeric class for exact base-10 arithmetic; prefer construction from strings, not `double`. | [Module 02 Ch.04](02-java-fundamentals/04-numeric-types-and-overflow.md) |
| **Boolean** | Logical primitive type with exactly two values, `true` and `false`; not a number. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md) |
| **Condition** | `boolean` or `Boolean` expression that decides a control-flow choice. | [Module 03 Ch.01](03-control-flow/01-boolean-conditions.md) |
| **Dangling else** | Ambiguity about which nested `if` owns an `else`; Java binds `else` to the innermost unmatched `if`. | [Module 03 Ch.02](03-control-flow/02-if-else.md) |
| **else if chain** | Ordered `if` / `else if` / `else` choice; the first true condition wins and later tests are skipped. | [Module 03 Ch.03](03-control-flow/03-nested-and-else-if.md) |
| **Nested if** | An `if` statement inside the body of another `if` or `else`. | [Module 03 Ch.03](03-control-flow/03-nested-and-else-if.md) |
| **Guard clause** | Early handling of a special case, often with `return`, so later code can assume that case is gone. | [Module 03 Ch.03](03-control-flow/03-nested-and-else-if.md) |
| **char** | Primitive type holding one UTF-16 code unit, an unsigned 16-bit value from 0 to 65535. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md) |
| **UTF-16** | Unicode encoding that stores text as 16-bit code units; Java `char` and `String` storage. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md); deepen in Module 11 Ch.04 |
| **Code unit (UTF-16)** | 16-bit `char` value stored in a `String`; one code point may use one or two code units. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md); deepen in [Module 11 Ch.04](11-arrays-and-strings/04-encoding-and-string-performance.md) |
| **Code point** | Unicode scalar value (U+XXXX); may span one or two UTF-16 code units in a `String`. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md); deepen in Module 11 Ch.04 |
| **Surrogate pair** | Two UTF-16 code units that together encode one supplementary Unicode character. | [Module 02 Ch.05](02-java-fundamentals/05-booleans-chars-and-unicode.md) |
| **Charset** | Named mapping between sequences of bytes and characters; e.g. `UTF-8` for interchange. | Module 11 Ch.04 |
| **Collection (framework)** | Standard `java.util` interfaces and implementations for grouped data (`List`, `Set`, `Map`, …). | [Module 12 Ch.01](12-collections-framework/01-collection-hierarchy.md) |
| **List** | Ordered `Collection` with positional access, duplicates allowed (`get`, `add`, indexed insert). | Module 12 Ch.02 |
| **ArrayList** | Default `List` backed by a growable array; O(1) random access, amortized tail append. | Module 12 Ch.02 |
| **LinkedList** | Doubly-linked `List` and `Deque`; fast head/tail ops, slow indexed `get`. | Module 12 Ch.02 |
| **Set** | `Collection` with no duplicate elements (uniqueness by `equals`). | [Module 12 Ch.03](12-collections-framework/03-sets-and-queues.md) |
| **Queue** | Collection for producer–consumer handoff; typically FIFO (`offer`, `poll`, `peek`). | Module 12 Ch.03 |
| **Deque** | Double-ended queue; add/remove at both ends (`ArrayDeque`, `LinkedList`). | Module 12 Ch.03 |
| **Map** | Key-to-value associations; not a `Collection` of elements. | [Module 12 Ch.04](12-collections-framework/04-maps-and-hashing.md) |
| **HashMap** | Hash table map; bucket index from `hashCode`, key match via `equals`. | Module 12 Ch.04 |
| **Fail-fast iterator** | Iterator that throws `ConcurrentModificationException` on detected structural change during iteration. | [Module 12 Ch.05](12-collections-framework/05-internals-and-choosing-structures.md) |
| **Throwable** | Root type for all errors and exceptions in Java; carries message, optional cause, and stack trace. | [Module 14 Ch.01](14-exceptions-and-error-handling/01-throwable-hierarchy.md) |
| **Checked exception** | `Exception` subtype that is not a `RuntimeException`; callers must catch or declare `throws`. | Module 14 Ch.01 |
| **Unchecked exception** | `RuntimeException` or `Error`; no compile-time requirement to catch or declare on callers. | Module 14 Ch.01 |
| **Try-with-resources** | `try` declaring `AutoCloseable` resources; `close()` runs automatically in defined order. | [Module 14 Ch.02](14-exceptions-and-error-handling/02-try-catch-finally-and-try-with-resources.md) |
| **Suppressed exception** | Secondary failure recorded on a primary throwable (e.g. `close()` after body throws) via `getSuppressed()`. | Module 14 Ch.02 |
| **Stack trace** | Ordered list of call frames captured when a throwable is created, used for debugging. | Module 14 Ch.01 |
| **Lambda expression** | Concise syntax implementing a functional interface's SAM without a named class. | [Module 16 Ch.01](16-lambdas-and-functional-programming/01-functional-fundamentals.md) |
| **Target typing** | Context (assignment, argument, cast) that determines which functional interface a lambda implements. | Module 16 Ch.02 |
| **Effectively final** | Local variable never reassigned after initialization; may be captured by local classes and lambdas. | [Module 02 Ch.10](02-java-fundamentals/10-final-and-constants.md); deepen in [Module 16 Ch.05](16-lambdas-and-functional-programming/05-effectively-final-and-capture.md) |
| **Predicate** | `java.util.function` SAM `test(T) -> boolean`; used for filtering and validation. | [Module 16 Ch.02](16-lambdas-and-functional-programming/02-lambdas-and-functional-interfaces.md) |
| **Function composition** | Chaining `Function` stages with `andThen` / `compose` or `Comparator`/`Predicate` combinators. | [Module 16 Ch.03](16-lambdas-and-functional-programming/03-method-references-and-composition.md) |
| **Stream** | Lazy sequence of elements from a source, processed via intermediate and terminal operations (not a `Collection`). | [Module 17 Ch.01](17-stream-api/01-stream-fundamentals.md) |
| **Intermediate operation** | Stream pipeline stage returning another stream; lazy until a terminal runs. | Module 17 Ch.01 |
| **Terminal operation** | Stream operation that completes the pipeline and produces a result or side effect. | Module 17 Ch.02 |
| **Short-circuiting operation** | Terminal (or intermediate like `limit`) that can stop consuming the source early. | Module 17 Ch.01–02 |
| **Spliterator** | Source splitter/iterator that feeds a stream; `trySplit` enables parallel decomposition. | Module 17 Ch.01 / Ch.04 |
| **Collector** | Reduction strategy with supplier, accumulator, combiner, and optional finisher (`Stream.collect`). | [Module 17 Ch.03](17-stream-api/03-collectors-and-grouping.md) |
| **Downstream collector** | Inner collector used inside `groupingBy` / `partitioningBy` (e.g. `mapping`, `counting`). | Module 17 Ch.03 |
| **Parallel stream** | Stream executed with split/combine on the common `ForkJoinPool`; requires thread-safe, associative work. | [Module 17 Ch.04](17-stream-api/04-parallel-streams-and-pitfalls.md) |
| **Common ForkJoinPool** | Shared JDK pool used by default parallel streams; sizing is an implementation detail, not a language guarantee. | Module 17 Ch.04 |
| **NullPointerException (NPE)** | Unchecked exception when dereferencing a null reference. | [Module 18 Ch.01](18-optional-and-null-handling/01-null-and-nullpointerexception.md) |
| **Optional** | `java.util.Optional` container for zero or one non-null reference; intended mainly for return types. | [Module 18 Ch.02](18-optional-and-null-handling/02-optional-api.md) |
| **Virtual thread** | JVM-managed lightweight thread for high-volume blocking workloads; mounted on carrier platform threads. | [Module 19 Ch.01](19-modern-java-features/01-java-21-feature-tour.md) |
| **Preview feature** | Language or API feature requiring `--enable-preview`; semantics not final until promoted. | [Module 19 Ch.03](19-modern-java-features/03-preview-and-incubator-features.md) |
| **Sequenced collection** | Collection with defined encounter order and unified first/last/reversed operations (`SequencedCollection`). | Module 19 Ch.01 |
| **Record pattern** | Pattern that deconstructs a record’s components in `instanceof` or `switch`. | Module 19 Ch.01 |
| **Reflection** | Runtime inspection and invocation of types, methods, and fields via `java.lang.reflect`. | [Module 20 Ch.03](20-java-standard-library/03-reflection-annotations-and-process-apis.md) |
| **Retention policy** | Annotation metadata controlling whether annotations are visible at source, class file, or runtime. | Module 20 Ch.03 |
| **NIO.2** | File API (`java.nio.file`) centered on `Path` and `Files` static helpers. | [Module 21 Ch.02](21-file-io-and-serialization/02-nio2.md) |
| **Java serialization** | Native binary graph encoding via `ObjectOutputStream` / `ObjectInputStream`; risky with untrusted input. | [Module 21 Ch.03](21-file-io-and-serialization/03-serialization-and-data-formats.md) |
| **Instant** | `java.time` UTC timeline point on the epoch; preferred for storing global timestamps. | [Module 22 Ch.01](22-date-time-and-internationalization/01-java-time.md) |
| **ZoneId** | Region or offset identifier for time-zone rules applied to local date-time. | [Module 22 Ch.02](22-date-time-and-internationalization/02-time-zones-and-formatting.md) |
| **Locale** | Language/country/variant tag selecting formatting and resource bundle conventions. | [Module 22 Ch.03](22-date-time-and-internationalization/03-locale-and-internationalization.md) |
| **ResourceBundle** | Localized key-value message lookup from classpath property files. | Module 22 Ch.03 |
| **Pattern** | Compiled, immutable regular expression (`java.util.regex.Pattern`). | [Module 23 Ch.02](23-regular-expressions/02-java-regex-api.md) |
| **Matcher** | Stateful regex engine for a `Pattern` against an input `CharSequence`. | Module 23 Ch.02 |
| **ReDoS** | Regular expression denial of service via catastrophic backtracking on crafted input. | Module 23 Ch.02 |
| **Runnable** | Functional interface with `run()`; task body executed on a thread. | [Module 24 Ch.01](24-concurrency-and-multithreading/01-threads-and-runnables.md) |
| **Platform thread** | `Thread` backed by an OS thread; traditional Java concurrency unit. | Module 24 Ch.01 |
| **Data race** | Concurrent unsynchronized conflicting accesses to the same variable (JLS). | [Module 24 Ch.02](24-concurrency-and-multithreading/02-synchronization-and-atomics.md) |
| **Monitor (intrinsic lock)** | Lock associated with an object; entered by `synchronized`. | Module 24 Ch.02 |
| **Atomic variable** | `java.util.concurrent.atomic` type updated with hardware CAS loops. | Module 24 Ch.02 |
| **ExecutorService** | Task execution engine managing thread lifecycle and submission queue. | [Module 24 Ch.03](24-concurrency-and-multithreading/03-executors-and-futures.md) |
| **Future** | Handle to a pending result of an asynchronous computation. | Module 24 Ch.03 |
| **ConcurrentHashMap** | Thread-safe hash map with segmented/concurrent internal structure. | [Module 24 Ch.04](24-concurrency-and-multithreading/04-concurrent-collections.md) |
| **Carrier thread** | HotSpot platform thread that mounts a virtual thread (implementation term). | [Module 24 Ch.05](24-concurrency-and-multithreading/05-virtual-threads-and-structured-concurrency.md) |
| **Java Memory Model (JMM)** | JLS rules defining happens-before and visibility across threads. | [Module 25 Ch.02](25-java-memory-model/02-happens-before-and-visibility.md) |
| **Happens-before** | Partial order; if a hb b, then a’s effects are visible to b (JLS §17.4). | Module 25 Ch.02 |
| **Volatile variable** | Field whose reads/writes participate in happens-before ordering. | Module 25 Ch.02 |
| **Safe publication** | Publishing a reference so other threads see fully constructed object state. | [Module 25 Ch.03](25-java-memory-model/03-safe-publication.md) |
| **Class loading** | Finding bytecode and defining a `Class` object in the JVM. | [Module 26 Ch.02](26-jvm-internals/02-class-loading-and-linking.md) |
| **Bootstrap class loader** | Core JDK classes; represented as `null` `ClassLoader` in the API. | Module 26 Ch.02 |
| **Bytecode** | JVMS instruction set executed by the JVM (stack machine). | [Module 26 Ch.03](26-jvm-internals/03-bytecode-and-execution.md) |
| **Metaspace** | HotSpot region holding class metadata (replaces PermGen). | Module 26 Ch.04 |
| **JMX** | Java Management Extensions; MXBeans expose JVM metrics. | [Module 26 Ch.05](26-jvm-internals/05-diagnostics-and-agents.md) |
| **Reachability** | Object is collectible when no GC root path references it. | [Module 27 Ch.01](27-garbage-collection/01-gc-fundamentals.md) |
| **G1 GC** | Regional, generational collector; default on many HotSpot Java 21 builds. | [Module 27 Ch.02](27-garbage-collection/02-collectors-g1-zgc-shenandoah.md) |
| **ZGC** | Low-latency regional collector (`-XX:+UseZGC` on supported builds). | Module 27 Ch.02 |
| **Memory leak (Java)** | Unintended strong references keeping objects reachable. | [Module 27 Ch.03](27-garbage-collection/03-tuning-and-memory-leaks.md) |
| **JIT compilation** | HotSpot runtime compilation of hot bytecode to native code. | [Module 28 Ch.01](28-jit-and-performance/01-hotspot-and-tiered-compilation.md) |
| **Tiered compilation** | HotSpot policy mixing interpreter, C1, and C2 compilers. | Module 28 Ch.01 |
| **JMH** | Java Microbenchmark Harness for controlled microbenchmarks. | [Module 28 Ch.02](28-jit-and-performance/02-jmh-and-benchmarking.md) |
| **JAR (Java ARchive)** | Zip-format archive packaging `.class` files and resources for classpath execution. | [Module 29 Ch.01](29-build-tools-and-dependency-management/01-classpath-jars-and-modules.md) |
| **Fat (uber) JAR** | Single JAR containing application and dependency classes for one-jar deployment. | Module 29 Ch.01 |
| **Maven coordinates** | `groupId:artifactId:version` tuple identifying a dependency artifact. | [Module 29 Ch.02](29-build-tools-and-dependency-management/02-maven.md) |
| **Maven lifecycle** | Ordered build phases (`compile`, `test`, `package`, …) executed by Maven plugins. | Module 29 Ch.02 |
| **JPMS** | Java Platform Module System — module path, `module-info.java`, `requires`/`exports`. | [Module 29 Ch.04](29-build-tools-and-dependency-management/04-java-platform-module-system.md) |
| **Unit test** | Fast test of one component with collaborators replaced or isolated. | [Module 30 Ch.01](30-testing-and-quality/01-testing-fundamentals.md) |
| **JUnit Jupiter** | JUnit 5 programming model and test engine (`@Test`, assertions API). | [Module 30 Ch.02](30-testing-and-quality/02-junit-and-mockito.md) |
| **Mockito** | Library creating test doubles (mocks/stubs) for collaborator isolation. | Module 30 Ch.02 |
| **Static analysis** | Tools inspecting source or bytecode without full production execution. | [Module 30 Ch.03](30-testing-and-quality/03-static-analysis-and-ci.md) |
| **Continuous Integration (CI)** | Automated build, test, and quality checks on each change. | Module 30 Ch.03 |
| **JDWP** | Java Debug Wire Protocol used by debuggers to control a JVM. | [Module 31 Ch.01](31-debugging-and-troubleshooting/01-ide-debugging.md) |
| **Thread dump** | Snapshot of all thread stacks in a JVM (`jcmd Thread.print`). | [Module 31 Ch.02](31-debugging-and-troubleshooting/02-dumps-and-flight-recorder.md) |
| **JFR (JDK Flight Recorder)** | Low-overhead event recorder producing `.jfr` profiles (HotSpot JDK). | Module 31 Ch.02 |
| **TCP** | Reliable, ordered byte-stream transport protocol used under HTTP and JDBC. | [Module 32 Ch.01](32-networking-and-http/01-sockets-and-tcp.md) |
| **HttpClient** | `java.net.http.HttpClient` — modern JDK HTTP/2-capable client (Java 11+). | [Module 32 Ch.02](32-networking-and-http/02-http-and-httpclient.md) |
| **TLS** | Cryptographic protocol securing TCP traffic (HTTPS). | [Module 32 Ch.03](32-networking-and-http/03-tls-and-resilience-basics.md) |
| **Circuit breaker** | Resilience pattern failing fast when a dependency is unhealthy. | Module 32 Ch.03 |
| **JDBC** | Java Database Connectivity API (`java.sql`) implemented by vendor drivers. | [Module 33 Ch.02](33-databases-and-jdbc/02-jdbc-fundamentals.md) |
| **PreparedStatement** | JDBC statement with `?` parameter placeholders for safe, precompiled SQL. | Module 33 Ch.02 |
| **ACID** | Atomicity, Consistency, Isolation, Durability — transaction guarantees. | [Module 33 Ch.03](33-databases-and-jdbc/03-transactions-and-pooling.md) |
| **Connection pool** | Reusable cache of database connections (e.g. HikariCP). | Module 33 Ch.03 |
| **Schema migration** | Versioned, reviewed SQL/tool scripts evolving database schema. | [Module 34 Ch.02](34-sql-and-data-access/02-query-design-and-migrations.md) |
| **ORM** | Object–relational mapping — objects persisted as relational rows. | [Module 35 Ch.01](35-hibernate-and-jpa/01-orm-and-entities.md) |
| **JPA** | Jakarta Persistence API — portable entity and persistence context model. | Module 35 Ch.01 |
| **EntityManager** | JPA interface for persistence operations (`persist`, `find`, `merge`). | Module 35 Ch.01 |
| **LazyInitializationException** | Error accessing uninitialized lazy association outside an active persistence context. | [Module 35 Ch.02](35-hibernate-and-jpa/02-relationships-and-fetching.md) |
| **Persistence context** | First-level cache of managed entities scoped to an `EntityManager` session. | [Module 35 Ch.03](35-hibernate-and-jpa/03-transactions-caching-and-performance.md) |
| **Inversion of Control (IoC)** | Object-graph and lifecycle decisions moved to a container or composition root instead of each class calling `new`. | [Module 36 Ch.01](36-spring-framework/01-ioc-and-dependency-injection.md) |
| **Dependency Injection (DI)** | Collaborators supplied from outside, usually via constructor, rather than created inside the consumer. | Module 36 Ch.01 |
| **Composition root** | Single place that builds the application object graph (`main`, Spring configuration, or tests). | Module 36 Ch.01 |
| **Bean definition** | Spring metadata (type, name, scope, factory) stored before a bean instance is created. | Module 36 Ch.01 |
| **ApplicationContext** | Spring `BeanFactory` plus application services (environment, events, resources, AOP integration). | Module 36 Ch.01 |
| **Bean (Spring)** | Object instance managed by the Spring `ApplicationContext` with defined scope and lifecycle. | Module 36 Ch.01 |
| **BeanPostProcessor** | Hook that can wrap or customize beans around initialization (used heavily for proxies). | [Module 36 Ch.02](36-spring-framework/02-bean-lifecycle-and-aop.md) |
| **Aspect-Oriented Programming (AOP)** | Modularizing cross-cutting behavior (logging, transactions) via advice on join points, often through proxies. | Module 36 Ch.02 |
| **Self-invocation** | Calling `this.method()` inside a proxied bean, bypassing the proxy and its advice (e.g. `@Transactional`). | Module 36 Ch.02 |
| **Autoconfiguration** | Spring Boot conditional `@Configuration` activated from classpath to register default beans. | [Module 37 Ch.01](37-spring-boot/01-spring-boot-fundamentals.md) |
| **Spring profile** | Named configuration slice (`dev`, `prod`) selecting beans and property files. | [Module 37 Ch.02](37-spring-boot/02-configuration-and-profiles.md) |
| **ConfigurationProperties** | Type-safe binding of a property prefix to a Java type (often validated). | Module 37 Ch.02 |
| **DTO (Data Transfer Object)** | Type shaping an API or boundary contract, separate from persistence entities. | [Module 38 Ch.02](38-rest-api-development/02-dtos-errors-and-versioning.md) |
| **ProblemDetail** | RFC 7807-style structured HTTP error payload (`title`, `status`, `detail`, …). | Module 38 Ch.02 |
| **OpenAPI** | Machine-readable HTTP API description (paths, schemas, operations) for docs and contract tests. | [Module 38 Ch.03](38-rest-api-development/03-openapi-and-api-testing.md) |
| **Authentication (AuthN)** | Verifying who the caller is. | [Module 39 Ch.01](39-authentication-and-authorization/01-authentication-and-authorization-basics.md) |
| **Authorization (AuthZ)** | Deciding whether an authenticated caller may perform an action on a resource. | Module 39 Ch.01 |
| **JWT (JSON Web Token)** | Signed (optionally encrypted) token with claims; integrity from signature verification. | [Module 39 Ch.02](39-authentication-and-authorization/02-sessions-jwt-and-oauth.md) |
| **OAuth 2.0** | Authorization framework issuing access tokens via flows such as authorization code + PKCE. | Module 39 Ch.02 |
| **Hexagonal architecture** | Ports (interfaces) in the core; adapters (HTTP, JPA) plug in from outside. | [Module 40 Ch.01](40-backend-architecture/01-layered-and-hexagonal-architecture.md) |
| **Bounded context** | DDD boundary where a domain model and ubiquitous language are consistent. | [Module 40 Ch.02](40-backend-architecture/02-ddd-basics.md) |
| **Aggregate root** | Single entry point for consistency changes inside an aggregate cluster. | Module 40 Ch.02 |
| **Modular monolith** | One deployable with enforced internal module boundaries. | [Module 40 Ch.03](40-backend-architecture/03-modular-monolith-versus-microservices.md) |
| **SOLID** | Five OOP design principles (SRP, OCP, LSP, ISP, DIP). | [Module 41 Ch.01](41-design-patterns/01-solid-and-principles.md) |
| **Anti-pattern** | Common structural response that creates more problems than it solves. | [Module 42 Ch.03](42-clean-code-and-solid/03-anti-patterns.md) |
| **OWASP Top 10** | Catalog of prevalent application security risk categories with mitigation focus. | [Module 43 Ch.01](43-security/01-secure-coding-and-owasp.md) |
| **PBKDF2** | Password-based key derivation function; slow hashing with salt for stored passwords. | [Module 43 Ch.02](43-security/02-crypto-tls-and-secrets.md) |
| **SAST** | Static application security testing—source/b bytecode analysis without full execution. | [Module 43 Ch.03](43-security/03-security-testing.md) |
| **CAP theorem** | During a partition, distributed systems trade off availability vs strong consistency. | [Module 44 Ch.01](44-microservices-and-distributed-systems/01-distributed-fundamentals.md) |
| **Saga** | Multi-step workflow of local transactions with compensations instead of global 2PC. | [Module 44 Ch.03](44-microservices-and-distributed-systems/03-consistency-and-sagas.md) |
| **Bulkhead** | Resource isolation pattern limiting blast radius of slow or failing dependencies. | [Module 44 Ch.02](44-microservices-and-distributed-systems/02-resilience-patterns.md) |
| **Transactional outbox** | Store outbound events in the same DB transaction as domain data; relay publishes later. | [Module 45 Ch.03](45-messaging-and-event-driven-systems/03-delivery-guarantees-and-outbox.md) |
| **At-least-once delivery** | Messages may duplicate but are not silently dropped; consumers must be idempotent. | Module 45 Ch.03 |
| **Cache-aside** | Application loads cache on miss from authoritative store; app controls fill/evict. | [Module 46 Ch.01](46-caching-and-performance/01-caching-strategies.md) |
| **Thundering herd** | Many concurrent cache misses hammering the backing store on hot keys. | Module 46 Ch.01 |
| **SLI** | Service level indicator—a measured reliability/latency signal for an experience. | [Module 47 Ch.03](47-observability-and-monitoring/03-slos-and-incidents.md) |
| **SLO** | Service level objective—a target value for an SLI over a time window. | Module 47 Ch.03 |
| **Error budget** | Allowed unreliability derived from SLO; guides release vs reliability investment. | Module 47 Ch.03 |
| **OpenTelemetry (OTel)** | Vendor-neutral APIs and OTLP export for traces, metrics, and logs. | [Module 47 Ch.02](47-observability-and-monitoring/02-opentelemetry-and-prometheus.md) |
| **Structured logging** | Logs as parseable fields (JSON or key=value) for search and correlation. | [Module 47 Ch.01](47-observability-and-monitoring/01-logging-metrics-and-tracing.md) |
| **OCI container image** | Layered, immutable filesystem template used to run isolated JVM processes. | [Module 48 Ch.01](48-devops-and-deployment/01-containers-and-the-jvm.md) |
| **Continuous Delivery (CD)** | Pipeline keeps artifacts deployable; promotion may still be manual. | [Module 48 Ch.02](48-devops-and-deployment/02-ci-cd.md) |
| **Rolling deployment** | Gradually replaces old application instances with new ones. | [Module 48 Ch.03](48-devops-and-deployment/03-deployment-strategies.md) |
| **Blue/green deployment** | Two environments; traffic switches wholesale between versions. | Module 48 Ch.03 |
| **Canary deployment** | Sends a small traffic share to a new version before full rollout. | Module 48 Ch.03 |
| **Twelve-factor app** | Heroku-style cloud app principles (config, logs, stateless processes, …). | [Module 49 Ch.01](49-cloud-and-containerization/01-cloud-native-java.md) |
| **Kubernetes Deployment** | Declarative desired state for replicated Pods and rolling updates. | [Module 49 Ch.02](49-cloud-and-containerization/02-kubernetes-basics-for-java.md) |
| **Native Image (GraalVM)** | Ahead-of-time compiled binary from closed-world Java analysis. | [Module 49 Ch.03](49-cloud-and-containerization/03-graalvm-and-native-image-concepts.md) |
| **MethodHandle** | JVM typed callable reference obtained via `MethodHandles.Lookup`. | [Module 50 Ch.02](50-advanced-java/02-method-handles-varhandles-and-ffm.md) |
| **VarHandle** | Typed variable accessor supporting volatile and atomic operations. | Module 50 Ch.02 |
| **Foreign Function & Memory (FFM)** | `java.lang.foreign` API for off-heap memory and native interop (preview on JDK 21). | Module 50 Ch.02 |
| **Java agent** | JAR loaded with `-javaagent` using `Instrumentation` to transform classes. | [Module 50 Ch.03](50-advanced-java/03-bytecode-and-agents.md) |
| **Strangler pattern** | Incrementally replace legacy system behind a routing facade. | [Module 51 Ch.01](51-enterprise-java/01-large-codebases.md) |
| **Expand/contract migration** | Backward-compatible schema change in multiple release steps. | [Module 51 Ch.02](51-enterprise-java/02-compatibility-and-migrations.md) |
| **Production readiness review** | Pre-launch checklist covering reliability, security, ops, and data. | [Module 51 Ch.03](51-enterprise-java/03-production-readiness.md) |

Add new terms when chapters introduce them. Keep definitions beginner-accessible and technically precise.
