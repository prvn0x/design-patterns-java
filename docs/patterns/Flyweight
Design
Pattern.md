# Flyweight Design Pattern

## Overview

The Flyweight pattern minimizes memory usage by sharing as much data as possible with similar objects. It achieves this by separating intrinsic state (shared, immutable) from extrinsic state (unique, context-dependent), allowing large numbers of fine-grained objects to be supported efficiently.

## Problem Statement

When you need to create a large number of similar objects:
- Creating millions of objects consumes excessive memory
- Many objects share common data
- Object creation overhead impacts performance
- Memory becomes a bottleneck
- System becomes slow and unresponsive

**Example:** A text editor with millions of characters. Each character object storing font, size, and color separately would consume enormous memory, even though most characters share the same formatting.

## Solution

The Flyweight pattern solves this by:
1. Separating **intrinsic state** (shared, immutable data)
2. Extracting **extrinsic state** (unique, context-dependent data)
3. Creating a **factory** to manage and reuse flyweight objects
4. Clients pass extrinsic state when using flyweights
5. Dramatically reducing memory footprint

## UML Structure

```
Client
  |
  uses --> FlyweightFactory
             |-- getFlyweight(key)
             |-- creates/returns --> Flyweight (interface)
                                       |
                                       |-- ConcreteFlyweight
                                             |-- intrinsic state
                                             |-- operation(extrinsic)
```

## Key Concepts

### Intrinsic State
- Shared across multiple objects
- Independent of context
- Stored in flyweight object
- Immutable
- **Example:** Character value, font family, font size, color

### Extrinsic State
- Unique to each object
- Depends on context
- Passed by client at runtime
- Not stored in flyweight
- **Example:** Position (row, column) in document

## Implementation Example

### Text Editor System

Located in: `src/TextEditor/`

**Problem:** A text editor needs to render millions of characters. Creating separate objects for each character would require excessive memory.

**Components:**

**Flyweight Interface:**
- `ILetter` - Interface for character objects
  - `display(row, column)` - Extrinsic state passed as parameters

**Concrete Flyweight:**
- `DocumentCharacter` - Represents a character with formatting
  - Intrinsic: `character`, `fontFamily`, `fontSize`, `color`
  - Extrinsic: `row`, `column` (passed to display method)

**Flyweight Factory:**
- `LetterFactory` - Manages and reuses character objects
  - Maintains cache of flyweight objects
  - Returns existing object if available
  - Creates new object only if not in cache

**Client:**
- `Document` - Uses flyweights to build document
  - Stores list of characters with their positions
  - Retrieves flyweights from factory

**Memory Optimization:**
```
Without Flyweight:
  1,000,000 characters × 100 bytes = 100 MB

With Flyweight:
  100 unique characters × 100 bytes = 10 KB
  1,000,000 positions × 8 bytes = 8 MB
  Total: ~8 MB (92% reduction!)
```

**Usage:**
```java
Document document = new Document();
String text = "This is a sample text with repeated characters";

// Add characters - flyweights are reused automatically
for (int i = 0; i < text.length(); i++) {
    char ch = text.charAt(i);
    // Factory returns cached object if exists
    document.addCharacter(ch, "Arial", 12, Color.BLACK, 0, i);
}

document.display();
System.out.println("Unique character objects: " +
                   LetterFactory.getCacheSize());
// Output: Only unique characters created, rest reused
```

## When to Use

- When application uses large number of similar objects
- When storage costs are high due to object quantity
- When most object state can be made extrinsic
- When application doesn't depend on object identity
- When you can group objects by intrinsic state
- For rendering systems (text, graphics, particles)
- When memory is a critical constraint

## Benefits

1. **Massive Memory Savings** - Can reduce memory usage by 90%+
2. **Better Performance** - Less garbage collection pressure
3. **Scalability** - Can handle millions of objects
4. **Efficient Caching** - Reuses objects intelligently
5. **Centralized Management** - Factory controls object lifecycle

## Drawbacks

1. **Complexity** - Separating intrinsic/extrinsic state adds complexity
2. **Runtime Cost** - Computing extrinsic state may add overhead
3. **Code Complexity** - More classes and indirection
4. **Thread Safety** - Shared objects require careful synchronization
5. **Less Intuitive** - Pattern can be hard to understand

## Real-World Use Cases

- **Text Editors** - Character rendering (MS Word, VS Code)
- **Game Development** - Particles, bullets, trees, terrain tiles
- **Graphics Systems** - Icons, cursors, fonts (Java2D, AWT)
- **Web Browsers** - DOM nodes, CSS styles, font glyphs
- **Database Connection Pools** - Reusing database connections
- **String Pools** - Java String interning
- **Thread Pools** - Reusing worker threads
- **Object Pools** - Any resource pooling scenario
- **Map Systems** - Tiles in games like Minecraft, Age of Empires
- **Particle Systems** - Explosions, fire, smoke effects

## Code Example

```java
// Flyweight interface
interface ILetter {
    void display(int row, int column); // Extrinsic state
}

// Concrete flyweight
class DocumentCharacter implements ILetter {
    private char character;      // Intrinsic
    private String fontFamily;   // Intrinsic
    private int fontSize;        // Intrinsic
    private Color color;         // Intrinsic

    public DocumentCharacter(char character, String fontFamily,
                            int fontSize, Color color) {
        this.character = character;
        this.fontFamily = fontFamily;
        this.fontSize = fontSize;
        this.color = color;
    }

    public void display(int row, int column) {
        System.out.println("Char: " + character +
                          " at position [" + row + "," + column + "]");
    }
}

// Flyweight factory
class LetterFactory {
    private static Map<String, ILetter> cache = new HashMap<>();

    public static ILetter getLetter(char character, String font,
                                    int size, Color color) {
        String key = character + font + size + color;

        if (!cache.containsKey(key)) {
            cache.put(key, new DocumentCharacter(character,
                                                 font, size, color));
        }
        return cache.get(key);
    }

    public static int getCacheSize() {
        return cache.size();
    }
}

// Client
class Document {
    private List<ILetter> characters = new ArrayList<>();
    private List<int[]> positions = new ArrayList<>();

    public void addCharacter(char ch, String font, int size,
                           Color color, int row, int col) {
        ILetter letter = LetterFactory.getLetter(ch, font, size, color);
        characters.add(letter);
        positions.add(new int[]{row, col});
    }

    public void display() {
        for (int i = 0; i < characters.size(); i++) {
            int[] pos = positions.get(i);
            characters.get(i).display(pos[0], pos[1]);
        }
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Flyweight Design Pattern/src/TextEditor"

# Compile all Java files
javac *.java

# Run the demo
java TextEditor.TextEditorDemo
```

## Design Considerations

### Immutability is Key
```java
// Flyweight MUST be immutable
class DocumentCharacter {
    private final char character;  // final = immutable
    private final String font;     // final = immutable

    // No setters - state cannot change
}
```

### Factory Pattern Integration
```java
// Factory ensures object reuse
class LetterFactory {
    private static Map<String, ILetter> cache = new HashMap<>();

    public static ILetter getLetter(String key) {
        return cache.computeIfAbsent(key, k -> new DocumentCharacter());
    }
}
```

### Thread Safety
```java
// Use concurrent collections for multi-threaded environments
class LetterFactory {
    private static ConcurrentHashMap<String, ILetter> cache =
        new ConcurrentHashMap<>();
}
```

## Pattern Variations

### Intrinsic Flyweight
- All state is intrinsic
- Completely shareable
- Most memory efficient

### Extrinsic Flyweight
- All state is extrinsic
- Less common variant
- Acts as template

## Advanced Usage

### Flyweight with Composite
```java
// Combining Flyweight with Composite pattern
class CompositeCharacter implements ILetter {
    private List<ILetter> children = new ArrayList<>();

    public void add(ILetter letter) {
        children.add(letter);
    }
}
```

### Lazy Initialization
```java
class LetterFactory {
    private static volatile LetterFactory instance;

    public static LetterFactory getInstance() {
        if (instance == null) {
            synchronized (LetterFactory.class) {
                if (instance == null) {
                    instance = new LetterFactory();
                }
            }
        }
        return instance;
    }
}
```

## Related Patterns

- **Factory Pattern** - Creates and manages flyweights
- **Singleton Pattern** - Factory often implemented as singleton
- **Composite Pattern** - Can use flyweights as leaf nodes
- **State Pattern** - Flyweights can represent states
- **Object Pool** - Similar concept of object reuse

## Flyweight in Java

### String Interning
```java
String s1 = "hello";
String s2 = "hello";
// s1 == s2 (same object due to string pool - flyweight!)
```

### Integer Caching
```java
Integer a = 100;
Integer b = 100;
// a == b (cached from -128 to 127 - flyweight!)
```

## Key Takeaways

- Dramatically reduces memory usage for large numbers of objects
- Separates intrinsic (shared) from extrinsic (unique) state
- Factory manages object reuse and caching
- Flyweights must be immutable for safe sharing
- Trade complexity for memory efficiency
- Think "share what you can, pass what you must"
- Perfect for rendering systems with repetitive elements
- Essential when memory is constrained
- One of the most memory-efficient patterns
- Remember: Flyweight = "lightweight by sharing"
