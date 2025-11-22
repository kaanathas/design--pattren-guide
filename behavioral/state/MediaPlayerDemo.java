package behavioral.state;

/**
 * State Pattern - Media Player Example
 * 
 * Demonstrates state pattern for a music player with states:
 * - Stopped
 * - Playing
 * - Paused
 */

// ============================================================================
// STATE INTERFACE
// ============================================================================

/**
 * Player State interface
 */
interface PlayerState {
    void play(MediaPlayer player);

    void pause(MediaPlayer player);

    void stop(MediaPlayer player);

    void next(MediaPlayer player);

    void previous(MediaPlayer player);
}

// ============================================================================
// CONCRETE STATES
// ============================================================================

/**
 * Stopped State
 */
class StoppedState implements PlayerState {

    @Override
    public void play(MediaPlayer player) {
        System.out.println("▶️  Starting playback");
        player.startPlayback();
        player.setState(new PlayingState());
    }

    @Override
    public void pause(MediaPlayer player) {
        System.out.println("❌ Cannot pause - player is stopped");
    }

    @Override
    public void stop(MediaPlayer player) {
        System.out.println("❌ Already stopped");
    }

    @Override
    public void next(MediaPlayer player) {
        System.out.println("⏭️  Skipping to next track");
        player.nextTrack();
    }

    @Override
    public void previous(MediaPlayer player) {
        System.out.println("⏮️  Going to previous track");
        player.previousTrack();
    }
}

/**
 * Playing State
 */
class PlayingState implements PlayerState {

    @Override
    public void play(MediaPlayer player) {
        System.out.println("❌ Already playing");
    }

    @Override
    public void pause(MediaPlayer player) {
        System.out.println("⏸️  Pausing playback");
        player.pausePlayback();
        player.setState(new PausedState());
    }

    @Override
    public void stop(MediaPlayer player) {
        System.out.println("⏹️  Stopping playback");
        player.stopPlayback();
        player.setState(new StoppedState());
    }

    @Override
    public void next(MediaPlayer player) {
        System.out.println("⏭️  Skipping to next track");
        player.nextTrack();
        player.startPlayback();
    }

    @Override
    public void previous(MediaPlayer player) {
        System.out.println("⏮️  Going to previous track");
        player.previousTrack();
        player.startPlayback();
    }
}

/**
 * Paused State
 */
class PausedState implements PlayerState {

    @Override
    public void play(MediaPlayer player) {
        System.out.println("▶️  Resuming playback");
        player.resumePlayback();
        player.setState(new PlayingState());
    }

    @Override
    public void pause(MediaPlayer player) {
        System.out.println("❌ Already paused");
    }

    @Override
    public void stop(MediaPlayer player) {
        System.out.println("⏹️  Stopping playback");
        player.stopPlayback();
        player.setState(new StoppedState());
    }

    @Override
    public void next(MediaPlayer player) {
        System.out.println("⏭️  Skipping to next track");
        player.nextTrack();
        player.setState(new StoppedState());
    }

    @Override
    public void previous(MediaPlayer player) {
        System.out.println("⏮️  Going to previous track");
        player.previousTrack();
        player.setState(new StoppedState());
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Media Player - Context
 */
class MediaPlayer {
    private PlayerState state;
    private String[] playlist;
    private int currentTrack;

    public MediaPlayer(String[] playlist) {
        this.playlist = playlist;
        this.currentTrack = 0;
        this.state = new StoppedState();
        System.out.println("🎵 Media Player initialized with " + playlist.length + " tracks");
    }

    public void play() {
        state.play(this);
    }

    public void pause() {
        state.pause(this);
    }

    public void stop() {
        state.stop(this);
    }

    public void next() {
        state.next(this);
    }

    public void previous() {
        state.previous(this);
    }

    public void setState(PlayerState state) {
        this.state = state;
    }

    public void startPlayback() {
        System.out.println("   🎵 Now playing: " + getCurrentTrackName());
    }

    public void pausePlayback() {
        System.out.println("   ⏸️  Paused: " + getCurrentTrackName());
    }

    public void resumePlayback() {
        System.out.println("   ▶️  Resumed: " + getCurrentTrackName());
    }

    public void stopPlayback() {
        System.out.println("   ⏹️  Stopped");
    }

    public void nextTrack() {
        currentTrack = (currentTrack + 1) % playlist.length;
        System.out.println("   Track: " + getCurrentTrackName());
    }

    public void previousTrack() {
        currentTrack = (currentTrack - 1 + playlist.length) % playlist.length;
        System.out.println("   Track: " + getCurrentTrackName());
    }

    public String getCurrentTrackName() {
        return (currentTrack + 1) + ". " + playlist[currentTrack];
    }

    public String getStateName() {
        return state.getClass().getSimpleName();
    }

    public void printStatus() {
        System.out.println("\n📊 Player Status:");
        System.out.println("   State: " + getStateName());
        System.out.println("   Current Track: " + getCurrentTrackName());
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class MediaPlayerDemo {

    public static void main(String[] args) {
        System.out.println("=== State Pattern Demo - Media Player ===\n");

        String[] playlist = {
                "Bohemian Rhapsody - Queen",
                "Stairway to Heaven - Led Zeppelin",
                "Hotel California - Eagles",
                "Imagine - John Lennon"
        };

        MediaPlayer player = new MediaPlayer(playlist);

        // Example 1: Basic playback
        System.out.println("\n--- Example 1: Basic Playback ---\n");
        player.play();
        player.pause();
        player.play();
        player.stop();

        // Example 2: Skip tracks while playing
        System.out.println("\n--- Example 2: Skip Tracks While Playing ---\n");
        player.play();
        player.next();
        player.next();
        player.previous();
        player.stop();

        // Example 3: Invalid operations
        System.out.println("\n--- Example 3: Invalid Operations ---\n");
        player.pause(); // Cannot pause when stopped
        player.play();
        player.play(); // Already playing
        player.pause();
        player.pause(); // Already paused

        // Example 4: Skip while paused
        System.out.println("\n--- Example 4: Skip While Paused ---\n");
        player.play();
        player.pause();
        player.next();
        player.printStatus();

        // Example 5: Complete session
        System.out.println("\n--- Example 5: Complete Listening Session ---\n");

        System.out.println("🎧 Starting session...");
        player.play();
        player.printStatus();

        System.out.println("\n🎧 Skipping to next song...");
        player.next();
        player.printStatus();

        System.out.println("\n🎧 Taking a break...");
        player.pause();
        player.printStatus();

        System.out.println("\n🎧 Resuming...");
        player.play();
        player.printStatus();

        System.out.println("\n🎧 Ending session...");
        player.stop();
        player.printStatus();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The State pattern allows the media player to change");
        System.out.println("   behavior based on its state (Stopped, Playing, Paused).");
        System.out.println("   Each state handles controls differently, providing");
        System.out.println("   intuitive and state-appropriate responses!");
    }
}
