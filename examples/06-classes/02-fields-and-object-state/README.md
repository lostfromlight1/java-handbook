# Fields and object state (Module 06 Chapter 02)

```bash
javac FieldState.java
java FieldState
```

Expected output:

```text
defaultCount=0
defaultReady=false
defaultLabelNull=true
adaStart=Ada:100
linStart=Lin:40
adaAfter=Ada:125
linStill=Lin:40
adaOwner=Ada
adaCents=125
adaAfterReject=125
```

`BrokenBlankFinal.java` is a compile-fail demonstration. `javac` reports `variable owner might not have been initialized`.

Do not commit `.class` files.
