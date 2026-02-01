# Mediator Design Pattern

## Overview

The Mediator pattern defines an object that encapsulates how a set of objects interact. It promotes loose coupling by keeping objects from referring to each other explicitly, allowing their interaction to be varied independently. The mediator centralizes complex communications and control logic between objects.

## Problem Statement

When multiple objects need to communicate with each other:
- Objects become tightly coupled with many-to-many relationships
- Complex communication logic scattered throughout objects
- Difficult to understand interaction flows
- Hard to modify or extend communication patterns
- Objects need to know about each other's existence
- Changes ripple through multiple classes

**Example:** In a chat application, users need to send messages to each other. Without a mediator, each user must know about all other users, creating tight coupling and complexity.

## Solution

The Mediator pattern solves this by:
1. Creating a mediator object that controls communication
2. Objects communicate through the mediator instead of directly
3. Mediator encapsulates interaction logic
4. Objects only need to know about the mediator
5. Reduces coupling from many-to-many to one-to-many

## UML Structure

```
Colleague1 <--> Mediator <--> Colleague2
                  |
                  |-- manages interaction
                  |-- coordinates communication
                  |
             ConcreteMediator
                  |
                  knows --> Colleague1
                  knows --> Colleague2
                  knows --> Colleague3
```

## Implementation Example

### Chat Application System

Located in: `src/ChatApplicationSystem/`

**Problem:** Users in a chat room need to send broadcast and private messages. Direct user-to-user communication creates tight coupling.

**Without Mediator (Tightly Coupled):**
```
User1 <--> User2
  ^         ^
  |         |
  v         v
User3 <--> User4

Each user needs references to all other users
```

**With Mediator (Loosely Coupled):**
```
      ChatMediator
      /    |    \
     /     |     \
  User1  User2  User3

Users only know the mediator
```

**Components:**

**Mediator Interface:**
- `ChatMediator` - Defines communication methods
  - `sendMessage(message, user)` - Broadcast message
  - `sendPrivateMessage(message, sender, receiver)` - Direct message
  - `addUser(user)` - Register user
  - `removeUser(user)` - Unregister user

**Concrete Mediator:**
- `ChatRoom` - Implements chat coordination
  - Maintains list of all users
  - Routes messages between users
  - Handles user join/leave operations

**Colleague:**
- `User` - Abstract user class
  - Holds reference to mediator
  - `sendMessage()` - Send via mediator
  - `receiveMessage()` - Receive from mediator

**Concrete Colleague:**
- `RegularUser` - User implementation

**Architecture:**
```
RegularUser (Alice)
    |
    sends message
    |
    v
ChatRoom (Mediator)
    |
    routes to all users
    |
    v
RegularUser (Bob), RegularUser (Charlie)
```

**Usage:**
```java
// Create mediator
ChatMediator chatRoom = new ChatRoom();

// Create users - they register with mediator automatically
User alice = new RegularUser("Alice", chatRoom);
User bob = new RegularUser("Bob", chatRoom);
User charlie = new RegularUser("Charlie", chatRoom);

// Broadcast message - mediator handles routing
alice.sendMessage("Hello everyone!");
// Output:
// Bob received: Hello everyone!
// Charlie received: Hello everyone!

// Private message - mediator handles routing
chatRoom.sendPrivateMessage("How are you?", alice, bob);
// Output:
// Bob received private message from Alice: How are you?

// Remove user - mediator updates participant list
chatRoom.removeUser(charlie);

// Future messages won't reach charlie
alice.sendMessage("Charlie left!");
// Output:
// Bob received: Charlie left!
// (Charlie doesn't receive this)
```

## When to Use

- When a set of objects communicate in complex but well-defined ways
- When reusing an object is difficult because it communicates with many others
- When you want to customize behavior distributed across several classes
- When objects should remain independent and loosely coupled
- For centralizing control logic
- For implementing publish-subscribe patterns
- When communication patterns change frequently

## Benefits

1. **Reduced Coupling** - Objects don't reference each other directly
2. **Centralized Control** - Communication logic in one place
3. **Simplified Objects** - Colleagues are simpler without communication logic
4. **Easy to Extend** - Add new colleagues without changing existing ones
5. **Reusability** - Colleagues can be reused independently
6. **Single Responsibility** - Mediator handles communication, colleagues handle their logic
7. **Easier Maintenance** - Changes localized to mediator

## Drawbacks

1. **God Object Risk** - Mediator can become overly complex
2. **Single Point of Failure** - Mediator becomes critical dependency
3. **Performance** - Additional indirection can impact performance
4. **Complexity** - Can be overkill for simple interactions

## Real-World Use Cases

- **Chat Applications** - Slack, Discord, WhatsApp (message routing)
- **Air Traffic Control** - Coordinates communication between aircraft
- **GUI Components** - Dialog boxes coordinating multiple widgets
- **MVC Architecture** - Controller acts as mediator between model and view
- **Workflow Engines** - Coordinating task execution
- **Event Dispatchers** - GUI event handling systems
- **Game Engines** - Coordinating game entities
- **Auction Systems** - Managing bids between bidders
- **Flight Booking** - Coordinating availability across airlines
- **Trading Platforms** - Matching buyers and sellers

## Mediator vs Observer

| Aspect | Mediator | Observer |
|--------|----------|----------|
| Communication | Bidirectional, complex | One-way, simple |
| Purpose | Coordinate interactions | Notify about changes |
| Coupling | Reduces coupling between colleagues | Subjects and observers are decoupled |
| Control | Centralized control logic | Distributed notification |
| Usage | Complex workflows | Event notification |

## Code Example

```java
// Mediator interface
interface ChatMediator {
    void sendMessage(String message, User user);
    void sendPrivateMessage(String message, User sender, User receiver);
    void addUser(User user);
    void removeUser(User user);
}

// Concrete mediator
class ChatRoom implements ChatMediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void sendMessage(String message, User sender) {
        for (User user : users) {
            // Don't send to sender
            if (user != sender) {
                user.receiveMessage(message);
            }
        }
    }

    public void sendPrivateMessage(String message,
                                   User sender, User receiver) {
        receiver.receiveMessage("Private from " +
                               sender.getName() + ": " + message);
    }
}

// Colleague
abstract class User {
    protected ChatMediator mediator;
    protected String name;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
        this.mediator.addUser(this);
    }

    public abstract void sendMessage(String message);
    public abstract void receiveMessage(String message);

    public String getName() {
        return name;
    }
}

// Concrete colleague
class RegularUser extends User {
    public RegularUser(String name, ChatMediator mediator) {
        super(name, mediator);
    }

    public void sendMessage(String message) {
        System.out.println(name + " sends: " + message);
        mediator.sendMessage(message, this);
    }

    public void receiveMessage(String message) {
        System.out.println(name + " received: " + message);
    }
}

// Client usage
public class Main {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatRoom();

        User alice = new RegularUser("Alice", chatRoom);
        User bob = new RegularUser("Bob", chatRoom);
        User charlie = new RegularUser("Charlie", chatRoom);

        alice.sendMessage("Hello everyone!");
        chatRoom.sendPrivateMessage("Hi Bob!", alice, bob);
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Mediator Design Pattern/src/ChatApplicationSystem"

# Compile all Java files
javac *.java

# Run the demo
java ChatApplicationSystem.ChatApplicationDemo
```

## Design Considerations

### Mediator Responsibilities
- Routing messages between colleagues
- Managing colleague lifecycle
- Enforcing business rules
- Maintaining colleague state if needed

### Colleague Responsibilities
- Knowing only about mediator
- Implementing their own logic
- Notifying mediator of events
- Responding to mediator requests

## Advanced Usage

### Event-Based Mediator
```java
interface Event {
    String getType();
}

class ChatMediator {
    private Map<String, List<User>> subscribers = new HashMap<>();

    public void subscribe(String eventType, User user) {
        subscribers.computeIfAbsent(eventType, k -> new ArrayList<>())
                   .add(user);
    }

    public void publish(Event event) {
        List<User> users = subscribers.get(event.getType());
        if (users != null) {
            users.forEach(user -> user.handle(event));
        }
    }
}
```

### Mediator with Rules Engine
```java
class SmartChatRoom implements ChatMediator {
    private RulesEngine rulesEngine;

    public void sendMessage(String message, User sender) {
        if (rulesEngine.isAllowed(sender, message)) {
            // Filter profanity, spam, etc.
            String filtered = rulesEngine.filter(message);
            broadcast(filtered, sender);
        }
    }
}
```

## Related Patterns

- **Facade Pattern** - Simplifies interface; Mediator coordinates behavior
- **Observer Pattern** - Often used together with Mediator
- **Command Pattern** - Can encapsulate requests in mediator
- **Chain of Responsibility** - Can be used within mediator

## Mediator in Frameworks

- **Spring Framework** - ApplicationContext acts as mediator
- **Android** - Activity coordinates fragments
- **Redux/MobX** - State management as mediator
- **Event Bus** - EventBus, Guava EventBus
- **Message Queues** - RabbitMQ, Kafka

## Key Takeaways

- Centralizes complex communications between objects
- Reduces coupling by eliminating direct references
- Converts many-to-many relationships to one-to-many
- Essential for managing complex object interactions
- Think "traffic controller for objects"
- Perfect for chat systems, GUI dialogs, workflow engines
- Mediator knows about colleagues; colleagues know only mediator
- Can become complex - keep mediator focused
- Consider when you see "spider web" of object references
- Remember: Mediator coordinates behavior, Facade simplifies interface
