# Overriding versus overloading (Module 07 Chapter 03)

```bash
javac OverrideRules.java
java OverrideRules
```

Expected output:

```text
-- override --
plainLabel=Ada:125
savingsLabel=Lin:200:savings:10
accountCall=Lin:200
castKeepsOverride=Lin:200:savings:10
-- overload and override --
plainPrefixed=acct:Ada:125
savingsPrefixed=acct:Lin:200:savings:10
savingsRateLabel=Lin:200:savings:10
-- accidental overload --
almostAsAccount=Bea:50
almostInt=almost:1
-- static hiding --
accountGreeting=account-desk
savingsGreeting=savings-desk
-- field hiding --
accountTag=account
savingsTag=savings
superTag=account
-- private is not overridden --
stamped=account-stamp:Lin:200:savings:10
savingsStamp=savings-stamp
-- covariant return --
copyLabel=Lin:200:savings:10
savingsCopyRate=10
```

Compile-fail demonstrations:

- `BrokenOverrideAnnotation.java` — `method does not override or implement a method from a supertype`
- `BrokenNarrowAccess.java` — `attempting to assign weaker access privileges; was public`
- `BrokenCheckedThrows.java` — `overridden method does not throw Exception`
- `BrokenReturnType.java` — `return type String is not compatible with Account`
- `BrokenStaticInstanceMix.java` — `overriding method is static`
- `BrokenFinalOverride.java` — `overridden method is final`
- `bank/Account.java` and `branch/BrokenPackageOverride.java` — `method does not override or implement a method from a supertype`

Do not commit `.class` files.
