# Copying and defensive copies (Module 06 Chapter 12)

```bash
javac Copying.java
java Copying
```

Expected output:

```text
alias=[9, 2, 3]
afterClone=[9, 2, 3] [9, 8, 3]
longer=[9, 2, 3, 0]
original=Core:Grace
shallow=Copy:Grace
sameLead=true
originalStill=Core:Grace
deep=Core:Hopper
rosterShared=Kai
cartTotal=300
openTotal=0
```

`BrokenCloneCall.java` is a compile-fail demonstration. `javac` reports `clone() has protected access in Object`.

Do not commit `.class` files.
