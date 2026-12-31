# Marker interfaces (Module 08 Chapter 07)

```bash
javac MarkerInterfaces.java
java MarkerInterfaces
```

Expected output:

```text
-- instanceof on a marker --
cardAudited=true
cashAudited=false
-- marker checked before extra handling --
cardAudit=audited:card:Ada:250
cashAudit=plain:cash:Lin
```

Compile-fail demonstrations:

- `BrokenMarkerMethodCall.java` — `cannot find symbol` / `method amount()` on `Audited`
- `BrokenInstantiateMarker.java` — `Audited is abstract; cannot be instantiated`

Do not commit `.class` files.
