# Identifiers, keywords, and comments (Module 02 Chapter 01)

Verified on Oracle JDK 21.0.9 (`javac 21.0.9`), 2026-12-28.

```bash
javac -encoding UTF-8 IdentifiersKeywordsComments.java
java IdentifiersKeywordsComments
```

Verified output:

```text
lessonCount=1
LessonCount=2
sameSpellingDifferentCase=false
maxItems=21
doubleUnderscore=1
notAComment=// still text
localNameVar=9
recordAsLocalName=3
greekName=7
startLetterA=true
startDigit1=false
partDigit1=true
startDollar=true
startUnderscore=true
startHyphen=false
latinAEqualsGreekAlpha=false
commentsAreIgnored=ok
```

Broken files are intentional `javac` error demos:

```bash
javac BrokenKeywordName.java
javac BrokenUnderscoreName.java
javac BrokenVarTypeName.java
```

`UnicodeEscapeInComment.java` compiles and runs, but it shows a trap, not a style to copy:

```bash
javac UnicodeEscapeInComment.java
java UnicodeEscapeInComment
```

Verified trap output:

```text
escaped-newline-ran
after-escape-comment
```

Do not commit `.class` files.
