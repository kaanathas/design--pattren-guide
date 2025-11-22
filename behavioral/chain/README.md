# Chain of Responsibility Pattern

## 📚 Overview

The **Chain of Responsibility Pattern** is a behavioral design pattern that lets you pass requests along a chain of handlers. Upon receiving a request, each handler decides either to process the request or to pass it to the next handler in the chain.

## 🎯 Intent

- Avoid coupling the sender of a request to its receiver
- Give more than one object a chance to handle the request
- Chain the receiving objects and pass the request along the chain
- Allow dynamic configuration of the chain
- Follow the Single Responsibility Principle

## 🏗️ Structure

```
┌─────────┐      ┌──────────────┐
│ Client  │─────►│   Handler    │
└─────────┘      │ (abstract)   │
                 │              │
                 │+ setNext()   │
                 │+ handle()    │
                 └──────┬───────┘
                        △
                        │
          ┌─────────────┼─────────────┐
          │             │             │
   ┌──────┴──────┐ ┌───┴────┐ ┌─────┴──────┐
   │Concrete     │ │Concrete│ │Concrete    │
   │Handler A    │ │Handler │ │Handler C   │
   │             │ │   B    │ │            │
   │+ handle()   │ │+handle()│ │+ handle()  │
   └─────────────┘ └────────┘ └────────────┘
```

## 🔑 Key Components

1. **Handler** - Interface or abstract class defining request handling
2. **Concrete Handlers** - Implement handling logic, can pass to next handler
3. **Client** - Initiates request to chain
4. **Chain** - Linked list of handlers

## ✅ When to Use

Use the Chain of Responsibility pattern when:

- Multiple objects can handle a request, handler unknown beforehand
- You want to issue request to several objects without specifying receiver
- Set of handlers should be specified dynamically
- Request needs to be handled by one or more handlers
- You want to decouple sender from receiver

## ❌ When Not to Use

Avoid the Chain of Responsibility pattern when:

- Every request must be handled (no guarantee in chain)
- Chain is too long (performance issues)
- Handler order is critical and complex
- Simple if-else would suffice

## 💡 Real-World Analogies

1. **Customer Support** - Level 1 → Level 2 → Manager → Director
2. **Exception Handling** - Try-catch blocks in nested calls
3. **Event Bubbling** - DOM events propagating up the tree
4. **Approval Process** - Employee → Manager → Director → VP
5. **ATM Dispenser** - $100 → $50 → $20 → $10 bills

## 🎨 Implementation Example

```java
// Handler interface
abstract class Handler {
    protected Handler next;
    
    public void setNext(Handler next) {
        this.next = next;
    }
    
    public abstract void handle(Request request);
}

// Concrete Handlers
class HandlerA extends Handler {
    public void handle(Request request) {
        if (canHandle(request)) {
            System.out.println("HandlerA handled");
        } else if (next != null) {
            next.handle(request);
        }
    }
}

class HandlerB extends Handler {
    public void handle(Request request) {
        if (canHandle(request)) {
            System.out.println("HandlerB handled");
        } else if (next != null) {
            next.handle(request);
        }
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        Handler h1 = new HandlerA();
        Handler h2 = new HandlerB();
        
        h1.setNext(h2);
        h1.handle(new Request());
    }
}
```

## ✨ Advantages

1. **Reduced Coupling** - Sender doesn't know which handler processes request
2. **Flexibility** - Can add/remove handlers dynamically
3. **Single Responsibility** - Each handler has one job
4. **Open/Closed Principle** - Add new handlers without changing existing code
5. **Runtime Configuration** - Chain can be configured at runtime

## ⚠️ Disadvantages

1. **No Guarantee** - Request might not be handled
2. **Debugging** - Hard to trace which handler processes request
3. **Performance** - Long chains can be slow
4. **Chain Setup** - Requires careful configuration

## 🔄 Related Patterns

- **Decorator** - Similar structure but different intent
- **Composite** - Can be used to implement chain
- **Command** - Can be passed along chain
- **Observer** - Multiple receivers, but all notified

## 📊 Comparison: Chain of Responsibility vs Decorator

| Aspect | Chain of Responsibility | Decorator |
|--------|------------------------|-----------|
| **Intent** | Pass request along chain | Add responsibilities |
| **Processing** | One handler processes | All decorators process |
| **Order** | Matters for handling | Matters for wrapping |
| **Termination** | Can stop at any handler | Always processes all |

## 🎯 Best Practices

1. **Default Handler** - Provide default/catch-all handler at end
2. **Null Checks** - Always check if next handler exists
3. **Clear Responsibility** - Each handler should have clear criteria
4. **Immutable Requests** - Avoid modifying request in chain
5. **Logging** - Log which handler processes request
6. **Chain Builder** - Use builder pattern for complex chains

## 🚀 Common Use Cases

1. **Logging Systems** - Debug → Info → Warning → Error handlers
2. **Authentication** - Basic → OAuth → JWT → API Key
3. **Middleware** - Web frameworks (Express, Django)
4. **Event Handling** - GUI event propagation
5. **Approval Workflows** - Multi-level approvals
6. **Exception Handling** - Nested try-catch blocks
7. **Validation** - Multiple validation rules

## 📖 Examples in This Package

1. **SupportTicketDemo.java** - Customer support escalation system
2. **ExpenseApprovalDemo.java** - Multi-level expense approval
3. **LoggingDemo.java** - Logging with different severity levels
4. **AuthenticationDemo.java** - Multiple authentication strategies

## 🔍 Key Takeaways

- Chain of Responsibility decouples sender from receiver
- Request passes through chain until handled
- Handlers can be added/removed dynamically
- Each handler decides to process or pass request
- Essential for flexible request processing
- No guarantee request will be handled

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Middleware patterns in web frameworks

---

**Remember**: The Chain of Responsibility pattern is like a relay race - each runner (handler) can either complete the task or pass it to the next runner! 🏃‍♂️➡️🏃‍♀️
