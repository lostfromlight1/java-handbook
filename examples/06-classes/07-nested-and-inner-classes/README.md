# Nested and inner classes (Module 06 Chapter 07)

```bash
javac NestedClasses.java
java NestedClasses
```

Expected output:

```text
song=Theme (long)
first=Intro
second=Theme
night=Lullaby
names=cursor of night
```

`javac` also writes `Playlist$Song.class` and `Playlist$Cursor.class` beside `Playlist.class`.

`BrokenInnerFromStatic.java` is a compile-fail demonstration. `javac` reports `non-static variable this cannot be referenced from a static context`.

Do not commit `.class` files.
