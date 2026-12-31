# Liskov substitution (Module 07 Chapter 08)

```bash
javac SubstitutionDemo.java
java SubstitutionDemo
```

Expected output:

```text
-- good substitution --
afterDeposit=250
savingsLabel=Lin:250:savings:10
-- strengthened precondition --
strictDeposit=rejected
-- weakened postcondition --
brokenBefore=200
brokenAfter=200
brokenLabel=Sam:200:savings:10
```

Do not commit `.class` files.
