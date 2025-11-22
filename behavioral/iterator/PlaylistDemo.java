package behavioral.iterator;

/**
 * Iterator Pattern - Music Playlist Example
 * 
 * Demonstrates different playlist iteration modes:
 * - Sequential
 * - Shuffle
 * - Repeat
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// ============================================================================
// DATA MODEL
// ============================================================================

/**
 * Song class
 */
class Song {
    private String title;
    private String artist;
    private int duration; // in seconds

    public Song(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDuration() {
        return duration;
    }

    public String getFormattedDuration() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + artist + " [" + getFormattedDuration() + "]";
    }
}

// ============================================================================
// ITERATOR INTERFACE
// ============================================================================

/**
 * Song Iterator interface
 */
interface SongIterator {
    boolean hasNext();

    Song next();

    Song current();

    void reset();
}

// ============================================================================
// CONCRETE ITERATORS
// ============================================================================

/**
 * Sequential Iterator
 */
class SequentialIterator implements SongIterator {
    private List<Song> songs;
    private int position;

    public SequentialIterator(List<Song> songs) {
        this.songs = songs;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < songs.size();
    }

    @Override
    public Song next() {
        return songs.get(position++);
    }

    @Override
    public Song current() {
        return position > 0 ? songs.get(position - 1) : null;
    }

    @Override
    public void reset() {
        position = 0;
    }
}

/**
 * Shuffle Iterator
 */
class ShuffleIterator implements SongIterator {
    private List<Song> shuffledSongs;
    private int position;

    public ShuffleIterator(List<Song> songs) {
        this.shuffledSongs = new ArrayList<>(songs);
        Collections.shuffle(this.shuffledSongs);
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < shuffledSongs.size();
    }

    @Override
    public Song next() {
        return shuffledSongs.get(position++);
    }

    @Override
    public Song current() {
        return position > 0 ? shuffledSongs.get(position - 1) : null;
    }

    @Override
    public void reset() {
        position = 0;
        Collections.shuffle(shuffledSongs); // Reshuffle
    }
}

/**
 * Repeat Iterator (repeats the playlist)
 */
class RepeatIterator implements SongIterator {
    private List<Song> songs;
    private int position;
    private int playCount;

    public RepeatIterator(List<Song> songs) {
        this.songs = songs;
        this.position = 0;
        this.playCount = 0;
    }

    @Override
    public boolean hasNext() {
        return true; // Always has next in repeat mode
    }

    @Override
    public Song next() {
        if (position >= songs.size()) {
            position = 0;
            playCount++;
        }
        return songs.get(position++);
    }

    @Override
    public Song current() {
        int currentPos = position > 0 ? position - 1 : songs.size() - 1;
        return songs.get(currentPos);
    }

    @Override
    public void reset() {
        position = 0;
        playCount = 0;
    }

    public int getPlayCount() {
        return playCount;
    }
}

// ============================================================================
// AGGREGATE
// ============================================================================

/**
 * Playlist
 */
class Playlist {
    private String name;
    private List<Song> songs;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
        System.out.println("➕ Added: " + song);
    }

    public SongIterator createSequentialIterator() {
        return new SequentialIterator(songs);
    }

    public SongIterator createShuffleIterator() {
        return new ShuffleIterator(songs);
    }

    public SongIterator createRepeatIterator() {
        return new RepeatIterator(songs);
    }

    public String getName() {
        return name;
    }

    public int getSongCount() {
        return songs.size();
    }

    public int getTotalDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.getDuration();
        }
        return total;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class PlaylistDemo {

    public static void main(String[] args) {
        System.out.println("=== Iterator Pattern Demo - Music Playlist ===\n");

        // Create playlist
        Playlist playlist = new Playlist("My Favorites");

        System.out.println("--- Building Playlist ---\n");
        playlist.addSong(new Song("Bohemian Rhapsody", "Queen", 354));
        playlist.addSong(new Song("Stairway to Heaven", "Led Zeppelin", 482));
        playlist.addSong(new Song("Hotel California", "Eagles", 391));
        playlist.addSong(new Song("Imagine", "John Lennon", 183));
        playlist.addSong(new Song("Sweet Child O' Mine", "Guns N' Roses", 356));

        System.out.println("\n📊 Playlist: " + playlist.getName());
        System.out.println("   Songs: " + playlist.getSongCount());
        System.out.println("   Total Duration: " + (playlist.getTotalDuration() / 60) + " minutes");

        // Example 1: Sequential playback
        System.out.println("\n--- Example 1: Sequential Playback ---\n");
        System.out.println("▶️  Playing in order:");
        SongIterator sequential = playlist.createSequentialIterator();
        int track = 1;
        while (sequential.hasNext()) {
            System.out.println("   Track " + track + ": " + sequential.next());
            track++;
        }

        // Example 2: Shuffle mode
        System.out.println("\n--- Example 2: Shuffle Mode ---\n");
        System.out.println("🔀 Playing shuffled:");
        SongIterator shuffle = playlist.createShuffleIterator();
        track = 1;
        while (shuffle.hasNext()) {
            System.out.println("   Track " + track + ": " + shuffle.next());
            track++;
        }

        // Example 3: Repeat mode (limited plays)
        System.out.println("\n--- Example 3: Repeat Mode (2 cycles) ---\n");
        System.out.println("🔁 Playing on repeat:");
        RepeatIterator repeat = (RepeatIterator) playlist.createRepeatIterator();
        track = 1;
        int maxPlays = playlist.getSongCount() * 2; // 2 full cycles
        int plays = 0;

        while (repeat.hasNext() && plays < maxPlays) {
            Song song = repeat.next();
            System.out.println("   Track " + track + ": " + song +
                    " [Cycle " + (repeat.getPlayCount() + 1) + "]");
            track++;
            plays++;
        }

        // Example 4: Play first 3 songs
        System.out.println("\n--- Example 4: Play First 3 Songs ---\n");
        SongIterator preview = playlist.createSequentialIterator();
        track = 1;
        while (preview.hasNext() && track <= 3) {
            System.out.println("   🎵 " + preview.next());
            track++;
        }

        // Example 5: Reset and replay
        System.out.println("\n--- Example 5: Reset and Replay ---\n");
        SongIterator resetDemo = playlist.createSequentialIterator();

        System.out.println("▶️  First play (2 songs):");
        for (int i = 0; i < 2 && resetDemo.hasNext(); i++) {
            System.out.println("   " + resetDemo.next());
        }

        System.out.println("\n🔄 Resetting playlist...\n");
        resetDemo.reset();

        System.out.println("▶️  After reset (3 songs):");
        for (int i = 0; i < 3 && resetDemo.hasNext(); i++) {
            System.out.println("   " + resetDemo.next());
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Iterator pattern allows different playback modes");
        System.out.println("   (sequential, shuffle, repeat) for the same playlist");
        System.out.println("   without exposing the internal song list. Each iterator");
        System.out.println("   provides a different traversal strategy!");
    }
}
