# Numeric types and overflow (Module 02 Chapter 04)

Verified on Oracle JDK 21.0.9 (`javac 21.0.9`), 2026-12-28.

```bash
javac NumericTypesOverflow.java
java NumericTypesOverflow
```

Verified output:

```text
intMax=2147483647
intMaxPlusOne=-2147483648
intMinMinusOne=2147483647
millionSquaredInt=-727379968
millionSquaredLong=1000000000000
intDiv=2
negIntDiv=-2
intRem=1
doubleDiv=2.5
tenthPlusFifth=0.30000000000000004
tenthPlusFifthEq03=false
oneOverZeroDouble=Infinity
zeroOverZeroDouble=NaN
nanEqNan=false
bigDecimalSum=0.3
addExactOverflow=true
```

`IntegerDivideByZero.java` is an intentional runtime-failure demo. On the same JDK it threw:

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at IntegerDivideByZero.main(IntegerDivideByZero.java:10)
```

Do not commit `.class` files.
