# The Object class (Module 07 Chapter 06)

```bash
javac ObjectHierarchy.java
java ObjectHierarchy
```

Expected output:

```text
-- root type --
sameObject=true
accountClass=Account
arrayClass=[I
-- default Object methods --
plainIdentity=true
plainOther=false
plainToStringStarts=true
-- broken hierarchy equals --
accountEqualsBroken=true
brokenEqualsAccount=false
-- same-class hierarchy equals --
accountsEqual=true
accountHashMatch=true
accountEqualsSavings=false
savingsEqualsAccount=false
savingsEqual=true
savingsHashMatch=true
savingsDifferentRate=false
-- toString on the hierarchy --
accountText=Account(Lin,200)
savingsText=Account(Lin,200):savings:10
objectText=Account(Lin,200):savings:10
```

Compile-fail demonstration:

- `BrokenOverrideGetClass.java` — `overridden method is final`

Do not commit `.class` files.
