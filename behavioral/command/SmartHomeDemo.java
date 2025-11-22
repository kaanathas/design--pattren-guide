package behavioral.command;

/**
 * Command Pattern - Smart Home Automation Example
 * 
 * Demonstrates Command pattern with macro commands (composite commands)
 * for home automation scenarios.
 * 
 * Note: This demo uses SmartLight instead of Light to avoid conflicts
 * with the Light class in RemoteControlDemo.
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================================
// COMMAND INTERFACE
// ============================================================================

/**
 * Command interface
 */
interface SmartHomeCommand {
    void execute();

    void undo();

    String getDescription();
}

// ============================================================================
// RECEIVERS
// ============================================================================

/**
 * Receiver - Smart Light
 */
class SmartLight {
    private String location;

    public SmartLight(String location) {
        this.location = location;
    }

    public void on() {
        System.out.println("💡 " + location + " light is ON");
    }

    public void off() {
        System.out.println("💡 " + location + " light is OFF");
    }
}

/**
 * Receiver - Thermostat
 */
class SmartThermostat {
    private int temperature;

    public SmartThermostat() {
        this.temperature = 20; // Default 20°C
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("🌡️  Thermostat set to " + temp + "°C");
    }

    public int getTemperature() {
        return temperature;
    }
}

/**
 * Receiver - Security System
 */
class SmartSecuritySystem {
    public void arm() {
        System.out.println("🔒 Security system ARMED");
    }

    public void disarm() {
        System.out.println("🔓 Security system DISARMED");
    }
}

/**
 * Receiver - Music System
 */
class SmartMusicSystem {
    public void play(String playlist) {
        System.out.println("🎵 Playing: " + playlist);
    }

    public void stop() {
        System.out.println("🎵 Music stopped");
    }
}

/**
 * Receiver - Coffee Maker
 */
class SmartCoffeeMaker {
    public void brew() {
        System.out.println("☕ Brewing coffee...");
    }

    public void stop() {
        System.out.println("☕ Coffee maker stopped");
    }
}

// ============================================================================
// CONCRETE COMMANDS
// ============================================================================

/**
 * Command - Light On
 */
class SmartLightOnCommand implements SmartHomeCommand {
    private SmartLight light;

    public SmartLightOnCommand(SmartLight light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }

    @Override
    public String getDescription() {
        return "Turn light on";
    }
}

/**
 * Command - Light Off
 */
class SmartLightOffCommand implements SmartHomeCommand {
    private SmartLight light;

    public SmartLightOffCommand(SmartLight light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }

    @Override
    public void undo() {
        light.on();
    }

    @Override
    public String getDescription() {
        return "Turn light off";
    }
}

/**
 * Command - Set Temperature
 */
class SmartSetTemperatureCommand implements SmartHomeCommand {
    private SmartThermostat thermostat;
    private int newTemp;
    private int previousTemp;

    public SmartSetTemperatureCommand(SmartThermostat thermostat, int temp) {
        this.thermostat = thermostat;
        this.newTemp = temp;
    }

    @Override
    public void execute() {
        previousTemp = thermostat.getTemperature();
        thermostat.setTemperature(newTemp);
    }

    @Override
    public void undo() {
        thermostat.setTemperature(previousTemp);
    }

    @Override
    public String getDescription() {
        return "Set temperature to " + newTemp + "°C";
    }
}

/**
 * Command - Arm Security
 */
class SmartArmSecurityCommand implements SmartHomeCommand {
    private SmartSecuritySystem security;

    public SmartArmSecurityCommand(SmartSecuritySystem security) {
        this.security = security;
    }

    @Override
    public void execute() {
        security.arm();
    }

    @Override
    public void undo() {
        security.disarm();
    }

    @Override
    public String getDescription() {
        return "Arm security system";
    }
}

/**
 * Command - Disarm Security
 */
class SmartDisarmSecurityCommand implements SmartHomeCommand {
    private SmartSecuritySystem security;

    public SmartDisarmSecurityCommand(SmartSecuritySystem security) {
        this.security = security;
    }

    @Override
    public void execute() {
        security.disarm();
    }

    @Override
    public void undo() {
        security.arm();
    }

    @Override
    public String getDescription() {
        return "Disarm security system";
    }
}

/**
 * Command - Play Music
 */
class SmartPlayMusicCommand implements SmartHomeCommand {
    private SmartMusicSystem music;
    private String playlist;

    public SmartPlayMusicCommand(SmartMusicSystem music, String playlist) {
        this.music = music;
        this.playlist = playlist;
    }

    @Override
    public void execute() {
        music.play(playlist);
    }

    @Override
    public void undo() {
        music.stop();
    }

    @Override
    public String getDescription() {
        return "Play music: " + playlist;
    }
}

/**
 * Command - Brew Coffee
 */
class SmartBrewCoffeeCommand implements SmartHomeCommand {
    private SmartCoffeeMaker coffeeMaker;

    public SmartBrewCoffeeCommand(SmartCoffeeMaker coffeeMaker) {
        this.coffeeMaker = coffeeMaker;
    }

    @Override
    public void execute() {
        coffeeMaker.brew();
    }

    @Override
    public void undo() {
        coffeeMaker.stop();
    }

    @Override
    public String getDescription() {
        return "Brew coffee";
    }
}

// ============================================================================
// MACRO COMMAND
// ============================================================================

/**
 * Macro Command - Executes multiple commands
 */
class SmartHomeMacroCommand implements SmartHomeCommand {
    private List<SmartHomeCommand> commands;
    private String name;

    public SmartHomeMacroCommand(String name) {
        this.name = name;
        this.commands = new ArrayList<>();
    }

    public void addCommand(SmartHomeCommand command) {
        commands.add(command);
    }

    @Override
    public void execute() {
        System.out.println("\n🎬 Executing macro: " + name);
        for (SmartHomeCommand command : commands) {
            command.execute();
        }
        System.out.println("✅ Macro completed\n");
    }

    @Override
    public void undo() {
        System.out.println("\n⏪ Undoing macro: " + name);
        // Undo in reverse order
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).undo();
        }
        System.out.println("✅ Macro undone\n");
    }

    @Override
    public String getDescription() {
        return "Macro: " + name + " (" + commands.size() + " commands)";
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class SmartHomeDemo {

    public static void main(String[] args) {
        System.out.println("=== Command Pattern Demo - Smart Home Automation ===\n");

        // Create receivers
        SmartLight livingRoomLight = new SmartLight("Living Room");
        SmartLight bedroomLight = new SmartLight("Bedroom");
        SmartThermostat thermostat = new SmartThermostat();
        SmartSecuritySystem security = new SmartSecuritySystem();
        SmartMusicSystem music = new SmartMusicSystem();
        SmartCoffeeMaker coffeeMaker = new SmartCoffeeMaker();

        // Example 1: Individual commands
        System.out.println("--- Example 1: Individual Commands ---\n");

        SmartHomeCommand lightOn = new SmartLightOnCommand(livingRoomLight);
        SmartHomeCommand setTemp = new SmartSetTemperatureCommand(thermostat, 22);
        SmartHomeCommand playMusic = new SmartPlayMusicCommand(music, "Morning Playlist");

        lightOn.execute();
        setTemp.execute();
        playMusic.execute();

        // Example 2: "Good Morning" macro
        System.out.println("\n--- Example 2: Good Morning Macro ---");

        SmartHomeMacroCommand goodMorning = new SmartHomeMacroCommand("Good Morning");
        goodMorning.addCommand(new SmartDisarmSecurityCommand(security));
        goodMorning.addCommand(new SmartSetTemperatureCommand(thermostat, 21));
        goodMorning.addCommand(new SmartLightOnCommand(livingRoomLight));
        goodMorning.addCommand(new SmartBrewCoffeeCommand(coffeeMaker));
        goodMorning.addCommand(new SmartPlayMusicCommand(music, "Morning Jazz"));

        goodMorning.execute();

        // Example 3: Undo macro
        System.out.println("--- Example 3: Undo Good Morning ---");

        goodMorning.undo();

        // Example 4: "Leaving Home" macro
        System.out.println("--- Example 4: Leaving Home Macro ---");

        SmartHomeMacroCommand leavingHome = new SmartHomeMacroCommand("Leaving Home");
        leavingHome.addCommand(new SmartLightOffCommand(livingRoomLight));
        leavingHome.addCommand(new SmartLightOffCommand(bedroomLight));
        leavingHome.addCommand(new SmartSetTemperatureCommand(thermostat, 18));
        leavingHome.addCommand(new SmartArmSecurityCommand(security));

        leavingHome.execute();

        // Example 5: "Movie Night" macro
        System.out.println("--- Example 5: Movie Night Macro ---");

        SmartHomeMacroCommand movieNight = new SmartHomeMacroCommand("Movie Night");
        movieNight.addCommand(new SmartLightOffCommand(livingRoomLight));
        movieNight.addCommand(new SmartSetTemperatureCommand(thermostat, 20));
        movieNight.addCommand(new SmartPlayMusicCommand(music, "Movie Soundtracks"));

        movieNight.execute();

        System.out.println("--- Undo Movie Night ---");
        movieNight.undo();

        // Example 6: "Bedtime" macro
        System.out.println("--- Example 6: Bedtime Macro ---");

        SmartHomeMacroCommand bedtime = new SmartHomeMacroCommand("Bedtime");
        bedtime.addCommand(new SmartLightOffCommand(livingRoomLight));
        bedtime.addCommand(new SmartLightOffCommand(bedroomLight));
        bedtime.addCommand(new SmartSetTemperatureCommand(thermostat, 19));
        bedtime.addCommand(new SmartArmSecurityCommand(security));

        bedtime.execute();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Macro commands (composite commands) allow you to group");
        System.out.println("   multiple commands into a single command. This is perfect");
        System.out.println("   for home automation scenarios like 'Good Morning' or");
        System.out.println("   'Leaving Home' that trigger multiple actions at once!");
    }
}
