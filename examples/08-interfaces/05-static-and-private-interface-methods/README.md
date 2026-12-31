# Static and private interface methods (Module 08 Chapter 05)

```bash
javac StaticPrivateMethods.java
java StaticPrivateMethods
```

Expected output:

```text
-- static helper --
cardKind=card:Ada
cardReceipt=card:Ada:250:USD
currency=USD
-- default uses private helper --
cashReceipt=cash:Lin:80:USD
cashAudit=audit:cash:Lin:80:USD
```

Compile-fail demonstrations:

- `BrokenCallStaticOnInstance.java` — `illegal static interface method call` / `the receiver expression should be replaced with the type qualifier 'Payable'`
- `BrokenCallPrivateHelper.java` — `cannot find symbol` / `method format(String,int)` in `CardPayment`
- `BrokenPrivateWithoutBody.java` — `missing method body, or declare abstract`

Do not commit `.class` files.
