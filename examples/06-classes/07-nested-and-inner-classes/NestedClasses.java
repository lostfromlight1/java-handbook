/**
 * Static nested and inner classes for Module 06 Chapter 07.
 *
 * A static nested class is grouped inside another class but stands
 * on its own. An inner class object is tied to one outer object,
 * called its enclosing instance.
 *
 * Compile and run:
 *   javac NestedClasses.java
 *   java NestedClasses
 *
 * Target: Java 21.
 */
public class NestedClasses {

    public static void main(String[] args) {
        // A static nested class needs no Playlist object.
        Playlist.Song intro = new Playlist.Song("Intro", 60);
        Playlist.Song theme = new Playlist.Song("Theme", 180);
        System.out.println("song=" + theme.describe());

        // Two playlists. Each cursor created from one of them will
        // be bound to that specific playlist.
        Playlist morning = new Playlist("morning");
        morning.add(intro);
        morning.add(theme);
        Playlist night = new Playlist("night");
        night.add(new Playlist.Song("Lullaby", 120));

        // The usual way: the outer object creates its own inner object.
        Playlist.Cursor cursor = morning.cursor();
        System.out.println("first=" + cursor.next());
        System.out.println("second=" + cursor.next());

        // The qualified form chooses the enclosing instance explicitly.
        Playlist.Cursor nightCursor = night.new Cursor();
        System.out.println("night=" + nightCursor.next());

        // Qualified this reaches the outer object's label when the
        // inner class has a field of the same name.
        System.out.println("names=" + nightCursor.names());
    }
}

// Enclosing class that owns a small array of songs.
class Playlist {
    // Shared constant that the static nested class can read.
    private static final int LONG_SONG_SECONDS = 150;

    // Per-playlist state.
    private final String label;
    private final Song[] songs = new Song[4];
    private int size;

    // Stores the playlist name.
    Playlist(String label) {
        this.label = label;
    }

    // Appends a song while space remains.
    void add(Song song) {
        if (size < songs.length) {
            songs[size] = song;
            size = size + 1;
        }
    }

    // Inside an instance method, new Cursor() implicitly uses
    // this playlist as the enclosing instance.
    Cursor cursor() {
        return new Cursor();
    }

    // Static nested class. Song is related to Playlist conceptually
    // but does not belong to any one playlist object.
    static class Song {
        // Song's own state.
        private final String title;
        private final int seconds;

        // Builds an independent song.
        Song(String title, int seconds) {
            this.title = title;
            this.seconds = seconds;
        }

        // Nested classes can use the outer class's private members.
        // Only static ones are reachable directly from here.
        String describe() {
            if (seconds >= LONG_SONG_SECONDS) {
                return title + " (long)";
            }
            return title;
        }
    }

    // Inner member class. Every Cursor has an enclosing Playlist
    // and can use that playlist's instance fields directly.
    class Cursor {
        // This field shadows Playlist.label within Cursor, so the
        // simple name label here refers to Cursor's field.
        private final String label = "cursor";

        // Position of this walk through the playlist.
        private int index;

        // Advances and returns a description of the current song.
        // songs and size are fields of the enclosing Playlist.
        String next() {
            if (index >= size) {
                return "end";
            }
            Song song = songs[index];
            index = index + 1;
            // Song's private field is reachable because every class
            // nested in one top-level class shares private access.
            return song.title;
        }

        // this.label is Cursor's field. Playlist.this.label is the
        // enclosing playlist's field.
        String names() {
            return this.label + " of " + Playlist.this.label;
        }
    }
}
