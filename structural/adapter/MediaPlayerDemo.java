package structural.adapter;

/**
 * Adapter Pattern - Media Player Example
 * 
 * The Adapter pattern allows incompatible interfaces to work together.
 * It acts as a bridge between two incompatible interfaces.
 * 
 * In this example:
 * - Target: MediaPlayer (what client expects)
 * - Adaptee: AdvancedMediaPlayer (existing incompatible interface)
 * - Adapter: MediaAdapter (makes them work together)
 */

// ============================================================================
// TARGET INTERFACE
// ============================================================================

/**
 * Target interface - What the client expects
 */
interface MediaPlayer {
    void play(String audioType, String fileName);
}

// ============================================================================
// ADAPTEE INTERFACE
// ============================================================================

/**
 * Adaptee interface - Existing incompatible interface
 */
interface AdvancedMediaPlayer {
    void playVlc(String fileName);

    void playMp4(String fileName);
}

// ============================================================================
// CONCRETE ADAPTEES
// ============================================================================

/**
 * Concrete Adaptee 1 - VLC Player
 */
class VlcPlayer implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        System.out.println("🎬 Playing VLC file: " + fileName);
    }

    @Override
    public void playMp4(String fileName) {
        // Do nothing - VLC player doesn't support MP4 in this implementation
    }
}

/**
 * Concrete Adaptee 2 - MP4 Player
 */
class Mp4Player implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        // Do nothing - MP4 player doesn't support VLC
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("🎥 Playing MP4 file: " + fileName);
    }
}

// ============================================================================
// ADAPTER
// ============================================================================

/**
 * Adapter - Converts AdvancedMediaPlayer interface to MediaPlayer interface
 */
class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedPlayer;

    public MediaAdapter(String audioType) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedPlayer = new VlcPlayer();
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedPlayer = new Mp4Player();
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedPlayer.playVlc(fileName);
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedPlayer.playMp4(fileName);
        }
    }
}

// ============================================================================
// CONCRETE TARGET
// ============================================================================

/**
 * Concrete implementation of Target interface
 */
class AudioPlayer implements MediaPlayer {
    private MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        // Built-in support for MP3
        if (audioType.equalsIgnoreCase("mp3")) {
            System.out.println("🎵 Playing MP3 file: " + fileName);
        }
        // Use adapter for other formats
        else if (audioType.equalsIgnoreCase("vlc") ||
                audioType.equalsIgnoreCase("mp4")) {
            mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } else {
            System.out.println("❌ Invalid media type: " + audioType +
                    ". Format not supported.");
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing Adapter Pattern in action
 */
public class MediaPlayerDemo {

    public static void main(String[] args) {
        System.out.println("=== Adapter Pattern Demo - Media Player ===\n");
        System.out.println("🎧 Universal Media Player\n");

        AudioPlayer audioPlayer = new AudioPlayer();

        // Example 1: Playing MP3 (native support)
        System.out.println("--- Example 1: Native Format (MP3) ---");
        audioPlayer.play("mp3", "song.mp3");

        // Example 2: Playing VLC (using adapter)
        System.out.println("\n--- Example 2: Adapted Format (VLC) ---");
        audioPlayer.play("vlc", "movie.vlc");

        // Example 3: Playing MP4 (using adapter)
        System.out.println("\n--- Example 3: Adapted Format (MP4) ---");
        audioPlayer.play("mp4", "video.mp4");

        // Example 4: Unsupported format
        System.out.println("\n--- Example 4: Unsupported Format ---");
        audioPlayer.play("avi", "clip.avi");

        // Example 5: Multiple files
        System.out.println("\n--- Example 5: Playing Playlist ---");
        String[][] playlist = {
                { "mp3", "track1.mp3" },
                { "mp4", "music_video.mp4" },
                { "vlc", "concert.vlc" },
                { "mp3", "track2.mp3" },
                { "wav", "sound.wav" }
        };

        for (int i = 0; i < playlist.length; i++) {
            System.out.println("\n▶️  Track " + (i + 1) + ":");
            audioPlayer.play(playlist[i][0], playlist[i][1]);
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Adapter pattern allows AudioPlayer to play formats");
        System.out.println("   it doesn't natively support by adapting AdvancedMediaPlayer");
        System.out.println("   interface to MediaPlayer interface. The client (AudioPlayer)");
        System.out.println("   doesn't need to know about the adaptation happening!");
    }
}
