# API design with interfaces (Module 08 Chapter 09)

```bash
javac -d "$TMPDIR/java-handbook-m08-ch09" ApiDesign.java
java -cp "$TMPDIR/java-handbook-m08-ch09" ApiDesign
```

On Windows PowerShell, use a temp folder outside the repository:

```powershell
javac -d "$env:TEMP\java-handbook-m08-ch09" ApiDesign.java
java -cp "$env:TEMP\java-handbook-m08-ch09" ApiDesign
```

Verified on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-31. The compile used `javac -d` to a temp directory outside the repo. The run used `java -cp` that temp directory.

Expected output:

```text
-- small interfaces --
item:card
price:250
-- interface return type --
viewLine=receipt:card:250
-- production mailer --
mailed=bought:card:250
liveResult=ok:bought:card:250
-- testing seam with a fake --
fakeResult=ok:bought:card:250
fakeLast=bought:card:250
fakeCount=1
check=passed
-- no seam --
mailed=bought:card:250
tightResult=ok:bought:card:250
```

Compile-fail demonstrations (same JDK, `javac -d` to a temp directory):

- `BrokenFatInterface.java` — `PriceOnly is not abstract and does not override abstract method issue() in ShopDesk`
- `BrokenReturnTypeOverload.java` — `method count() is already defined in interface Desk`
- `BrokenCallerConcreteReturn.java` — `cannot find symbol` for `paperStock()` on `ReceiptView`
- `BrokenIncompatibleReturn.java` — `issue() in TextDesk cannot implement issue() in ReceiptDesk` and `return type String is not compatible with ReceiptView`
- `BrokenFakeMissingSend.java` — `RecordingMailer is not abstract and does not override abstract method send(String) in Mailer`

Do not commit `.class` files.
