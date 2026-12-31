# Why interfaces (Module 08 Chapter 01)

```bash
javac WhyInterfaces.java
java WhyInterfaces
```

Expected output:

```text
-- contract calls --
cardKind=card:Ada
cashKind=cash:Lin
cardAmount=250
cashAmount=80
-- one method, two implementations --
cardReceipt=card:Ada:250
cashReceipt=cash:Lin:80
-- multiple implementation --
sourceReceipt=card:Sam:40
cashIsReceipt=false
cardIsPayable=true
```

Compile-fail demonstrations:

- `BrokenInstantiateInterface.java` — `Payable is abstract; cannot be instantiated`
- `BrokenMissingContract.java` — `CashPayment is not abstract and does not override abstract method amount() in Payable`
- `BrokenClassAsContract.java` — `'{' expected` because a class may name only one superclass

Do not commit `.class` files.
