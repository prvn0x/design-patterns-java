# Command Design Pattern

## Overview

The Command pattern encapsulates a request as an object, thereby allowing you to parameterize clients with different requests, queue or log requests, and support undoable operations. It decouples the object that invokes the operation from the one that knows how to perform it.

## Problem Statement

When you need to execute operations without tightly coupling the invoker to specific actions:
- Direct method calls create tight coupling
- No way to queue, log, or undo operations
- Difficult to implement macro commands (combining multiple operations)
- Hard to add new operations without modifying existing code
- Cannot parameterize objects with operations

**Example:** A remote control needs to control various devices (lights, AC, TV), but hardcoding button actions makes it inflexible and difficult to support undo functionality.

## Solution

The Command pattern solves this by:
1. Encapsulating each request as a command object
2. Command objects implement a common interface
3. Invoker executes commands without knowing implementation details
4. Easy to add new commands without changing invoker
5. Commands can store state for undo operations

## UML Structure

```
Client
  |
  creates --> Command (interface)
                |-- execute()
                |-- undo()
                |
                |-- ConcreteCommand1
                |-- ConcreteCommand2
                      |
                      uses --> Receiver
                                |-- action()

Invoker
  |-- setCommand(Command)
  |-- executeCommand()
```

## Implementation Example

### Smart Home System

Located in: `src/SmartHomeSystem/`

**Problem:** A smart home remote needs to control multiple devices with different operations and support undo functionality.

**Components:**

**Command Interface:**
- `ICommand` - Interface defining execute() and undo() methods

**Concrete Commands:**
- `LightOnCommand` - Turns light on
- `LightOffCommand` - Turns light off
- `TurnACOnCommand` - Turns AC on
- `TurnACOffCommand` - Turns AC off
- `SetTemperatureCommand` - Sets AC temperature

**Receivers:**
- `Light` - Actual light device with on/off methods
- `AirConditioner` - AC device with temperature control

**Invoker:**
- `RemoteControl` - Remote that executes commands and supports undo

**Architecture:**
```
RemoteControl (Invoker)
    |
    executes --> ICommand
                   |-- LightOnCommand --> Light
                   |-- LightOffCommand --> Light
                   |-- TurnACOnCommand --> AirConditioner
                   |-- SetTemperatureCommand --> AirConditioner
```

**Usage:**
```java
// Create receivers
AirConditioner ac = new AirConditioner();
Light light = new Light();

// Create invoker
RemoteControl remote = new RemoteControl();

// Turn on light
remote.setCommand(new LightOnCommand(light));
remote.pressButton(); // Light turns on

// Turn off light
remote.setCommand(new LightOffCommand(light));
remote.pressButton(); // Light turns off

// Undo - Light turns back on
remote.pressUndo();

// Set AC temperature
remote.setCommand(new SetTemperatureCommand(ac, 25));
remote.pressButton(); // Temperature set to 25

// Undo temperature change
remote.pressUndo(); // Reverts to previous temperature
```

## When to Use

- When you need to parameterize objects with operations
- When you need to queue operations for later execution
- When you need to support undo/redo functionality
- When you need to log changes for crash recovery
- When you want to structure a system around high-level operations
- For implementing callback mechanisms
- For implementing transaction-based systems
- When you need macro commands (composite commands)

## Benefits

1. **Decoupling** - Separates invoker from receiver
2. **Extensibility** - Easy to add new commands without changing existing code
3. **Undo/Redo** - Commands can store state for reversibility
4. **Macro Commands** - Can compose simple commands into complex ones
5. **Queuing** - Commands can be queued for execution
6. **Logging** - Can log commands for audit trail
7. **Transaction Support** - Can implement transactional behavior
8. **Single Responsibility** - Each command has one purpose
9. **Open/Closed Principle** - Add new commands without modifying invoker

## Drawbacks

1. **Code Proliferation** - Many small command classes
2. **Complexity** - Adds extra layer of abstraction
3. **Memory Overhead** - Storing command history for undo

## Real-World Use Cases

- **GUI Frameworks** - Button actions, menu items (Swing, JavaFX)
- **Text Editors** - Undo/redo functionality (Word, VS Code)
- **Smart Home Systems** - IoT device control
- **Database Transactions** - Rollback and commit operations
- **Game Development** - Player actions that can be replayed/undone
- **Task Schedulers** - Job scheduling and execution (Quartz)
- **Macro Recording** - Recording and replaying user actions
- **Remote Controls** - Universal remotes for multiple devices
- **Restaurant Orders** - Order processing and tracking
- **Thread Pools** - Task queuing and execution

## Command Pattern Variants

### Simple Command
- Single action, no undo support
- Simplest form of pattern

### Undoable Command
- Stores state for undo operations
- Most common variant

### Macro Command
- Composite of multiple commands
- Executes sequence of commands

### Queued Command
- Commands stored in queue
- Executed asynchronously

## Code Example

```java
// Command interface
interface ICommand {
    void execute();
    void undo();
}

// Receiver
class Light {
    public void turnOn() {
        System.out.println("Light is ON");
    }

    public void turnOff() {
        System.out.println("Light is OFF");
    }
}

// Concrete command
class LightOnCommand implements ICommand {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOn();
    }

    public void undo() {
        light.turnOff();
    }
}

// Invoker
class RemoteControl {
    private ICommand command;
    private ICommand lastCommand;

    public void setCommand(ICommand command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
        lastCommand = command;
    }

    public void pressUndo() {
        if (lastCommand != null) {
            lastCommand.undo();
        }
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Command Design Pattern/src/SmartHomeSystem"

# Compile all Java files
javac *.java

# Run the demo
java SmartHomeSystem.CommandPatternDemo
```

## Advanced Features

### Command History
```java
Stack<ICommand> history = new Stack<>();

public void execute(ICommand cmd) {
    cmd.execute();
    history.push(cmd);
}

public void undo() {
    if (!history.isEmpty()) {
        history.pop().undo();
    }
}
```

### Macro Command
```java
class MacroCommand implements ICommand {
    private List<ICommand> commands;

    public void execute() {
        for (ICommand cmd : commands) {
            cmd.execute();
        }
    }

    public void undo() {
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).undo();
        }
    }
}
```

## Related Patterns

- **Memento Pattern** - Often used together for undo mechanism
- **Composite Pattern** - For creating macro commands
- **Chain of Responsibility** - Commands can be chained
- **Strategy Pattern** - Both encapsulate algorithms, but different intent

## Key Takeaways

- Encapsulate requests as objects
- Decouple sender from receiver
- Essential for implementing undo/redo
- Perfect for queueing and logging operations
- Commands are first-class objects
- Think "turn method calls into objects"
- Command = "reified method call"
- Use when you need more than just method invocation
