# Interfaces versus abstract classes (Module 08 Chapter 08)

```bash
javac InterfacesVsAbstract.java
java InterfacesVsAbstract
```

Expected output:

```text
-- abstract class shares state --
savingsLabel=Lin:200:savings:10
checkingLabel=Ada:125:checking
-- interface shares a capability --
cardPrint=print:card:Sam:40
savingsPrint=print:Lin:200:savings:10
-- both tools together --
bothLabel=Bea:90:savings:5
bothPrint=print:Bea:90:savings:5
```

Compile-fail demonstrations:

- `BrokenExtendTwoAbstract.java` — `'{' expected` because a class may name only one superclass
- `BrokenInterfaceFieldState.java` — `cannot assign a value to static final variable cents`
- `BrokenInstantiateAbstract.java` — `Account is abstract; cannot be instantiated`

Do not commit `.class` files.
