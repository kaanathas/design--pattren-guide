# Command Pattern

## 📚 Overview

The **Command Pattern** is a behavioral design pattern that encapsulates a request as an object, thereby letting you parameterize clients with different requests, queue or log requests, and support undoable operations.

## 🎯 Intent

- Encapsulate a request as an object
- Parameterize objects with operations
- Queue operations, schedule their execution, or execute them remotely
- Support undoable operations
- Support logging changes so they can be reapplied in case of a system crash
- Structure a system around high-level operations built on primitive operations

## 🏗️ Structure

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │ creates
       ▼
┌─────────────┐      ┌─────────────┐
│  Invoker    │─────►│   Command   │
│             │      │ (interface) │
└─────────────┘      └──────┬──────┘
                            △
                            │
                     ┌──────┴──────┐
                     │             │
              ┌──────┴──────┐ ┌───┴────────┐
              │Concrete     │ │Concrete    │
              │Command A    │ │Command B   │
              └──────┬──────┘ └───┬────────┘
                     │            │
                     └────┬───────┘
                          │ uses
                          ▼
                   ┌─────────────┐
                   │  Receiver   │
                   └─────────────┘
```

## 🔑 Key Components

1. **Command** - Interface declaring execute() method
2. **ConcreteCommand** - Implements execute() by invoking operations on Receiver
3. **Receiver** - Knows how to perform the actual work
4. **Invoker** - Asks command to carry out request
5. **Client** - Creates ConcreteCommand and sets its Receiver

## ✅ When to Use

Use the Command pattern when:

- You want to parameterize objects with operations
- You want to queue operations, schedule execution, or execute remotely
- You want to support undo/redo operations
- You want to log changes for crash recovery
- You want to structure a system around high-level operations
- You need to support transactions

## ❌ When Not to Use

Avoid the Command pattern when:

- Operations are simple and don't need encapsulation
- You don't need undo/redo functionality
- The overhead of creating command objects is too high
- Direct method calls are simpler and sufficient

## 💡 Real-World Analogies

1. **Restaurant Order** - Waiter takes order (command), gives to chef (receiver)
2. **Remote Control** - Buttons are commands, devices are receivers
3. **Task Queue** - Jobs waiting to be executed
4. **Macro Recording** - Recording sequence of actions to replay
5. **Transaction System** - Banking transactions that can be rolled back

## 🎨 Implementation Example

```java
// Command interface
interface Command {
    void execute();
    void undo();
}

// Receiver
class Light {
    public void on() {
        System.out.println("Light is ON");
    }
    
    public void off() {
        System.out.println("Light is OFF");
    }
}

// Concrete Command
class LightOnCommand implements Command {
    private Light light;
    
    public LightOnCommand(Light light) {
        this.light = light;
    }
    
    public void execute() {
        light.on();
    }
    
    public void undo() {
        light.off();
    }
}

// Invoker
class RemoteControl {
    private Command command;
    
    public void setCommand(Command command) {
        this.command = command;
    }
    
    public void pressButton() {
        command.execute();
    }
    
    public void pressUndo() {
        command.undo();
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        Light light = new Light();
        Command lightOn = new LightOnCommand(light);
        
        RemoteControl remote = new RemoteControl();
        remote.setCommand(lightOn);
        remote.pressButton(); // Light is ON
        remote.pressUndo();   // Light is OFF
    }
}
```

## ✨ Advantages

1. **Decoupling** - Decouples object that invokes operation from one that performs it
2. **Extensibility** - Easy to add new commands without changing existing code
3. **Undo/Redo** - Natural support for undoable operations
4. **Macro Commands** - Can compose commands into composite commands
5. **Queuing** - Can queue commands for later execution
6. **Logging** - Can log commands for crash recovery

## ⚠️ Disadvantages

1. **Complexity** - Increases number of classes
2. **Memory** - Command history can consume memory
3. **Overhead** - Extra layer of indirection
4. **Maintenance** - More classes to maintain

## 🔄 Related Patterns

- **Memento** - Can be used to keep state for undo
- **Composite** - Can implement macro commands
- **Prototype** - Can clone commands for history
- **Chain of Responsibility** - Commands can be chained
- **Strategy** - Both encapsulate algorithms, but Command also supports undo

## 📊 Comparison: Command vs Strategy vs State

| Aspect | Command | Strategy | State |
|--------|---------|----------|-------|
| **Intent** | Encapsulate request | Encapsulate algorithm | Encapsulate state |
| **Focus** | What to do | How to do | When to do |
| **Undo** | Supports undo | No undo | No undo |
| **History** | Keeps history | No history | State transitions |

## 🎯 Best Practices

1. **Interface Design** - Keep Command interface simple (execute, undo)
2. **Receiver Reference** - Store receiver reference in concrete command
3. **Undo Support** - Store state needed for undo in command
4. **Null Command** - Use Null Object pattern for empty commands
5. **Command History** - Use stack for undo/redo functionality
6. **Macro Commands** - Use Composite pattern for command sequences
7. **Immutability** - Consider making commands immutable

## 🚀 Common Use Cases

1. **GUI Actions** - Menu items, buttons, toolbar actions
2. **Undo/Redo** - Text editors, graphics editors
3. **Macro Recording** - Recording and replaying user actions
4. **Transaction Systems** - Banking, database transactions
5. **Job Queues** - Background task processing
6. **Remote Control** - Home automation, device control
7. **Wizards** - Multi-step processes with back/forward navigation
8. **Game Actions** - Player moves, AI decisions

## 📖 Examples in This Package

1. **RemoteControlDemo.java** - Smart home remote control with undo
2. **TextEditorDemo.java** - Text editor with undo/redo operations
3. **RestaurantDemo.java** - Restaurant order system with queue
4. **SmartHomeDemo.java** - Home automation with macro commands

## 🔍 Key Takeaways

- Command pattern encapsulates requests as objects
- Enables parameterization, queuing, and logging of requests
- Natural support for undo/redo operations
- Decouples sender from receiver
- Essential for building flexible, extensible systems

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java Swing Actions use Command pattern

---

**Remember**: The Command pattern is like a to-do list - each item is a command that knows what to do and can be executed, undone, or saved for later! 📝
