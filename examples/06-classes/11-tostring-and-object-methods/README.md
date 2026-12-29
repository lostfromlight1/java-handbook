# `toString` and `Object` methods (Module 06 Chapter 11)

```bash
javac ObjectMethods.java
java ObjectMethods
```

Expected output:

```text
defaultFormat=true
Order[id=17, owner=Ada, quantities=[2, 5], hasToken=true]
concat=Order[id=17, owner=Ada, quantities=[2, 5], hasToken=true]
valueOf=Order[id=17, owner=Ada, quantities=[2, 5], hasToken=true]
arrayDefault=true
arrayNice=[2, 5]
nullConcat=null
fallback=none
runtimeClass=Order
subclass=ExpressOrder[id=18, owner=Lin, quantities=[1], hasToken=false](days=2)
owner=Ada
```

`BrokenToStringAccess.java` is a compile-fail demonstration. `javac` reports `toString() in BrokenToStringAccess cannot override toString() in Object`.

Do not commit `.class` files.
