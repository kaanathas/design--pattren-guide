package behavioral.command;

/**
 * Command Pattern - Remote Control Example
 * 
 * The Command pattern encapsulates a request as an object, allowing you to
 * parameterize clients with different requests, queue requests, and support
 * undoable operations.
 * 
 * Components:
 * - Command: Interface with execute() and undo()
 * - ConcreteCommand: Implements command for specific receiver
 * - Receiver: Knows how to perform the work
 * - Invoker: Remote control that executes commands
 */

// ============================================================================
// COMMAND INTERFACE
// ============================================================================

/**
 * Command interface
 */
interface Command {
    void execute();

    void undo();
}

// ============================================================================
// RECEIVERS
// ============================================================================

/**
 * Receiver - Light
 */
class Light {
    private String location;
    private boolean isOn;

    public Light(String location) {
        this.location = location;
        this.isOn = false;
    }

    public void on() {
        isOn = true;
        System.out.println("💡 " + location + " light is ON");
    }

    public void off() {
        isOn = false;
        System.out.println("💡 " + location + " light is OFF");
    }

    public void dim(int level) {
        System.out.println("💡 " + location + " light dimmed to " + level + "%");
    }
}

/**
 * Receiver - Fan
 */
class Fan {
    private String location;
    private int speed; // 0=off, 1=low, 2=medium, 3=high

    public Fan(String location) {
        this.location = location;
        this.speed = 0;
    }

    public void off() {
        speed = 0;
        System.out.println("🌀 " + location + " fan is OFF");
    }

    public void low() {
        speed = 1;
        System.out.println("🌀 " + location + " fan on LOW");
    }

    public void medium() {
        speed = 2;
        System.out.println("🌀 " + location + " fan on MEDIUM");
    }

    public void high() {
        speed = 3;
        System.out.println("🌀 " + location + " fan on HIGH");
    }

    public int getSpeed() {
        return speed;
    }
}

/**
 * Receiver - Garage Door
 */
class GarageDoor {
    private boolean isOpen;

    public GarageDoor() {
        this.isOpen = false;
    }

    public void up() {
        isOpen = true;
        System.out.println("🚪 Garage door is OPEN");
    }

    public void down() {
        isOpen = false;
        System.out.println("🚪 Garage door is CLOSED");
    }

    public void stop() {
        System.out.println("🚪 Garage door STOPPED");
    }
}

// ============================================================================
// CONCRETE COMMANDS
// ============================================================================

/**
 * Command - Light On
 */
class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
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
}

/**
 * Command - Light Off
 */
class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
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
}

/**
 * Command - Fan High
 */
class FanHighCommand implements Command {
    private Fan fan;
    private int prevSpeed;

    public FanHighCommand(Fan fan) {
        this.fan = fan;
    }

    @Override
    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.high();
    }

    @Override
    public void undo() {
        switch (prevSpeed) {
            case 0:
                fan.off();
                break;
            case 1:
                fan.low();
                break;
            case 2:
                fan.medium();
                break;
            case 3:
                fan.high();
                break;
        }
    }
}

/**
 * Command - Fan Off
 */
class FanOffCommand implements Command {
    private Fan fan;
    private int prevSpeed;

    public FanOffCommand(Fan fan) {
        this.fan = fan;
    }

    @Override
    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.off();
    }

    @Override
    public void undo() {
        switch (prevSpeed) {
            case 0:
                fan.off();
                break;
            case 1:
                fan.low();
                break;
            case 2:
                fan.medium();
                break;
            case 3:
                fan.high();
                break;
        }
    }
}

/**
 * Command - Garage Door Open
 */
class GarageDoorOpenCommand implements Command {
    private GarageDoor door;

    public GarageDoorOpenCommand(GarageDoor door) {
        this.door = door;
    }

    @Override
    public void execute() {
        door.up();
    }

    @Override
    public void undo() {
        door.down();
    }
}

/**
 * Null Command - Does nothing
 */
class NoCommand implements Command {
    @Override
    public void execute() {
        // Do nothing
    }

    @Override
    public void undo() {
        // Do nothing
    }
}

// ============================================================================
// INVOKER
// ============================================================================

/**
 * Invoker - Remote Control
 */
class RemoteControl {
    private Command[] onCommands;
    private Command[] offCommands;
    private Command undoCommand;

    public RemoteControl() {
        onCommands = new Command[7];
        offCommands = new Command[7];

        Command noCommand = new NoCommand();
        for (int i = 0; i < 7; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
        undoCommand = noCommand;
    }

    public void setCommand(int slot, Command onCommand, Command offCommand) {
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void onButtonPressed(int slot) {
        onCommands[slot].execute();
        undoCommand = onCommands[slot];
    }

    public void offButtonPressed(int slot) {
        offCommands[slot].execute();
        undoCommand = offCommands[slot];
    }

    public void undoButtonPressed() {
        System.out.println("⏪ Undo last command");
        undoCommand.undo();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n📱 Remote Control\n");
        sb.append("─".repeat(40)).append("\n");
        for (int i = 0; i < onCommands.length; i++) {
            sb.append("[slot ").append(i).append("] ");
            sb.append(onCommands[i].getClass().getSimpleName());
            sb.append("    ");
            sb.append(offCommands[i].getClass().getSimpleName());
            sb.append("\n");
        }
        return sb.toString();
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class RemoteControlDemo {

    public static void main(String[] args) {
        System.out.println("=== Command Pattern Demo - Remote Control ===\n");

        // Create receivers
        Light livingRoomLight = new Light("Living Room");
        Light kitchenLight = new Light("Kitchen");
        Fan bedroomFan = new Fan("Bedroom");
        GarageDoor garageDoor = new GarageDoor();

        // Create commands
        LightOnCommand livingRoomLightOn = new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff = new LightOffCommand(livingRoomLight);

        LightOnCommand kitchenLightOn = new LightOnCommand(kitchenLight);
        LightOffCommand kitchenLightOff = new LightOffCommand(kitchenLight);

        FanHighCommand bedroomFanHigh = new FanHighCommand(bedroomFan);
        FanOffCommand bedroomFanOff = new FanOffCommand(bedroomFan);

        GarageDoorOpenCommand garageDoorOpen = new GarageDoorOpenCommand(garageDoor);

        // Create remote control
        RemoteControl remote = new RemoteControl();

        // Program remote
        remote.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remote.setCommand(1, kitchenLightOn, kitchenLightOff);
        remote.setCommand(2, bedroomFanHigh, bedroomFanOff);
        remote.setCommand(3, garageDoorOpen, garageDoorOpen);

        System.out.println(remote);

        // Example 1: Basic operations
        System.out.println("\n--- Example 1: Basic Operations ---\n");

        remote.onButtonPressed(0);
        remote.offButtonPressed(0);
        remote.onButtonPressed(1);
        remote.onButtonPressed(2);

        // Example 2: Undo
        System.out.println("\n--- Example 2: Undo Operations ---\n");

        remote.onButtonPressed(0);
        remote.undoButtonPressed();

        remote.onButtonPressed(2);
        remote.undoButtonPressed();

        // Example 3: Multiple operations
        System.out.println("\n--- Example 3: Multiple Operations ---\n");

        remote.onButtonPressed(0);
        remote.onButtonPressed(1);
        remote.onButtonPressed(2);
        remote.onButtonPressed(3);

        System.out.println("\nTurning everything off...\n");

        remote.offButtonPressed(0);
        remote.offButtonPressed(1);
        remote.offButtonPressed(2);

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Command pattern encapsulates requests as objects.");
        System.out.println("   The remote control doesn't know about lights, fans, or");
        System.out.println("   garage doors - it just executes commands. This makes it");
        System.out.println("   easy to add new devices and supports undo operations!");
    }
}
