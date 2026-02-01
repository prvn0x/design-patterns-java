# Adapter Design Pattern

## Overview

The Adapter pattern converts the interface of a class into another interface that clients expect. It allows classes with incompatible interfaces to work together by wrapping one interface with another.

## Problem Statement

You have two incompatible interfaces that need to work together:
- Legacy code that can't be modified
- Third-party library with different interface
- Two systems that need to communicate
- Reusing existing class with incompatible interface

## Solution

The Adapter acts as a bridge by:
1. Wrapping the incompatible class (Adaptee)
2. Implementing the target interface expected by client
3. Translating requests from target interface to adaptee's interface
4. Making incompatible interfaces compatible

## UML Structure

```
Client → Target (interface)
              ^
              |
            Adapter
              |
            Adaptee
```

## Types of Adapters

### 1. Class Adapter (using inheritance)
```java
// Target interface
interface MediaPlayer {
    void play(String audioType, String fileName);
}

// Adaptee
class AdvancedMediaPlayer {
    void playVlc(String fileName) {
        System.out.println("Playing vlc file: " + fileName);
    }
    void playMp4(String fileName) {
        System.out.println("Playing mp4 file: " + fileName);
    }
}

// Adapter extends Adaptee
class MediaAdapter extends AdvancedMediaPlayer implements MediaPlayer {
    public void play(String audioType, String fileName) {
        if(audioType.equals("vlc")) {
            playVlc(fileName);
        } else if(audioType.equals("mp4")) {
            playMp4(fileName);
        }
    }
}
```

### 2. Object Adapter (using composition - Preferred)
```java
// Adapter contains Adaptee
class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedPlayer;

    public MediaAdapter(String audioType) {
        if(audioType.equals("vlc")) {
            advancedPlayer = new VlcPlayer();
        } else if(audioType.equals("mp4")) {
            advancedPlayer = new Mp4Player();
        }
    }

    public void play(String audioType, String fileName) {
        if(audioType.equals("vlc")) {
            advancedPlayer.playVlc(fileName);
        } else if(audioType.equals("mp4")) {
            advancedPlayer.playMp4(fileName);
        }
    }
}
```

## When to Use

- Integrating new code with legacy systems
- Using third-party libraries with incompatible interfaces
- Creating reusable classes that cooperate with unrelated classes
- Need to use several existing subclasses but can't adapt by subclassing
- Making classes work together that couldn't otherwise

## Benefits

1. **Single Responsibility** - Separates interface conversion from business logic
2. **Open/Closed Principle** - Introduce new adapters without changing existing code
3. **Reusability** - Reuse existing functionality
4. **Flexibility** - Can adapt multiple incompatible classes
5. **Decoupling** - Client doesn't know about adaptee's interface

## Real-World Use Cases

- **Power Adapters** - Convert 110V to 220V electrical outlets
- **Card Readers** - Adapt memory cards to USB
- **Media Players** - Play different audio/video formats
- **Database Drivers** - JDBC adapters for different databases
- **Legacy System Integration** - Wrapping old APIs with new interfaces
- **Collections Framework** - `Arrays.asList()` adapts array to List

### Java Examples

```java
// Arrays to List adapter
Integer[] array = {1, 2, 3, 4, 5};
List<Integer> list = Arrays.asList(array);

// InputStreamReader adapts InputStream to Reader
InputStream is = new FileInputStream("file.txt");
Reader reader = new InputStreamReader(is);

// Collections.enumeration() adapts Iterator to Enumeration
List<String> list = new ArrayList<>();
Enumeration<String> enum = Collections.enumeration(list);
```

## Adapter vs Other Patterns

| Pattern | Purpose |
|---------|---------|
| **Adapter** | Makes incompatible interfaces work together |
| **Bridge** | Separates abstraction from implementation |
| **Decorator** | Adds new functionality to existing objects |
| **Proxy** | Controls access to an object |
| **Facade** | Simplifies complex subsystem interface |

## How to Run

```bash
# Navigate to the directory
cd "Adapter Design Pattern/src"

# Compile
javac *.java

# Run
java Main
```

## Advantages vs Disadvantages

### Advantages
- Increases reusability of existing code
- Improves flexibility
- Follows Single Responsibility Principle
- Follows Open/Closed Principle

### Disadvantages
- Increases overall complexity (adds new classes)
- Sometimes simpler to just change the adaptee
- May impact performance slightly

## Two-Way Adapter

An adapter can work both ways:
```java
class TwoWayAdapter implements TargetInterface, AdapteeInterface {
    private Target target;
    private Adaptee adaptee;

    // Methods to adapt both ways
}
```

## Key Takeaways

- Converts one interface to another
- Allows incompatible classes to work together
- Object adapter (composition) is more flexible than class adapter
- Essential for integrating legacy code and third-party libraries
- Used extensively in Java standard library
- Focus on interface compatibility, not adding functionality
