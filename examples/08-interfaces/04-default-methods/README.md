# Default methods (Module 08 Chapter 04)

```bash
javac DefaultMethods.java
java DefaultMethods
```

Expected output:

```text
-- inherited default --
cardReceipt=card:Ada:250
-- class override --
cashReceipt=cash-receipt:Lin:80
-- more specific interface --
auditedReceipt=audit:card:Sam:40
-- class wins over default --
describedReceipt=class-receipt
-- Interface.super --
chosenReceipt=left
```

Compile-fail demonstrations:

- `BrokenUnresolvedDefault.java` — `class ChosenCard inherits unrelated defaults for receipt() from types LeftReceipt and RightReceipt`
- `BrokenDefaultEquals.java` — `default method equals in interface Payable overrides a member of java.lang.Object`
- `BrokenDefaultWithoutBody.java` — `missing method body, or declare abstract`

Do not commit `.class` files.
