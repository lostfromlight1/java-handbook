# Dynamic dispatch (Module 07 Chapter 07)

```bash
javac DispatchDemo.java
java DispatchDemo
```

Expected output:

```text
-- virtual dispatch --
plainLabel=Ada:125
savingsLabel=Lin:200:savings:10
helper=Lin:200:savings:10
-- super and cast --
superLabel=Lin:200
castLabel=Lin:200:savings:10
-- not virtual --
staticGreeting=account-desk
classGreeting=savings-desk
stamped=account-stamp:Lin:200:savings:10
-- null receiver --
arg
nullCall=NullPointerException
```

Bytecode listing, after compiling both files:

```bash
javac DispatchDemo.java DispatchBytes.java
javap -c DispatchBytes
```

The recorded `javap -c` listing on Oracle JDK 21.0.9 is in the chapter.

Do not commit `.class` files.
