# State Design Pattern

## Overview

The State pattern allows an object to alter its behavior when its internal state changes. The object will appear to change its class by delegating behavior to state objects that encapsulate state-specific logic. This pattern is particularly useful when an object's behavior depends on its state and must change dynamically.

## Problem Statement

When an object's behavior depends on its state:
- Complex conditional logic scattered throughout methods
- Large if-else or switch statements based on state
- Difficult to add new states
- State transitions are hard to track and maintain
- Violates Open/Closed Principle
- State-specific behavior mixed with core logic

**Example:** A vending machine has multiple states (idle, has money, dispensing). Without State pattern, every method needs conditionals to check current state, making code complex and hard to maintain.

## Solution

The State pattern solves this by:
1. Defining a state interface with all possible behaviors
2. Creating concrete state classes for each state
3. Context object delegates behavior to current state object
4. State transitions managed by changing the state object
5. Each state handles its own behavior and transitions

## UML Structure

```
Context
  |-- state: State
  |-- request()
  |     |
  |     delegates to --> State (interface)
  |                        |-- handle()
  |                        |
  |                        |-- ConcreteStateA
  |                        |     |-- handle()
  |                        |     |-- transitions to StateB
  |                        |
  |                        |-- ConcreteStateB
  |                              |-- handle()
  |                              |-- transitions to StateA
```

## Implementation Example

### Vending Machine System

Located in: `src/VendingMachine/`

**Problem:** A vending machine transitions through multiple states (idle → has money → selection → dispensing). Each state has different valid operations.

**Without State Pattern (Complex):**
```java
class VendingMachine {
    private int state = IDLE;

    public void insertCoin(Coin coin) {
        if (state == IDLE) {
            // Handle coin insertion
            state = HAS_MONEY;
        } else if (state == HAS_MONEY) {
            // Add more money
        } else if (state == DISPENSING) {
            throw new Exception("Wait for dispensing");
        }
        // Lots of conditionals everywhere!
    }
}
```

**With State Pattern (Clean):**
```java
class VendingMachine {
    private State currentState;

    public void insertCoin(Coin coin) {
        currentState.insertCoin(this, coin);
        // State handles logic and transitions!
    }
}
```

**Components:**

**State Interface:**
- `State` - Defines all vending machine operations
  - `pressInsertCoinButton()`
  - `insertCoin()`
  - `pressSelectProductButton()`
  - `chooseProduct()`
  - `dispenseProduct()`
  - `getChange()`
  - `refund()`

**Concrete States:**
- `IdleState` - Initial state, no money inserted
- `HasMoneyState` - Coins inserted, waiting for selection
- `SelectionState` - Product selected, validating purchase
- `DispensingState` - Dispensing product and change

**Context:**
- `VendingMachine` - Maintains current state
  - `setVendingMachineState()` - Changes state
  - Delegates all operations to current state

**Supporting Classes:**
- `Inventory` - Manages products
- `Coin` - Enum for coin types (PENNY, NICKEL, DIME, QUARTER)
- `Item` - Product with type and price
- `ItemType` - Enum for product types (COKE, PEPSI, SODA)

**State Transitions:**
```
IdleState
    |
    pressInsertCoinButton()
    |
    v
HasMoneyState
    |
    insertCoin(coin) × N
    |
    pressSelectProductButton()
    |
    v
SelectionState
    |
    chooseProduct(code)
    |
    v
DispensingState
    |
    dispenseProduct()
    getChange()
    |
    v
IdleState (cycle complete)
```

**Usage:**
```java
// Create vending machine with inventory
VendingMachine machine = new VendingMachine();
machine.getInventory().addItem(new Item(ItemType.COKE, 25), 0);
machine.getInventory().addItem(new Item(ItemType.PEPSI, 35), 1);

// User interaction - state transitions automatically
machine.pressInsertCoinButton();  // Idle -> HasMoney
machine.insertCoin(Coin.QUARTER); // Add money
machine.insertCoin(Coin.DIME);    // Add more money

machine.pressSelectProductButton(); // HasMoney -> Selection
machine.chooseProduct(1);           // Selection -> Dispensing

// Product is dispensed, change returned
// Machine returns to Idle state
```

## When to Use

- When object behavior depends on its state
- When you have large conditional statements based on state
- When state transitions are complex
- When adding new states should be easy
- When state-specific behavior should be isolated
- For implementing state machines
- When different states have different valid operations

## Benefits

1. **Eliminates Conditionals** - No if-else chains for state checking
2. **Single Responsibility** - Each state class handles one state
3. **Open/Closed Principle** - Easy to add new states
4. **Clear State Transitions** - Explicit state changes
5. **Testability** - Each state can be tested independently
6. **Maintainability** - State logic is localized
7. **Flexibility** - Can change state behavior independently

## Drawbacks

1. **Class Proliferation** - Many state classes
2. **Complexity** - Overkill for simple state machines
3. **State Sharing** - Sharing data between states can be tricky
4. **State Coupling** - States need to know about each other for transitions

## Real-World Use Cases

- **Vending Machines** - Multiple states for purchase flow
- **Order Processing** - Order states (pending, paid, shipped, delivered)
- **Document Workflow** - Draft, review, approved, published
- **Network Connections** - Connected, disconnected, connecting
- **Media Players** - Playing, paused, stopped, buffering
- **Game Characters** - Idle, walking, running, jumping, attacking
- **Traffic Lights** - Red, yellow, green states
- **TCP Connections** - Listen, established, closed, time-wait
- **User Authentication** - Anonymous, authenticated, admin
- **Elevator Systems** - Idle, moving up, moving down, door open

## State vs Strategy Pattern

| Aspect | State | Strategy |
|--------|-------|----------|
| Purpose | Alter behavior based on state | Choose algorithm/behavior |
| State Knowledge | States know about each other | Strategies are independent |
| Transitions | States can transition | Strategies don't transition |
| Context | Changes state automatically | Client sets strategy explicitly |
| Focus | State changes over time | Algorithm selection |

## Code Example

```java
// State interface
interface State {
    void insertCoin(VendingMachine machine, Coin coin) throws Exception;
    void selectProduct(VendingMachine machine, int code) throws Exception;
    void dispenseProduct(VendingMachine machine) throws Exception;
}

// Concrete state
class IdleState implements State {
    public void insertCoin(VendingMachine machine, Coin coin) {
        System.out.println("Coin inserted");
        machine.addCoin(coin);
        machine.setVendingMachineState(new HasMoneyState());
    }

    public void selectProduct(VendingMachine machine, int code)
            throws Exception {
        throw new Exception("Insert money first");
    }

    public void dispenseProduct(VendingMachine machine)
            throws Exception {
        throw new Exception("Insert money first");
    }
}

class HasMoneyState implements State {
    public void insertCoin(VendingMachine machine, Coin coin) {
        System.out.println("Coin added");
        machine.addCoin(coin);
    }

    public void selectProduct(VendingMachine machine, int code)
            throws Exception {
        System.out.println("Product selected");
        machine.setVendingMachineState(new DispensingState());
        machine.getVendingMachineState().dispenseProduct(machine);
    }

    public void dispenseProduct(VendingMachine machine)
            throws Exception {
        throw new Exception("Select product first");
    }
}

// Context
class VendingMachine {
    private State vendingMachineState;
    private int amount;

    public VendingMachine() {
        vendingMachineState = new IdleState();
        amount = 0;
    }

    public void insertCoin(Coin coin) throws Exception {
        vendingMachineState.insertCoin(this, coin);
    }

    public void selectProduct(int code) throws Exception {
        vendingMachineState.selectProduct(this, code);
    }

    public State getVendingMachineState() {
        return vendingMachineState;
    }

    public void setVendingMachineState(State state) {
        this.vendingMachineState = state;
    }

    public void addCoin(Coin coin) {
        this.amount += coin.value;
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "State Design Pattern/src/VendingMachine"

# Compile all Java files
javac *.java

# Run the demo
java VendingMachine.Main
```

## Design Considerations

### Who Controls State Transitions?

**1. Context Controls (More Common)**
```java
class Context {
    public void request() {
        state.handle(this);
        // Context decides next state
        if (condition) {
            setState(new NextState());
        }
    }
}
```

**2. States Control (More Flexible)**
```java
class ConcreteState {
    public void handle(Context context) {
        // Do work
        // State decides next state
        context.setState(new NextState());
    }
}
```

### State as Singleton
```java
// States with no instance variables can be singletons
class IdleState implements State {
    private static IdleState instance = new IdleState();

    private IdleState() {}

    public static IdleState getInstance() {
        return instance;
    }
}
```

### State with Data
```java
// States can maintain their own data
class HasMoneyState implements State {
    private List<Coin> coins = new ArrayList<>();

    public void insertCoin(VendingMachine machine, Coin coin) {
        coins.add(coin);
    }
}
```

## Advanced Usage

### Hierarchical State Machines
```java
interface State {
    void handle();
}

class SuperState implements State {
    private State subState;

    public void handle() {
        subState.handle(); // Delegate to sub-state
    }
}
```

### State with History
```java
class Context {
    private Stack<State> stateHistory = new Stack<>();

    public void setState(State newState) {
        stateHistory.push(currentState);
        currentState = newState;
    }

    public void undo() {
        currentState = stateHistory.pop();
    }
}
```

## Related Patterns

- **Strategy Pattern** - Similar structure, different intent
- **Flyweight Pattern** - Can share state objects
- **Singleton Pattern** - States often implemented as singletons
- **Command Pattern** - Can trigger state transitions
- **Memento Pattern** - Can save/restore state

## State Machines in Modern Development

### Finite State Machine (FSM)
```java
// Simple FSM implementation
class FSM {
    private State currentState;
    private Map<String, State> states = new HashMap<>();

    public void transition(String event) {
        State nextState = currentState.getNextState(event);
        if (nextState != null) {
            currentState.exit();
            currentState = nextState;
            currentState.enter();
        }
    }
}
```

### State Machine Libraries
- **Spring State Machine** - Java state machine framework
- **XState** - JavaScript state machines
- **Stateless** - .NET hierarchical state machine

## Testing State Pattern

```java
@Test
public void testStateTransition() {
    VendingMachine machine = new VendingMachine();

    assertTrue(machine.getState() instanceof IdleState);

    machine.insertCoin(Coin.QUARTER);
    assertTrue(machine.getState() instanceof HasMoneyState);

    machine.selectProduct(0);
    assertTrue(machine.getState() instanceof DispensingState);
}
```

## Key Takeaways

- Encapsulates state-specific behavior in separate classes
- Eliminates complex conditional logic
- Makes state transitions explicit and manageable
- Each state handles its own behavior
- Essential for implementing state machines
- Think "object changes its class at runtime"
- Perfect for workflow and lifecycle management
- States can be shared if they're stateless
- Context delegates to current state object
- Remember: State changes behavior, Strategy chooses algorithm
- Use when you find yourself checking state variables repeatedly
- Clear separation of concerns per state
