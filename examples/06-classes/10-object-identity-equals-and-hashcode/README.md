# Object identity, `equals`, and `hashCode` (Module 06 Chapter 10)

```bash
javac Equality.java
java Equality
```

Expected output:

```text
aliasIdentity=true
identity=false
equals=true
symmetric=true
nullEquals=false
otherType=false
sameHash=true
differentEquals=false
nullRegions=true
plainEquals=false
overloadDirect=true
overloadViaObject=false
collision=true
identityHashUsed=true
```

`BrokenEqualsOverride.java` is a compile-fail demonstration. `javac` reports `method does not override or implement a method from a supertype`.

Do not commit `.class` files.
