# State Pattern

## 📚 Overview

The **State Pattern** is a behavioral design pattern that allows an object to alter its behavior when its internal state changes. The object will appear to change its class, making it seem like the object's type has changed.

## 🎯 Intent

- Allow an object to change its behavior when its internal state changes
- Encapsulate state-specific behavior in separate state classes
- Eliminate complex conditional statements based on state
- Make state transitions explicit
- Follow the Open/Closed Principle for adding new states

## 🏗️ Structure

```
┌─────────────┐
│   Context   │
│             │
│- state      │───────►┌─────────────┐
│+ request()  │        │    State    │
└─────────────┘        │ (interface) │
                       │             │
                       │+ handle()   │
                       └──────┬──────┘
                              △
                              │
                    ┌─────────┴─────────┐
                    │                   │
             ┌──────┴──────┐     ┌─────┴──────┐
             │Concrete     │     │Concrete    │
             │State A      │     │State B     │
             │             │     │            │
             │+ handle()   │     │+ handle()  │
             └─────────────┘     └────────────┘
```

## 🔑 Key Components

1. **Context** - Maintains instance of ConcreteState, defines interface for clients
2. **State** - Interface defining state-specific behavior
3. **Concrete States** - Implement behavior associated with a state of Context
4. **State Transitions** - States can trigger transitions to other states

## ✅ When to Use

Use the State pattern when:

- Object behavior depends on its state
- Operations have large conditional statements based on state
- State transitions are complex
- You want to avoid duplicate code across similar states
- State-specific behavior needs to be easily extended

## ❌ When Not to Use

Avoid the State pattern when:

- State changes are rare or simple
- Only a few states exist with minimal behavior differences
- The overhead of multiple classes is not justified
- State transitions are trivial

## 💡 Real-World Analogies

1. **Traffic Light** - Changes behavior (red/yellow/green) based on state
2. **Vending Machine** - Different actions available in different states
3. **Document** - Draft, moderation, published states with different operations
4. **TCP Connection** - Established, listening, closed states
5. **Media Player** - Playing, paused, stopped states

## 🎨 Implementation Example

```java
// State interface
interface State {
    void handle(Context context);
}

// Concrete States
class StateA implements State {
    public void handle(Context context) {
        System.out.println("State A handling request");
        context.setState(new StateB());
    }
}

class StateB implements State {
    public void handle(Context context) {
        System.out.println("State B handling request");
        context.setState(new StateA());
    }
}

// Context
class Context {
    private State state;
    
    public Context() {
        state = new StateA(); // Initial state
    }
    
    public void setState(State state) {
        this.state = state;
    }
    
    public void request() {
        state.handle(this);
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        Context context = new Context();
        context.request(); // State A
        context.request(); // State B
        context.request(); // State A
    }
}
```

## ✨ Advantages

1. **Single Responsibility** - Each state encapsulates its own behavior
2. **Open/Closed Principle** - Easy to add new states without changing existing code
3. **Eliminates Conditionals** - Replaces complex if/switch statements
4. **Explicit State Transitions** - Makes state changes clear and traceable
5. **Cleaner Code** - State-specific logic is localized

## ⚠️ Disadvantages

1. **Class Explosion** - Can create many state classes
2. **Complexity** - May be overkill for simple state machines
3. **State Knowledge** - States need to know about other states for transitions
4. **Memory** - Each state might be a separate object

## 🔄 Related Patterns

- **Strategy** - Similar structure but different intent (behavior vs state)
- **Flyweight** - Can share state objects if they're stateless
- **Singleton** - State objects can be singletons if stateless
- **Command** - Can be used to trigger state transitions

## 📊 Comparison: State vs Strategy

| Aspect | State | Strategy |
|--------|-------|----------|
| **Intent** | Change behavior based on state | Choose algorithm |
| **Context Awareness** | States know about context | Strategies independent |
| **Transitions** | States can change | Strategies don't change |
| **Client Control** | Context controls state | Client chooses strategy |
| **Coupling** | States coupled to context | Strategies loosely coupled |

## 🎯 Best Practices

1. **State Interface** - Define clear interface for all states
2. **State Transitions** - Make transitions explicit and well-documented
3. **Context Reference** - Pass context to states for transitions
4. **Stateless States** - Make states stateless when possible (use Singleton)
5. **Initial State** - Always set a valid initial state
6. **State Factory** - Consider factory for creating states
7. **Null State** - Use Null Object pattern for default state

## 🚀 Common Use Cases

1. **UI Components** - Enabled, disabled, focused states
2. **Network Connections** - Connected, disconnected, connecting states
3. **Document Workflow** - Draft, review, approved, published states
4. **Game Characters** - Idle, walking, running, jumping states
5. **Vending Machines** - No coin, has coin, dispensing states
6. **Order Processing** - New, paid, shipped, delivered states
7. **Media Players** - Playing, paused, stopped states

## 📖 Examples in This Package

1. **VendingMachineDemo.java** - Vending machine with coin/selection/dispense states
2. **DocumentWorkflowDemo.java** - Document approval workflow
3. **MediaPlayerDemo.java** - Music player with play/pause/stop states
4. **TCPConnectionDemo.java** - Network connection state management

## 🔍 Key Takeaways

- State pattern encapsulates state-specific behavior
- Eliminates complex conditional logic
- Makes state transitions explicit
- Each state is a separate class
- Context delegates to current state
- Essential for complex state machines

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- State machines and finite automata theory

---

**Remember**: The State pattern is like a chameleon - it changes its behavior based on its current state! 🦎
