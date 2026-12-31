# Final classes and methods (Module 07 Chapter 04)

```bash
javac FinalExtension.java
java FinalExtension
```

Expected output:

```text
-- open class, mixed methods --
plainId=Ada#125
savingsId=Lin#200
plainLabel=Ada:125
savingsLabel=Lin:200:savings:10
plainStatement=statement:Ada:125
savingsStatement=statement:Lin:200:savings:10
-- final class --
token=pay-17
tokenText=ClosedToken(pay-17)
```

Compile-fail demonstrations:

- `BrokenExtendFinalClass.java` — `cannot inherit from final ClosedToken`
- `BrokenOverrideFinalMethod.java` — `overridden method is final`
- `BrokenHideFinalStatic.java` — `overridden method is static,final`
- `BrokenFinalAndAbstract.java` — `illegal combination of modifiers: abstract and final`
- `BrokenExtendString.java` — `cannot inherit from final String`

Do not commit `.class` files.
