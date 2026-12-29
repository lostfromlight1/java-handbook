# Local and anonymous classes (Module 06 Chapter 08)

```bash
javac LocalClasses.java
java LocalClasses
```

Expected output:

```text
discount=800
discountAgain=400
shipping=1050
setup flat
flat=999
tally=2
capped=300
uncapped=120
store=Corner Shop
```

`BrokenCapture.java` is a compile-fail demonstration. `javac` reports `local variables referenced from an inner class must be final or effectively final`.

Do not commit `.class` files.
