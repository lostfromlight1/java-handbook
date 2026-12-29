# Literals and variables (Module 02 Chapter 03)

Verified on Oracle JDK 21.0.9 (`javac 21.0.9`), 2026-12-28.

```bash
javac LiteralsAndVariables.java
java LiteralsAndVariables
```

Verified output:

```text
decimal=42
hex=255
binary=10
octal=8
grouped=1000000
big=3000000000
ordinary=3.14
single=3.14
scientific=1000.0
letter=J
newlineIsChar=true
ready=true
label=Java
blockStart
line-one
line-two
blockEnd
later=7
defaultCount=0
defaultReady=false
defaultLetterCode=0
defaultLabelIsNull=true
```

Broken files are intentional `javac` error demos:

```bash
javac BrokenOctalEight.java
javac BrokenTrailingUnderscore.java
javac BrokenUninitializedLocal.java
```

Do not commit `.class` files.
