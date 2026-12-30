# Super and constructor chaining (Module 07 Chapter 02)

```bash
javac SuperChaining.java
java SuperChaining
```

Expected output:

```text
-- explicit super --
arg
account field
Account body owner=Lin opened=account field
savings field
SavingsAccount body rate=10 kind=savings field
label=Lin:200:savings:10
superLabel=Lin:200
-- this then super --
account field
Account body owner=Ada opened=account field
savings field
SavingsAccount body rate=1 kind=savings field
SavingsAccount() resumed kind=savings field
standardRate=1
standardLabel=Ada:100:savings:1
-- implicit super --
account field
Account body owner=guest opened=account field
counterOwner=guest
-- override during construction --
constructed risky:null
```

Compile-fail demonstrations:

- `BrokenMissingSuper.java` — `constructor Account in class Account cannot be applied to given types`
- `BrokenLateSuper.java` — `call to super must be first statement in constructor`
- `BrokenSuperArgument.java` — `cannot reference start before supertype constructor has been called`

Do not commit `.class` files.
