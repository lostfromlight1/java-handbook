# Extends and subclassing (Module 07 Chapter 01)

```bash
javac Subclassing.java
java Subclassing
```

Expected output:

```text
owner=Lin
balance=200
rate=10
afterDeposit=250
afterInterest=275
asAccountBalance=275
sameObject=true
castRate=10
checkingIsSavings=false
savingsIsAccount=true
premiumRate=5
bonus=20
premiumBalance=1000
```

Compile-fail demonstrations:

- `BrokenMultipleExtends.java` — `'{' expected`
- `BrokenPrivateMember.java` — `cents has private access in Account`
- `BrokenExtendFinal.java` — `cannot inherit from final Token`
- `BrokenCyclicInheritance.java` — `cyclic inheritance involving A`

Do not commit `.class` files.
