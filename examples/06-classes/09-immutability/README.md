# Immutability (Module 06 Chapter 09)

```bash
javac Immutability.java
java Immutability
```

Expected output:

```text
origin=(1, 2)
shared=(1, 2)
moved=(11, 22)
movedSum=33
ignored=(1, 2)
leaky=0
scores=70 80
server=localhost:9090 timeout=30 secure=true
plain=example.org:8080 timeout=30 secure=false
```

`BrokenFinalMutation.java` is a compile-fail demonstration. `javac` reports `cannot assign a value to final variable x`.

Do not commit `.class` files.
