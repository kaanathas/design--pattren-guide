package structural.facade;

/**
 * Facade Pattern - Home Theater Example
 * 
 * The Facade pattern provides a simplified interface to a complex subsystem.
 * It doesn't hide the subsystem, just provides a convenient way to access it.
 * 
 * In this example:
 * - Subsystems: Amplifier, DVDPlayer, Projector, Lights, Screen, etc.
 * - Facade: HomeTheaterFacade (simplifies watching movies)
 */

// ============================================================================
// SUBSYSTEM CLASSES
// ============================================================================

/**
 * Subsystem 1 - Amplifier
 */
class Amplifier {
    private String description;

    public Amplifier(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println("🔊 " + description + " on");
    }

    public void off() {
        System.out.println("🔊 " + description + " off");
    }

    public void setVolume(int level) {
        System.out.println("🔊 " + description + " setting volume to " + level);
    }

    public void setSurroundSound() {
        System.out.println("🔊 " + description + " surround sound on (5.1 channels)");
    }
}

/**
 * Subsystem 2 - DVD Player
 */
class DVDPlayer {
    private String description;

    public DVDPlayer(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println("📀 " + description + " on");
    }

    public void off() {
        System.out.println("📀 " + description + " off");
    }

    public void play(String movie) {
        System.out.println("📀 " + description + " playing \"" + movie + "\"");
    }

    public void stop() {
        System.out.println("📀 " + description + " stopped");
    }

    public void eject() {
        System.out.println("📀 " + description + " eject");
    }
}

/**
 * Subsystem 3 - Projector
 */
class Projector {
    private String description;

    public Projector(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println("📽️  " + description + " on");
    }

    public void off() {
        System.out.println("📽️  " + description + " off");
    }

    public void wideScreenMode() {
        System.out.println("📽️  " + description + " in widescreen mode (16:9)");
    }
}

/**
 * Subsystem 4 - Theater Lights
 */
class TheaterLights {
    private String description;

    public TheaterLights(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println("💡 " + description + " on");
    }

    public void off() {
        System.out.println("💡 " + description + " off");
    }

    public void dim(int level) {
        System.out.println("💡 " + description + " dimming to " + level + "%");
    }
}

/**
 * Subsystem 5 - Screen
 */
class Screen {
    private String description;

    public Screen(String description) {
        this.description = description;
    }

    public void down() {
        System.out.println("🎬 " + description + " going down");
    }

    public void up() {
        System.out.println("🎬 " + description + " going up");
    }
}

/**
 * Subsystem 6 - Popcorn Maker
 */
class PopcornMaker {
    private String description;

    public PopcornMaker(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println("🍿 " + description + " on");
    }

    public void off() {
        System.out.println("🍿 " + description + " off");
    }

    public void pop() {
        System.out.println("🍿 " + description + " popping popcorn!");
    }
}

// ============================================================================
// FACADE
// ============================================================================

/**
 * Facade - Simplifies the home theater system
 */
class HomeTheaterFacade {
    private Amplifier amp;
    private DVDPlayer dvd;
    private Projector projector;
    private TheaterLights lights;
    private Screen screen;
    private PopcornMaker popcorn;

    public HomeTheaterFacade(
            Amplifier amp,
            DVDPlayer dvd,
            Projector projector,
            TheaterLights lights,
            Screen screen,
            PopcornMaker popcorn) {
        this.amp = amp;
        this.dvd = dvd;
        this.projector = projector;
        this.lights = lights;
        this.screen = screen;
        this.popcorn = popcorn;
    }

    public void watchMovie(String movie) {
        System.out.println("\n🎥 Get ready to watch a movie...\n");

        popcorn.on();
        popcorn.pop();
        lights.dim(10);
        screen.down();
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setSurroundSound();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);

        System.out.println("\n✅ Movie started! Enjoy!\n");
    }

    public void endMovie() {
        System.out.println("\n🛑 Shutting down movie theater...\n");

        popcorn.off();
        lights.on();
        screen.up();
        projector.off();
        amp.off();
        dvd.stop();
        dvd.eject();
        dvd.off();

        System.out.println("\n✅ Movie theater is shut down!\n");
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing Facade Pattern in action
 */
public class HomeTheaterDemo {

    public static void main(String[] args) {
        System.out.println("=== Facade Pattern Demo - Home Theater ===\n");

        // Create subsystem components
        Amplifier amp = new Amplifier("Top-O-Line Amplifier");
        DVDPlayer dvd = new DVDPlayer("Top-O-Line DVD Player");
        Projector projector = new Projector("Top-O-Line Projector");
        TheaterLights lights = new TheaterLights("Theater Ceiling Lights");
        Screen screen = new Screen("Theater Screen");
        PopcornMaker popcorn = new PopcornMaker("Popcorn Maker");

        // Create facade
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
                amp, dvd, projector, lights, screen, popcorn);

        // Example 1: Watch a movie (simplified!)
        System.out.println("--- Example 1: Movie Night ---");
        homeTheater.watchMovie("The Matrix");

        // Simulate watching...
        System.out.println("🎬 Watching the movie...\n");

        // End the movie
        homeTheater.endMovie();

        // Example 2: Another movie
        System.out.println("--- Example 2: Another Movie ---");
        homeTheater.watchMovie("Inception");

        System.out.println("🎬 Watching the movie...\n");

        homeTheater.endMovie();

        // Example 3: Manual control (still possible!)
        System.out.println("--- Example 3: Manual Control ---");
        System.out.println("💡 You can still control components individually:\n");

        lights.on();
        lights.dim(50);
        amp.on();
        amp.setVolume(3);

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Without Facade: Need to control 6+ components manually");
        System.out.println("   With Facade: Just call watchMovie() - one simple method!");
        System.out.println("   The facade doesn't hide the subsystems - you can still");
        System.out.println("   access them directly if needed for advanced control.");
    }
}
