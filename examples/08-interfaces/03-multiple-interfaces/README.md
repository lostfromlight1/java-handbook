# Multiple interfaces (Module 08 Chapter 03)

```bash
javac MultipleInterfaces.java
java MultipleInterfaces
```

Expected output:

```text
-- two contracts, one class --
payableKind=card:Ada
receipt=card:Ada:250
-- one method, two contracts --
namedKind=card:Ada
sameKind=true
-- extends plus implements --
superKind=card:Lin
auditId=aud-9
auditedReceipt=card:Lin:80
-- interface extending two interfaces --
completeAmount=80
completeAudit=aud-9
```

Compile-fail demonstrations:

- `BrokenConflictingReturns.java` — `kind() in CardPayment cannot implement kind() in Coded` / `return type String is not compatible with int`
- `BrokenDefaultConflict.java` — `class CardPayment inherits unrelated defaults for label() from types Left and Right`
- `BrokenSecondExtends.java` — `'{' expected` because a class may name only one superclass

Do not commit `.class` files.
