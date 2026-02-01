# Prototype Design Pattern

## Overview

The Prototype pattern creates new objects by cloning existing objects (prototypes) rather than creating them from scratch. It specifies the kinds of objects to create using a prototypical instance and creates new objects by copying this prototype, avoiding the overhead of initialization.

## Problem Statement

When object creation is costly or complex:
- Creating objects from scratch is expensive (database queries, network calls)
- Complex initialization logic needs to be repeated
- Object construction involves many steps
- Need to create objects that are similar to existing ones
- Subclassing for different configurations is impractical

**Example:** Creating student objects requires expensive database queries to load default data. Creating each student from scratch wastes resources when you could clone an existing one.

## Solution

The Prototype pattern solves this by:
1. Creating a prototype object with default/common state
2. Implementing a clone method in the prototype
3. New objects are created by cloning the prototype
4. Modifying the clone as needed for specific requirements
5. Avoiding expensive initialization repeatedly

## UML Structure

```
Client
  |
  creates --> Prototype (interface)
                |-- clone()
                |
                |-- ConcretePrototype1
                |     |-- clone()
                |     |-- returns copy of self
                |
                |-- ConcretePrototype2
                      |-- clone()
                      |-- returns copy of self
```

## Implementation Example

### Student Management System

Located in: `src/StudentManagement/`

**Problem:** Creating student objects requires loading default data from a database. Creating thousands of students from scratch is inefficient.

**Without Prototype (Inefficient):**
```java
// Each creation hits database
Student student1 = new Student(1, "John", 20); // DB query
Student student2 = new Student(2, "Jane", 21); // DB query
Student student3 = new Student(3, "Bob", 22);  // DB query
// Expensive and slow!
```

**With Prototype (Efficient):**
```java
// Load prototype once
Student prototype = new Student(0, "Default", 18); // One DB query

// Clone for new students
Student student1 = prototype.clone();
student1.setRollNumber(1);
student1.setName("John");

Student student2 = prototype.clone();
student2.setRollNumber(2);
student2.setName("Jane");

// Fast cloning without DB queries!
```

**Components:**

**Prototype Interface:**
- `Prototype` - Defines clone method
  - `clone()` - Returns a copy of the object

**Concrete Prototype:**
- `Student` - Implements Prototype
  - `rollNumber`, `name`, `age` - Student attributes
  - `clone()` - Creates and returns a copy
  - `setName()`, `setRollNumber()` - Modify clone

**Usage:**
```java
// Create original student
Student original = new Student(123, "John", 20);
System.out.println("Original: " + original.getName()); // John

// Clone the student
Student cloned = original.clone();
System.out.println("Cloned: " + cloned.getName()); // John

// Modify the clone
cloned.setName("Doe");
System.out.println("Cloned after change: " + cloned.getName()); // Doe

// Original remains unchanged
System.out.println("Original unchanged: " + original.getName()); // John
```

## Cloning Types

### Shallow Copy
- Copies object's primitive fields
- Copies references to other objects (not the objects themselves)
- Changes to referenced objects affect both original and clone

```java
public Student clone() {
    Student cloned = new Student();
    cloned.rollNumber = this.rollNumber;
    cloned.name = this.name;
    cloned.address = this.address; // Same reference!
    return cloned;
}
```

### Deep Copy
- Copies object's primitive fields
- Creates new copies of referenced objects recursively
- Clone is completely independent of original

```java
public Student clone() {
    Student cloned = new Student();
    cloned.rollNumber = this.rollNumber;
    cloned.name = this.name;
    cloned.address = new Address(this.address); // New object!
    return cloned;
}
```

## When to Use

- When object creation is expensive (database, network, computation)
- When you need many similar objects
- When initialization is complex
- When you want to avoid subclassing for configuration
- When classes to instantiate are specified at runtime
- When you need to preserve object state
- For implementing undo/redo functionality
- When prototypes can be defined at runtime

## Benefits

1. **Performance** - Faster than creating from scratch
2. **Reduced Initialization** - Avoids complex setup repeatedly
3. **Runtime Flexibility** - Can add/remove prototypes at runtime
4. **Reduced Subclassing** - Alternative to Factory with many subclasses
5. **State Preservation** - Easily create snapshots of objects
6. **Dynamic Configuration** - Configure objects through cloning

## Drawbacks

1. **Circular References** - Complex to clone objects with circular references
2. **Deep Copy Complexity** - Deep cloning can be difficult to implement
3. **Clone Method Maintenance** - Must update clone method when class changes
4. **Immutable Objects** - May require special handling
5. **Cloning Complexity** - Some objects are hard to clone correctly

## Real-World Use Cases

- **Game Development** - Cloning game entities (enemies, bullets, particles)
- **Document Editors** - Copy-paste functionality
- **Configuration Management** - Cloning configuration objects
- **Database Operations** - Caching and reusing query results
- **UI Components** - Cloning widgets with default settings
- **Test Data** - Creating test objects efficiently
- **Cache Systems** - Returning clones instead of original objects
- **Undo/Redo Systems** - Storing object snapshots
- **Object Pools** - Cloning objects from pool
- **Prototyping Tools** - Design tools with object templates

## Code Example

```java
// Prototype interface
interface Prototype {
    Prototype clone();
}

// Concrete prototype
class Student implements Prototype {
    private int rollNumber;
    private String name;
    private int age;

    public Student(int rollNumber, String name, int age) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.age = age;
    }

    // Clone method - creates a copy
    public Student clone() {
        return new Student(this.rollNumber, this.name, this.age);
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
}

// Client usage
public class Main {
    public static void main(String[] args) {
        // Create original
        Student original = new Student(123, "John", 20);

        // Clone it
        Student cloned = original.clone();

        // Modify clone
        cloned.setName("Jane");
        cloned.setRollNumber(124);

        // Original is unaffected
        System.out.println("Original: " + original.getName()); // John
        System.out.println("Cloned: " + cloned.getName());     // Jane
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Prototype Design Pattern/src/StudentManagement"

# Compile all Java files
javac *.java

# Run the demo
java StudentManagement.Main
```

## Java Cloning Mechanisms

### 1. Implement Cloneable Interface
```java
class Student implements Cloneable {
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); // Shallow copy
    }
}
```

### 2. Copy Constructor
```java
class Student {
    public Student(Student other) {
        this.name = other.name;
        this.age = other.age;
    }
}
```

### 3. Static Factory Method
```java
class Student {
    public static Student copy(Student original) {
        return new Student(original.name, original.age);
    }
}
```

### 4. Serialization
```java
class Student implements Serializable {
    public Student deepClone() {
        // Serialize and deserialize for deep copy
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(this);

        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        return (Student) ois.readObject();
    }
}
```

## Design Considerations

### Prototype Registry
```java
class PrototypeRegistry {
    private Map<String, Prototype> prototypes = new HashMap<>();

    public void register(String key, Prototype prototype) {
        prototypes.put(key, prototype);
    }

    public Prototype getPrototype(String key) {
        Prototype prototype = prototypes.get(key);
        return prototype != null ? prototype.clone() : null;
    }
}

// Usage
PrototypeRegistry registry = new PrototypeRegistry();
registry.register("default-student", new Student(0, "Default", 18));

Student student = (Student) registry.getPrototype("default-student");
```

### Deep Copy Best Practices
```java
class Student implements Prototype {
    private Address address; // Reference type

    public Student clone() {
        Student cloned = new Student();
        cloned.rollNumber = this.rollNumber;
        cloned.name = this.name;
        // Deep copy for reference types
        cloned.address = this.address != null ? this.address.clone() : null;
        return cloned;
    }
}
```

## Prototype vs Factory Pattern

| Aspect | Prototype | Factory |
|--------|-----------|---------|
| Creation | Cloning existing object | Creating new object |
| Performance | Fast (copy) | Slower (instantiation) |
| Configuration | Through prototype state | Through parameters |
| Flexibility | Runtime prototypes | Compile-time classes |
| Use Case | Many similar objects | Different types of objects |

## Advanced Usage

### Combining with Builder
```java
class Student {
    // Complex object with many fields

    public StudentBuilder toBuilder() {
        return new StudentBuilder(this);
    }

    public Student clone() {
        return toBuilder().build();
    }
}
```

### Prototype with Memento
```java
// Store object states for undo/redo
class Editor {
    private Stack<Document> history = new Stack<>();

    public void saveState(Document doc) {
        history.push(doc.clone());
    }

    public Document undo() {
        return history.pop();
    }
}
```

## Related Patterns

- **Factory Pattern** - Alternative object creation approach
- **Abstract Factory** - Can use prototypes instead of factories
- **Composite Pattern** - Often clones entire hierarchies
- **Decorator Pattern** - Can clone decorated objects
- **Memento Pattern** - Uses cloning for state preservation
- **Singleton Pattern** - Opposite - prevents multiple instances

## Testing Prototypes

```java
@Test
public void testCloning() {
    Student original = new Student(1, "John", 20);
    Student cloned = original.clone();

    // Verify clone is independent
    cloned.setName("Jane");
    assertNotEquals(original.getName(), cloned.getName());

    // Verify deep copy (if applicable)
    assertNotSame(original.getAddress(), cloned.getAddress());
}
```

## Key Takeaways

- Creates objects by cloning existing prototypes
- Avoids expensive initialization and construction
- Choose between shallow and deep copying based on needs
- Essential for performance-critical applications
- Perfect for creating many similar objects
- Think "copy instead of construct"
- Common in game development and graphics systems
- Prototype registry provides centralized management
- Requires careful implementation of clone method
- Remember: Cloning is faster than creating from scratch
- Java's `Cloneable` interface is controversial - consider alternatives
- Deep copying is hard - use serialization for complex objects
