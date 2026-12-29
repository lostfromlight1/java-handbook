# Primitive types (Module 02 Chapter 02)

Verified on Oracle JDK 21.0.9 (`javac 21.0.9`), 2026-12-28.

```bash
javac PrimitiveTypes.java
java PrimitiveTypes
```

Verified output:

```text
byte=100
short=10000
int=42
long=3000000000
float=3.14
double=3.141592653589793
char=J
boolean=true
original=9
copy=5
widened=42
byteMin=-128
byteMax=127
intMin=-2147483648
intMax=2147483647
longMin=-9223372036854775808
longMax=9223372036854775807
intBytes=4
longBytes=8
floatBytes=4
doubleBytes=8
```

Broken files are intentional `javac` error demos:

```bash
javac BrokenAssignStringToInt.java
javac BrokenByteLiteral.java
javac BrokenUnassignedLocal.java
javac BrokenFloatLiteral.java
```

Do not commit `.class` files.
