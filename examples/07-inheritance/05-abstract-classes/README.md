# Abstract classes (Module 07 Chapter 05)

```bash
javac AbstractAccounts.java
java AbstractAccounts
```

Expected output:

```text
-- concrete subclasses --
savingsKind=savings:10
checkingKind=checking
savingsLabel=Lin:200:savings:10
checkingLabel=Ada:125:checking
-- template method --
savingsStatement=statement:savings:10:Lin:200:savings:10
checkingStatement=statement:checking:Ada:125:checking
-- abstract subclass --
vipKind=vip
vipLabel=Sam:1000:vip:fee:5
vipStatement=statement:vip:Sam:1000:vip:fee:5
```

Compile-fail demonstrations:

- `BrokenInstantiateAbstract.java` — `Account is abstract; cannot be instantiated`
- `BrokenMissingImplementation.java` — `SavingsAccount is not abstract and does not override abstract method kind() in Account`
- `BrokenAbstractInConcrete.java` — `Account is not abstract and does not override abstract method kind() in Account`
- `BrokenAbstractPrivate.java` — `illegal combination of modifiers: abstract and private`
- `BrokenAbstractFinal.java` — `illegal combination of modifiers: abstract and final`
- `BrokenAbstractStatic.java` — `illegal combination of modifiers: abstract and static`
- `BrokenSuperAbstract.java` — `abstract method kind() in Account cannot be accessed directly`

Do not commit `.class` files.
