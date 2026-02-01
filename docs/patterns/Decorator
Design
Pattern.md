# Decorator Design Pattern

## Overview

The Decorator pattern dynamically adds new functionality to objects without altering their structure. It provides a flexible alternative to subclassing for extending functionality.

## Problem Statement

You want to add responsibilities to objects without:
- Creating numerous subclasses
- Modifying existing code
- Using inheritance (which is static)
- Affecting other objects of the same class

Example: Pizza with toppings - instead of creating `CheeseMushroomOlivePizza`, `CheesePepperoniPizza`, etc., use decorators.

## Solution

The Decorator pattern:
1. Wraps the original object
2. Implements the same interface
3. Delegates calls to the wrapped object
4. Adds its own behavior before/after delegation

## UML Structure

```
Component (interface)
    |
    |-- ConcreteComponent
    |-- Decorator (abstract)
          |
          |-- ConcreteDecoratorA
          |-- ConcreteDecoratorB
```

## Implementation Example

### Pizza Example

```java
// Component interface
interface Pizza {
    String getDescription();
    double getCost();
}

// Concrete Component
class PlainPizza implements Pizza {
    public String getDescription() {
        return "Plain Pizza";
    }

    public double getCost() {
        return 100.0;
    }
}

// Base Decorator
abstract class ToppingDecorator implements Pizza {
    protected Pizza pizza;

    public ToppingDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    public String getDescription() {
        return pizza.getDescription();
    }

    public double getCost() {
        return pizza.getCost();
    }
}

// Concrete Decorators
class CheeseDecorator extends ToppingDecorator {
    public CheeseDecorator(Pizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return pizza.getDescription() + ", Cheese";
    }

    public double getCost() {
        return pizza.getCost() + 30.0;
    }
}

class MushroomDecorator extends ToppingDecorator {
    public MushroomDecorator(Pizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return pizza.getDescription() + ", Mushroom";
    }

    public double getCost() {
        return pizza.getCost() + 25.0;
    }
}

// Usage
Pizza pizza = new PlainPizza();
pizza = new CheeseDecorator(pizza);
pizza = new MushroomDecorator(pizza);

System.out.println(pizza.getDescription()); // Plain Pizza, Cheese, Mushroom
System.out.println(pizza.getCost());        // 155.0
```

## When to Use

- Add responsibilities to individual objects dynamically
- Responsibilities can be withdrawn
- Extension by subclassing is impractical
- Need to add functionality without modifying existing code
- Want to combine multiple behaviors

## Benefits

1. **Open/Closed Principle** - Add new decorators without changing existing code
2. **Single Responsibility** - Each decorator has one specific enhancement
3. **Flexible** - Mix and match decorators at runtime
4. **Alternative to Subclassing** - More flexible than static inheritance
5. **Composable** - Stack multiple decorators

## Real-World Use Cases

- **Java I/O Streams** - Classic example
- **Coffee/Pizza Ordering** - Adding toppings/extras
- **GUI Components** - Adding borders, scrollbars
- **Text Formatting** - Bold, italic, underline
- **HTTP Requests** - Adding headers, authentication
- **Caching** - Adding cache layer to data access

### Java I/O Example

```java
// Each wrapper adds functionality
FileInputStream fis = new FileInputStream("file.txt");
BufferedInputStream bis = new BufferedInputStream(fis);
DataInputStream dis = new DataInputStream(bis);

// Reading compressed, buffered data
FileInputStream fis = new FileInputStream("file.gz");
BufferedInputStream bis = new BufferedInputStream(fis);
GZIPInputStream gis = new GZIPInputStream(bis);
```

### Collections Example

```java
// Synchronizing and making unmodifiable
List<String> list = new ArrayList<>();
list = Collections.synchronizedList(list);
list = Collections.unmodifiableList(list);
```

## Decorator vs Other Patterns

| Pattern | Purpose |
|---------|---------|
| **Decorator** | Adds functionality dynamically |
| **Adapter** | Changes interface |
| **Proxy** | Controls access |
| **Composite** | Treats objects uniformly |

## How to Run

```bash
# Navigate to the directory
cd "Decorator Design Pattern/src"

# Compile
javac *.java

# Run
java Main
```

## Advantages vs Disadvantages

### Advantages
- More flexible than inheritance
- Can add/remove responsibilities at runtime
- Follows Open/Closed Principle
- Avoids feature-laden classes high in hierarchy
- Can combine multiple decorators

### Disadvantages
- Many small objects in system
- Decorators and components aren't identical
- Can be complex to configure
- Hard to remove specific decorator from stack

## Key Implementation Points

1. **Component Interface** - Defines interface for objects
2. **Concrete Component** - Object to be decorated
3. **Base Decorator** - Maintains reference to component
4. **Concrete Decorators** - Add specific responsibilities

## Best Practices

1. Keep decorators lightweight
2. Ensure decorators are transparent to clients
3. Component interface shouldn't be too narrow
4. Consider order of decorators (sometimes matters)
5. Document which decorators can be combined

## Key Takeaways

- Attach additional responsibilities dynamically
- Provides flexible alternative to subclassing
- Decorators conform to interface of component they decorate
- Can wrap a component with any number of decorators
- Used extensively in Java I/O and Collections
- Transparency: clients treat decorated and undecorated objects same way
