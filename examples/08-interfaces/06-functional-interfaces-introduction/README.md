# Functional interfaces introduction (Module 08 Chapter 06)

```bash
javac FunctionalInterfaces.java
java FunctionalInterfaces
```

Expected output:

```text
-- named implementor --
namedAccept=true
namedReject=false
-- anonymous implementor --
anonAccept=true
anonReject=false
-- extra non-abstract members --
described=accept:250
limit=0
sameEquals=true
```

Compile-fail demonstrations:

- `BrokenTwoAbstractMethods.java` — `PaymentRule is not a functional interface` / `multiple non-overriding abstract methods found in interface PaymentRule`
- `BrokenNoAbstractMethod.java` — `MarkerRule is not a functional interface` / `no abstract method found in interface MarkerRule`
- `BrokenAnonymousMissingMethod.java` — `is not abstract and does not override abstract method accept(int)`

Do not commit `.class` files.
