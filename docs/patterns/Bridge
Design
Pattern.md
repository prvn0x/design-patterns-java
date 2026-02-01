# Bridge Design Pattern

## Overview

The Bridge pattern decouples an abstraction from its implementation so that the two can vary independently. It uses composition instead of inheritance to separate interface from implementation, allowing both to be modified without affecting each other.

## Problem Statement

When you have multiple dimensions of variation in a class hierarchy:
- Combining abstraction and implementation creates an explosion of subclasses
- Changes to implementation require modifying all related classes
- Adding new abstractions or implementations becomes difficult
- Tight coupling between interface and implementation
- Violation of Single Responsibility Principle

**Example:** If you have different types of living things (Dog, Fish, Tree) and different breathing mechanisms (Land, Water, Photosynthesis), using inheritance would require 9+ classes for all combinations.

## Solution

The Bridge pattern solves this by:
1. Separating abstraction (what something is) from implementation (how it works)
2. Creating two independent class hierarchies
3. Using composition to connect abstraction and implementation
4. Allowing both to evolve independently

## UML Structure

```
Abstraction
  |-- has-a --> Implementor (interface)
  |                |
  |                |-- ConcreteImplementorA
  |                |-- ConcreteImplementorB
  |
  |-- RefinedAbstraction1
  |-- RefinedAbstraction2
```

## Implementation Example

### Breathing Design System

Located in: `src/BreathingDesign/`

**Problem:** Different living things breathe differently, but creating separate classes for each combination leads to class explosion.

**Components:**
- `BreatheImplementer` - Interface defining breathing mechanism (implementation)
- `LandBreathe` - Concrete implementation for land breathing
- `WaterBreathe` - Concrete implementation for water breathing
- `TreeBreathe` - Concrete implementation for photosynthesis
- `LivingThing` - Abstract class (abstraction) that uses BreatheImplementer
- `Dog`, `Fish`, `Tree` - Concrete abstractions

**Architecture:**
```
LivingThing (Abstraction)
  |-- uses --> BreatheImplementer (Implementation)
  |              |-- LandBreathe
  |              |-- WaterBreathe
  |              |-- TreeBreathe
  |
  |-- Dog
  |-- Fish
  |-- Tree
```

**Usage:**
```java
// Dog breathes through land mechanism
LivingThing dog = new Dog(new LandBreathe());
dog.performBreathe(); // Uses land breathing

// Fish breathes through water mechanism
LivingThing fish = new Fish(new WaterBreathe());
fish.performBreathe(); // Uses water breathing

// Tree breathes through photosynthesis
LivingThing tree = new Tree(new TreeBreathe());
tree.performBreathe(); // Uses photosynthesis
```

## When to Use

- When you want to avoid permanent binding between abstraction and implementation
- When both abstraction and implementation should be extensible through subclassing
- When you have multiple dimensions of variation
- When you want to share implementation among multiple objects
- When changes in implementation should not affect clients
- To avoid class explosion from combining multiple hierarchies

## Benefits

1. **Decoupling** - Abstraction and implementation are independent
2. **Improved Extensibility** - Can extend abstraction and implementation hierarchies independently
3. **Reduced Complexity** - Avoids combinatorial class explosion
4. **Implementation Hiding** - Implementation details are hidden from clients
5. **Runtime Binding** - Can switch implementation at runtime
6. **Single Responsibility** - Each class has one reason to change
7. **Open/Closed Principle** - Can add new abstractions or implementations without modifying existing code

## Drawbacks

1. **Increased Complexity** - More classes and indirection
2. **Not Intuitive** - Can be difficult to understand initially
3. **Overhead** - Additional layer of abstraction may impact performance slightly

## Real-World Use Cases

- **GUI Frameworks** - Separating window abstraction from OS-specific implementations (Windows, Mac, Linux)
- **Database Drivers** - JDBC separates database API from vendor-specific implementations
- **Graphics Systems** - Shapes abstraction with different rendering engines (OpenGL, DirectX)
- **Remote Controls** - Device abstraction with different communication protocols (IR, Bluetooth, WiFi)
- **Messaging Systems** - Message abstraction with different delivery mechanisms (Email, SMS, Push)
- **Vehicle Systems** - Vehicle types with different engine implementations (Petrol, Diesel, Electric)
- **Payment Systems** - Payment abstraction with different payment gateways

## Comparison with Adapter Pattern

| Aspect | Bridge | Adapter |
|--------|--------|---------|
| Intent | Separate abstraction from implementation | Make incompatible interfaces work together |
| When Applied | Designed upfront | Applied to existing code |
| Structure | Two hierarchies connected | Wraps existing interface |
| Flexibility | Both sides can vary | Adapter is fixed |

## Code Example

```java
// Implementation interface
interface BreatheImplementer {
    void breathe();
}

// Concrete implementations
class LandBreathe implements BreatheImplementer {
    public void breathe() {
        System.out.println("Breathing through nose/lungs");
    }
}

class WaterBreathe implements BreatheImplementer {
    public void breathe() {
        System.out.println("Breathing through gills");
    }
}

// Abstraction
abstract class LivingThing {
    protected BreatheImplementer breatheImplementer;

    public LivingThing(BreatheImplementer breatheImplementer) {
        this.breatheImplementer = breatheImplementer;
    }

    public void performBreathe() {
        breatheImplementer.breathe();
    }
}

// Refined abstractions
class Dog extends LivingThing {
    public Dog(BreatheImplementer breatheImplementer) {
        super(breatheImplementer);
    }
}

class Fish extends LivingThing {
    public Fish(BreatheImplementer breatheImplementer) {
        super(breatheImplementer);
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Bridge Design Pattern/src/BreathingDesign"

# Compile all Java files
javac *.java

# Run the demo
java BreathingDesign.Main
```

## Key Takeaways

- Bridge pattern separates "what" from "how"
- Use composition over inheritance for flexibility
- Allows abstraction and implementation to vary independently
- Prevents class explosion in multi-dimensional hierarchies
- Essential for platform-independent code
- Prefer Bridge when designing systems with multiple dimensions of change
- Think "prefer composition" when you see potential inheritance hierarchies
