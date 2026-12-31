# Declaring and implementing interfaces (Module 08 Chapter 02)

```bash
javac DeclareImplement.java
java DeclareImplement
```

Expected output:

```text
-- implement a declared contract --
cardKind=card:Ada
cardAmount=250
currency=USD
-- interface inheritance --
auditKind=card:Lin
auditId=aud-9
asPayableAmount=80
-- abstract class as partial implementor --
pendingKind=pending:Sam
pendingAmount=40
-- sealed interface --
approved=approved:pay-17
declined=declined:limit
```

Compile-fail demonstrations:

- `BrokenNarrowImplementation.java` — `kind() in CardPayment cannot implement kind() in Payable` / `attempting to assign weaker access privileges; was public`
- `BrokenAssignInterfaceConstant.java` — `cannot assign a value to static final variable CURRENCY`
- `BrokenUnpermittedImplementor.java` — `class is not allowed to extend sealed class: Result (as it is not listed in its 'permits' clause)`
- `BrokenMissingPublicOnInterfaceMethod.java` — `AuditedCard is not abstract and does not override abstract method auditId() in AuditablePayment`
- `BrokenFinalInterface.java` — `illegal combination of modifiers: interface and final`
- `BrokenMissingSubinterfaceModifier.java` — `sealed or non-sealed modifiers expected`

Do not commit `.class` files.
