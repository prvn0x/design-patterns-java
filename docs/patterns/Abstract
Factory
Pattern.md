# Abstract Factory Design Pattern

## Overview

The Abstract Factory pattern provides an interface for creating families of related or dependent objects without specifying their concrete classes. It's a factory of factories.

## Problem Statement

You need to create objects that:
- Belong to different families/variations
- Must be created together (consistency)
- Should be used together (dependencies)
- Client shouldn't know about concrete implementations

Example: UI components for different platforms (Windows, Mac, Linux) - buttons, checkboxes, and menus must match the platform.

## Solution

Abstract Factory provides:
1. Abstract factory interface declaring creation methods
2. Concrete factories for each product family
3. Abstract product interfaces
4. Concrete products for each family
5. Client code works with abstractions only

## UML Structure

```
AbstractFactory (interface)
  |-- createProductA()
  |-- createProductB()
  |
  |-- ConcreteFactory1
  |-- ConcreteFactory2

AbstractProductA          AbstractProductB
  |                         |
  |-- ProductA1            |-- ProductB1
  |-- ProductA2            |-- ProductB2
```

## Implementation Example

```java
// Abstract Products
interface Button {
    void paint();
}

interface Checkbox {
    void paint();
}

// Concrete Products - Windows Family
class WindowsButton implements Button {
    public void paint() {
        System.out.println("Rendering Windows button");
    }
}

class WindowsCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Rendering Windows checkbox");
    }
}

// Concrete Products - Mac Family
class MacButton implements Button {
    public void paint() {
        System.out.println("Rendering Mac button");
    }
}

class MacCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Rendering Mac checkbox");
    }
}

// Abstract Factory
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

// Concrete Factories
class WindowsFactory implements GUIFactory {
    public Button createButton() {
        return new WindowsButton();
    }

    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements GUIFactory {
    public Button createButton() {
        return new MacButton();
    }

    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

// Client
class Application {
    private Button button;
    private Checkbox checkbox;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }
}

// Usage
String osName = System.getProperty("os.name").toLowerCase();
GUIFactory factory;

if (osName.contains("windows")) {
    factory = new WindowsFactory();
} else {
    factory = new MacFactory();
}

Application app = new Application(factory);
app.paint();
```

## When to Use

- System needs to be independent of product creation
- System configured with multiple families of products
- Family of related products designed to be used together
- Want to provide library of products without revealing implementations
- Need to enforce constraints about which products work together

## Benefits

1. **Isolates Concrete Classes** - Client uses interfaces only
2. **Product Consistency** - Ensures products from same family
3. **Single Responsibility** - Product creation code in one place
4. **Open/Closed Principle** - Easy to add new product families
5. **Flexibility** - Easy to switch between product families

## Real-World Use Cases

- **UI Toolkits** - Windows, Mac, Linux UI components
- **Database Access** - Different database drivers (MySQL, PostgreSQL, Oracle)
- **Document Generators** - PDF, Word, Excel creators
- **Game Development** - Different themes (Medieval, SciFi, Fantasy)
- **Cloud Providers** - AWS, Azure, GCP service clients
- **Operating Systems** - Platform-specific implementations

### Real Examples

```java
// JDBC Abstract Factory
Connection conn = DriverManager.getConnection(url);
Statement stmt = conn.createStatement();
PreparedStatement pstmt = conn.prepareStatement(sql);

// Different drivers (MySQL, PostgreSQL) create different implementations

// DocumentBuilderFactory (XML parsing)
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
DocumentBuilder builder = factory.newDocumentBuilder();
Document doc = builder.parse(file);
```

## Abstract Factory vs Factory Method

| Abstract Factory | Factory Method |
|-----------------|----------------|
| Creates families of related objects | Creates single product |
| Uses composition | Uses inheritance |
| Multiple factory methods | One factory method |
| Returns different types | Returns one type |
| More complex | Simpler |

## How to Run

```bash
# Navigate to the directory
cd "Abstract Factory Pattern/src"

# Compile
javac *.java

# Run
java Main
```

## Advantages vs Disadvantages

### Advantages
- Guarantees product compatibility
- Separates product creation from usage
- Easy to introduce new product variants
- Follows Single Responsibility Principle
- Follows Open/Closed Principle

### Disadvantages
- Code becomes more complicated (many classes)
- Difficult to add new product types
- Requires all products to have common interface
- More initial setup required

## Pattern Combinations

Often used with:
- **Factory Method** - Abstract Factory uses Factory Methods
- **Singleton** - Concrete factories are often Singletons
- **Prototype** - Factories can use Prototype to create products

## Best Practices

1. Start with Factory Method, move to Abstract Factory when needed
2. Keep product families small and manageable
3. Consider using dependency injection frameworks
4. Document which products belong to which family
5. Use naming conventions for clarity (XxxFactory, XxxProduct)

## Key Takeaways

- Creates families of related objects
- Ensures products from same family work together
- Client code depends on interfaces, not concrete classes
- More complex than Factory Method but more flexible
- Essential when products must be used consistently
- Used extensively in GUI frameworks and database libraries
- Think "factory of factories"
