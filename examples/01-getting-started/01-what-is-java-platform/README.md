# Example: WhatIsJavaPlatform

Prints Java SE specification version, runtime version, VM name, vendor, and OS name.

```bash
javac WhatIsJavaPlatform.java
java WhatIsJavaPlatform
```

**Verified** on Oracle JDK 21.0.9 (`javac 21.0.9`), 2026-12-28:

```text
java.specification.version=21
java.version=21.0.9
java.vm.name=Java HotSpot(TM) 64-Bit Server VM
java.vendor=Oracle Corporation
os.name=Windows 11
Runtime.version=21.0.9+7-LTS-338
```

`java WhatIsJavaPlatform handbook` also printed `firstArg=handbook`.
