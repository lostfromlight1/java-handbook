# Sealed classes introduction (Module 07 Chapter 09)

```bash
javac SealedAccounts.java
java SealedAccounts
```

Expected output:

```text
-- closed kinds --
savingsKind=savings:10
checkingKind=checking
savingsLabel=Lin:200:savings:10
checkingLabel=Ada:125:checking
-- non-sealed branch --
extraKind=extra
extraLabel=Sam:50:extra
```

Compile-fail demonstrations:

- `BrokenUnpermittedSubclass.java` — `class is not allowed to extend sealed class: Account (as it is not listed in its 'permits' clause)`
- `BrokenMissingSubclassModifier.java` — `sealed, non-sealed or final modifiers expected`
- `BrokenPermitsWithoutSealed.java` — `invalid permits clause`
- `BrokenNonSealedWithoutSealedParent.java` — `non-sealed modifier not allowed here`

Do not commit `.class` files.
