# Static members (Module 06 Chapter 06)

```bash
javac StaticMembers.java
java StaticMembers
```

Expected output:

```text
created=0
minPrice=100
first=1
second=2
cheapAtMinimum=true
created=3
viaNull=3
dollars=300
cents=250
clamped=100
discountBefore=900
discountAfter=500
morning=900
evening=500
```

`BrokenStaticAccess.java` is a compile-fail demonstration. `javac` reports `non-static variable count cannot be referenced from a static context`.

Do not commit `.class` files.
