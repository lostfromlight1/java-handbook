# Initialization order (Module 06 Chapter 05)

```bash
javac InitOrder.java
java InitOrder
```

Expected output:

```text
main start
constant=2
-- first --
static field
static block
argument
instance field
instance block #1 port=80
Server(int) port=8080
-- second --
instance field
instance block #2 port=80
Server(int) port=9090
Server() resumes port=9090
-- static access --
Config static block
Config.touch
-- lookahead --
early=0 later=5
```

`BrokenForwardReference.java` is a compile-fail demonstration. `javac` reports `illegal forward reference`.

Do not commit `.class` files.
